"""Builds assets/script/<lang>.json for the «Прописи» (writing) trainer: ja, zh, ko, ar, hi, el, he, th.

Each file: {"groups": [{"id", "title": {ru, en}, "c": [chars]}], "glyphs": {char: {"r": {ru, en}, "m": {ru, en}, "on", "kun", "ex": [...], "s": [[x, y, x, y, ...], ...]}}}
Strokes are centre lines in a 0..100 box, in writing order.

Sources (art/vendor, downloaded once):
  kanjivg.xml.gz        KanjiVG (CC BY-SA 3.0), stroke paths for kana and kanji
  kanjidic2.xml.gz      KANJIDIC2 (CC BY-SA 4.0, EDRDG), readings and English meanings
  mmah_graphics.txt     Make Me a Hanzi (Arphic Public License), stroke medians
  mmah_dictionary.txt   Make Me a Hanzi (LGPL), pinyin and English definitions
Korean jamo strokes are drawn here by hand; syllables are put together from them.
Arabic, Devanagari, Greek, Hebrew and Thai letters are drawn by hand in tools/script_shapes.py (preview: tools/preview_script.py).
Russian keywords for kanji and hanzi come from tools/script_ru.json (char → keyword) when it is there.
"""
import gzip
import json
import math
import re
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
VENDOR = ROOT / "art" / "vendor"
COURSE = ROOT / "app" / "src" / "main" / "assets" / "course"
OUT = ROOT / "app" / "src" / "main" / "assets" / "script"
RU = ROOT / "tools" / "script_ru.json"


# ——— geometry ———

def resample(pts, n=None):
    """Even spacing along a polyline; n points (by length if not given)."""
    if len(pts) < 2:
        return pts
    seg = [math.dist(pts[i], pts[i + 1]) for i in range(len(pts) - 1)]
    total = sum(seg) or 1
    if n is None:
        n = max(3, min(22, int(total / 4.5) + 2))
    out, d, i, acc = [pts[0]], total / (n - 1), 0, 0.0
    for k in range(1, n - 1):
        target = k * d
        while i < len(seg) - 1 and acc + seg[i] < target:
            acc += seg[i]
            i += 1
        t = (target - acc) / (seg[i] or 1)
        a, b = pts[i], pts[i + 1]
        out.append((a[0] + (b[0] - a[0]) * t, a[1] + (b[1] - a[1]) * t))
    out.append(pts[-1])
    return out


def flat(pts):
    return [v for p in pts for v in (round(p[0]), round(p[1]))]


TOKEN = re.compile(r"[MmCcSsLlZzHhVv]|-?\d*\.?\d+(?:e-?\d+)?")


def svg_path(d):
    """A KanjiVG stroke path (M, C, S, L, H, V; either case) as a list of points."""
    toks = TOKEN.findall(d)
    pts, i, cmd = [], 0, None
    x = y = 0.0
    last_c2 = None

    def num():
        nonlocal i
        v = float(toks[i])
        i += 1
        return v

    def cubic(p0, p1, p2, p3):
        for k in range(1, 9):
            t = k / 8
            u = 1 - t
            pts.append((u ** 3 * p0[0] + 3 * u * u * t * p1[0] + 3 * u * t * t * p2[0] + t ** 3 * p3[0],
                        u ** 3 * p0[1] + 3 * u * u * t * p1[1] + 3 * u * t * t * p2[1] + t ** 3 * p3[1]))

    while i < len(toks):
        if re.match(r"[A-Za-z]", toks[i]):
            cmd = toks[i]
            i += 1
            if cmd in "Zz":
                continue
        rel = cmd.islower()
        c = cmd.upper()
        if c == "M":
            x, y = (x + num(), y + num()) if rel and pts else (num(), num())
            pts.append((x, y))
            cmd = "l" if rel else "L"
            last_c2 = None
        elif c == "L":
            nx, ny = num(), num()
            x, y = (x + nx, y + ny) if rel else (nx, ny)
            pts.append((x, y))
            last_c2 = None
        elif c == "H":
            nx = num()
            x = x + nx if rel else nx
            pts.append((x, y))
        elif c == "V":
            ny = num()
            y = y + ny if rel else ny
            pts.append((x, y))
        elif c == "C":
            a = [num() for _ in range(6)]
            if rel:
                a = [a[0] + x, a[1] + y, a[2] + x, a[3] + y, a[4] + x, a[5] + y]
            cubic((x, y), (a[0], a[1]), (a[2], a[3]), (a[4], a[5]))
            last_c2 = (a[2], a[3])
            x, y = a[4], a[5]
        elif c == "S":
            a = [num() for _ in range(4)]
            if rel:
                a = [a[0] + x, a[1] + y, a[2] + x, a[3] + y]
            c1 = (2 * x - last_c2[0], 2 * y - last_c2[1]) if last_c2 else (x, y)
            cubic((x, y), c1, (a[0], a[1]), (a[2], a[3]))
            last_c2 = (a[0], a[1])
            x, y = a[2], a[3]
        else:
            i += 1
    return pts


# ——— data sources ———

def kanjivg():
    """char → strokes (0..100)."""
    out = {}
    root = ET.fromstring(gzip.decompress((VENDOR / "kanjivg.xml.gz").read_bytes()))
    for k in root.iter("kanji"):
        kid = k.get("id", "")
        m = re.match(r"kvg:kanji_([0-9a-f]+)$", kid)
        if not m:
            continue  # variants (-Kaisho etc.)
        ch = chr(int(m.group(1), 16))
        strokes = []
        for p in k.iter("path"):
            pts = [(px * 100 / 109, py * 100 / 109) for px, py in svg_path(p.get("d"))]
            strokes.append(flat(resample(pts)))
        if strokes:
            out[ch] = strokes
    return out


def kanjidic():
    out = {}
    root = ET.fromstring(gzip.decompress((VENDOR / "kanjidic2.xml.gz").read_bytes()))
    for c in root.iter("character"):
        ch = c.findtext("literal")
        on = [r.text for r in c.iter("reading") if r.get("r_type") == "ja_on"]
        kun = [r.text for r in c.iter("reading") if r.get("r_type") == "ja_kun"]
        en = [m.text for m in c.iter("meaning") if m.get("m_lang") is None]
        out[ch] = {"on": "、".join(on[:2]), "kun": "、".join(k.replace(".", "").strip("-") for k in kun[:2]), "en": ", ".join(en[:2])}
    return out


def mmah():
    strokes, dic = {}, {}
    for line in (VENDOR / "mmah_graphics.txt").read_text(encoding="utf-8").splitlines():
        g = json.loads(line)
        strokes[g["character"]] = [flat(resample([(x * 100 / 1024, (900 - y) * 100 / 1024) for x, y in med])) for med in g["medians"]]
    for line in (VENDOR / "mmah_dictionary.txt").read_text(encoding="utf-8").splitlines():
        d = json.loads(line)
        dic[d["character"]] = {"py": ", ".join(d.get("pinyin", [])[:2]), "en": re.split(r"[;,]", d.get("definition", ""))[0].strip()}
    return strokes, dic


def units(lang):
    fs = sorted((COURSE / lang).glob("u*.json"), key=lambda f: int(re.findall(r"\d+", f.stem)[0]))
    return [json.loads(f.read_text(encoding="utf-8")) for f in fs]


def chars_by_unit(lang, rx, norm=lambda s: s):
    """[(unit, [new chars in order])], and char → up to two example words."""
    seen, out, ex = set(), [], {}
    for u in units(lang):
        new = []
        for wd in u.get("words", []):
            for c in re.findall(rx, norm(wd["w"])):
                ex.setdefault(c, [])
                if len(ex[c]) < 2 and all(e["w"] != wd["w"] for e in ex[c]):
                    ex[c].append({"w": wd["w"], "r": wd.get("r", ""), "t": {b: v[0] for b, v in wd.get("t", {}).items() if v}})
                if c not in seen:
                    seen.add(c)
                    new.append(c)
        out.append((u, new))
    return out, ex


def unit_groups(prefix, per_unit, size=7):
    groups = []
    for u, cs in per_unit:
        if not cs:
            continue
        parts = [cs[i:i + size] for i in range(0, len(cs), size)]
        for j, part in enumerate(parts):
            t = u.get("title", {})
            n = f" · {j + 1}/{len(parts)}" if len(parts) > 1 else ""
            groups.append({"id": f"{prefix}_{u['id']}_{j}", "title": {"ru": f"{t.get('ru', u['id'])}{n}", "en": f"{t.get('en', u['id'])}{n}"}, "c": part})
    return groups


# ——— Japanese ———

KANA_ROWS = [
    ("a", "Гласные", "Vowels", "あいうえお", "a i u e o", "а и у э о"),
    ("k", "Ряд К", "K row", "かきくけこ", "ka ki ku ke ko", "ка ки ку кэ ко"),
    ("s", "Ряд С", "S row", "さしすせそ", "sa shi su se so", "са си су сэ со"),
    ("t", "Ряд Т", "T row", "たちつてと", "ta chi tsu te to", "та ти цу тэ то"),
    ("n", "Ряд Н", "N row", "なにぬねの", "na ni nu ne no", "на ни ну нэ но"),
    ("h", "Ряд Х", "H row", "はひふへほ", "ha hi fu he ho", "ха хи фу хэ хо"),
    ("m", "Ряд М", "M row", "まみむめも", "ma mi mu me mo", "ма ми му мэ мо"),
    ("y", "Ряды Я и Р", "Y and R rows", "やゆよらりるれろ", "ya yu yo ra ri ru re ro", "я ю ё ра ри ру рэ ро"),
    ("w", "Ва, о и н", "Wa, wo and n", "わをん", "wa wo n", "ва о н"),
    ("g", "Звонкие: Г и Дз", "Voiced: G and Z", "がぎぐげござじずぜぞ", "ga gi gu ge go za ji zu ze zo", "га ги гу гэ го дза дзи дзу дзэ дзо"),
    ("d", "Звонкие: Д, Б, П", "Voiced: D, B, P", "だぢづでどばびぶべぼぱぴぷぺぽ", "da ji zu de do ba bi bu be bo pa pi pu pe po", "да дзи дзу дэ до ба би бу бэ бо па пи пу пэ по"),
]


def to_kata(s):
    return "".join(chr(ord(c) + 0x60) if "ぁ" <= c <= "ゖ" else c for c in s)


def japanese(ru_kw):
    vg = kanjivg()
    dic = kanjidic()
    groups, glyphs = [], {}
    for script, ru_name, en_name, conv in (("hira", "Хирагана", "Hiragana", lambda s: s), ("kata", "Катакана", "Katakana", to_kata)):
        for key, ru, en, kana, rom, cyr in KANA_ROWS:
            cs = list(conv(kana))
            groups.append({"id": f"{script}_{key}", "title": {"ru": f"{ru_name}: {ru[0].lower() + ru[1:]}", "en": f"{en_name}: {en[0].lower() + en[1:]}"}, "c": cs})
            for c, r_en, r_ru in zip(cs, rom.split(), cyr.split()):
                glyphs[c] = {"r": {"ru": r_ru, "en": r_en}, "s": vg[c]}
    per_unit, ex = chars_by_unit("ja", r"[一-鿿]")
    per_unit = [(u, [c for c in cs if c in vg]) for u, cs in per_unit]
    groups += unit_groups("kanji", per_unit)
    for _, cs in per_unit:
        for c in cs:
            d = dic.get(c, {})
            glyphs[c] = {"r": {"ru": d.get("kun") or d.get("on", ""), "en": d.get("kun") or d.get("on", "")}, "m": {"en": d.get("en", ""), "ru": ru_kw.get(c, d.get("en", ""))},
                         "on": d.get("on", ""), "kun": d.get("kun", ""), "ex": ex.get(c, []), "s": vg[c]}
    return {"groups": groups, "glyphs": glyphs}


# ——— Chinese ———

def chinese(ru_kw):
    strokes, dic = mmah()
    per_unit, ex = chars_by_unit("zh", r"[一-鿿]")
    per_unit = [(u, [c for c in cs if c in strokes]) for u, cs in per_unit]
    glyphs = {}
    for _, cs in per_unit:
        for c in cs:
            d = dic.get(c, {})
            glyphs[c] = {"r": {"ru": d.get("py", ""), "en": d.get("py", "")}, "m": {"en": d.get("en", ""), "ru": ru_kw.get(c, d.get("en", ""))}, "ex": ex.get(c, []), "s": strokes[c]}
    return {"groups": unit_groups("hanzi", per_unit), "glyphs": glyphs}


# ——— Korean ———

def circle(cx, cy, r, n=14):
    # from the top, counter-clockwise, as ㅇ is written
    return [(cx - r * math.sin(2 * math.pi * k / n), cy - r * math.cos(2 * math.pi * k / n)) for k in range(n + 1)]


J = {
    "ㄱ": [[(15, 20), (80, 20), (80, 55), (72, 90)]],
    "ㄴ": [[(22, 15), (22, 80), (85, 80)]],
    "ㄷ": [[(18, 20), (82, 20)], [(20, 22), (20, 80), (85, 80)]],
    "ㄹ": [[(18, 15), (80, 15), (80, 48)], [(20, 48), (80, 48)], [(20, 48), (20, 85), (85, 85)]],
    "ㅁ": [[(20, 15), (20, 85)], [(20, 15), (80, 15), (80, 85)], [(20, 85), (80, 85)]],
    "ㅂ": [[(22, 12), (22, 88)], [(78, 12), (78, 88)], [(22, 48), (78, 48)], [(22, 88), (78, 88)]],
    "ㅅ": [[(50, 15), (45, 45), (15, 88)], [(48, 45), (85, 88)]],
    "ㅇ": [circle(50, 52, 32)],
    "ㅈ": [[(18, 18), (80, 18), (50, 50), (15, 88)], [(52, 52), (85, 88)]],
    "ㅊ": [[(42, 4), (58, 12)], [(18, 26), (80, 26), (50, 56), (15, 90)], [(52, 58), (85, 90)]],
    "ㅋ": [[(15, 18), (80, 18), (80, 55), (72, 90)], [(18, 52), (78, 52)]],
    "ㅌ": [[(20, 15), (82, 15)], [(20, 48), (82, 48)], [(20, 15), (20, 85), (85, 85)]],
    "ㅍ": [[(12, 15), (88, 15)], [(35, 15), (32, 82)], [(65, 15), (68, 82)], [(10, 85), (90, 85)]],
    "ㅎ": [[(42, 4), (58, 12)], [(15, 26), (85, 26)], circle(50, 64, 22)],
    "ㅏ": [[(40, 8), (40, 92)], [(40, 48), (75, 48)]],
    "ㅑ": [[(40, 8), (40, 92)], [(40, 35), (75, 35)], [(40, 62), (75, 62)]],
    "ㅓ": [[(25, 48), (60, 48)], [(60, 8), (60, 92)]],
    "ㅕ": [[(25, 35), (60, 35)], [(25, 62), (60, 62)], [(60, 8), (60, 92)]],
    "ㅣ": [[(50, 8), (50, 92)]],
    "ㅐ": [[(30, 10), (30, 90)], [(30, 48), (55, 48)], [(65, 6), (65, 94)]],
    "ㅒ": [[(30, 10), (30, 90)], [(30, 36), (55, 36)], [(30, 60), (55, 60)], [(65, 6), (65, 94)]],
    "ㅔ": [[(22, 48), (45, 48)], [(45, 10), (45, 90)], [(68, 6), (68, 94)]],
    "ㅖ": [[(22, 36), (45, 36)], [(22, 60), (45, 60)], [(45, 10), (45, 90)], [(68, 6), (68, 94)]],
    "ㅗ": [[(50, 20), (50, 58)], [(8, 62), (92, 62)]],
    "ㅛ": [[(35, 22), (35, 58)], [(65, 22), (65, 58)], [(8, 62), (92, 62)]],
    "ㅜ": [[(8, 38), (92, 38)], [(50, 42), (50, 85)]],
    "ㅠ": [[(8, 38), (92, 38)], [(35, 42), (35, 82)], [(65, 42), (65, 85)]],
    "ㅡ": [[(8, 50), (92, 50)]],
}


def place(strokes, box):
    x0, y0, x1, y1 = box
    return [[(x0 + (x1 - x0) * x / 100, y0 + (y1 - y0) * y / 100) for x, y in s] for s in strokes]


for d, b in zip("ㄲㄸㅃㅆㅉ", "ㄱㄷㅂㅅㅈ"):
    J[d] = place(J[b], (0, 0, 55, 100)) + place(J[b], (45, 0, 100, 100))
for m, (h, v) in {"ㅘ": "ㅗㅏ", "ㅙ": "ㅗㅐ", "ㅚ": "ㅗㅣ", "ㅝ": "ㅜㅓ", "ㅞ": "ㅜㅔ", "ㅟ": "ㅜㅣ", "ㅢ": "ㅡㅣ"}.items():
    J[m] = place(J[h], (2, 35, 68, 100)) + place(J[v], (52, 0, 100, 100))
for c, (a, b) in {"ㄳ": "ㄱㅅ", "ㄵ": "ㄴㅈ", "ㄶ": "ㄴㅎ", "ㄺ": "ㄹㄱ", "ㄻ": "ㄹㅁ", "ㄼ": "ㄹㅂ", "ㄽ": "ㄹㅅ", "ㄾ": "ㄹㅌ", "ㄿ": "ㄹㅍ", "ㅀ": "ㄹㅎ", "ㅄ": "ㅂㅅ"}.items():
    J[c] = place(J[a], (0, 0, 52, 100)) + place(J[b], (48, 0, 100, 100))

INITIALS = "ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ"
VOWELS = "ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ"
FINALS = ["", "ㄱ", "ㄲ", "ㄳ", "ㄴ", "ㄵ", "ㄶ", "ㄷ", "ㄹ", "ㄺ", "ㄻ", "ㄼ", "ㄽ", "ㄾ", "ㄿ", "ㅀ", "ㅁ", "ㅂ", "ㅄ", "ㅅ", "ㅆ", "ㅇ", "ㅈ", "ㅊ", "ㅋ", "ㅌ", "ㅍ", "ㅎ"]
RR_I = ["g", "kk", "n", "d", "tt", "r", "m", "b", "pp", "s", "ss", "", "j", "jj", "ch", "k", "t", "p", "h"]
RR_V = ["a", "ae", "ya", "yae", "eo", "e", "yeo", "ye", "o", "wa", "wae", "oe", "yo", "u", "wo", "we", "wi", "yu", "eu", "ui", "i"]
RR_F = ["", "k", "k", "k", "n", "n", "n", "t", "l", "k", "m", "l", "l", "l", "p", "l", "m", "p", "p", "t", "t", "ng", "t", "t", "k", "t", "p", "t"]

JAMO_SOUND = {
    "ㄱ": ("к/г", "g/k"), "ㄴ": ("н", "n"), "ㄷ": ("т/д", "d/t"), "ㄹ": ("р/ль", "r/l"), "ㅁ": ("м", "m"), "ㅂ": ("п/б", "b/p"), "ㅅ": ("с", "s"),
    "ㅇ": ("немая / нъ", "silent / ng"), "ㅈ": ("чж", "j"), "ㅊ": ("ч", "ch"), "ㅋ": ("кх", "k"), "ㅌ": ("тх", "t"), "ㅍ": ("пх", "p"), "ㅎ": ("х", "h"),
    "ㄲ": ("кк", "kk"), "ㄸ": ("тт", "tt"), "ㅃ": ("пп", "pp"), "ㅆ": ("сс", "ss"), "ㅉ": ("чч", "jj"),
    "ㅏ": ("а", "a"), "ㅑ": ("я", "ya"), "ㅓ": ("о (открытое)", "eo"), "ㅕ": ("ё (открытое)", "yeo"), "ㅗ": ("о", "o"), "ㅛ": ("ё", "yo"), "ㅜ": ("у", "u"),
    "ㅠ": ("ю", "yu"), "ㅡ": ("ы", "eu"), "ㅣ": ("и", "i"), "ㅐ": ("э", "ae"), "ㅔ": ("е", "e"), "ㅒ": ("йе", "yae"), "ㅖ": ("йе", "ye"),
    "ㅘ": ("ва", "wa"), "ㅙ": ("вэ", "wae"), "ㅚ": ("вэ", "oe"), "ㅝ": ("во", "wo"), "ㅞ": ("вэ", "we"), "ㅟ": ("ви", "wi"), "ㅢ": ("ый", "ui"),
}
JAMO_GROUPS = [
    ("v1", "Гласные", "Vowels", "ㅏㅓㅗㅜㅡㅣ"), ("v2", "Гласные с й", "Y-vowels", "ㅑㅕㅛㅠ"),
    ("c1", "Согласные: ㄱ–ㅁ", "Consonants: ㄱ–ㅁ", "ㄱㄴㄷㄹㅁ"), ("c2", "Согласные: ㅂ–ㅎ", "Consonants: ㅂ–ㅎ", "ㅂㅅㅇㅈㅎ"),
    ("c3", "С придыханием", "Aspirated", "ㅊㅋㅌㅍ"), ("c4", "Напряжённые", "Tense", "ㄲㄸㅃㅆㅉ"),
    ("v3", "Гласные ㅐ ㅔ", "Vowels ㅐ ㅔ", "ㅐㅔㅒㅖ"), ("v4", "Сложные гласные", "Compound vowels", "ㅘㅙㅚㅝㅞㅟㅢ"),
]


def syllable(ch):
    n = ord(ch) - 0xAC00
    i, v, f = n // 588, (n % 588) // 28, n % 28
    vow = VOWELS[v]
    kind = "V" if vow in "ㅏㅐㅑㅒㅓㅔㅕㅖㅣ" else "H" if vow in "ㅗㅛㅜㅠㅡ" else "M"
    if kind == "V":
        bi, bv = (3, 8, 55, 92), (46, 2, 96, 98)
    elif kind == "H":
        bi, bv = (18, 0, 82, 48), (5, 38, 95, 94)
    else:
        bi, bv = (4, 0, 56, 46), (0, 0, 100, 100)
    strokes = place(J[INITIALS[i]], bi) + place(J[vow], bv)
    if f:
        strokes = place(strokes, (0, 0, 100, 60)) + place(J[FINALS[f]], (18, 62, 82, 97))
    return strokes, RR_I[i] + RR_V[v] + RR_F[f]


def korean():
    groups, glyphs = [], {}
    for key, ru, en, cs in JAMO_GROUPS:
        groups.append({"id": f"jamo_{key}", "title": {"ru": ru, "en": en}, "c": list(cs)})
        for c in cs:
            r_ru, r_en = JAMO_SOUND[c]
            glyphs[c] = {"r": {"ru": r_ru, "en": r_en}, "s": [flat(resample(s)) for s in J[c]]}
    per_unit, ex = chars_by_unit("ko", r"[가-힣]")
    groups += unit_groups("syl", per_unit, 8)
    for _, cs in per_unit:
        for c in cs:
            st, rr = syllable(c)
            glyphs[c] = {"r": {"ru": rr, "en": rr}, "ex": ex.get(c, []), "s": [flat(resample(s)) for s in st]}
    return {"groups": groups, "glyphs": glyphs}


# ——— Arabic and Hindi: one alphabet, in groups by shape ———

def alphabet(lang, family, shapes, sound, groups, rx, norm=lambda s: s):
    from script_shapes import smooth
    _, ex = chars_by_unit(lang, rx, norm)
    out, glyphs = [], {}
    for key, ru, en, cs in groups:
        out.append({"id": f"{family}_{key}", "title": {"ru": ru, "en": en}, "c": list(cs)})
        for c in cs:
            r_ru, r_en = sound[c]
            glyphs[c] = {"r": {"ru": r_ru, "en": r_en}, "ex": ex.get(c, []), "s": [flat(resample(smooth(st))) for st in shapes[c]]}
    return {"groups": out, "glyphs": glyphs}


def arabic():
    from script_shapes import AR, AR_SOUND, AR_GROUPS
    return alphabet("ar", "abjad", AR, AR_SOUND, AR_GROUPS, r"[\u0621-\u064A]")


def hindi():
    from script_shapes import HI, HI_SOUND, HI_GROUPS
    return alphabet("hi", "dev", HI, HI_SOUND, HI_GROUPS, r"[\u0900-\u097F]")


def greek():
    from script_shapes import EL, EL_SOUND, EL_GROUPS
    import unicodedata
    # accents off, small letters: ά counts as α
    return alphabet("el", "abc", EL, EL_SOUND, EL_GROUPS, r"[\u03B1-\u03C9]", lambda s: unicodedata.normalize("NFD", s.lower()))


def hebrew():
    from script_shapes import HE, HE_SOUND, HE_GROUPS
    return alphabet("he", "alefbet", HE, HE_SOUND, HE_GROUPS, r"[\u05D0-\u05EA]")


def thai():
    from script_shapes import TH, TH_SOUND, TH_GROUPS
    return alphabet("th", "thai", TH, TH_SOUND, TH_GROUPS, r"[\u0E01-\u0E4E]")


def main():
    OUT.mkdir(parents=True, exist_ok=True)
    ru_kw = json.loads(RU.read_text(encoding="utf-8")) if RU.exists() else {}
    want = sys.argv[1:] or ["ja", "zh", "ko", "ar", "hi", "el", "he", "th"]
    for lang in want:
        data = {"ja": japanese, "zh": chinese, "ko": lambda _: korean(), "ar": lambda _: arabic(), "hi": lambda _: hindi(), "el": lambda _: greek(), "he": lambda _: hebrew(), "th": lambda _: thai()}[lang](ru_kw)
        p = OUT / f"{lang}.json"
        p.write_text(json.dumps(data, ensure_ascii=False, separators=(",", ":")), encoding="utf-8")
        print(lang, len(data["groups"]), "groups", len(data["glyphs"]), "glyphs", p.stat().st_size // 1024, "KB")


if __name__ == "__main__":
    main()
