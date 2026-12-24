"""Cuts the Codex sheets in art/sheets into app drawables.

    python tools/cut.py            # everything
    python tools/cut.py pet_toska  # only these sheets

Pets (3x2): pet_<species>_<0..5> - baby, young, grown, signature, cheering, asleep.
Eggs (3 sheets of 4x3, species order): egg_<species>. Buildings (4x3 per language): bld_<lang>_<place>.
Towns: town_<lang> (whole picture). Icons, decor, stamps (4x4): ic_<name>, decor_<i>, stamp_<i>. Pictures (8 of 4x4): pic_<key>.
The magenta background is flood-filled from the edges, plus enclosed pure-magenta holes; each frame is cropped to its picture.
"""
import json
import sys
from pathlib import Path

import numpy as np
from PIL import Image
from scipy import ndimage

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))
from species import LIVE as S, WAITING, egg_sheets  # noqa: E402
from pics import PICS  # noqa: E402

SHEETS = ROOT / "art" / "sheets"
OUT = ROOT / "app" / "src" / "main" / "res" / "drawable-nodpi"

ICONS = ["home", "city", "book", "paw", "flame", "shell", "mic", "ear",
         "pen", "tiles", "bolt", "cards", "star", "chest", "gear", "letter"]
PLACES = ["cafe", "bakery", "station", "post", "market", "school", "home", "park", "museum", "hotel", "pharmacy", "shop"]
LANGS = ["de", "en", "es", "fr", "it", "ja", "ko", "pt", "ru", "zh", "tr",
         "ar", "hi", "nl", "pl", "sv",
         "el", "he", "th"]
MAX = 320


def dist(arr):
    """How far each pixel is from pure magenta (0 = exactly #FF00FF)."""
    r, g, b = arr[..., 0].astype(float), arr[..., 1].astype(float), arr[..., 2].astype(float)
    return np.sqrt((255 - r) ** 2 + g ** 2 + (255 - b) ** 2)


def key(im, flood=True):
    arr = np.array(im.convert("RGBA"))
    d = dist(arr)
    near = d < 100          # could be background (tighter than Inkling's: lavender and pink fur sit near magenta)
    if flood:
        lab, _ = ndimage.label(near)
        edge = set(np.unique(np.concatenate([lab[0], lab[-1], lab[:, 0], lab[:, -1]]))) - {0}
        bg = np.isin(lab, list(edge))
        # background shut inside a shape (between an arm and a bag): pure magenta patches of some size
        lab2, n2 = ndimage.label(d < 32)
        if n2:
            sizes = ndimage.sum(np.ones_like(lab2), lab2, range(n2 + 1))
            holes = np.isin(lab2, [k for k in range(1, n2 + 1) if sizes[k] >= 25])
            bg = bg | ndimage.binary_dilation(holes, iterations=2) & near
    else:
        bg = d < 110
    alpha = arr[..., 3].astype(float)
    alpha[bg & (d < 65)] = 0
    fringe = bg & (d >= 65)
    # pull the pink out of the fringe and fade it
    k = np.clip((100 - d) / 35, 0, 1)
    for c in (0, 2):
        ch = arr[..., c].astype(float)
        arr[..., c] = np.where(fringe, ch - (ch - arr[..., 1]) * k, ch).astype(np.uint8)
    alpha = np.where(fringe, alpha * (1 - k), alpha)
    # pixels next to the cut-out that still look pink lose their tint too
    grown = ndimage.binary_dilation(alpha == 0, iterations=1) & (alpha > 0) & (d < 120)
    for c in (0, 2):
        ch = arr[..., c].astype(float)
        arr[..., c] = np.where(grown, np.minimum(ch, arr[..., 1] + 40), ch).astype(np.uint8)
    arr[..., 3] = alpha.astype(np.uint8)
    return Image.fromarray(arr)


def border_clean(cell):
    """Drops bits of the neighbouring cells: anything opaque that touches the cell's edge."""
    import numpy as np
    from scipy import ndimage
    arr = np.array(cell)
    lab, n = ndimage.label(arr[:, :, 3] > 30)
    edge = set(np.unique(np.concatenate([lab[0], lab[-1], lab[:, 0], lab[:, -1]]))) - {0}
    sizes = ndimage.sum(np.ones_like(lab), lab, range(n + 1))
    big = max(range(1, n + 1), key=lambda k: sizes[k]) if n else 0
    for k in edge:
        if k != big:
            arr[lab == k, 3] = 0
    return Image.fromarray(arr)


def frames(sheet, cols, rows, flood=True):
    im = key(Image.open(sheet), flood)
    w, h = im.size
    cw, ch = w / cols, h / rows
    out = []
    for j in range(rows):
        for i in range(cols):
            cell = border_clean(im.crop((int(i * cw), int(j * ch), int((i + 1) * cw), int((j + 1) * ch))))
            box = cell.getchannel("A").point(lambda v: 255 if v > 30 else 0).getbbox()
            cell = cell.crop(box) if box else cell
            s = MAX / max(cell.size)
            if s < 1:
                cell = cell.resize((max(1, round(cell.width * s)), max(1, round(cell.height * s))), Image.LANCZOS)
            out.append(cell)
    return out


def save(im, name):
    im.save(OUT / f"{name}.webp", "WEBP", quality=90, method=6)


def grid(name, cols, rows, names, prefix, size, want):
    f = SHEETS / f"{name}.png"
    if not f.exists():
        print("missing", name)
        return
    if want and name not in want:
        return
    # objects have no lavender fur: key the whole sheet by colour, so magenta shut inside a shape goes too
    for n, fr in zip(names, frames(f, cols, rows, flood=False)):
        if n is None:
            continue
        fr.thumbnail((size, size), Image.LANCZOS)
        save(fr, f"{prefix}{n}")
    print(name)


def spans(line, n):
    """Runs of non-white along one axis of a postcard sheet; equal parts if the gutters cannot be found."""
    ink = line < 240
    runs, start = [], None
    for i, v in enumerate(ink):
        if v and start is None:
            start = i
        if not v and start is not None:
            runs.append((start, i)); start = None
    if start is not None:
        runs.append((start, len(ink)))
    runs = [r for r in runs if r[1] - r[0] > len(ink) / n / 3]
    if len(runs) == n:
        return runs
    step = len(ink) / n
    return [(int(i * step), int((i + 1) * step)) for i in range(n)]


def postcards(want):
    import json
    for f in sorted(SHEETS.glob("cards_*.png")):
        lang = f.stem.split("_", 1)[1]
        if want and f.stem not in want and "cards" not in want:
            continue
        ids = [c["id"] for c in json.loads((ROOT / "app" / "src" / "main" / "assets" / "postcards" / f"{lang}.json").read_text(encoding="utf-8"))][:12]
        im = Image.open(f).convert("RGB")
        g = np.asarray(im.convert("L"), dtype=float)
        # a gutter is a line that is white nearly all the way across
        cols = spans(np.percentile(g, 10, axis=0), 4)
        rows = spans(np.percentile(g, 10, axis=1), 3)
        k = 0
        for (y0, y1) in rows:
            for (x0, x1) in cols:
                if k >= len(ids):
                    break
                ix, iy = (x1 - x0) * 0.02, (y1 - y0) * 0.02
                t = im.crop((int(x0 + ix), int(y0 + iy), int(x1 - ix), int(y1 - iy)))
                side = min(t.size)
                t = t.crop(((t.width - side) // 2, (t.height - side) // 2, (t.width - side) // 2 + side, (t.height - side) // 2 + side)).resize((360, 360), Image.LANCZOS)
                save(t, f"card_{lang}_{ids[k]}")
                k += 1
        print(f.stem, len(cols), len(rows))


def main():
    OUT.mkdir(parents=True, exist_ok=True)
    want = set(sys.argv[1:])
    postcards(want)
    for s in S:
        p = "pet_" + s["key"]
        f = SHEETS / f"{p}.png"
        if want and p not in want:
            continue
        if not f.exists():
            print("missing", p)
            continue
        for n, fr in enumerate(frames(f, 3, 2)):
            save(fr, f"{p}_{n}")
        print(p)
    # task banners: 2 x 5 wide pictures per kind
    from banners import KINDS
    for kind in KINDS:
        name = f"ban_{kind}"
        f = SHEETS / f"{name}.png"
        if (want and name not in want and "banners" not in want) or not f.exists():
            continue
        im = Image.open(f).convert("RGB")
        g = np.asarray(im.convert("L"), dtype=float)
        cols = spans(np.percentile(g, 10, axis=0), 2)
        rows = spans(np.percentile(g, 10, axis=1), 5)
        k = 0
        for (y0, y1) in rows:
            for (x0, x1) in cols:
                ix, iy = (x1 - x0) * 0.01, (y1 - y0) * 0.02
                t = im.crop((int(x0 + ix), int(y0 + iy), int(x1 - ix), int(y1 - iy)))
                # exactly 2:1, from the middle
                w, h = t.size
                if w > 2 * h:
                    t = t.crop(((w - 2 * h) // 2, 0, (w - 2 * h) // 2 + 2 * h, h))
                else:
                    t = t.crop((0, (h - w // 2) // 2, w, (h - w // 2) // 2 + w // 2))
                save(t.resize((640, 320), Image.LANCZOS), f"ban_{kind}_{k}")
                k += 1
        print(name)
    # the seventh pose, drawn on its own: sad and teary (the quit dialog)
    for s in S:
        p = "sad_" + s["key"]
        f = SHEETS / f"{p}.png"
        if (want and p not in want and "sad" not in want) or not f.exists():
            continue
        fr = frames(f, 1, 1)[0]
        fr.thumbnail((320, 320), Image.LANCZOS)
        save(fr, f"pet_{s['key']}_6")
        print(p)
    for i, part in enumerate(egg_sheets()):
        keys = [None if x["lang"] in WAITING else x["key"] for x in part]
        grid(f"eggs{i}", 4, 3, keys + [None] * (12 - len(keys)), "egg_", 200, want)
    secs = [s["key"] for v in json.loads((ROOT / "app" / "src" / "main" / "assets" / "course" / "sections.json").read_text(encoding="utf-8")).values() for s in v]
    for i in range(0, len(secs), 16):
        part = secs[i:i + 16]
        grid(f"sec{i // 16}", 4, 4, part + [None] * (16 - len(part)), "sec_", 160, want)
    allsecs = [s["key"] for v in json.loads((ROOT / "app" / "src" / "main" / "assets" / "course" / "sections.json").read_text(encoding="utf-8")).values() for s in v]
    for i in range(0, len(allsecs), 4):
        name = f"scn{i // 4}"
        f = SHEETS / f"{name}.png"
        if not f.exists() or (want and name not in want and "scenes2" not in want):
            continue
        im = Image.open(f).convert("RGB")
        g = np.asarray(im.convert("L"), dtype=float)
        cols = spans(np.percentile(g, 10, axis=0), 2)
        rows = spans(np.percentile(g, 10, axis=1), 2)
        k = 0
        for (y0, y1) in rows:
            for (x0, x1) in cols:
                if i + k < len(allsecs):
                    ix, iy = (x1 - x0) * 0.015, (y1 - y0) * 0.015
                    t2 = im.crop((int(x0 + ix), int(y0 + iy), int(x1 - ix), int(y1 - iy)))
                    side = min(t2.size)
                    t2 = t2.crop(((t2.width - side) // 2, (t2.height - side) // 2, (t2.width - side) // 2 + side, (t2.height - side) // 2 + side)).resize((420, 420), Image.LANCZOS)
                    save(t2, f"scn_{allsecs[i + k]}")
                k += 1
        print(name)
    for lang in LANGS:
        grid(f"bld_{lang}", 4, 3, PLACES, f"bld_{lang}_", 320, want)
        f = SHEETS / f"town_{lang}.png"
        if f.exists() and (not want or f"town_{lang}" in want):
            g = Image.open(f).convert("RGB")
            g = g.resize((900, round(900 * g.height / g.width)), Image.LANCZOS)
            g.save(OUT / f"town_{lang}.webp", "WEBP", quality=86, method=6)
            print("town", lang)
        for v in ("autumn", "winter", "evening", "spring", "rain", "night", "dawn", "fog", "festival", "snowlights"):
            f = SHEETS / f"town_{lang}_{v}.png"
            if f.exists() and (not want or f"town_{lang}_{v}" in want or "scenes" in want):
                g = Image.open(f).convert("RGB")
                g = g.resize((900, round(900 * g.height / g.width)), Image.LANCZOS)
                g.save(OUT / f"town_{lang}_{v}.webp", "WEBP", quality=86, method=6)
                print("town", lang, v)
    grid("icons", 4, 4, ICONS, "ic_", 160, want)
    for i in range(4):
        grid(f"chap{i}", 4, 4, [str(i * 16 + j + 1) if i * 16 + j < 50 else None for j in range(16)], "chap_", 220, want)
    grid("icons2", 4, 2, ["parrot", "diary", "anchor", "library", "bulb", "hourglass", "compass", "lens"], "ic_", 160, want)
    grid("feather", 2, 2, ["feather", "feather2", "feather3", "feathers"], "ic_", 160, want)
    grid("nav", 2, 2, ["nav_home", "nav_road", "nav_cards", "nav_paw"], "ic_", 160, want)
    grid("stamps", 4, 4, [str(i) for i in range(16)], "stamp_", 200, want)
    for i in range(3):
        grid(f"stamps{i + 2}", 4, 4, [str(16 + i * 16 + j) for j in range(16)], "stamp_", 200, want)
    for i in range(0, len(PICS), 16):
        part = [k for k, _ in PICS[i:i + 16]]
        grid(f"pics{i // 16}", 4, 4, part + [None] * (16 - len(part)), "pic_", 240, want)


if __name__ == "__main__":
    main()
