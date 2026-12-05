"""Sound effects, synthesised from scratch (no samples): soft marimba, little bells, wooden clicks, plucks and whooshes.

python tools/sfx.py            -> app/src/main/res/raw/sfx_<name>.ogg
python tools/sfx.py --wav DIR  -> also WAV copies to listen to
"""
import pathlib
import sys

import numpy as np
import soundfile as sf

SR = 44100
OUT = pathlib.Path(__file__).resolve().parent.parent / "app" / "src" / "main" / "res" / "raw"
rng = np.random.default_rng(7)


def t(d):
    return np.arange(int(SR * d)) / SR


def env(n, a=0.004, d=0.25):
    """Fast attack, exponential decay (d: seconds to fall to ~1/e)."""
    x = np.arange(n) / SR
    e = np.exp(-x / d)
    k = max(1, int(SR * a))
    e[:k] *= np.linspace(0, 1, k)
    return e


def note(f):
    """Note name -> Hz, e.g. 'C6', 'F#5'."""
    names = {"C": 0, "C#": 1, "D": 2, "D#": 3, "E": 4, "F": 5, "F#": 6, "G": 7, "G#": 8, "A": 9, "A#": 10, "B": 11}
    if isinstance(f, (int, float)):
        return f
    n, o = (f[:2], f[2:]) if f[1] == "#" else (f[:1], f[1:])
    return 440.0 * 2 ** ((names[n] + 12 * (int(o) + 1) - 69) / 12)


def marimba(f, d=0.5, decay=0.18, bright=1.0):
    f = note(f)
    x = t(d)
    s = np.sin(2 * np.pi * f * x) * env(len(x), 0.002, decay)
    s += 0.35 * bright * np.sin(2 * np.pi * f * 3.93 * x) * env(len(x), 0.001, decay * 0.25)
    s += 0.12 * bright * np.sin(2 * np.pi * f * 9.2 * x) * env(len(x), 0.001, decay * 0.1)
    return s


def bell(f, d=1.0, decay=0.45):
    f = note(f)
    x = t(d)
    out = np.zeros_like(x)
    for r, a, k in ((1, 1, 1), (2.0, 0.45, 0.7), (2.76, 0.35, 0.5), (5.4, 0.18, 0.3), (8.93, 0.08, 0.2)):
        out += a * np.sin(2 * np.pi * f * r * x) * env(len(x), 0.001, decay * k)
    return out


def pluck(f, d=0.6, damp=0.996):
    """Karplus-Strong: a soft plucked string."""
    f = note(f)
    n = int(SR * d)
    p = int(SR / f)
    buf = rng.uniform(-1, 1, p)
    out = np.zeros(n)
    for i in range(n):
        out[i] = buf[i % p]
        buf[i % p] = damp * 0.5 * (buf[i % p] + buf[(i + 1) % p])
    return out * env(n, 0.001, d)


def click(d=0.03, f=2500, q=0.5):
    """A short wooden click: a burst of noise through a resonant filter."""
    x = t(d)
    noise = rng.uniform(-1, 1, len(x)) * env(len(x), 0.0005, d * 0.25)
    res = np.sin(2 * np.pi * f * x) * env(len(x), 0.0005, d * 0.35)
    return q * noise * 0.4 + res


def pop(f0, f1, d=0.08):
    """A bubble pop: a sine gliding from f0 to f1."""
    x = t(d)
    f = np.geomspace(f0, f1, len(x))
    ph = 2 * np.pi * np.cumsum(f) / SR
    return np.sin(ph) * env(len(x), 0.001, d * 0.4)


def chirp(f0, f1, d=0.12, vib=0.0):
    x = t(d)
    f = np.geomspace(f0, f1, len(x)) * (1 + vib * np.sin(2 * np.pi * 28 * x))
    ph = 2 * np.pi * np.cumsum(f) / SR
    e = np.sin(np.pi * np.clip(x / d, 0, 1)) ** 1.5
    return (np.sin(ph) + 0.2 * np.sin(2 * ph)) * e


def whoosh(d=0.35, f0=400, f1=2400):
    """Noise swept through a moving band: something sliding past."""
    n = int(SR * d)
    noise = rng.normal(0, 1, n)
    spec = np.fft.rfft(noise)
    freqs = np.fft.rfftfreq(n, 1 / SR)
    centre = np.sqrt(f0 * f1)
    band = np.exp(-((np.log(freqs + 1) - np.log(centre)) ** 2) / 0.8)
    s = np.fft.irfft(spec * band, n)
    x = np.arange(n) / n
    # swept: crossfade a low and a high filtered copy
    e = np.sin(np.pi * x) ** 2
    return s / (np.abs(s).max() + 1e-9) * e


def at(*parts):
    """Mix parts given as (offset seconds, signal, gain)."""
    end = max(int(SR * o) + len(s) for o, s, _ in parts)
    out = np.zeros(end + int(SR * 0.05))
    for o, s, g in parts:
        i = int(SR * o)
        out[i:i + len(s)] += g * s
    return out


def arp(notes, step, maker=marimba, gain=1.0, **kw):
    return [(i * step, maker(nn, **kw), gain) for i, nn in enumerate(notes)]


def finish(s, peak=0.8, fade=0.02):
    s = s - np.mean(s)
    n = int(SR * fade)
    if len(s) > n:
        s[-n:] *= np.linspace(1, 0, n)
    m = np.abs(s).max()
    return (s / m * peak if m > 0 else s).astype(np.float32)


SOUNDS = {
    # lesson
    "correct": lambda: at((0, marimba("E6", 0.5, 0.16), 0.8), (0.085, marimba("A6", 0.7, 0.22), 1.0), (0.09, bell("E7", 0.6, 0.18), 0.12)),
    "wrong": lambda: at((0, marimba("D#4", 0.35, 0.09, 0.4), 1.0), (0.11, marimba("C4", 0.45, 0.11, 0.4), 0.9), (0, click(0.05, 300, 0.8), 0.25)),
    "tap": lambda: at((0, click(0.035, 1900, 0.4), 1.0)),
    "tile_in": lambda: at((0, pop(500, 900, 0.07), 1.0), (0, click(0.02, 3000, 0.3), 0.2)),
    "tile_out": lambda: at((0, pop(800, 450, 0.07), 1.0)),
    "pair": lambda: at((0, bell("G6", 0.5, 0.16), 0.7), (0.06, bell("D7", 0.6, 0.2), 0.6)),
    "pair_miss": lambda: at((0, marimba("A3", 0.25, 0.07, 0.3), 1.0), (0, click(0.04, 220, 1.0), 0.4)),
    "new_word": lambda: at((0, bell("A6", 0.8, 0.3), 0.7), (0.05, bell("E7", 0.6, 0.2), 0.25)),
    "streak3": lambda: at(*arp(["C6", "E6", "G6"], 0.07), (0.21, bell("C7", 0.8, 0.3), 0.3)),
    "streak5": lambda: at(*arp(["C6", "E6", "G6", "C7"], 0.065), (0.26, bell("E7", 0.9, 0.35), 0.35)),
    "streak10": lambda: at(*arp(["C6", "D6", "E6", "G6", "A6", "C7"], 0.055), (0.33, bell("G7", 1.0, 0.4), 0.4), (0.33, bell("C7", 1.0, 0.4), 0.3)),
    "hint": lambda: at(*arp(["E7", "G7", "B7", "E8"], 0.04, bell, 0.5, d=0.5, decay=0.15)),
    "tick": lambda: at((0, click(0.025, 3200, 0.2), 1.0)),
    "time_up": lambda: at((0, bell("C4", 1.6, 0.7), 1.0), (0, bell("G4", 1.4, 0.5), 0.4)),
    "sad": lambda: at((0, chirp(700, 420, 0.55, 0.02), 1.0), (0.5, chirp(520, 330, 0.5, 0.03), 0.8)),
    # results
    "lesson_done": lambda: at(*arp(["C5", "E5", "G5", "C6"], 0.11, marimba, 0.9, d=0.8, decay=0.3),
                              (0.44, bell("C6", 1.6, 0.6), 0.5), (0.44, bell("E6", 1.6, 0.6), 0.35), (0.44, bell("G6", 1.6, 0.6), 0.3)),
    "perfect": lambda: at(*arp(["C5", "E5", "G5", "C6", "E6"], 0.1, marimba, 0.9, d=0.8, decay=0.3),
                          (0.5, bell("C7", 1.8, 0.7), 0.4), (0.5, bell("G6", 1.8, 0.7), 0.4),
                          *arp(["E7", "G7", "C8", "E8", "G8"], 0.05, bell, 0.15, d=0.5, decay=0.15)[0:5]),
    "fail": lambda: at((0, marimba("E5", 0.6, 0.25), 0.8), (0.18, marimba("C5", 0.6, 0.25), 0.8), (0.36, marimba("A4", 1.0, 0.4), 0.9)),
    "coin": lambda: at((0, bell("B6", 0.3, 0.07), 0.8), (0.07, bell("E7", 0.8, 0.25), 0.9)),
    "count": lambda: at((0, bell("A7", 0.15, 0.04), 1.0)),
    "quest": lambda: at(*arp(["G5", "C6", "E6", "G6"], 0.09, pluck, 0.9, d=0.7), (0.3, bell("C7", 1.0, 0.4), 0.4)),
    "badge": lambda: at((0, bell("C6", 1.8, 0.8), 0.6), (0, bell("G6", 1.8, 0.8), 0.45), (0.05, bell("E7", 1.6, 0.6), 0.35),
                        *arp(["G7", "C8", "E8", "G8"], 0.06, bell, 0.15, d=0.5, decay=0.15)),
    "unlock": lambda: at((0, whoosh(0.4, 300, 3000), 0.35), *[(0.25 + o, s, g) for o, s, g in arp(["G5", "B5", "D6", "G6"], 0.07, bell, 0.5, d=1.0, decay=0.4)]),
    # pets
    "chirp": lambda: at((0, chirp(1400, 2100, 0.09), 0.9), (0.12, chirp(1500, 2300, 0.11), 1.0)),
    "purr": lambda: at((0, chirp(220, 200, 0.6, 0.15), 0.6), (0, chirp(440, 400, 0.6, 0.15), 0.25)),
    "hatch": lambda: at((0, click(0.05, 1200, 1.0), 0.8), (0.18, click(0.06, 900, 1.0), 0.9), (0.4, whoosh(0.3, 800, 4000), 0.4),
                        (0.5, chirp(900, 1800, 0.18), 0.8), (0.72, chirp(1100, 2200, 0.2), 0.9), *[(0.55 + o, s, g) for o, s, g in arp(["C7", "E7", "G7"], 0.06, bell, 0.25, d=0.6, decay=0.2)]),
    "evolve": lambda: at((0, whoosh(0.8, 200, 4000), 0.4), *[(0.3 + o, s, g) for o, s, g in arp(["C5", "G5", "C6", "E6", "G6", "C7"], 0.08, bell, 0.5, d=1.2, decay=0.5)]),
    "eat": lambda: at((0, pop(300, 200, 0.06), 0.8), (0.12, pop(320, 210, 0.06), 0.8), (0.26, chirp(1200, 1900, 0.1), 0.6)),
    # interface
    "button": lambda: at((0, click(0.03, 1400, 0.3), 0.9), (0, pop(700, 600, 0.03), 0.4)),
    "tab": lambda: at((0, click(0.02, 2600, 0.2), 0.8)),
    "sheet": lambda: at((0, whoosh(0.25, 500, 2500), 1.0)),
    "buy": lambda: at((0, click(0.04, 900, 0.8), 0.4), (0.05, bell("E6", 0.4, 0.1), 0.7), (0.12, bell("A6", 0.4, 0.1), 0.7), (0.19, bell("E7", 0.9, 0.3), 0.8)),
    "toggle": lambda: at((0, pop(900, 1300, 0.04), 1.0)),
}


def main():
    OUT.mkdir(parents=True, exist_ok=True)
    wav = sys.argv[sys.argv.index("--wav") + 1] if "--wav" in sys.argv else None
    for name, make in SOUNDS.items():
        s = finish(make())
        sf.write(OUT / f"sfx_{name}.ogg", s, SR, format="OGG", subtype="VORBIS")
        if wav:
            pathlib.Path(wav).mkdir(parents=True, exist_ok=True)
            sf.write(pathlib.Path(wav) / f"{name}.wav", s, SR)
        print(name, f"{len(s) / SR:.2f}s")


if __name__ == "__main__":
    main()
