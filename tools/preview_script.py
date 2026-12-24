"""Draws every hand-drawn letter of tools/script_shapes.py next to the font's: python tools/preview_script.py ar|hi [out.png]"""
import sys
from PIL import Image, ImageDraw, ImageFont
from script_shapes import AR, HI, EL, HE, smooth

lang = sys.argv[1]
out = sys.argv[2] if len(sys.argv) > 2 else f"preview_{lang}.png"
shapes = {"ar": AR, "hi": HI, "el": EL, "he": HE}.get(lang) or __import__("script_shapes").__dict__[lang.upper()]
font = ImageFont.truetype("C:/Windows/Fonts/" + {"ar": "tahoma.ttf", "hi": "Nirmala.ttc", "th": "LeelawUI.ttf"}.get(lang, "arial.ttf"), 120)
S, cols = 200, 6
items = list(shapes.items())
rows = (len(items) + cols - 1) // cols
img = Image.new("RGB", (cols * S * 2, rows * S), "white")
d = ImageDraw.Draw(img)
small = ImageFont.truetype("C:/Windows/Fonts/arial.ttf", 14)
for i, (c, strokes) in enumerate(items):
    x, y = (i % cols) * S * 2, (i // cols) * S
    d.rectangle([x, y, x + 2 * S - 1, y + S - 1], outline="#ccc")
    d.text((x + S // 2, y + S // 2), ("◌" if lang == "hi" and c in "ािीुूृेैोौॉंँः्" else "") + c, font=font, fill="#333", anchor="mm")
    ox = x + S
    for k, st in enumerate(strokes):
        pts = [(ox + 10 + px * 1.8, y + 10 + py * 1.8) for px, py in smooth(st)]
        col = ["#c0392b", "#2471a3", "#1e8449", "#9a7d0a", "#7d3c98", "#ca6f1e"][k % 6]
        d.line(pts, fill=col, width=6, joint="curve")
        d.ellipse([pts[0][0] - 5, pts[0][1] - 5, pts[0][0] + 5, pts[0][1] + 5], fill="black")
        d.text((pts[0][0] + 6, pts[0][1] - 16), str(k + 1), font=small, fill=col)
img.save(out)
print(out, len(items))
