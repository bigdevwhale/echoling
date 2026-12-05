"""Removes words (by id) from one course unit, keeping the file's one-item-per-line layout.

    python tools/remove_words.py <lang> <unit> <id> [<id> ...]
Only one-line word entries (the kind add_words writes) are removed; an id not found is reported.
"""
import json
import re
import sys
from pathlib import Path

DIR = Path(__file__).resolve().parent.parent / "app" / "src" / "main" / "assets" / "course"


def main():
    lang, unit, ids = sys.argv[1], sys.argv[2], set(sys.argv[3:])
    path = DIR / lang / f"{unit}.json"
    lines = path.read_text(encoding="utf-8").split("\n")
    found = set()
    keep = []
    for line in lines:
        m = re.match(r'\s*\{"id": "([^"]+)"', line)
        if m and m.group(1) in ids:
            found.add(m.group(1))
            continue
        keep.append(line)
    text = re.sub(r",\n(  \])", r"\n\1", "\n".join(keep))
    d = json.loads(text)
    path.write_text(text, encoding="utf-8")
    for i in ids - found:
        print("not found:", i)
    print(f"ok: {unit} now {len(d['words'])} words")


if __name__ == "__main__":
    main()
