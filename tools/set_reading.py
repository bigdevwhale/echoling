"""Puts a chapter's reading text in place: a short story of what has been taught by the end of that chapter.

    python tools/set_reading.py check <lang> <unit> <reading.json>    # untaught words, and the format
    python tools/set_reading.py set <lang> <unit> <reading.json>      # check, then write it into the unit (replacing one there)
    python tools/set_reading.py status [langs]                        # which units have one

reading.json:
{"title": {"en": "...", "ru": "..."},
 "lines": [{"s": "sentence in the language", "tok": [], "r": "romanization (ja, zh, ko, ru)", "t": {"en": "...", "ru": "..."}}, ...],
 "questions": [{"q": {"en": "...", "ru": "..."}, "opts": {"en": [...], "ru": [...]}, "a": 0}, ...]}
Optional "names": [people and places of the story] – needed in German, where every noun has a capital.
The course's own language is left out of every "t", "title", "q" and "opts". 6–12 lines, 2–3 questions.
ja and zh lines give "tok": the sentence cut into words, joined it is the sentence (no punctuation tokens needed).
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))
import coverage as cv  # noqa: E402

COURSE = ROOT / "app" / "src" / "main" / "assets" / "course"


def problems(lang, unit, r):
    bases = [b for b in ("en", "ru") if b != lang]
    errs = []
    lines = r.get("lines", [])
    if not 6 <= len(lines) <= 12:
        errs.append(f"{len(lines)} lines (6–12)")
    for b in bases:
        if not r.get("title", {}).get(b):
            errs.append(f"title.{b} missing")
    known, chars, names, st = cv.known_upto(lang, int(unit[1:]))
    names = set(names) | {cv.low(n) for n in r.get("names", [])}  # people and places of the story
    if lang not in ("de",) + tuple(cv.NOSPACE):
        for l in lines:
            s = l.get("s", "")
            for m in cv.TOK.finditer(s):
                t = m.group()
                if t[:1].isupper() and m.start() > 0 and s[max(0, m.start() - 2):m.start()].strip() not in {".", "!", "?", "¡", "¿", ":", "—", "–", "«", '"'}:
                    names.add(cv.low(t))
    for i, l in enumerate(lines, 1):
        s = l.get("s", "")
        for b in bases:
            if not l.get("t", {}).get(b):
                errs.append(f"line {i}: t.{b} missing")
        if lang in ("ja", "zh", "ko") and not l.get("r"):
            errs.append(f"line {i}: r (romanization) missing")
        if lang in ("ja", "zh"):
            tok = l.get("tok", [])
            if not tok or re.sub(r"[\W_]", "", "".join(tok)) != re.sub(r"[\W_]", "", s):
                errs.append(f"line {i}: tok must join into the sentence")
        miss = cv.missing(s, lang, known, chars, names, st)
        if miss:
            errs.append(f"line {i}: not taught yet: {', '.join(dict.fromkeys(miss))}  «{s}»")
    qs = r.get("questions", [])
    if not 2 <= len(qs) <= 3:
        errs.append(f"{len(qs)} questions (2–3)")
    for k, q in enumerate(qs, 1):
        for b in bases:
            o = q.get("opts", {}).get(b, [])
            if not q.get("q", {}).get(b) or len(o) < 2 or not 0 <= q.get("a", -1) < len(o):
                errs.append(f"question {k}: {b} incomplete")
        lens = {len(v) for v in q.get("opts", {}).values()}
        if len(lens) > 1:
            errs.append(f"question {k}: options differ in number between languages")
    return errs


def layout(r):
    """The unit files' layout: one line per line of the story."""
    out = ['  "reading": {', f'    "title": {json.dumps(r["title"], ensure_ascii=False)},']
    if r.get("names"):
        out.append(f'    "names": {json.dumps(r["names"], ensure_ascii=False)},')
    out.append('    "lines": [')
    ls = [{"who": "text", "s": l["s"], "tok": l.get("tok", []), "r": l.get("r", ""), "t": l["t"]} for l in r["lines"]]
    out += [f'      {json.dumps(l, ensure_ascii=False)}' + ("," if i < len(ls) - 1 else "") for i, l in enumerate(ls)]
    out += ['    ],', '    "questions": [']
    qs = r["questions"]
    out += [f'      {json.dumps(q, ensure_ascii=False)}' + ("," if i < len(qs) - 1 else "") for i, q in enumerate(qs)]
    out += ['    ]', '  },']
    return out


def put(lang, unit, r):
    path = COURSE / lang / f"{unit}.json"
    text = path.read_text(encoding="utf-8").split("\n")
    # an old reading out
    if any(l.startswith('  "reading"') for l in text):
        a = next(i for i, l in enumerate(text) if l.startswith('  "reading"'))
        b = next(i for i in range(a + 1, len(text)) if text[i].startswith("  }"))
        del text[a:b + 1]
    at = next((i for i, l in enumerate(text) if l.startswith('  "sections"')), None)
    if at is None:  # no sections: before the closing brace, the line before it gets its comma
        at = max(i for i, l in enumerate(text) if l.strip() == "}")
        if not text[at - 1].rstrip().endswith(","):
            text[at - 1] = text[at - 1].rstrip() + ","
        block = layout(r)
        block[-1] = "  }"
    else:
        block = layout(r)
    text[at:at] = block
    out = "\n".join(text)
    json.loads(out)
    path.write_text(out, encoding="utf-8")


def main():
    cmd = sys.argv[1]
    if cmd == "status":
        langs = sys.argv[2:] or sorted(p.name for p in COURSE.iterdir() if p.is_dir())
        for lang in langs:
            have = [u["id"] for u in cv.units(lang) if u.get("reading")]
            print(f"{lang}: {len(have)}/50 {' '.join(have)}")
        return
    lang, unit, f = sys.argv[2], sys.argv[3], sys.argv[4]
    r = json.loads(Path(f).read_text(encoding="utf-8"))
    errs = problems(lang, unit, r)
    if errs:
        print("\n".join(errs))
        print(f"{len(errs)} problems" + (", nothing written" if cmd == "set" else ""))
        sys.exit(1)
    if cmd == "set":
        put(lang, unit, r)
        print(f"{lang} {unit}: reading written")
    else:
        print("ok")


if __name__ == "__main__":
    main()
