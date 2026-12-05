"""Points course words at word pictures: a word without "pic" gets the picture its english meaning names (tools/pics.py GLOSS),
when that picture is in res/drawable-nodpi. Lines keep their form (one word per line).

python tools/assign_pics.py [--write]
"""
import json
import pathlib
import re
import sys
from collections import Counter

sys.path.insert(0, str(pathlib.Path(__file__).parent))
from pics import GLOSS, KEYS  # noqa: E402

ROOT = pathlib.Path(__file__).resolve().parent.parent
COURSE = ROOT / "app" / "src" / "main" / "assets" / "course"
RES = ROOT / "app" / "src" / "main" / "res" / "drawable-nodpi"


def norm(e):
    return re.sub(r"\s*\(.*?\)", "", e.lower()).strip()


def main():
    write = "--write" in sys.argv
    have = {p.stem[4:] for p in RES.glob("pic_*.webp")}
    gloss = {k.replace("_", " "): k for k in KEYS} | GLOSS  # a key is its own meaning too
    got, per = Counter(), Counter()
    for lang in sorted(p for p in COURSE.iterdir() if p.is_dir()):
        for f in sorted(lang.glob("u*.json")):
            lines = f.read_text(encoding="utf-8").split("\n")
            changed = False
            for i, line in enumerate(lines):
                s = line.strip()
                if not s.startswith('{"id"') or '"t":' not in s:
                    continue
                comma = s.endswith(",")
                w = json.loads(s.rstrip(","))
                if w.get("pic") or "w" not in w:
                    continue
                means = w.get("t", {}).get("en", []) + ([w["w"], re.sub(r"^(a|an|the) ", "", w["w"].lower())] if lang.name == "en" else [])
                key = next((gloss[norm(e)] for e in means if norm(e) in gloss), None)
                if not key or key not in have:
                    continue
                w["pic"] = key
                indent = line[: len(line) - len(line.lstrip())]
                lines[i] = indent + json.dumps(w, ensure_ascii=False) + ("," if comma else "")
                changed = True
                got[lang.name] += 1
                per[key] += 1
            if changed and write:
                f.write_text("\n".join(lines), encoding="utf-8")
    print(dict(got), "total", sum(got.values()), "pictures used", len(per))
    if not write:
        print("dry run; --write to save")


if __name__ == "__main__":
    main()
