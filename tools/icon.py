"""The launcher icon from art/sheets/appicon.png: adaptive foreground, icon_bg colour and docs/logo.png.

    python tools/icon.py [scale]      # the painting's share of the 108 dp square (0.92); appicon_e3 (the talking one, in use) takes 0.66, its bubble reaches the edge; smaller when something reaches the edge
"""
import sys
from pathlib import Path
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parent.parent
src = Image.open(ROOT / "art/sheets/appicon.png").convert("RGBA")
BG = src.getpixel((8, 8))
print("icon_bg #%02X%02X%02X" % BG[:3])

# the painting fills its square; shrink it so the boat sits inside the adaptive safe zone, the rest is the same colour
fg = Image.new("RGBA", (432, 432), BG)
s = round(432 * float(sys.argv[1]) if len(sys.argv) > 1 else 432 * 0.92)
fg.paste(src.resize((s, s), Image.LANCZOS), ((432 - s) // 2, (432 - s) // 2))
out = ROOT / "app/src/main/res/drawable-nodpi"
out.mkdir(parents=True, exist_ok=True)
fg.save(out / "ic_launcher_fg.webp", "WEBP", quality=92)

logo = Image.new("RGBA", (512, 512), (0, 0, 0, 0))
m = Image.new("L", (512, 512), 0)
ImageDraw.Draw(m).rounded_rectangle((0, 0, 511, 511), 112, fill=255)
logo.paste(src.resize((512, 512), Image.LANCZOS), (0, 0), m)
(ROOT / "docs").mkdir(exist_ok=True)
logo.save(ROOT / "docs/logo.png")
print("icon ok")
