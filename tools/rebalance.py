"""Moves a word down to the earliest unit whose sentences already use it, so no sentence leans on a word taught later.

    python tools/rebalance.py <lang> [--write] [--levels]
Dry run by default: prints each move (word, from unit, to unit, the sentence that needs it).
--to=N: only move into units 1..N; --from=M: only move words from units up to M (defaults 50).
--ids=FILE: only move the word ids listed in FILE (whitespace-separated) – the reviewed true moves.
--levels: only move across CEFR levels (u1-10 A1, 11-20 A2, ...), the case that really hurts.
A word is "used" when its spelling (articles stripped) appears as a whole token of a sentence
(substring for ja/zh, which have no spaces). Multi-word entries need the whole phrase.
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
DIR = ROOT / "app" / "src" / "main" / "assets" / "course"
NOSPACE = {"ja", "zh"}
ARTS = {"es": "el|la|los|las|un|una", "fr": "le|la|les|un|une", "de": "der|die|das|ein|eine", "it": "il|lo|la|i|gli|le|un|una",
        "pt": "o|a|os|as|um|uma", "en": "the|to|a|an"}


def level(u):
    return (u - 1) // 10


def form(w, lang):
    w = re.sub(r"\s*\([^)]*\)", "", w.lower()).strip()
    if lang in ARTS:
        w = re.sub(rf"^({ARTS[lang]})\s+", "", w)
    w = re.sub(r"^l'", "", w)
    return w.strip(" .!?¡¿…")


def tokens(s):
    return " " + " ".join(re.findall(r"[\w'’-]+", s.lower().replace("l'", "l' "))) + " "


def main():
    lang = sys.argv[1]
    write, levels = "--write" in sys.argv, "--levels" in sys.argv
    to = next((int(a[5:]) for a in sys.argv if a.startswith("--to=")), 50)
    frm = next((int(a[7:]) for a in sys.argv if a.startswith("--from=")), 50)
    ids = next((set(Path(a[6:]).read_text(encoding="utf-8").split()) for a in sys.argv if a.startswith("--ids=")), None)
    units = {u: json.loads((DIR / lang / f"u{u}.json").read_text(encoding="utf-8")) for u in range(1, 51)}
    sents = {u: [s["s"] for s in d.get("sentences", [])] + [l.get("s", "") for l in d.get("dialog", {}).get("lines", []) if isinstance(l, dict)]
             for u, d in units.items()}
    toks = {u: [tokens(s) for s in ss] for u, ss in sents.items()}
    moves = []
    for u in range(2, frm + 1):
        for w in units[u]["words"]:
            if ids is not None and w["id"] not in ids:
                continue
            f = form(w["w"], lang)
            if len(f) < 2:
                continue
            for j in range(1, min(u, to + 1)):
                if levels and level(j) == level(u):
                    break
                hit = None
                for s, t in zip(sents[j], toks[j]):
                    if (f in s.replace(" ", "")) if lang in NOSPACE else (tokens(f) in t):
                        hit = s
                        break
                if hit:
                    moves.append((w, u, j, hit))
                    break
    for w, u, j, s in moves:
        print(f"{w['id']}	{w['w']}: u{u} -> u{j}   «{s}»")
    print(f"{len(moves)} moves")
    if not write or not moves:
        return
    for w, u, j, _ in moves:
        units[u]["words"] = [x for x in units[u]["words"] if x["id"] != w["id"]]
        units[j]["words"].append(w)
    for u in {m[1] for m in moves} | {m[2] for m in moves}:
        path = DIR / lang / f"u{u}.json"
        lines = path.read_text(encoding="utf-8").split("\n")
        start = lines.index('  "words": [')
        end = next(i for i in range(start + 1, len(lines)) if lines[i].startswith("  ]"))
        new = ["    " + json.dumps(x, ensure_ascii=False) for x in units[u]["words"]]
        lines[start + 1:end] = [n + "," for n in new[:-1]] + new[-1:]
        text = "\n".join(lines)
        json.loads(text)
        path.write_text(text, encoding="utf-8")
    print("written")


if __name__ == "__main__":
    main()
