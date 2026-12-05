"""Colour words drawn in code: a pixel-art blob of paint in that exact colour (a key colour would eat pink and purple on a sheet).

python tools/colours.py  ->  res/drawable-nodpi/pic_<colour>.webp
"""
import math
import pathlib

from PIL import Image

OUT = pathlib.Path(__file__).resolve().parent.parent / "app" / "src" / "main" / "res" / "drawable-nodpi"

COLOURS = {
    "yellow": (236, 196, 64), "pink": (232, 150, 172), "red": (200, 64, 56), "blue": (64, 112, 196),
    "black": (48, 44, 52), "white": (244, 240, 232), "purple": (130, 84, 168), "brown": (130, 84, 52),
    "grey": (140, 140, 140), "beige": (222, 200, 164), "gold": (214, 168, 48), "silver": (190, 196, 204),
}
N = 48  # pixel grid, scaled up 5x


def shade(c, k):
    return tuple(max(0, min(255, int(v * k))) for v in c)


def blob(c):
    im = Image.new("RGBA", (N, N), (0, 0, 0, 0))
    px = im.load()
    cx, cy = N / 2, N / 2 + 1
    inside = {}
    for y in range(N):
        for x in range(N):
            a = math.atan2(y - cy, x - cx)
            r = 17 + 2.2 * math.sin(3 * a + 0.6) + 1.4 * math.sin(5 * a + 2.0)
            d = math.hypot(x - cx, (y - cy) * 1.08)
            if d <= r:
                inside[(x, y)] = d / r
    outline = shade(c, 0.45) if sum(c) > 150 else (20, 18, 24)
    for (x, y), t in inside.items():
        edge = any((x + dx, y + dy) not in inside for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)))
        if edge:
            px[x, y] = outline + (255,)
            continue
        # light from the upper left: three tones and a highlight
        lx, ly = (x - cx) / 17, (y - cy) / 17
        k = 1.0 - 0.18 * (lx + ly) - 0.1 * t
        tone = 1.12 if k > 1.12 else 1.0 if k > 0.92 else 0.82
        px[x, y] = shade(c, tone) + (255,)
    for x, y in ((cx - 7, cy - 8), (cx - 6, cy - 8), (cx - 8, cy - 7), (cx - 7, cy - 7), (cx - 8, cy - 6)):
        px[int(x), int(y)] = (255, 252, 244, 255)
    return im.resize((N * 5, N * 5), Image.NEAREST)


def main():
    for name, c in COLOURS.items():
        blob(c).save(OUT / f"pic_{name}.webp", "WEBP", lossless=True)
        print(name)


if __name__ == "__main__":
    main()
