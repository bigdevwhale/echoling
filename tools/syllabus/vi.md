# Vietnamese (vi) – teaching plan

The course plan for the Vietnamese course. Every chapter writer reads this file, `docs/COURSE_FORMAT.md` and the matching
Spanish chapter `app/src/main/assets/course/es/uN.json`. The Spanish chapter gives the **shape and size**. This plan
gives the **Vietnamese choices**. When the two disagree, follow this plan.

Head (`course.json`, already there): `"lang": "vi"`, `"tts": "vi-VN"`, `"spaces": true`, `"bases": ["en", "ru"]`.

---

## 1. Conventions

### 1.1 Script and spelling

- Standard: **Northern (Hanoi) Vietnamese**, written in chữ Quốc ngữ with **every tone mark and vowel mark, always**.
  Text without marks is wrong, even in "alt".
- Unicode **NFC** (precomposed letters). Before you save, run `unicodedata.normalize("NFC", s)` on every string.
- Syllables are separated by spaces, as in normal writing: `bánh mì`, `cà phê`, `xe máy`, `Việt Nam`. Never write
  `cà-phê` or `càphê`. Hyphens only inside transcribed foreign names when that is the standard form: `Mát-xcơ-va`.
- Tone mark placement: **old (classic) style**, used by most dictionaries and keyboards: `hòa`, `hóa`, `khỏe`, `thủy`,
  `lũy`, `tòa`, `xòe`. Never `hoà`, `khoẻ`, `thuỷ`. (`quý`, `quả`, `giữ` are the same in both styles.)
- i/y: use the usual dictionary spelling: `Mỹ`, `kỹ sư`, `lý do`, `ký tên`, `tỷ`, `hy vọng`, `quy định`, but `bị`, `chị`, `đi`, `tỉnh`.
- Capitals only at the start of a sentence and in proper names. Every syllable of a personal or place name is
  capitalised: `Nguyễn Thu Hà`, `Hà Nội`, `Đà Nẵng`. Languages and nationalities: `tiếng Việt`, `người Nga`, `nước Pháp`.
  Weekdays: `thứ Hai`, `thứ Ba` … `thứ Bảy`, `Chủ nhật`. Months as words: `tháng một` … `tháng mười hai`, `tháng Giêng`
  only in Tết contexts. In sentences, dates and months are best written with digits: `ngày 2 tháng 9`.
- Numbers: the dot groups thousands and the comma marks decimals: `50.000 đồng`, `1,5 cân`, `2,5%`. Times: `7 giờ 30`,
  `7 giờ rưỡi`, `8 giờ kém 15`. Money: `đồng` (`nghìn đồng`, `triệu đồng`). Use **nghìn**, never the Southern `ngàn`.
- Loanwords: use the settled Vietnamese form (`cà phê`, `ô tô`, `ti vi`, `sô cô la`, `xà phòng`, `ga`). Words that Vietnamese
  media normally write in their original spelling stay that way, lowercase: `internet`, `email`, `video`, `pizza`, `piano`, `taxi`.
- **Northern vocabulary** in all main texts. Southern words are taught only in u50 and may be added to "alt" of a sentence
  when they are a common, correct alternative.

  | use (North) | not (South) | | use (North) | not (South) |
  |---|---|---|---|---|
  | bố, mẹ | ba, má | | quả (táo) | trái |
  | nghìn | ngàn | | ô tô | xe hơi |
  | cốc | ly | | bát | chén |
  | thìa | muỗng | | dứa | thơm |
  | lợn | heo | | ngô | bắp |
  | vừng | mè | | ốm (ill) | bệnh |
  | béo | mập | | ngã | té |
  | mũ | nón (for a hat) | | áo phông | áo thun |
  | vâng | dạ (both fine; vâng is the default) | | thế, thế nào | vậy, sao |
  | nhé | nha | | đón (pick up) | rước |
  | tầng một = ground floor | | | xe buýt | |

### 1.2 Fields of a word

- **"w"**: the word as written, lowercase unless a proper name. No article, no classifier: `mèo`, `áo`, `bàn`, `táo`.
  A multi-syllable word or a set phrase is one entry: `bánh mì`, `nhà vệ sinh`, `xin lỗi`, `không có gì`, `đầu tắt mặt tối`.
  Optional parts go in brackets, like the Spanish `(con)`: `cảm ơn (anh/chị)`, `nhờ (ai) làm gì`.
  - Exception: where the "classifier" syllable is part of the word itself, keep it: `con trai` (son), `con gái` (daughter),
    `cái gì` (what), `quả bóng` (ball), `con người` (human being).
- **Dictionary form of a verb** = the bare verb, which never changes: `ăn`, `đi`, `làm việc`, `nghỉ ngơi`. Adjectives are bare too:
  `cao`, `đẹp`, `ngon`. Translation: English `"to eat"` for verbs, `"tall"` for adjectives; Russian infinitive / adjective
  (`"есть"`, `"высокий"`).
- **"g"**: always `""`. Vietnamese has no grammatical gender and no plural forms.
- **"r"**: always `""` (Latin script). **"k"**: always `""`. **"tok"**: always `[]` (we have spaces).
- **"f"**: not needed (words do not inflect). Leave it out.
- **"pic"**: only keys that exist in `tools/pics.py` (or colour keys), and only when the word *is* that thing.
- **Gender pairs** from Spanish (`el vecino, la vecina`) become one Vietnamese word: `hàng xóm`, `giáo viên`, `bác sĩ`.
  Where Vietnamese really has two words, give two entries: `anh trai` / `chị gái`, `em trai` / `em gái`, `ông nội` / `bà nội`,
  `cô giáo` / `thầy giáo`, `chồng` / `vợ`. Use `nam`/`nữ` only where natural (`nhân viên nữ` is rare; do not force it).
- **Particles and grammar words are words too.** The coverage tool checks every syllable of every sentence against
  the syllables of taught words. So `ạ`, `nhé`, `đã`, `đang`, `rồi`, `chưa`, `thì`, `mà`… must be in a chapter's word list
  before they appear in a sentence. Section 2 says which chapter owns which grammar word. Their translations are short
  glosses in brackets: `ạ` → en `["(polite particle to elders)"]`, ru `["(вежливая частица)"]`;
  `đang` → en `["(is doing now)", "-ing"]`, ru `["(действие сейчас)"]`.
- **Pronouns and terms of address** get both senses: `anh` → en `["you (to a man a bit older)", "I (man to someone younger)"]`,
  ru `["ты, вы (мужчине чуть старше)", "я (о себе мужчина младшему)"]`. `em` → en `["you (to someone younger)", "I (to someone older)"]`.
  `bạn` → en `["you (to a friend or peer)", "friend"]`. `cô` → en `["you (to a woman of your parents' age)", "Miss", "aunt", "teacher"]`.

### 1.3 Word ids

- Rule: **Telex spelling of the word, ASCII, syllables joined with `_`, the tone letter at the end of each syllable.**
  `â ê ô` → `aa ee oo`; `ă ơ ư` → `aw ow uw`; `đ` → `dd`; tones: sắc `s`, huyền `f`, hỏi `r`, ngã `x`, nặng `j`; level tone: nothing.
  This keeps `bạn` (friend), `bàn` (table) and `bán` (sell) apart, so two writers who choose the same word make the
  same id, and the checker reports the clash.
- Always make ids with this function (copy it into your script, do not type ids by hand):

```python
import re, unicodedata
TONE = {"̀": "f", "́": "s", "̉": "r", "̃": "x", "̣": "j"}
def vid(text):
    out = []
    for syl in re.split(r"[\s\-/]+", re.sub(r"\([^)]*\)", "", text).lower().replace("đ", "dd")):
        s, tone = "", ""
        for ch in unicodedata.normalize("NFD", syl):
            if ch in TONE: tone = TONE[ch]
            elif ch == "̂": s += s[-1]          # â ê ô -> aa ee oo
            elif ch in "̛̆": s += "w"     # ă ơ ư -> aw ow uw
            elif re.match(r"[a-z0-9]", ch): s += ch
        if s: out.append(s + tone)
    return "_".join(out)
```

- Examples: `xin chào` → `xin_chaof` · `cảm ơn` → `camr_own` · `bánh mì` → `banhs_mif` · `người Nga` → `nguwowif_nga` ·
  `đi bộ` → `ddi_booj` · `khỏe` → `khoer` · `cà phê sữa đá` → `caf_phee_suwax_ddas` · `chúc mừng năm mới` → `chucs_muwngf_nawm_mowis`.
- No articles exist, so nothing to include or drop. Bracketed parts are not part of the id.
- **Homographs** (same spelling, a different word): the plain id goes to the chapter named in the table, the other
  meaning gets `_` + one English word. Pre-assigned:

  | word | plain id (meaning, chapter) | suffixed id (meaning, chapter) |
  |---|---|---|
  | đường | `dduwowngf` road, u5 | `dduwowngf_sugar` sugar, u3 |
  | con | `con` child, u2 | `con_classifier` classifier for animals, u4 |
  | năm | `nawm` five, u4 | `nawm_year` year, u7 |
  | hay | `hay` or, u3 | `hay_often` often, u7 · `hay_interesting` good/interesting, u8 |
  | đi | `ddi` to go, u6 | `ddi_imperative` final "đi!", u12 |
  | bằng | `bawngf` by (transport), u6 | `bawngf_equal` as … as, u15 |
  | mất | `maats` to take (time), u19 | `maats_lose` to lose, u28 |
  | chín | `chins` nine, u4 | `chins_ripe` ripe / cooked through, u12 |
  | đá | `ddas` ice, u3 | `ddas_kick` to kick, u19 |
  | đông | `ddoong` crowded, u5 | `ddoong_east` east, u15 |

  For any other homograph you meet: if the other meaning is basic (A1–A2) and you are writing B1+, use the suffix.
- Countries: always as a phrase, never bare: `nước Anh`, `người Anh`, `tiếng Anh` (bare `anh` is the pronoun).

### 1.4 Form of address and translation register

Vietnamese has no neutral "you". People call each other by kinship terms chosen by age, sex and closeness.
House rules so all chapters sound alike:

- **The pet** (who = "pet") is a young adult of unspecified sex. It says **`tôi`** to strangers, staff and older people,
  **`mình`** to friends. It addresses a local by age: a man about its age or a bit older `anh`, a woman `chị`,
  a much younger person `em`, people of its parents' age `cô` / `chú`, older still `bác`, elderly people `ông` / `bà`;
  to elders it adds **`ạ`** and answers **`vâng`** / **`dạ`**.
- **Locals** address the pet as **`bạn`** (shops, cafés, peers). Older locals may say `cháu`; staff in hotels and banks say
  `anh/chị` or `quý khách`. Pick one per dialog and keep it.
- Within the same dialog the same pair of pronouns is used all the way through (`anh – em`, `tôi – chị`…).
- `tao – mày` is never used in texts; it is only named in u42/u50 notes. `nó` only for children, animals and things.
- Translations: register follows the relationship. Strangers, staff, `anh/chị/ông/bà/cô/chú` in service → Russian **«вы»**.
  Friends, family, peers (`bạn`, `mình`, `cậu – tớ`), parent to child → **«ты»**. English "you" in both.
- Drop pronouns in translations when Russian/English would, and add them when Vietnamese leaves them out
  (`Đi đâu đấy?` → "Where are you off to?", «Куда идёшь?»).
- **Switching**: formal letters and emails (u38, u42, u48) use `tôi`/`chúng tôi` and `quý công ty`, `ông/bà`; casual friend
  talk (u22, u42, u45, u50) uses `tớ – cậu` (Hanoi youth) or `mình – bạn`.

### 1.5 Punctuation and quotes

- Latin punctuation as in English: `. , ? ! : ;`, no space before `? ! :`. No inverted `¿ ¡`.
- Quotes in Vietnamese text: **“…”** (curly double). Inside: ‘…’. In reading texts, speech after a colon:
  `Bà nói: “Ăn đi cháu!”`. Russian translations use «…», English “…” or "…" as in the Spanish files.
- Ellipsis: `...` (three dots), as in the Spanish files. Dashes in Vietnamese text: avoid; use a comma or colon.
- Russian: en dash «–» only, never «—». Check before saving.
- Question particles end the sentence with `?`: `Anh có khỏe không?`, `Bạn là người Nga à?`.

### 1.6 Names and places

Full names are family name – middle name – given name: `Nguyễn Thị Lan`, `Trần Văn Minh`. People are called by the
**given name** (the last syllable) with a kinship term: `chị Lan`, `anh Minh`, `cô Hoa`, `bác Hùng`, `em Huy`.
Family names to use: Nguyễn, Trần, Lê, Phạm, Hoàng, Vũ, Đặng, Bùi, Đỗ, Ngô. Middle names: Thị (f), Văn (m), Minh, Thu, Đức, Ngọc.

- **Women (20)**: Lan, Hoa, Mai, Hà, Linh, Trang, Hương, Thảo, Ngọc, Huyền, Phương, Thu, Hằng, Yến, Nhung, Quỳnh, Hạnh, Loan, Vân, Thủy.
- **Men (20)**: Nam, Minh, Hùng, Tuấn, Dũng, Hải, Long, Quân, Sơn, Đạt, Huy, Khoa, Tùng, Thắng, Bình, Phong, Khánh, Hoàng, Trung, Kiên.
- **Places (20)**: Hà Nội, Hải Phòng, Hạ Long, Ninh Bình, Sa Pa, Lào Cai, Bắc Ninh, Nam Định, Thanh Hóa, Vinh, Huế, Đà Nẵng,
  Hội An, Quy Nhơn, Nha Trang, Đà Lạt, Buôn Ma Thuột, Thành phố Hồ Chí Minh (`Sài Gòn` in casual talk), Cần Thơ, Phú Quốc.
- Hanoi spots: Hồ Gươm, Hồ Tây, phố cổ, phố Hàng Bạc, chợ Đồng Xuân, Văn Miếu, cầu Long Biên. Abroad: nước Nga, Mát-xcơ-va,
  nước Anh, nước Mỹ, nước Pháp, nước Đức, Nhật Bản, Hàn Quốc, Trung Quốc, nước Úc, Tây Ban Nha.
- Do not invent other names. Vary them, so that one chapter does not repeat the cast of the chapter before.
- These names are meant to be registered in `tools/known/vi.json` by the course lead. Do not edit that file yourself.
- Avoid names that are also basic words in the same sentence (`Mai` next to `ngày mai`).

### 1.7 Culture swap

Spanish chapters are full of Spain. Move every scene to Vietnam (or to a Russian/English speaker living there):
tortilla → phở / bún chả / bánh mì / nem; churros → bánh cuốn, xôi; siesta → giấc ngủ trưa; Día de los Inocentes → Ngày Cá tháng Tư;
Reyes Magos / Navidad → Tết Nguyên đán, Tết Trung thu, lì xì; plaza → hồ, chợ, vỉa hè; metro → xe buýt, xe máy, xe ôm;
euros → đồng; flamenco → quan họ, ca trù, múa rối nước; voseo/leísmo → Vietnamese dialects. No brand names (say
`gọi xe qua ứng dụng`, `quán cà phê`, `siêu thị`); no real living people. Politics (u44) stays generic and neutral: a fictional
town, a residents' meeting (`tổ dân phố`), a student union election. No real parties or politicians.

### 1.8 What Spanish has that Vietnamese does not, and what to add instead

| Spanish | Vietnamese treatment |
|---|---|
| articles el/la/un | none; classifiers (`con`, `cái`, `quả`, `chiếc`…) with numbers and demonstratives (u4, u11) |
| gender, agreement | none; replaced by kinship pronouns chosen by age and sex (u1, u42) |
| ser / estar | `là` + noun (u1); adjectives are predicates without a verb (u2); `ở` for location (u5) |
| conjugation, tenses | no inflection; time words + aspect markers `đã`, `đang`, `sẽ`, `sắp`, `rồi`, `chưa`, `vừa`, `mới`, `từng` |
| plural -s | `các`, `những`, or nothing (u4) |
| pretérito / imperfecto | `đã`, `rồi`, `xong`, `hồi`, `trước đây`, `từng` (u10, u14, u16, u17, u21) |
| imperative | `hãy`, `đừng`, final `đi`, `nhé` (u12) |
| subjunctive (wishes, doubt, advice) | modal words: `nên`, `phải`, `mong`, `hy vọng`, `có lẽ`, `liệu`, `giá mà` (u13, u27, u31, u37, u38) |
| conditional / si-clauses | `nếu … thì`, `giá mà`, `lẽ ra`, `miễn là`, `trừ khi` (u24, u37, u48) |
| passive ser + participle | `được` (good for the subject) / `bị` (bad), formal `bởi`/`do` (u13, u24, u33, u44) |
| reflexive se | `tự`, `bản thân`, `nhau` (u22, u40) |
| relative que | noun + (`mà`) + clause (u27) |
| object pronouns | the same pronouns after the verb; often dropped |

Vietnamese-specific things the course must add: **tones** (every chapter, through spelling and notes in u1–u3),
**classifiers**, **kinship address**, **sentence-final particles** (`ạ, à, nhé, nhỉ, chứ, mà, đấy, cơ, đi`), **bị/được**,
**directional and result complements** (`ra, vào, lên, xuống, xong, hết, được, nổi`), **topic–comment `thì`**,
**reduplicatives** (`xinh xinh`, `nhẹ nhàng`), **Sino-Vietnamese word building** (`-học`, `nhà -`, `sự`, `việc`, `-hóa`),
**four-syllable idioms**.

---

## 2. Grammar plan (u1–u50)

Format: chapter – theme – place. Then two topics: `id` – English title – what it covers.
**Owns:** the grammar/function words this chapter must list in its "words" (in the section where the grammar sits).
Words owned by an earlier chapter must not be listed again; words owned by a later chapter must not be used yet
(in grammar examples and drills a later word may appear only if unavoidable; never in sentences, dialogs or reading).
Content vocabulary follows the Spanish chapter and `sections.json`.

### A1

**u1** – greetings, names, polite words – cafe
- `vi_pronouns_address` – Who is "you"? Pronouns and polite address – tôi; anh/chị/em/bạn/ông/bà/cô/chú as "you" by age and sex; `chào` + term (+ `ạ`); anh ấy, chị ấy; chúng tôi vs chúng ta, các bạn.
- `vi_la_identity` – là: "to be" with nouns – X là Y; Tên tôi là … / Tôi tên là …; không phải (là); người/tiếng + country; `nước nào?`; `Còn bạn?`.
- Owns: chào, xin chào, tạm biệt, cảm ơn, không có gì, xin lỗi, vâng, dạ, không, ạ, tôi, mình, bạn, anh, chị, em, ông, bà, cô, chú, anh ấy, chị ấy, chúng tôi, chúng ta, các bạn, là, không phải, tên, gì, ai, nào, đâu, còn, và, nhưng, rất, khỏe, cũng, người, tiếng, nước.

**u2** – people and family, "this is…" – home
- `vi_possession_cua` – This is my…: đây là, possession – đây là / kia là / đó là; noun + owner (`mẹ tôi`, `nhà anh ấy`); `của` for emphasis and things (`sách của tôi`); `của ai?`.
- `vi_adjective_predicate` – Adjectives need no "to be" – `Cô ấy cao.` (never `là cao`); rất + adj, adj + lắm, quá, hơi; không + adj, không … lắm.
- Owns: đây, kia, đó, này, của, có (to have; also "yes"), à, nhà, phòng, lắm, quá, hơi.

**u3** – food and drink, ordering – bakery
- `vi_co_khong_questions` – Yes/no questions: có … không? – `(có) + verb/adj + không?`; answers `có / không / vâng`; `phải không?`; choice questions with `hay` (`Trà hay cà phê?`).
- `vi_muon_cho_order` – Ordering: muốn, cho tôi – muốn + verb/noun; `Cho tôi + item`; `lấy` (I'll take); `Anh/chị muốn uống gì?`; `bao nhiêu?` for the bill.
- Owns: muốn, cho, lấy, ăn, uống, hay (or), một, bao nhiêu, đá (`ddas`, ice), đường (`dduwowngf_sugar`).

**u4** – numbers 1–20, prices, buying – market
- `vi_numbers_prices` – Numbers and prices – một…mười; mười một, mười lăm (lăm after ten), hai mươi, hai mươi mốt, hai mươi tư; trăm, nghìn; `Bao nhiêu tiền?`; `năm mươi nghìn (đồng)`; `mấy` for small numbers.
- `vi_classifiers_basic` – Counting things: classifiers – number + classifier + noun (`hai quả cam`, `ba con gà`, `một cái bánh`, `một chiếc áo`, `một quyển sách`); measures `cân`, `gói`, `chai`, `nải`; `mấy quả?`; plural `các`/`những`; no classifier for things in general (`Tôi thích cam.`).
- Owns: hai … mười, mươi, mốt, lăm, tư, trăm, nghìn, đồng, tiền, giá, mấy, con (`con_classifier`), cái, quả, chiếc, quyển, cân, các, những, mua, bán, đắt, rẻ, năm (`nawm`, five), chín (`chins`, nine).

**u5** – in town, where is…, places – post
- `vi_o_location` – Where? ở and position words – ở = to be at / to live; X ở đâu?; trên, dưới, trong, ngoài, (bên) cạnh, trước, sau, giữa, gần, xa, bên trái, bên phải.
- `vi_co_existential` – There is: có – `Gần đây có ngân hàng không?`; có (something new) vs ở (a thing we know about); `không có`.
- Owns: ở, mới (new), cũ, trên, dưới, trong, ngoài, cạnh, bên cạnh, trước, sau, giữa, gần, xa, bên trái, bên phải (as phrases: bare `phải` = "must" belongs to u13), đường (`dduwowngf`, road), phố, đông (`ddoong`, crowded).

**u6** – travel and transport, tickets – station
- `vi_motion_bang` – Going places: đi, đến, về + bằng – motion verbs take the place directly (`đi Huế`, `về nhà`, `lên tàu`, `xuống xe`); `đi bằng + vehicle`, `đi bộ`; đi + verb of purpose (`đi mua vé`); từ … đến ….
- `vi_se_sap_future` – Will and about to: sẽ, sắp – sẽ + verb; sắp + verb (+ rồi); time word first (`Ngày mai tôi sẽ đi Đà Nẵng.`).
- Owns: đi (`ddi`), đến, về, lên, xuống, ra, vào, bằng (`bawngf`), từ, sẽ, sắp, hôm nay, ngày mai.

**u7** – days, time, daily routine – school
- `vi_telling_time` – What time is it? – mấy giờ?; X giờ (Y phút); rưỡi; kém; lúc + time; vào + day; time words go from small to big: `7 giờ sáng thứ Hai` (hour, part of day, day); the time phrase stands at the start or the end of the sentence.
- `vi_frequency_adverbs` – How often – luôn luôn, thường, hay (`hay_often`), thỉnh thoảng, ít khi, không bao giờ before the verb; mỗi ngày / hằng ngày at the start or end.
- Owns: giờ, phút, rưỡi, kém (to/less), lúc, mỗi, hằng ngày, ngày, tuần, năm (`nawm_year`), thứ Hai … Chủ nhật, hôm qua, sáng, trưa, chiều, tối, đêm, luôn luôn, thường, thỉnh thoảng, ít khi, không bao giờ.

**u8** – likes, hobbies, free time – park
- `vi_thich_cung` – I like it: thích, yêu, ghét – + noun or verb; `không thích … lắm`; cũng (also) and đều (all, both) before the verb; tại sao? – vì …; hay (`hay_interesting`) = good, interesting.
- `vi_biet_ability` – I can: biết and được – biết + verb (know how: `biết bơi`); verb + được / không + verb + được (can, possible); `chơi` + game/sport, `chơi` + instrument with `đàn`.
- Owns: thích, yêu, ghét, tại sao, vì, đều, với, biết, được, chơi.

**u9** – clothes, colours, weather – shop
- `vi_noun_adjective_order` – Red shirt = áo đỏ: modifiers follow the noun – noun + adjective + owner (`áo len mới của tôi`); `màu` + colour; `màu gì?`; xanh (blue or green) → xanh da trời / xanh lá cây.
- `vi_weather_dang` – It's raining now: trời and đang – trời + adj/verb (`trời nóng`, `trời mưa`); đang + verb for now; `thế nào?`.
- Owns: màu, đỏ, xanh, trắng, đen, vàng (and other colours of the Spanish chapter), trời, mưa, nắng, đang, thế nào, mặc, đội.

**u10** – at the hotel, requests, help – hotel
- `vi_co_the_requests` – Could you…? Polite requests – (anh/chị) có thể + verb + (giúp tôi) + được không?; làm ơn; giúp; xin + verb; ending with `ạ`.
- `vi_da_roi_chua` – Done yet? đã, rồi, chưa – đã + verb (done, past); verb + rồi; (đã) … chưa? – Rồi / Chưa; chưa (not yet) vs không (not).
- Owns: có thể, làm ơn, giúp, xin, đã, rồi, chưa.

### A2

**u11** – shopping and clothes – shop
- `vi_demonstratives_classifier` – This one, that one – (cái/chiếc) + noun + này/kia/đó/ấy; `cái này`, `cái kia` alone; `cái nào?`; `số` / `cỡ` for size.
- `vi_vua_vua` – Both cheap and nice: vừa … vừa – vừa + adj + vừa + adj; `vừa` = to fit (`vừa quá`, `không vừa`); `rộng/chật quá`.
- Owns: ấy (that, the one mentioned), vừa, thử, cỡ.

**u12** – cooking and recipes – market
- `vi_imperatives_di_nhe` – Do it! Commands and softeners – verb + đi (`ddi_imperative`); hãy + verb; đừng + verb; … nhé (friendly, "ok?"); `nào` (`Ăn nào!`).
- `vi_sequence_truoc_sau` – First, then, finally – đầu tiên / trước tiên, sau đó, rồi, trước khi + verb, sau khi + verb, cuối cùng.
- Owns: đi (`ddi_imperative`), hãy, đừng, nhé, đầu tiên, sau đó, trước khi, sau khi, cuối cùng, chín (`chins_ripe`).

**u13** – body and health, at the doctor – pharmacy
- `vi_bi_adversity` – Something bad happened: bị – bị + illness/trouble (`bị ốm`, `bị cảm`, `bị sốt`, `bị ngã`); đau + body part (`đau đầu`); `Anh bị sao thế?`.
- `vi_nen_phai_can` – Advice: nên, phải, cần – nên / không nên + verb; phải (must); cần (need); `Anh nên nghỉ ngơi.`, `Chị không nên uống cà phê.`
- Owns: bị, đau, nên, phải (must), cần, sao (`Bị sao thế?`), thế (final "then/so").

**u14** – holidays and travel plans – station
- `vi_experience_bao_gio` – Have you ever…? – (đã) bao giờ + verb + chưa?; chưa bao giờ; (đã) từng; `lần` (`hai lần rồi`).
- `vi_bao_gio_when` – When? Position decides the tense – bao giờ / khi nào at the start = future (`Bao giờ anh đi?`), at the end = past (`Anh đến bao giờ?`).
- Owns: bao giờ, khi nào, từng, lần.

**u15** – my town, directions, services – post
- `vi_comparatives_hon_bang` – Bigger than, as big as – adj + hơn + B; (adj +) bằng (`bawngf_equal`); như / giống (như); không … bằng; hơn nhiều, hơn một chút.
- `vi_distance_cach` – How far? cách – A cách B + distance; bao xa?; rẽ trái/phải, đi thẳng, qua, theo (along); `Đến ngã tư, rẽ trái.` (no `thì` yet – u24).
- Owns: hơn, bằng (`bawngf_equal`), như, giống, cách, bao xa, rẽ, thẳng, qua, đông (`ddoong_east`).

**u16** – last weekend, what happened – home
- `vi_xong_het_completion` – Finished and all gone: xong, hết – verb + xong (rồi); verb + hết; telling a past day with time words, `đã` optional once time is clear.
- `vi_thay_feelings` – How did you find it? thấy – thấy / cảm thấy + adj (`Tôi thấy mệt.`); `Anh thấy phim thế nào?`; vui, chán, mệt, thú vị.
- Owns: xong, hết, thấy, cảm thấy.

**u17** – jobs and work – school
- `vi_cho_benefactive` – Working for, doing for: cho – làm (cho/ở) + company; làm + job / là + job; verb + cho + person (`gửi cho`, `mua cho`, `nấu cho`); `Anh làm nghề gì?`.
- `vi_van_nua_change` – Still and no longer – vẫn (còn) + verb; không … nữa; trước đây / ngày xưa … bây giờ.
- Owns: nghề, vẫn, nữa, trước đây, ngày xưa, bây giờ.

**u18** – weather and seasons, nature – park
- `vi_superlative_nhat` – The best: nhất – adj + nhất; … nhất trong …; nhất là (especially).
- `vi_cang_ngay_cang` – Getting colder: change over time – càng ngày càng / ngày càng + adj; dần dần; bắt đầu + verb/adj (`Trời bắt đầu lạnh.`).
- Owns: nhất, càng ngày càng, ngày càng, dần dần, bắt đầu.

**u19** – sport and hobbies – park
- `vi_manner_after_verb` – How well: manner after the verb – verb (+ object) + adj: `chạy nhanh`, `đá bóng giỏi`, `nói tiếng Việt chậm`; `giỏi` (good at) vs `tốt` (good); `chơi rất hay`.
- `vi_duration_mat_duoc` – How long – mất + time (it takes); đã + verb + được + time + rồi (so far); trong + time; bao lâu?; một tuần mấy lần?
- Owns: giỏi, mất (`maats`, to take time), bao lâu, đá (`ddas_kick`).

**u20** – plans, invitations, the future – hotel
- `vi_dinh_intentions` – What are you planning? – định + verb, dự định, kế hoạch; chắc (là) (probably); `Cuối tuần này anh định làm gì?`.
- `vi_invitations_moi_ru` – Inviting, accepting, refusing – mời (formal; also "please have…"), rủ (ask a friend along); `Đi … không?`; accept `Ừ / Được thôi / Hay đấy`; refuse `Tiếc quá, …`, `Hẹn lần sau nhé`.
- Owns: định, dự định, kế hoạch, chắc, mời, rủ, ừ, thôi.

### B1

**u21** – life experiences and memories – home
- `vi_hoi_khi_past` – When I was little: hồi, khi, lúc – hồi/khi/lúc + clause; `hồi nhỏ`, `khi còn bé`; còn = still (`còn nhỏ`); `lúc đó`, `hồi ấy`.
- `vi_vua_moi_recent` – Just happened: vừa, mới – vừa / mới / vừa mới + verb; `mới` = new vs `mới` = just; `mới … thôi`.
- Owns: hồi, khi. (`mới` = new is a u5 word, `vừa` a u11 word: their "just" use gets no new entry.)

**u22** – feelings and relationships – cafe
- `vi_nhau_reciprocal` – Each other: nhau – verb + nhau (`yêu nhau`, `giúp nhau`), với nhau, lẫn nhau.
- `vi_final_particles` – How it sounds: final particles – nhỉ (looking for agreement), chứ (surely), mà (insisting, "but I told you"), đấy (pointing out), hả (surprised question), cơ (Northern emphasis).
- Owns: nhau, lẫn nhau, nhỉ, chứ, mà, đấy, hả, cơ.

**u23** – studies and learning – school
- `vi_de_purpose` – In order to: để – để + verb; để + person + verb (so that); `để làm gì?`.
- `vi_cang_cang` – The more…, the more…: càng … càng – càng + verb/adj, càng + adj; with two subjects (`Anh càng nói, tôi càng không hiểu.`).
- Owns: để.

**u24** – working life, a job interview – post
- `vi_neu_thi` – If…, then…: nếu … thì – nếu … thì …; nếu không (otherwise); thì after a topic (`Còn lương thì sao?`).
- `vi_duoc_passive` – I was hired: được – được + (agent) + verb (good for the subject): `được nhận`, `được tăng lương`, `được sếp khen`; contrast with bị (u13).
- Owns: nếu, thì.

**u25** – media, news, the internet – museum
- `vi_reported_speech` – She said that…: reported speech – nói rằng / là, bảo, hỏi (xem) … có … không, nghe nói, theo + source; no tense shift.
- `vi_question_word_indefinites` – Everyone, everything: ai cũng, gì cũng – question word + cũng (`ai cũng`, `gì cũng`, `đâu cũng`, `lúc nào cũng`); `không … gì cả`, `không ai`.
- Owns: rằng, bảo, nghe nói, theo, cả.

**u26** – environment and the city – park
- `vi_khong_nhung_ma_con` – Not only… but also – không những / không chỉ … mà còn …; ngoài … ra, … còn ….
- `vi_prohibition_rules` – Not allowed: rules and signs – không được + verb, cấm + verb, nghiêm cấm (signs), xin đừng, `Không được vứt rác.`
- Owns: không những, không chỉ, mà còn, ngoài ra (`ngoaif_ra`, also covers `ngoài … ra`), cấm, nghiêm cấm.

**u27** – traditions, festivals, culture – market
- `vi_chuc_wishes` – Wishing: chúc – chúc + person + wish; chúc mừng (năm mới, sinh nhật); mong, hy vọng; Tết greetings as set phrases (`an khang thịnh vượng`).
- `vi_relative_ma` – The dish that grandma makes: relative clauses – noun + (mà) + clause (`món (mà) bà tôi nấu`); nơi/lúc + clause; no relative pronoun to translate.
- Owns: chúc, chúc mừng, mong, hy vọng.

**u28** – travel problems and complaints – station
- `vi_mat_loss` – Lost it! mất – mất (`maats_lose`) as a verb; bị mất; verb + mất (`quên mất`, `hỏng mất rồi`); `mất rồi!`.
- `vi_tuy_nhung` – Although…: tuy … nhưng – tuy + clause, nhưng + clause; nhưng mà; tuy vậy.
- Owns: mất (`maats_lose`), tuy, hỏng.

**u29** – health and lifestyle – pharmacy
- `vi_potential_noi` – Can't manage it: nổi and potential được – verb + nổi (strength/endurance: `không chịu nổi`, `không bỏ nổi`); không + verb + được vs verb + không được; `bỏ được thuốc lá`.
- `vi_chi_thoi` – Only: chỉ … thôi – chỉ + verb … thôi; chỉ có; mỗi … thôi (only, colloquial).
- Owns: nổi, chỉ.

**u30** – stories, films and books – museum
- `vi_directional_complements` – Ran out, stood up: direction after verbs – verb + ra / vào / lên / xuống / về / đi / lại / qua (`chạy ra`, `đứng lên`, `nhớ lại`, `nghĩ ra`).
- `vi_narrative_connectors` – And then suddenly…: telling a story – bỗng (nhiên), thế là, hóa ra, mãi (đến) … mới, đúng lúc đó.
- Owns: bỗng nhiên, thế là, hóa ra, mãi, lại (again / back).

### B2

**u31** – opinions and debate – cafe
- `vi_opinion_frames` – In my view – theo tôi, tôi cho rằng, tôi nghĩ là, về phần tôi, riêng tôi thì; (không) đồng ý với; `Tôi không nghĩ là …`.
- `vi_hedging_modality` – Probably, apparently – có lẽ, chắc (là), hình như, có vẻ, e (là), hẳn (là), chắc chắn: degrees of certainty and where they go.
- Owns: cho rằng, đồng ý, có lẽ, hình như, có vẻ, e là, hẳn.

**u32** – society and change – school
- `vi_nominalizers_su_viec` – Turning verbs into nouns: sự, việc, cuộc – sự + abstract (`sự thay đổi`), việc + activity (`việc học`), cuộc + event (`cuộc sống`, `cuộc họp`).
- `vi_tro_nen_hoa` – Becoming: trở nên, trở thành, -hóa – trở nên + adj; trở thành + noun; -hóa (`đô thị hóa`, `hiện đại hóa`).
- Owns: sự, việc, cuộc, trở nên, trở thành.

**u33** – science and technology – museum
- `vi_passive_formal` – Was invented by: formal passive – được/bị + verb + bởi + agent; do + agent + verb (`do … thực hiện`); written style.
- `vi_sino_word_building` – Building words: Sino-Vietnamese parts – nhà + field (`nhà khoa học`), -học, -viên, -gia, -giả, máy + verb, tự + (`tự động`), siêu-, đa-.
- Owns: bởi, do.

**u34** – money, economy, consumption – shop
- `vi_large_numbers_percent` – Millions and per cent – triệu, tỷ, phần trăm, gấp đôi/ba, tăng/giảm + amount, khoảng, gần, hơn (over); decimal comma.
- `vi_cause_effect` – So, therefore: cause and effect – vì vậy, do đó, cho nên, (do) … nên, dẫn đến, khiến (+ person/thing + verb).
- Owns: triệu, tỷ, phần trăm, gấp, vì vậy, do đó, cho nên, khiến.

**u35** – law, rules, rights – post
- `vi_causative_bat_cho` – Make someone, let someone – bắt + person + verb (force), cho / cho phép + person + verb (allow), để + person + verb (let), buộc, yêu cầu … phải.
- `vi_rights_obligations` – May, must, have the right – có quyền, có nghĩa vụ, được phép, không được phép, bắt buộc (phải), cần phải.
- Owns: bắt, cho phép, buộc, yêu cầu, quyền, nghĩa vụ, được phép, bắt buộc.

**u36** – arts and literature – museum
- `vi_reduplicatives` – Reddish, gently: reduplicative words – từ láy: softening (`đo đỏ`, `xinh xinh`), vivid description (`lung linh`, `lấp lánh`, `nhẹ nhàng`); how they are built.
- `vi_nhu_the_as_if` – As if – như thể, cứ như (là), tựa như, giống như … vậy.
- Owns: như thể, tựa như.

**u37** – history and memory – museum
- `vi_temporal_ke_tu` – Since, until, during – kể từ (khi), cho đến khi, (trong) suốt, từ đó (trở đi), vào thế kỷ …
- `vi_counterfactual_past` – If only, should have – nếu … thì đã …; giá mà / giá như; lẽ ra / đáng lẽ (… đã).
- Owns: kể từ, cho đến khi, suốt, thế kỷ, giá mà, giá như, lẽ ra, đáng lẽ.

**u38** – work: meetings, emails, negotiation – hotel
- `vi_email_formulas` – Dear Sir or Madam: formal letters – Kính gửi, Thưa, quý + noun (`quý công ty`, `quý khách`), trân trọng, đính kèm, phản hồi, xin trân trọng cảm ơn.
- `vi_tentative_requests` – Would it be possible…? – liệu … có … không?; phiền + person + verb; vui lòng; xin phép; `không biết … có … được không ạ`.
- Owns: kính gửi, thưa, quý, trân trọng, liệu, phiền, vui lòng, xin phép.

**u39** – global issues, climate, migration – station
- `vi_concession_mac_du` – Even though – mặc dù / dù / dẫu … nhưng/vẫn …; tuy nhiên; mặc dù vậy; dù sao (đi nữa).
- `vi_formal_prepositions` – Regarding, in order to: formal linking – đối với, về (vấn đề), nhằm (mục đích), trước (tình trạng), liên quan đến, trong bối cảnh.
- Owns: mặc dù, dù, tuy nhiên, đối với, nhằm, liên quan.

**u40** – mind and wellbeing – pharmacy
- `vi_tu_ban_than` – By myself, oneself – tự + verb, tự mình, bản thân, chính mình (`tự trách mình`, `chăm sóc bản thân`).
- `vi_cu_persist` – Just keep going: cứ – cứ + verb (keep on / go ahead), cứ … là … (every time), vẫn cứ.
- Owns: tự, bản thân, chính mình, cứ.

### C1

**u41** – idioms and figurative speech – cafe
- `vi_four_syllable_idioms` – Four-syllable idioms – thành ngữ with parallel halves (`đầu tắt mặt tối`, `ăn cháo đá bát`, `nước đổ đầu vịt`); never changed; used as predicate or adverb; tục ngữ (proverbs).
- `vi_fixed_similes` – Slow as a tortoise: set similes – adj + như + image: `chậm như rùa`, `khỏe như voi`, `rẻ như cho`, `nhanh như chớp`, `đẹp như tranh`.
- Owns: thành ngữ, tục ngữ.

**u42** – register: formal and casual, politeness – hotel
- `vi_address_system_advanced` – Choosing who you are: the address system – shifting self-reference (tôi, em, con, cháu); quý khách, ông/bà in service; chúng tôi for a company; tớ – cậu; tao – mày (recognise, never use).
- `vi_politeness_particles` – Softening and respect – ạ, dạ, vâng, thưa + term, nhé vs nhá, đi mà (pleading), một chút / chút xíu as softeners.
- Owns: tớ, cậu, nhá, chút xíu.

**u43** – academic language, arguing a point – school
- `vi_academic_connectors` – Firstly, moreover, in short – thứ nhất … thứ hai, hơn nữa, ngoài ra, mặt khác, nói cách khác, tóm lại, như vậy, do vậy.
- `vi_formal_lexical_pairs` – Everyday word vs formal word – giúp / hỗ trợ, xem / xem xét, cần / cần thiết, chết / tử vong, hỏi / chất vấn; set phrases `đóng vai trò`, `có tác dụng`.
- Owns: hơn nữa, mặt khác, nói cách khác, tóm lại, do vậy (ngoài ra is u26's).

**u44** – politics and public life – post
- `vi_bi_duoc_stance` – Framing: bị, được or nothing – the same event told with bị / được / no marker (`bị bắt`, `được bầu`, `bị cáo buộc`, `bị cho là`): who the writer sides with.
- `vi_emphasis_chinh_ngay_ca` – It was he himself: emphasis – chính (… là), ngay cả … cũng, đến cả, thậm chí.
- Owns: chính, ngay cả, thậm chí.

**u45** – humour, irony, wordplay – cafe
- `vi_rhetorical_negation` – As if! Rhetorical denial – có … đâu, đâu có, làm gì có, chẳng lẽ, sao lại, … chứ gì; ironic praise.
- `vi_noi_lai_wordplay` – Playing with tones: nói lái and puns – nói lái (swapping rhymes/tones of two syllables), tone-based puns, tongue twisters.
- Owns: chẳng lẽ, làm gì có, nói lái.

**u46** – philosophy and values – museum
- `vi_abstract_noun_prefixes` – Faith, sorrow, kindness: niềm, nỗi, lòng – niềm (good feelings: `niềm tin`), nỗi (painful: `nỗi buồn`), lòng (`lòng tốt`), lẽ (`lẽ sống`), đạo (`đạo đức`), tính (`tính cách`).
- `vi_bat_ke_whatever` – No matter what – bất kể, dù ai / gì / đâu … cũng, cho dù … đi nữa, có … hay không.
- Owns: niềm, nỗi, lòng, bất kể, cho dù.

**u47** – journalism and persuasion – museum
- `vi_reporting_distance` – Allegedly: attribution and distance – cho biết, khẳng định, phủ nhận, thừa nhận, được cho là, theo nguồn tin; who says what.
- `vi_headline_style` – Reading headlines – dropped subjects and particles, Sino-Vietnamese nouns, `vụ`, `lên tiếng`, `tiết lộ`, numbers first.
- Owns: được cho là, vụ.

**u48** – business and negotiation – hotel
- `vi_formal_conditions` – Provided that, unless – miễn là, trừ khi, với điều kiện (là), trong trường hợp, giả sử, một khi … thì.
- `vi_negotiation_softeners` – Making a counter-offer politely – phía chúng tôi / bên anh, e rằng, có lẽ chúng ta nên, hay là, để chúng tôi xem xét thêm.
- Owns: miễn là, trừ khi, giả sử, một khi, phía, e rằng.

**u49** – psychology and human behaviour – pharmacy
- `vi_cause_nuance` – Thanks to or because of – nhờ (good result), tại / tại vì (blame), do (neutral, formal), bởi (vì), vì … mà.
- `vi_negation_nuance` – Not at all: shades of no – không vs chẳng vs chả, không hề, chưa hề, chẳng ai, chẳng bao giờ, đâu (emphatic).
- Owns: nhờ, tại, chẳng, chả, không hề, chưa hề.

**u50** – the language itself: dialects, slang, history – market
- `vi_dialects` – North, Centre, South – sounds (r/d/gi, tr/ch, s/x merge in the North; final consonants and tones in the South), word pairs (bố/ba, thìa/muỗng, lợn/heo), particles (nhé/nha, thế/vậy), pronouns (ổng, bả).
- `vi_sino_nom_history` – Where the words come from – native, Sino-Vietnamese (Hán Việt), French loans (`ga`, `xà phòng`, `bơ`), English loans; chữ Hán → chữ Nôm → chữ Quốc ngữ.
- Owns: nha, vậy (as Southern words), Hán Việt, chữ Nôm, chữ Quốc ngữ.

### Grammar ids at a glance (100, all unique)

u1 vi_pronouns_address, vi_la_identity · u2 vi_possession_cua, vi_adjective_predicate · u3 vi_co_khong_questions, vi_muon_cho_order ·
u4 vi_numbers_prices, vi_classifiers_basic · u5 vi_o_location, vi_co_existential · u6 vi_motion_bang, vi_se_sap_future ·
u7 vi_telling_time, vi_frequency_adverbs · u8 vi_thich_cung, vi_biet_ability · u9 vi_noun_adjective_order, vi_weather_dang ·
u10 vi_co_the_requests, vi_da_roi_chua · u11 vi_demonstratives_classifier, vi_vua_vua · u12 vi_imperatives_di_nhe, vi_sequence_truoc_sau ·
u13 vi_bi_adversity, vi_nen_phai_can · u14 vi_experience_bao_gio, vi_bao_gio_when · u15 vi_comparatives_hon_bang, vi_distance_cach ·
u16 vi_xong_het_completion, vi_thay_feelings · u17 vi_cho_benefactive, vi_van_nua_change · u18 vi_superlative_nhat, vi_cang_ngay_cang ·
u19 vi_manner_after_verb, vi_duration_mat_duoc · u20 vi_dinh_intentions, vi_invitations_moi_ru · u21 vi_hoi_khi_past, vi_vua_moi_recent ·
u22 vi_nhau_reciprocal, vi_final_particles · u23 vi_de_purpose, vi_cang_cang · u24 vi_neu_thi, vi_duoc_passive ·
u25 vi_reported_speech, vi_question_word_indefinites · u26 vi_khong_nhung_ma_con, vi_prohibition_rules · u27 vi_chuc_wishes, vi_relative_ma ·
u28 vi_mat_loss, vi_tuy_nhung · u29 vi_potential_noi, vi_chi_thoi · u30 vi_directional_complements, vi_narrative_connectors ·
u31 vi_opinion_frames, vi_hedging_modality · u32 vi_nominalizers_su_viec, vi_tro_nen_hoa · u33 vi_passive_formal, vi_sino_word_building ·
u34 vi_large_numbers_percent, vi_cause_effect · u35 vi_causative_bat_cho, vi_rights_obligations · u36 vi_reduplicatives, vi_nhu_the_as_if ·
u37 vi_temporal_ke_tu, vi_counterfactual_past · u38 vi_email_formulas, vi_tentative_requests · u39 vi_concession_mac_du, vi_formal_prepositions ·
u40 vi_tu_ban_than, vi_cu_persist · u41 vi_four_syllable_idioms, vi_fixed_similes · u42 vi_address_system_advanced, vi_politeness_particles ·
u43 vi_academic_connectors, vi_formal_lexical_pairs · u44 vi_bi_duoc_stance, vi_emphasis_chinh_ngay_ca · u45 vi_rhetorical_negation, vi_noi_lai_wordplay ·
u46 vi_abstract_noun_prefixes, vi_bat_ke_whatever · u47 vi_reporting_distance, vi_headline_style · u48 vi_formal_conditions, vi_negotiation_softeners ·
u49 vi_cause_nuance, vi_negation_nuance · u50 vi_dialects, vi_sino_nom_history.

### Writing grammar topics

- "title": the English title above; Russian title in the same spirit (`"Прилагательные без «быть»"`).
- "note": 2–5 plain sentences per base; at B2–C1 up to 6. Explain *why* in terms an English/Russian speaker knows.
- "table": Vietnamese in the cells, no English or Russian glosses: `[["hai", "quả", "cam"], ["ba", "con", "gà"]]`,
  `[["đã + verb", "đã ăn"], ["verb + rồi", "ăn rồi"]]`, `[["anh", "anh ấy"], ["chị", "chị ấy"]]`.
- "examples": 3+; "drills": as many as the Spanish chapter (≥ 6), one `___`, 3–4 options. Good Vietnamese drill gaps:
  a particle or aspect marker (`đã / đang / sẽ`), a classifier (`con / quả / cái`), a pronoun choice, `bị / được`,
  `không / chưa`, word order pairs (`áo đỏ / đỏ áo` is not a good option – keep distractors real words).
- "why": one short line, e.g. `{"en": "a cat → con", "ru": "животные → con"}`.

---

## 3. Pitfalls to explain in grammar notes

- **Tones are part of the word.** `ma, má, mà, mả, mã, mạ` are six different words; `bạn` friend, `bàn` table, `bán` sell. Never drop a mark (u1–u3 notes).
- **No "là" before adjectives.** `Tôi mệt`, not `Tôi là mệt`; `là` joins two nouns only (u1, u2). Russian speakers lean on «я – усталый», English speakers on "am".
- **"You" depends on who is talking.** No neutral pronoun; anh/chị/em/cô/chú… are chosen by age and sex, and the speaker's own "I" changes with them (u1, u42). Russian «ты/вы» is not enough.
- **Modifiers follow the noun.** `áo đỏ` (shirt red), `nhà tôi` (house my), `cái áo đỏ này` – the reverse of English and usual Russian order (u2, u9, u11).
- **Classifiers with numbers and "this/that".** `hai con mèo`, `quyển sách này`; not with general statements (`Tôi thích mèo.`) (u4, u11).
- **No tenses, but aspect.** The verb never changes; time words carry tense. Do not put `đã` or `sẽ` in every sentence – it sounds heavy once the time is clear (u6, u10, u16).
- **Chưa vs không.** `Anh ăn cơm chưa?` – `Chưa.` (not yet) vs `Không.` (no, I won't) – a reply `Không` can sound like a refusal (u10).
- **Bao giờ: front = future, end = past.** `Bao giờ chị đi?` (when will you go) vs `Chị đến bao giờ?` (when did you arrive) (u14).
- **Answering yes/no.** Repeat the verb (`Có khỏe không?` – `Khỏe.`) or use `vâng/dạ/có/không`. For negative questions `vâng` agrees with the statement: `Anh không đi à?` – `Vâng.` = "No, I'm not going" (like Russian «Да, не иду», unlike English).
- **Bị is not a neutral passive.** `bị` marks something bad, `được` something good: `bị phạt`, `được khen`; English "was praised/fined" and Russian passive have no such colour (u13, u24, u44).
- **Manner comes after the verb and its object.** `Chị ấy nói tiếng Việt giỏi.`, not `giỏi nói` (u19).
- **Particles carry politeness and mood.** A bare sentence can sound curt: `Cảm ơn ạ.`, `Đi nhé!`. Particles have no word in the translation – they become tone, `ну`, `же`, `ведь`, "…, right?" (u1, u12, u22, u42).
- **One word, many jobs.** `cho` (give, for, let), `được` (get, can, passive-good), `đi` (go, final "come on!"), `mà` (but, that-relative, insisting), `thì` (then, topic marker) – teach each use in its own chapter, never all at once.
- **Motion verbs need no preposition.** `đi Hà Nội`, `về nhà`, `vào phòng` – no "to/в"; `ở` only for being somewhere (u5, u6).
- **Plural is usually unmarked.** `Tôi có hai con` (two children), never `các` after a number; `các/những` only when plurality matters (u4).

---

## 4. Checklist for chapter writers

1. Open `es/uN.json`. Your file `vi/uN.json` has the **same keys** in the same order: id, level, place, title, words, grammar,
   sentences, dialog, reading, sections. Same `id`, `level`, `place` as Spanish; titles natural in en and ru for Vietnam.
2. **Sizes**: number of words and of sentences within **±10 %** of the Spanish chapter; dialog lines and reading lines
   **exactly** the same count; same number of dialog and reading questions; same number of grammar drills or more (≥ 6).
3. **Sections**: the same section keys as Spanish (`uNs1`…), following the topics in `sections.json`. Every word id in
   **exactly one** section; every grammar id in exactly one section (the one where its topic fits); no id in a section that is not in "words".
4. **Ids**: made with `vid()` from 1.3; homographs as in the table; unique across the whole course – never list a word that an earlier chapter
   surely has (section 2 "Owns", plus the basic words of earlier themes). If in doubt, pick a different theme word.
5. **Grammar**: exactly the two topics of section 2 with their ids; examples ≥ 3, drills ≥ 6, each drill one `___`, answer among 3–4 distinct options, en+ru "t" and "why".
6. **Coverage**: every syllable in sentences, dialog and reading is a syllable of a word in this chapter or an earlier one, a number, or a name from 1.6
   (at most one untaught word per sentence, and better none). Owned grammar words must be listed before you use them.
7. **Sentence length** by level as in COURSE_FORMAT (A1 3–9 words, A2 5–10, B1 6–14, B2 8–18, C1 8–22). Count words, not syllables: `bánh mì` is one word. Natural, Northern, full tone marks.
8. **Address**: pronoun choices per 1.4; one pronoun pair per dialog; Russian «вы/ты» to match.
9. **Fields**: `"r": ""`, `"k": ""`, `"g": ""`, `"tok": []`, `"alt": []` unless there is a real alternative (optional `đã`, `của`, `các`; `vâng`/`dạ`), `"pic"` only from `tools/pics.py`.
10. **Russian**: native, not word-for-word; en dash «–» only, never «—»; quotes «…». English: natural, 1–3 variants.
11. **Content**: no brand names, no real living people, no invented names beyond 1.6; Vietnamese setting (1.7); each dialog its own little scene.
12. **Files**: write UTF-8 JSON with `ensure_ascii=False`, `indent` as in the Spanish file, NFC. Touch only your own `vi/uN.json`.
13. **Check**: `python tools/check_course.py vi --unit uN` must show 0 errors (set `PYTHONIOENCODING=utf-8` to print Vietnamese).
