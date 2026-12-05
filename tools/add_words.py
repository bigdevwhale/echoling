"""Appends words and sentences to one course unit, keeping the file's one-item-per-line layout.

    python tools/add_words.py <lang> <unit> <batch.json>
batch.json: {"words": [ {id, w, r, k, g, t, pic}, ... ], "sentences": [ {s, tok, r, alt, t}, ... ]}
Everything is checked first; on any error nothing is written and the errors are printed (exit 1).
A word whose id or spelling is already anywhere in the course is an error: pick another word.
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))
from pics import KEYS  # noqa: E402

DIR = ROOT / "app" / "src" / "main" / "assets" / "course"
NOSPACE = {"ja", "zh"}
ROMAN = {"ja", "zh", "ko", "ru"}


def norm(w):
    w = re.sub(r"\s*\([^)]*\)", "", w.lower()).strip()
    w = re.sub(r"^(el|la|los|las|un|una|le|les|l'|der|die|das|il|lo|gli|i|o|a|os|as|the|to)\s+", "", w)
    return w.strip(" .!?¡¿")


def main():
    lang, unit, batch = sys.argv[1], sys.argv[2], json.loads(Path(sys.argv[3]).read_text(encoding="utf-8"))
    bases = [b for b in ("en", "ru") if b != lang]
    path = DIR / lang / f"{unit}.json"
    errs = []
    ids, spell = set(), set()
    for f in (DIR / lang).glob("u*.json"):
        for w in json.loads(f.read_text(encoding="utf-8")).get("words", []):
            ids.add(w["id"])
            spell.add(norm(w["w"]))

    def tlist(o, where):
        t = o.get("t", {})
        for b in bases:
            v = t.get(b)
            if not isinstance(v, list) or not v or not all(isinstance(x, str) and x.strip() for x in v):
                errs.append(f"{where}: t.{b} must be a non-empty list of strings")
            elif b == "ru" and any("—" in x for x in v):
                errs.append(f"{where}: use – not — in ru")

    words = []
    for w in batch.get("words", []):
        wid = w.get("id", "")
        where = f"word {wid or w.get('w')}"
        if not re.fullmatch(r"[a-z0-9_]+", wid):
            errs.append(f"{where}: bad id")
        if wid in ids:
            errs.append(f"{where}: id already in course")
        if not w.get("w"):
            errs.append(f"{where}: no w")
        elif norm(w["w"]) in spell:
            errs.append(f"{where}: '{w['w']}' already in course")
        if lang in ROMAN and not w.get("r"):
            errs.append(f"{where}: r missing")
        if lang == "ja" and not w.get("k"):
            errs.append(f"{where}: k missing")
        if w.get("pic") and w["pic"] not in KEYS:
            errs.append(f"{where}: unknown pic (leave \"\")")
        tlist(w, where)
        ids.add(wid)
        spell.add(norm(w.get("w", "")))
        words.append({"id": wid, "w": w.get("w", ""), "r": w.get("r", ""), "k": w.get("k", ""), "g": w.get("g", ""),
                      "t": {b: w.get("t", {}).get(b) for b in bases}, "pic": w.get("pic", "")})

    sents = []
    for s in batch.get("sentences", []):
        where = f"sentence {s.get('s', '')[:30]}"
        if not s.get("s"):
            errs.append(f"{where}: no s")
            continue
        tok = s.get("tok", [])
        if lang in NOSPACE:
            if not tok or "".join(tok) != s["s"].replace(" ", ""):
                errs.append(f"{where}: tok must join to s exactly")
        if lang in ROMAN and not s.get("r"):
            errs.append(f"{where}: r missing")
        tlist(s, where)
        sents.append({"s": s["s"], "tok": tok if lang in NOSPACE else [], "r": s.get("r", ""), "alt": s.get("alt", []),
                      "t": {b: s.get("t", {}).get(b) for b in bases}})

    if errs:
        print("NOT WRITTEN:\n  " + "\n  ".join(errs))
        sys.exit(1)

    lines = path.read_text(encoding="utf-8").split("\n")

    def insert(key, items):
        if not items:
            return
        start = lines.index(f'  "{key}": [')
        end = next(i for i in range(start + 1, len(lines)) if lines[i].startswith("  ]"))
        new = ["    " + json.dumps(x, ensure_ascii=False) for x in items]
        if end > start + 1:
            lines[end - 1] = lines[end - 1].rstrip(",") + ","
        lines[end:end] = [n + "," for n in new[:-1]] + [new[-1]]

    insert("words", words)
    insert("sentences", sents)
    text = "\n".join(lines)
    d = json.loads(text)  # still valid
    path.write_text(text, encoding="utf-8")
    print(f"ok: {unit} now {len(d['words'])} words, {len(d['sentences'])} sentences")


if __name__ == "__main__":
    main()
