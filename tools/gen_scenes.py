"""Bought backgrounds: each town repainted in another season or hour, from its own picture (art/sheets/town_<lang>_<variant>.png).

    python tools/gen_scenes.py                 # every town, every variant
    python tools/gen_scenes.py fr,ja autumn    # only these
"""
import shutil
import subprocess
import sys
from concurrent.futures import ThreadPoolExecutor

import gen_art as g

LANGS = ["en", "es", "de", "ja", "it", "ko", "zh", "ru", "pt", "fr", "tr",
         "ar", "hi", "nl", "pl", "sv",
         "el", "he", "th"]
VARIANTS = {
    "autumn": "late autumn on a calm grey-gold afternoon: the trees turn amber, rust and gold, a few fallen leaves lie on the ground, the sky is soft and pale, a gentle cool light.",
    "winter": "a quiet winter day after snowfall: snow lies on every roof, ledge and tree, the ground is covered in clean snow, the sky is pale blue-grey, a few snowflakes drift; cold blue shadows and warm lit windows.",
    "evening": "a warm summer evening just after sunset: a deep dusk sky from orange to violet with the first stars, warm lights in many windows and the street lamps lit, the landmark softly lit.",
    "spring": "early spring morning: fresh light-green leaves, trees in white and pink blossom, a few petals on the ground, a clear soft blue sky with small white clouds.",
    "rain": "a gentle rainy afternoon: soft grey sky, slanting rain drawn as thin pixel lines, wet shining ground with small puddles reflecting the lights, a few lit windows.",
    "night": "a clear calm night: a deep blue sky full of stars and a bright full moon, the city mostly dark with scattered warm windows, moonlight on the roofs, the street lamps lit.",
    "dawn": "sunrise: the sun just above the horizon, a pale pink and gold sky, long soft shadows, a light mist lying low over the city, everything quiet and fresh.",
    "fog": "a misty morning: thick soft fog hides the far city so only near buildings and the landmark show as pale silhouettes, muted grey-green colours, dewy ground.",
    "festival": "a festival night: fireworks bursting in the dark sky, strings of small coloured lights and paper garlands across the near scene, every window lit, a joyful glow.",
    "snowlights": "a snowy winter evening: snow on roofs and ground, snow falling softly, a dark blue sky, warm golden lights in every window and strings of small warm lights on the railing.",
}


def prompt(lang, v):
    return g.HEAD + f"""Image: repaint the attached picture as {VARIANTS[v]}
Keep EVERYTHING else exactly as it is: the same composition, viewpoint, buildings, landmark, foreground objects, railing or wall, and the same open flat ground in the lower middle where small creatures will stand (keep that ground clear and flat).
Same art style as the attached picture: hand-placed pixel art like a classic early-1990s point-and-click adventure background, a strict limited palette, flat colour areas with careful manual dithering, no smooth gradients, no glow, no bloom.
Portrait 9:16, filling the whole image edge to edge. No animals, no creatures, no people, no text, no letters, no signature, no watermark."""


def run(job):
    lang, v = job
    name = f"town_{lang}_{v}"
    dst = g.OUT / f"{name}.png"
    if dst.exists():
        print("skip", name, flush=True)
        return
    cmd = [shutil.which("codex.cmd") or shutil.which("codex") or "codex", "exec", "--skip-git-repo-check", "--sandbox", "read-only",
           "-i", str(g.OUT / f"town_{lang}.png"), "-"]
    for _ in range(2):
        r = subprocess.run(cmd, input=prompt(lang, v), text=True, encoding="utf-8", errors="replace", capture_output=True, cwd=str(g.ROOT))
        p = g.image_of((r.stdout or "") + (r.stderr or ""))
        if p is not None:
            shutil.copy(p, dst)
            print("ok", name, flush=True)
            return
    print("FAIL", name, flush=True)


def main():
    langs = sys.argv[1].split(",") if len(sys.argv) > 1 and sys.argv[1] != "all" else LANGS
    vs = sys.argv[2:] or list(VARIANTS)
    with ThreadPoolExecutor(5) as ex:
        list(ex.map(run, [(l, v) for l in langs for v in vs]))


if __name__ == "__main__":
    main()
