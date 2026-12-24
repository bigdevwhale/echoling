"""Checks course files against design/COURSE_FORMAT.md.

    python tools/check_course.py            # every file in app/src/main/assets/course
    python tools/check_course.py es ja      # only these
    python tools/check_course.py pl --unit u7   # one unit of a course still being written (others may be missing)
Exit code 1 when anything is wrong; warnings don't fail.
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))
from pics import KEYS  # noqa: E402
from colours import COLOURS  # noqa: E402

DIR = ROOT / "app" / "src" / "main" / "assets" / "course"
LANGS = ["en", "es", "fr", "de", "ja", "it", "ko", "zh", "ru", "pt", "tr",
         "ar", "hi", "nl", "pl", "sv",
         "el", "he", "th"]
LEVELS = ["A1", "A2", "B1", "B2", "C1"]
KINDS = {"watch", "listen", "read", "speak", "write", "habit"}
PLACES = {"cafe", "bakery", "station", "post", "market", "school", "home", "park", "museum", "hotel", "pharmacy", "shop"}
NOSPACE = {"ja", "zh", "th"}
ROMAN = {"ja", "zh", "ko", "ru", "ar", "hi", "he", "th", "el"}


def check(lang, only=None):
    errs, warns = [], []
    d = DIR / lang
    try:
        c = json.loads((d / "course.json").read_text(encoding="utf-8"))
        files = sorted(d.glob("u*.json"), key=lambda f: int(f.stem[1:]))
        c["units"] = [json.loads(f.read_text(encoding="utf-8")) for f in files]
    except Exception as e:  # noqa: BLE001
        return [f"cannot read {lang}: {e}"], []
    bases = [b for b in ("en", "ru") if b != lang]
    if c.get("lang") != lang:
        errs.append("lang mismatch")
    if sorted(c.get("bases", [])) != sorted(bases):
        errs.append(f"bases must be {bases}")
    if not c.get("tts"):
        errs.append("no tts")
    spaces = lang not in NOSPACE
    if c.get("spaces") != spaces:
        errs.append(f"spaces must be {spaces}")

    def tr(o, where, many):
        t = o.get("t")
        if not isinstance(t, dict):
            errs.append(f"{where}: no t")
            return
        for b in bases:
            v = t.get(b)
            if many:
                if not isinstance(v, list) or not v or not all(isinstance(x, str) and x.strip() for x in v):
                    errs.append(f"{where}: t.{b} must be a non-empty list")
                elif b == "ru" and any("—" in x for x in v):
                    warns.append(f"{where}: em dash in ru")
            elif not isinstance(v, str) or not v.strip():
                errs.append(f"{where}: t.{b} must be a string")

    def both(o, key, where):
        v = o.get(key)
        if not isinstance(v, dict) or any(not isinstance(v.get(b), str) or not v[b].strip() for b in bases):
            errs.append(f"{where}: {key} needs {bases}")

    def toks(o, where):
        tok = o.get("tok", [])
        if not spaces:
            if not tok:
                errs.append(f"{where}: tok missing")
            elif "".join(tok) != o["s"].replace(" ", ""):
                errs.append(f"{where}: tok {''.join(tok)!r} != s {o['s']!r}")
        if lang in ROMAN and not o.get("r"):
            errs.append(f"{where}: r missing")

    ids = set()
    gids = set()
    units = c.get("units", [])
    if len(units) < 10 and not only:
        warns.append(f"only {len(units)} units")
    for n, u in enumerate(units, 1):
        uw = f"{u.get('id')}"
        if only:  # a course being written: units are numbered by their files, gaps allowed
            n = int(str(u.get("id", "u0"))[1:] or 0)
        elif u.get("id") != f"u{n}":
            errs.append(f"unit {n}: id must be u{n}")
        want = LEVELS[min((n - 1) // 10, len(LEVELS) - 1)]
        if u.get("level") != want:
            errs.append(f"{uw}: level must be {want}")
        if u.get("place") not in PLACES:
            errs.append(f"{uw}: bad place {u.get('place')}")
        both(u, "title", uw)
        ws = u.get("words", [])
        if len(ws) < 10:
            warns.append(f"{uw}: {len(ws)} words")
        for w in ws:
            ww = f"{uw}/{w.get('id')}"
            if not re.fullmatch(r"[a-z0-9_]+", w.get("id", "")):
                errs.append(f"{ww}: bad id")
            if w.get("id") in ids:
                errs.append(f"{ww}: duplicate id")
            ids.add(w.get("id"))
            if not w.get("w"):
                errs.append(f"{ww}: no w")
            if lang in ROMAN and not w.get("r"):
                errs.append(f"{ww}: r missing")
            if lang == "ja" and not w.get("k"):
                errs.append(f"{ww}: k missing")
            if w.get("pic") and w["pic"] not in KEYS and w["pic"] not in COLOURS:
                errs.append(f"{ww}: unknown pic {w['pic']}")
            tr(w, ww, True)
        gs = u.get("grammar", [])
        if not gs:
            errs.append(f"{uw}: no grammar")
        for g in gs:
            gw = f"{uw}/g:{g.get('id')}"
            if g.get("id") in gids:
                errs.append(f"{gw}: duplicate grammar id")
            gids.add(g.get("id"))
            both(g, "title", gw)
            both(g, "note", gw)
            for e in g.get("examples", []):
                tr(e, gw + "/ex", False)
            ds = g.get("drills", [])
            if len(ds) < 4:
                warns.append(f"{gw}: {len(ds)} drills")
            for i, d in enumerate(ds):
                dw = f"{gw}/d{i}"
                if d.get("s", "").count("___") != 1:
                    errs.append(f"{dw}: needs exactly one ___")
                if d.get("a") not in d.get("opts", []):
                    errs.append(f"{dw}: answer not in opts")
                if len({o.strip().lower() for o in d.get("opts", [])}) != len(d.get("opts", [])):  # the app compares them ignoring case
                    errs.append(f"{dw}: duplicate opts")
                tr(d, dw, False)
                both(d, "why", dw)
        ss = u.get("sentences", [])
        if len(ss) < 10:
            warns.append(f"{uw}: {len(ss)} sentences")
        for i, s in enumerate(ss):
            sw = f"{uw}/s{i}"
            if not s.get("s"):
                errs.append(f"{sw}: no s")
                continue
            toks(s, sw)
            tr(s, sw, True)
        d = u.get("dialog")
        if not d:
            errs.append(f"{uw}: no dialog")
        else:
            both(d, "title", uw + "/dialog")
            for i, line in enumerate(d.get("lines", [])):
                lw = f"{uw}/dialog/{i}"
                if line.get("who") not in ("pet", "local"):
                    errs.append(f"{lw}: who must be pet or local")
                toks(line, lw)
                tr(line, lw, False)
            for i, q in enumerate(d.get("questions", [])):
                qw = f"{uw}/dialog/q{i}"
                both(q, "q", qw)
                o = q.get("opts", {})
                for b in bases:
                    if not isinstance(o.get(b), list) or len(o[b]) < 2:
                        errs.append(f"{qw}: opts.{b}")
                if not isinstance(q.get("a"), int) or not 0 <= q["a"] < len(o.get(bases[0], [])):
                    errs.append(f"{qw}: bad a")
    # Russian copy uses the en dash
    if "—" in json.dumps(c, ensure_ascii=False):
        warns.append("an em dash «—» somewhere: use «–»")
    # advice for outside the app
    tf = DIR / lang / "tips.json"
    if only:
        mine = lambda m: m.startswith(only + "/") or m.startswith(only + ":") or m == only or m.startswith(f"unit {only[1:]}:")
        return [e for e in errs if mine(e)], [w for w in warns if mine(w)]
    if tf.exists():
        tips = json.loads(tf.read_text(encoding="utf-8")).get("tips", [])
        for i, t in enumerate(tips):
            tw = f"tips/{i}"
            if t.get("level") not in LEVELS:
                errs.append(f"{tw}: bad level")
            if t.get("kind") not in KINDS:
                errs.append(f"{tw}: bad kind")
            both(t, "text", tw)
        have = {t.get("level") for t in tips}
        top = LEVELS[min((len(units) - 1) // 10, 4)] if units else "A1"
        for lv in LEVELS[:LEVELS.index(top) + 1]:
            if lv not in have:
                warns.append(f"tips: none for {lv}")
    else:
        warns.append("no tips.json")
    return errs, warns


def main():
    args = sys.argv[1:]
    only = None
    if "--unit" in args:
        i = args.index("--unit")
        only = args[i + 1]
        args = args[:i] + args[i + 2:]
    langs = args or [p.name for p in sorted(DIR.iterdir()) if p.is_dir()]
    bad = False
    for lang in langs:
        if lang not in LANGS:
            print(f"{lang}: not a course language")
            bad = True
            continue
        errs, warns = check(lang, only)
        print(f"{lang}: {len(errs)} errors, {len(warns)} warnings")
        for e in errs[:60]:
            print("  E", e)
        for w in warns[:20]:
            print("  w", w)
        bad |= bool(errs)
    sys.exit(1 if bad else 0)


if __name__ == "__main__":
    main()
