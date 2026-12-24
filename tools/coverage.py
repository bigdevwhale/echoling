"""Words in sentences and dialogs that the course never teaches by the time they appear.

For every chapter in order, a sentence token counts as known when it is a form of a word taught in this or an earlier chapter
(articles and brackets dropped, «a, b» split), or begins with one (inflections: habl- → hablamos), or is a number or a name.
Languages without spaces (ja, zh) are checked by characters.

python tools/coverage.py [langs] [--list N] [--tsv out.tsv]
"""
import collections
import json
import pathlib
import re
import sys

ROOT = pathlib.Path(__file__).resolve().parent.parent
COURSE = ROOT / "app" / "src" / "main" / "assets" / "course"
ART = {"es": "el|la|los|las|un|una|lo", "fr": "le|la|les|un|une|l'|des|du", "de": "der|die|das|ein|eine|den|dem",
       "it": "il|lo|la|i|gli|le|un|una|l'|uno", "pt": "o|a|os|as|um|uma", "en": "the|to|a|an",
       "nl": "de|het|een", "sv": "en|ett", "el": "ο|η|το|οι|τα|ένας|μια|μία|ένα"}
TOK = re.compile(r"[\w'’-]+", re.U)
NOSPACE = {"ja", "zh", "th"}


def units(lang):
    fs = sorted((COURSE / lang).glob("u*.json"), key=lambda f: int(re.findall(r"\d+", f.stem)[0]))
    return [json.loads(f.read_text(encoding="utf-8")) for f in fs]


def forms(w, lang):
    b = re.sub(r"\s*\([^)]*\)", "", low(w["w"])).replace("’", "'")
    out = set()
    for p in re.split(r"[,/;]", b):
        p = p.strip(" .!?¡¿…")
        if lang in ART:  # «el café» teaches «el» as well
            m = re.match(r"^(" + ART[lang] + r")\s+", p)
            if m:
                out.add(m.group(1).strip())
                p = p[m.end():]
        out |= {t.strip("-'") for t in TOK.findall(p)}
        out |= {t for t in re.findall(r"[\w]+", p)}  # parts of l'eau, appelez-vous
    for f in w.get("f", []):  # forms met in sentences: tengo for tener
        out |= {t for t in TOK.findall(low(f).replace("’", "'"))}
    return {t for t in out if t}


def extra(lang):
    """tools/known/<lang>.json: names and other words that need no teaching (interjections, sounds)."""
    p = ROOT / "tools" / "known" / f"{lang}.json"
    d = json.loads(p.read_text(encoding="utf-8")) if p.exists() else {}
    return {low(x) for x in d.get("names", []) + d.get("skip", [])}


def low(s):
    return s.replace("İ", "i").replace("I", "ı").lower() if TR else s.lower()


TR = False


def stems(known, lang):
    """Dictionary forms cut to what their inflected forms begin with."""
    out = set()
    for k in known:
        if lang == "ko" and k.endswith("다") and len(k) >= 2:
            out.add(k[:-1])
            if k.endswith("하다"):
                out.add(k[:-2] + "해")
        elif lang == "tr" and re.search(r"m[ae]k$", k) and len(k) >= 5:
            out.add(k[:-3][:-1] if len(k) >= 7 else k[:-3])
        elif lang == "ru" and len(k) >= 4:
            out.add(re.sub(r"(ть|ться|ти|ий|ый|ой|ая|ое|ые|ие|а|я|о|е|ь|й|ы|и)$", "", k))
        elif len(k) >= 4:
            out.add(k[: max(4, len(k) - 2)])
            verb = {"es": r"(ar|er|ir)$", "pt": r"(ar|er|ir)$", "it": r"(are|ere|ire)$", "fr": r"(er|ir|re)$", "de": r"(en|n)$"}.get(lang)
            if verb and re.search(verb, k) and len(re.sub(verb, "", k)) >= 3:
                out.add(re.sub(verb, "", k))
            elif lang in ("es", "it", "pt") and k[-1] in "oae" and len(k) >= 4:
                out.add(k[:-1])
        if lang == "ko" and len(k) >= 1:
            out.add(k)
    return {x for x in out if x}


def stem_ok(t, known, lang, st=None):
    st = st if st is not None else stems(known, lang)
    if lang == "ko":
        return any(t.startswith(k) and len(t) - len(k) <= 4 for k in st)
    return any(len(k) >= 3 and t.startswith(k) and len(t) - len(k) <= 6 for k in st)


def texts(u, reading=True):
    for s in u.get("sentences", []):
        yield "s", s["s"]
    d = u.get("dialog") or {}
    for l in d.get("lines", []):
        yield "d", l["s"]
    if reading:
        for l in (u.get("reading") or {}).get("lines", []):
            yield "r", l["s"]


def missing(s, lang, known, chars, names, st):
    """The tokens of one text not taught yet."""
    if lang in NOSPACE:
        return sorted({c for c in s if re.match(r"\w", c) and not c.isdigit() and c not in chars and c.lower() not in chars and low(c) not in names})
    toks = [x for x in (low(t).replace("’", "'").strip("-'") for t in TOK.findall(s)) if x]
    miss = []
    for t in toks:
        parts = [p for p in re.split(r"['-]", t) if p] or [t]
        if t in known or t.isdigit() or t in names or all(p in known or p in names for p in parts):
            continue
        if stem_ok(t, known, lang, st):
            continue
        # sentaram-se, abriram-lhe, appelez-vous: each part a taught word or a form of one
        if len(parts) > 1 and all(p in known or p in names or stem_ok(p, known, lang, st) for p in parts):
            continue
        miss.append(t)
    return miss


def check(lang, upto=None):
    global TR
    TR = lang == "tr"
    known, chars = set(), set()
    names = extra(lang)
    rows = []
    for u in units(lang):
        if upto and int(u["id"][1:]) > upto:
            break
        for w in u["words"]:
            known |= forms(w, lang)
            chars |= set(w["w"])
        st = stems(known, lang)
        names |= {low(n) for n in (u.get("reading") or {}).get("names", [])}
        if lang not in NOSPACE:
            for _, s in texts(u):
                for m in TOK.finditer(s):  # a capital not at the start of a sentence: a name
                    t = m.group()
                    if t[:1].isupper() and m.start() > 0 and s[m.start() - 2:m.start()].strip() not in {".", "!", "?", "¡", "¿", "—", "–"} and lang != "de":
                        names.add(t.lower())
        for kind, s in texts(u):
            miss = missing(s, lang, known, chars, names, st)
            if miss:
                rows.append((u["id"], u["level"], kind, s, miss))
    return rows


def known_upto(lang, unit):
    """What is known at the end of chapter [unit] (its own words included): for checking a new text."""
    global TR
    TR = lang == "tr"
    known, chars, names = set(), set(), extra(lang)
    for u in units(lang):
        if int(u["id"][1:]) > unit:
            break
        for w in u["words"]:
            known |= forms(w, lang)
            chars |= set(w["w"])
        if lang not in NOSPACE:
            for _, s in texts(u):
                for m in TOK.finditer(s):
                    t = m.group()
                    if t[:1].isupper() and m.start() > 0 and s[m.start() - 2:m.start()].strip() not in {".", "!", "?", "¡", "¿", "—", "–"} and lang != "de":
                        names.add(low(t))
    return known, chars, names, stems(known, lang)


def main():
    args = [a for a in sys.argv[1:] if not a.startswith("--")]
    n = int(sys.argv[sys.argv.index("--list") + 1]) if "--list" in sys.argv else 0
    tsv = sys.argv[sys.argv.index("--tsv") + 1] if "--tsv" in sys.argv else None
    langs = [a for a in args if (COURSE / a).is_dir()] or sorted(p.name for p in COURSE.iterdir() if p.is_dir())
    out = []
    for lang in langs:
        rows = check(lang)
        total = sum(1 for u in units(lang) for _ in texts(u))
        toks = collections.Counter(t for r in rows for t in set(r[4]))
        by = collections.Counter(r[1] for r in rows)
        print(f"{lang}: {len(rows)}/{total} lines with untaught words, {len(toks)} distinct; by level {dict(by)}")
        if n:
            print("   ", ", ".join(f"{t}×{c}" for t, c in toks.most_common(n)))
        out += [(lang, *r[:4], " ".join(r[4])) for r in rows]
    if tsv:
        pathlib.Path(tsv).write_text("\n".join("\t".join(map(str, r)) for r in out), encoding="utf-8")


if __name__ == "__main__":
    main()
