"""Check the walks' finds (app/src/main/assets/walks/<lang>.json).

    python tools/check_walks.py [lang ...] [--min N]

Each kind (idiom, recipe, rumor) needs at least N finds (default 8).
"""
import json
import re
import pathlib
import sys

ROOT = pathlib.Path(__file__).resolve().parent.parent / "app/src/main/assets/walks"
KINDS = ("idiom", "recipe", "rumor")
ROMAN = {"ar", "el", "he", "hi", "ja", "ko", "ru", "th", "uk", "zh"}
BASES = ("ru", "en")


def check(lang, least):
    errs = []
    path = ROOT / f"{lang}.json"
    try:
        finds = json.loads(path.read_text(encoding="utf-8"))
    except Exception as e:
        return [f"{lang}: unreadable: {e}"]
    for n, line in enumerate(path.read_text(encoding="utf-8").splitlines(), 1):
        if re.search(r"[\x00-\x08\x0b-\x1f]|\\u00[01][0-9a-fA-F]", line.replace("\\u000a", "").replace("\\n", "")):
            errs.append(f"{lang}:{n}: control character")
    ids, texts = set(), set()
    count = {k: 0 for k in KINDS}
    for i, f in enumerate(finds):
        at = f"{lang}[{i}] {f.get('id', '?')}"
        extra = set(f) - {"id", "kind", "s", "r", "t", "m", "note", "ex"}
        if extra:
            errs.append(f"{at}: unknown keys {sorted(extra)}")
        fid, kind, s = f.get("id", ""), f.get("kind"), f.get("s", "").strip()
        if not fid or not fid.replace("_", "").isalnum() or not fid.isascii() or fid != fid.lower():
            errs.append(f"{at}: id must be lower_snake ascii")
        if fid in ids:
            errs.append(f"{at}: duplicate id")
        ids.add(fid)
        if s.lower() in texts:
            errs.append(f"{at}: duplicate text")
        texts.add(s.lower())
        if kind not in KINDS:
            errs.append(f"{at}: bad kind {kind}")
            continue
        count[kind] += 1
        if not s:
            errs.append(f"{at}: empty s")
        if (lang in ROMAN) != bool(f.get("r", "").strip()):
            errs.append(f"{at}: r must be {'set' if lang in ROMAN else 'empty'}")
        for field in ("t", "note") + (("m",) if kind == "idiom" else ()):
            v = f.get(field, {})
            for b in BASES:
                if not isinstance(v, dict) or not str(v.get(b, "")).strip():
                    errs.append(f"{at}: {field}.{b} missing")
        if kind != "idiom" and "m" in f:
            errs.append(f"{at}: only idioms have m")
        ex = f.get("ex")
        if kind == "idiom":
            if not isinstance(ex, dict) or not ex.get("s", "").strip():
                errs.append(f"{at}: idiom needs ex")
            else:
                if (lang in ROMAN) != bool(ex.get("r", "").strip()):
                    errs.append(f"{at}: ex.r must be {'set' if lang in ROMAN else 'empty'}")
                for b in BASES:
                    if not ex.get("t", {}).get(b, "").strip():
                        errs.append(f"{at}: ex.t.{b} missing")
        elif ex is not None:
            errs.append(f"{at}: only idioms have ex")
        if kind == "recipe":
            for b in BASES:
                note = f.get("note", {}).get(b, "")
                if "\n1. " not in note:
                    errs.append(f"{at}: recipe note.{b} needs ingredients then numbered steps")
    for k, n in count.items():
        if n < least:
            errs.append(f"{lang}: {k} has {n}, needs {least}")
    return errs


def main():
    args = sys.argv[1:]
    least = 8
    if "--min" in args:
        i = args.index("--min")
        least = int(args[i + 1])
        del args[i:i + 2]
    langs = args or sorted(p.stem for p in ROOT.glob("*.json"))
    errs = [e for lang in langs for e in check(lang, least)]
    sys.stdout.reconfigure(encoding="utf-8")
    for e in errs:
        print(e)
    print(f"{len(langs)} languages, {len(errs)} problems")
    sys.exit(1 if errs else 0)


if __name__ == "__main__":
    main()
