"""Rewrites a unit's "words" array as one word per line (the layout the tools edit), content unchanged.

    python tools/compact_words.py <lang> [<lang> …]
"""
import json
import re
import sys
from pathlib import Path

COURSE = Path(__file__).resolve().parent.parent / "app" / "src" / "main" / "assets" / "course"


def compact(path):
    text = path.read_text(encoding="utf-8")
    d = json.loads(text)
    lines = text.split("\n")
    a = next(i for i, l in enumerate(lines) if l.startswith('  "words": ['))
    depth, b = 0, None
    for i in range(a, len(lines)):
        depth += lines[i].count("[") - lines[i].count("]")
        if depth == 0:
            b = i
            break
    body = ["    " + json.dumps(w, ensure_ascii=False) for w in d["words"]]
    new = lines[:a] + ['  "words": ['] + [x + "," for x in body[:-1]] + body[-1:] + ["  ]" + lines[b].strip()[1:]] + lines[b + 1:]
    out = "\n".join(new)
    assert json.loads(out) == d, path
    if out != text:
        path.write_text(out, encoding="utf-8")
        return True
    return False


if __name__ == "__main__":
    for lang in sys.argv[1:]:
        n = sum(compact(f) for f in sorted((COURSE / lang).glob("u*.json")))
        print(f"{lang}: {n} files compacted")
