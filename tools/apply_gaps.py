"""Fills the gaps tools/coverage.py finds: words a sentence uses before the course teaches them.

    python tools/apply_gaps.py export <lang> <out.tsv>        # the gaps: unit, token, times, first sentence, its meaning
    python tools/apply_gaps.py apply <lang> <decisions.tsv> [--write]

decisions.tsv, one line per token (tab-separated; lines starting with # are skipped):
    F <token> <word>                        a form of a course word (its spelling as in "w", or its id): goes into that word's "f"
    N <token> <w> <en> <ru> [<r>]           a new word, put in the unit where the token is first met, in the section of that sentence;
                                            <r>: romanization (ja, zh, ko, ru); the column of the course's own language is left "-"
    M <token> <word>                        a course word taught only in a later unit: moved to the unit where the token is first met
                                            (into the section of that sentence); the token becomes its form when spelled otherwise
    X <token>                               a name or a sound that needs no teaching: tools/known/<lang>.json
A later F line may point at the <w> of an N line. Without --write it only checks and reports; on any error nothing is written.
"""
import json
import re
import sys
import unicodedata
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))
import coverage as cv  # noqa: E402

COURSE = ROOT / "app" / "src" / "main" / "assets" / "course"
ROMAN = {"ja", "zh", "ko", "ru"}


def norm(w, lang):
    w = re.sub(r"\s*\([^)]*\)", "", cv.low(w)).strip()
    if lang in cv.ART:
        w = re.sub(r"^(" + cv.ART[lang] + r")\s+", "", w)
    return w.strip(" .!?¡¿…")


def slug(s):
    s = unicodedata.normalize("NFKD", s.lower())
    s = "".join(c for c in s if not unicodedata.combining(c))
    return re.sub(r"[^a-z0-9]+", "_", s).strip("_")


def export(lang, out):
    cv.TR = lang == "tr"
    rows = cv.check(lang)
    first, times = {}, {}
    for unit, level, kind, s, miss in rows:
        for t in miss:
            times[t] = times.get(t, 0) + 1
            first.setdefault(t, (unit, s))
    mean = {}
    for u in cv.units(lang):
        for x in u.get("sentences", []):
            mean[x["s"]] = (x["t"].get("ru") or x["t"].get("en") or [""])[0]
        for l in (u.get("dialog") or {}).get("lines", []) + (u.get("reading") or {}).get("lines", []):
            mean[l["s"]] = l["t"].get("ru") or l["t"].get("en") or ""
    order = sorted(first, key=lambda t: (int(first[t][0][1:]), -times[t]))
    Path(out).write_text("\n".join(f"{first[t][0]}\t{t}\t{times[t]}\t{first[t][1]}\t{mean.get(first[t][1], '')}" for t in order), encoding="utf-8")
    print(f"{lang}: {len(order)} tokens → {out}")


def apply(lang, path, write):
    cv.TR = lang == "tr"
    files = sorted((COURSE / lang).glob("u*.json"), key=lambda f: int(f.stem[1:]))
    texts = {f.stem: f.read_text(encoding="utf-8") for f in files}
    data = {k: json.loads(v) for k, v in texts.items()}
    words = {}  # norm spelling / id → (unit, id)
    ids = set()
    for unit, d in data.items():
        for w in d["words"]:
            ids.add(w["id"])
            words.setdefault(w["id"], (unit, w["id"]))
            for p in re.split(r"[,/]", w["w"]):
                words.setdefault(norm(p, lang), (unit, w["id"]))
    # where each token is first met, and in which sentence
    first = {}
    for unit, d in data.items():
        for kind, s in cv.texts(d):
            for t in set(cv.TOK.findall(cv.low(s).replace("’", "'")) if lang not in cv.NOSPACE else list(cv.low(s))):
                first.setdefault(t.strip("-'"), (unit, s))
    errs, forms, new, skip, moved = [], {}, [], [], []
    entries = {w["id"]: (unit, w) for unit, d in data.items() for w in d["words"]}
    lines = [l for l in Path(path).read_text(encoding="utf-8").split("\n") if l.strip() and not l.startswith("#")]
    for n, l in enumerate(lines, 1):
        c = l.rstrip("\r").split("\t")
        kind = c[0].strip().upper()
        tok = cv.low(c[1].strip()) if len(c) > 1 else ""
        if not tok:
            errs.append(f"line {n}: no token")
        elif kind == "X":
            skip.append(c[1].strip())
        elif kind == "N":
            if len(c) < 5:
                errs.append(f"line {n}: N needs w, en, ru"); continue
            w, en, ru = c[2].strip(), c[3].strip(), c[4].strip()
            r = c[5].strip() if len(c) > 5 else ""
            if lang in ROMAN and not r:
                errs.append(f"line {n}: {w}: romanization missing")
            if norm(w, lang) in words:
                # already a course word, taught later than this sentence: the sentence simply waits for it
                errs.append(f"line {n}: «{w}» is already a word ({words[norm(w, lang)][1]} in {words[norm(w, lang)][0]}): use F")
                continue
            if tok not in first:
                errs.append(f"line {n}: «{tok}» is in no sentence"); continue
            t = {}
            if lang != "en":
                if en in ("", "-"): errs.append(f"line {n}: {w}: no en")
                else: t["en"] = [x.strip() for x in en.split(";")]
            if lang != "ru":
                if ru in ("", "-"): errs.append(f"line {n}: {w}: no ru")
                else: t["ru"] = [x.strip() for x in ru.split(";")]
            base = slug(r if lang in ROMAN and r else w) or f"w{len(ids)}"
            wid = base
            k = 2
            while wid in ids:
                wid = f"{base}_{k}"; k += 1
            ids.add(wid)
            unit = first[tok][0]
            entry = {"id": wid, "w": w, "r": r, "k": "", "g": "", "t": t, "pic": ""}
            if cv.low(w) != tok and lang not in cv.NOSPACE:
                entry["f"] = [tok]
            new.append((unit, first[tok][1], entry))
            words[norm(w, lang)] = (unit, wid)
        elif kind == "M":
            if len(c) < 3:
                errs.append(f"line {n}: M needs the word"); continue
            ref = c[2].strip()
            hit = words.get(ref) or words.get(norm(ref, lang))
            if not hit:
                errs.append(f"line {n}: no course word «{ref}» for «{tok}»"); continue
            if tok not in first:
                errs.append(f"line {n}: «{tok}» is in no sentence"); continue
            to = first[tok][0]
            if int(hit[0][1:]) <= int(to[1:]):
                errs.append(f"line {n}: «{ref}» is already taught by {to}: use F"); continue
            src, e = entries[hit[1]]
            e = dict(e)
            if tok not in cv.forms(e, lang) and lang not in cv.NOSPACE:
                e["f"] = sorted(set(e.get("f", [])) | {tok})
            moved.append((src, hit[1]))
            new.append((to, first[tok][1], e))
            for k2, v in list(words.items()):
                if v == hit:
                    words[k2] = (to, hit[1])
        elif kind == "F":
            if len(c) < 3:
                errs.append(f"line {n}: F needs the word"); continue
            ref = c[2].strip()
            hit = words.get(ref) or words.get(norm(ref, lang))
            if not hit:
                errs.append(f"line {n}: no course word «{ref}» for «{tok}»"); continue
            at = first.get(tok, (hit[0], ""))[0]
            if int(hit[0][1:]) > int(at[1:]):
                errs.append(f"line {n}: «{ref}» is taught in {hit[0]}, after «{tok}» is met in {at}: make «{tok}» a word of its own (N) instead"); continue
            forms.setdefault(hit, []).append(tok)
        else:
            errs.append(f"line {n}: kind {kind}?")
    if errs:
        print("\n".join(errs[:80]))
        print(f"{len(errs)} errors, nothing written")
        sys.exit(1)
    print(f"{lang}: {len(moved)} words moved earlier,")
    print(f"{lang}: {len(new) - len(moved)} new words, {sum(map(len, forms.values()))} forms for {len(forms)} words, {len(skip)} names/sounds")
    if not write:
        print("dry run; --write to save")
        return
    # moved words: out of their later unit (its word list and its section)
    for src, wid in moved:
        text = texts[src].split(chr(10))
        i = next(i for i, l in enumerate(text) if l.lstrip().startswith('{"id": "%s"' % wid))
        del text[i]
        if text[i].lstrip().startswith("]") and text[i - 1].rstrip().endswith(","):
            text[i - 1] = text[i - 1].rstrip()[:-1]
        for j, l in enumerate(text):
            if l.lstrip().startswith('{"key"') and '"words"' in l and f'"{wid}"' in l:
                o = json.loads(l.strip().rstrip(","))
                o["words"] = [x for x in o["words"] if x != wid]
                text[j] = l[: len(l) - len(l.lstrip())] + json.dumps(o, ensure_ascii=False) + ("," if l.rstrip().endswith(",") else "")
        texts[src] = chr(10).join(text)
        data[src]["words"] = [x for x in data[src]["words"] if x["id"] != wid]
    # new words: into their unit's word list (after the last word) and into the section of their first sentence
    by_unit = {}
    for unit, s, e in new:
        by_unit.setdefault(unit, []).append((s, e))
    for unit, items in by_unit.items():
        text = texts[unit].split("\n")
        d = data[unit]
        last = max(i for i, l in enumerate(text) if l.lstrip().startswith('{"id"') and '"t":' in l)
        add = []
        for s, e in items:
            line = "    " + json.dumps(e, ensure_ascii=False)
            add.append(line)
        if not text[last].rstrip().endswith(","):
            text[last] = text[last].rstrip() + ","
        text[last + 1:last + 1] = [a + "," for a in add[:-1]] + [add[-1]]
        # sections: the section holding the latest-taught word of the sentence, else the first
        secs = [(i, l) for i, l in enumerate(text) if l.lstrip().startswith('{"key"') and '"words"' in l]
        if secs:
            sec_words = [json.loads(l.strip().rstrip(","))["words"] for _, l in secs]
            for s, e in items:
                low_s = cv.low(s)
                pick = 0
                for si, ws in enumerate(sec_words):
                    for wid in ws:
                        w = next((x for x in d["words"] if x["id"] == wid), None)
                        if w and any(f and re.search(r"(?<!\w)" + re.escape(f) + r"(?!\w)", low_s) for f in cv.forms(w, lang)):
                            pick = max(pick, si)
                sec_words[pick].append(e["id"])
            for (i, l), ws in zip(secs, sec_words):
                o = json.loads(l.strip().rstrip(","))
                o["words"] = ws
                text[i] = l[: len(l) - len(l.lstrip())] + json.dumps(o, ensure_ascii=False) + ("," if l.rstrip().endswith(",") else "")
        texts[unit] = "\n".join(text)
    # forms: into the word's line
    for (unit, wid), fs in forms.items():
        text = texts[unit].split("\n")
        for i, l in enumerate(text):
            if l.lstrip().startswith('{"id": "%s"' % wid):
                o = json.loads(l.strip().rstrip(","))
                o["f"] = sorted(set(o.get("f", [])) | set(fs))
                text[i] = l[: len(l) - len(l.lstrip())] + json.dumps(o, ensure_ascii=False) + ("," if l.rstrip().endswith(",") else "")
                break
        texts[unit] = "\n".join(text)
    for unit, t in texts.items():
        json.loads(t)
        (COURSE / lang / f"{unit}.json").write_text(t, encoding="utf-8")
    if skip:
        p = ROOT / "tools" / "known" / f"{lang}.json"
        k = json.loads(p.read_text(encoding="utf-8")) if p.exists() else {"names": [], "skip": []}
        k["names"] = sorted(set(k.get("names", [])) | set(skip))
        p.write_text(json.dumps(k, ensure_ascii=False, indent=1), encoding="utf-8")
    print("written")


if __name__ == "__main__":
    if sys.argv[1] == "export":
        export(sys.argv[2], sys.argv[3])
    else:
        apply(sys.argv[2], sys.argv[3], "--write" in sys.argv)
