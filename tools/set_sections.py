"""Sorts one unit's words and grammar into its sections (assets/course/sections.json, the same in every language).

    python tools/set_sections.py show <lang> <unit>           # the unit's sections, grammar and words, compactly
    python tools/set_sections.py set <lang> <unit> <file>     # write the sorting
    python tools/set_sections.py status <lang>                # which units are sorted
file: {"u1s1": {"words": [ids in teaching order], "grammar": [grammar ids]}, "u1s2": {...}, ...}
Every word id of the unit must be in exactly one section, every grammar id in exactly one, each section >= 4 words.
On any error nothing is written. The unit file keeps its layout: a "sections" block is put (or replaced) at its end.
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
DIR = ROOT / "app" / "src" / "main" / "assets" / "course"
SECTIONS = json.loads((DIR / "sections.json").read_text(encoding="utf-8"))


def load(lang, unit):
    path = DIR / lang / f"{unit}.json"
    return path, path.read_text(encoding="utf-8")


def show(lang, unit):
    _, text = load(lang, unit)
    d = json.loads(text)
    base = "ru" if lang == "en" else "en"
    print(f"{unit} {d['level']} «{d['title'].get('en', '')}»")
    print("SECTIONS:")
    for s in SECTIONS[unit]:
        print(f"  {s['key']}: {s['title']['en']} – {s['about']}")
    print("GRAMMAR:")
    for g in d.get("grammar", []):
        print(f"  {g['id']}: {g['title'].get('en') or g['title'].get('ru')}")
    print("WORDS (id | word | meaning):")
    for w in d["words"]:
        print(f"  {w['id']} | {w['w']} | {', '.join(w['t'].get(base, [])[:2])}")
    if d.get("sections"):
        print("CURRENT:", {s["key"]: len(s["words"]) for s in d["sections"]})


def set_(lang, unit, file):
    path, text = load(lang, unit)
    d = json.loads(text)
    assign = json.loads(Path(file).read_text(encoding="utf-8"))
    keys = [s["key"] for s in SECTIONS[unit]]
    errs = []
    if list(assign.keys()) != keys:
        errs.append(f"sections must be exactly, in order: {keys} (got {list(assign.keys())})")
    words = [w["id"] for w in d["words"]]
    grams = [g["id"] for g in d.get("grammar", [])]
    seen_w, seen_g = {}, {}
    for k, v in assign.items():
        for i in v.get("words", []):
            if i not in words:
                errs.append(f"{k}: unknown word id {i}")
            if i in seen_w:
                errs.append(f"{k}: word {i} already in {seen_w[i]}")
            seen_w[i] = k
        for g in v.get("grammar", []):
            if g not in grams:
                errs.append(f"{k}: unknown grammar id {g}")
            if g in seen_g:
                errs.append(f"{k}: grammar {g} already in {seen_g[g]}")
            seen_g[g] = k
        if len(v.get("words", [])) < 4:
            errs.append(f"{k}: only {len(v.get('words', []))} words (need >= 4)")
    missing = [i for i in words if i not in seen_w]
    if missing:
        errs.append(f"words in no section ({len(missing)}): {missing}")
    gm = [g for g in grams if g not in seen_g]
    if gm:
        errs.append(f"grammar in no section: {gm}")
    if errs:
        print("NOT WRITTEN:\n  " + "\n  ".join(errs))
        sys.exit(1)
    items = [json.dumps({"key": k, "words": v.get("words", []), "grammar": v.get("grammar", [])}, ensure_ascii=False) for k, v in assign.items()]
    block = '  "sections": [\n' + ",\n".join("    " + x for x in items) + "\n  ]"
    # drop an old block, then put the new one before the closing brace
    text = re.sub(r',\n  "sections": \[\n.*?\n  \]', "", text, flags=re.S)
    end = text.rstrip().rfind("}")
    text = text[:end].rstrip() + ",\n" + block + "\n}\n"
    json.loads(text)
    path.write_text(text, encoding="utf-8")
    print(f"ok: {unit} " + ", ".join(f"{k}={len(v['words'])}" for k, v in assign.items()))


def status(lang):
    done = []
    for u in range(1, 51):
        d = json.loads((DIR / lang / f"u{u}.json").read_text(encoding="utf-8"))
        done.append(f"u{u}:{'ok' if d.get('sections') else '–'}")
    print(" ".join(done))


if __name__ == "__main__":
    cmd = sys.argv[1]
    if cmd == "show":
        show(sys.argv[2], sys.argv[3])
    elif cmd == "set":
        set_(sys.argv[2], sys.argv[3], sys.argv[4])
    else:
        status(sys.argv[2])
