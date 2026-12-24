# Hebrew course plan (`he`)

The course teaches Modern Israeli Hebrew, as it is spoken and written today: no niqqud, right to left.
Every chapter writer reads this plan, `docs/COURSE_FORMAT.md` and the Spanish chapter with the same number
(`app/src/main/assets/course/es/uN.json`). The Spanish chapter gives the **size and shape** (sections, how many
words and sentences, dialog and reading length, how many examples and drills per grammar topic). This plan gives
the **Hebrew choices**: spelling, romanization, word form, ids, grammar topics. When the two disagree, this plan wins.

Files: `app/src/main/assets/course/he/uN.json`, one unit object per file, same keys as the Spanish unit:
`id level place title words grammar sentences dialog reading sections`. `course.json` already exists
(`"tts": "he-IL"`, `"spaces": true`, bases `en`, `ru`). Check with `python tools/check_course.py he --unit uN`.

---

## 1. Conventions

### 1.1 Script and spelling

- Hebrew letters only in `s`, `w`, dialog and reading lines, drills and tables. **No niqqud** (vowel points), no cantillation,
  no Latin letters, no invisible direction marks (RLM/LRM). Digits are allowed (see 1.7).
- Use **full spelling (ktiv male)** following the Academy rules for unpointed text, the way Israeli newspapers and
  signs write it:
  - ו for o/u: שולחן, כולם, תוכנית, מחשב (no vav: ‎*o* in כל, צהריים, אוכל → אוכל has it), צריך.
  - י for i: מילה, דירה, תיק, סיפור; no י for e in most words: ספר, מכתב, ערב.
  - Consonantal v/y in the middle of a word doubled: שוויון, תיירים, מצוין, ציור, עכשיו, הייתה, היינו.
  - Standard forms to use everywhere: הייתה (not היתה), אמא, אבא, מאוד, אפשר, יותר, עכשיו, כן, לא, אני, אנחנו,
    מה, איפה, מתי, למה, כמה, איך, בבקשה, סליחה, תודה, צהריים, ירושלים, שתיים, אישה, איש.
  - Final letters ך ם ן ף ץ at the end of every word (also after a prefix: לחוף, בעיפרון is not final).
- Loan sounds take an apostrophe after the letter: ג' = j (ג'ינס), ז' = zh (ז'קט), צ' = ch (צ'יפס). Use the plain
  ASCII apostrophe `'` (what an Israeli keyboard types), **not** the Hebrew geresh `׳`: the app strips `׳` as
  punctuation, so a learner typing `'` would not match.
- **Never use the maqaf `־`** (U+05BE): the app treats it as a vowel point and deletes it, gluing two words together.
  Write compounds with a space (בית ספר, יום הולדת) or, if a hyphen is unavoidable, the ASCII `-`.
- Prefixes are written joined to the next word, as in all Hebrew writing: הבית, בבית, לבית, מהבית, ובית, שאני,
  כשהוא, וכשהגעתי. A whole word with its prefixes is **one tile**; that is normal and correct.
- Acronyms with gershayim (ת"א, צה"ל, בע"מ, וכו') are avoided before u41; write the full words (תל אביב). From u42
  they may appear, written with the ASCII `"`.

### 1.2 Romanization (`r`)

`r` is required on every word, sentence, dialog line and reading line. It shows the vowels the way a standard
Israeli speaker says the word. Stress is **not** marked. Capitals only for the first letter of a sentence (in sentence
`r`) and for names of people and places.

| Letter | r | Notes |
|---|---|---|
| א, ע | — / `'` | Not written at the start or end of a word (ani, ima, kara). In the middle, where it splits two vowels or follows a consonant, write `'`: sha'a, pa'am, lish'ol, yisra'el, mas'a, ma'adan. |
| ב | b / v | b where pronounced b (bayit, yeled? no: ‎ב as b: bayit, ba), v where v (aviv, khaver, leshabev is not a word: ‎kotev). |
| ג / ג' | g / j | gadol, gan; jins, jirafa |
| ד | d | dag |
| ה | h / — | h when pronounced (lehitra'ot, mahir); final silent ה not written (toda, yalda, kafe) |
| ו | v / o / u | v consonant (vered, tov is t-o-v), o/u vowel (shulkhan, ohev) |
| ז / ז' | z / zh | zman; zhaket |
| ח | kh | khaver, lekhem, ru'akh |
| ט, ת | t | tov, tapu'akh, bat |
| י | y / i / e | yeled, yom; i in tik; ei in beit, ein, eifo |
| כ | k / kh | kelev, kama; lekh, mikhtav, sakin |
| ל, מ, נ | l, m, n | |
| ס | s | sus, sefer |
| פ | p / f | pe, pa'am; sefer is s-f-r → sefer, kaf, telefon |
| צ / צ' | ts / ch | tsarikh, ets, mitsta'er; chips |
| ק | k | kafe, kar |
| ר | r | rotse, ir |
| ש | sh / s | shalom, shana; sameakh is ש = s, yisra'el |

Vowels: `a e i o u`, plus `ei` (beit, eifo, ein) and `ai` (ma'im → mayim, khayim, yafe). No double letters for
dagesh (ima, not imma; kafe; mitkhil). A shva is written as `e` only where it is pronounced in normal speech:
medaber, levakesh, bevakasha, ledaber, but shlomkha, tsrikha, sfarim, ktiva, tmuna, kfar. Prefixes are joined
without a hyphen: babayit, habayit, lehitra'ot, vehayeled, sheani, kshehu. The conjunction ו is `ve` (colloquial
standard), except fixed phrases (u-...) which keep their usual form only if a writer is certain.

Examples:

| Hebrew | r |
|---|---|
| שלום | shalom |
| בוקר טוב | boker tov |
| תודה רבה | toda raba |
| מה שלומך? | ma shlomkha? (to a man) · ma shlomekh? (to a woman) |
| אני רוצה קפה. | Ani rotse kafe. |
| ילדה | yalda |
| שעה | sha'a |
| חבר, חברה | khaver, khavera |
| לשאול | lish'ol |
| ישראל | yisra'el |
| ג'ינס | jins |
| צ'יפס | chips |
| עכשיו | akhshav |
| הייתה | hayta |
| בבית הספר | beveit hasefer |
| להתראות | lehitra'ot |
| יש לי שני אחים. | Yesh li shnei akhim. |

A word whose unpointed spelling has two readings depending on gender (מה שלומך, לך, אותך, שלך) gets both, masculine
first, separated by ` / ` only in **word** `r`: `"r": "shelkha / shelakh"`. In a **sentence** `r` give the reading that
the context fixes (a name, a verb form); if nothing fixes it, read it as masculine.

Sentence `r` has the same words as `s`, in the same order, one romanized word per Hebrew word, the same punctuation:
`"s": "נועה, את רוצה תה?"`, `"r": "No'a, at rotsa te?"`.

### 1.3 What goes into `w`, and `g`

- **Nouns**: singular, **without** the article ה, in ktiv male: `בית`, `עיר`, `שולחן`. `g` = `"m"` or `"f"` for every
  noun. Nouns that exist only in the plural (מים, חיים, פנים, משקפיים, מכנסיים) get `g` = `"pl"`; their grammatical
  gender is mentioned in the note or the dialog, not in `g`. An irregular plural you need is its own word (`אנשים`
  next to `איש`, `נשים` next to `אישה`) with `g` = `"pl"`.
- **People with both forms**: masculine and feminine together, masculine first, `g` = `""`:
  `"w": "תלמיד, תלמידה"`, `"r": "talmid, talmida"`; `"w": "שכן, שכנה"`; `"w": "רופא, רופאה"`; `"w": "מורה, מורה"` is not
  needed – if both genders share the spelling, write it once and give `g` `""`.
  Same for greeting phrases that change with gender: `"w": "ברוך הבא, ברוכה הבאה"`.
- **Adjectives**: masculine singular only (`גדול`, `יפה`, `חדש`), `g` = `""`. The other forms are taught in grammar,
  not listed. Exception: adjectives of nationality and colours in their chapters may be listed as pairs
  (`ישראלי, ישראלית`; `אדום, אדומה`) when the Spanish chapter has a pair there.
- **Verbs**: the **infinitive** with ל is the dictionary form in this course (`לכתוב`, `לדבר`, `להתחיל`, `להתלבש`),
  as in learner dictionaries; Hebrew native dictionaries list the 3rd person masculine past (כתב), but learners look
  words up by the infinitive. `t` is "to write" / «писать». The root and binyan are shown in grammar notes, not in `w`.
  A very frequent form met as a chunk may also be a word of its own when the Spanish chapter has such a chunk
  (`קוראים לי` "my name is", `נעים מאוד`, `בא לי` "I feel like").
- **Pronouns, prepositions with suffixes**: as they are (`אני`, `שלי`, `לי`, `אותו`). Gendered pairs of the same
  spelling (את "you, f." vs את object marker) are two words with different ids (`at`, `et`).
- **Phrases and idioms** (from A2, much more at B2–C1): the whole phrase in `w`, in its usual form.
- `pic`: as in the Spanish chapter, only keys from `tools/pics.py`.

### 1.4 Word ids

`[a-z0-9_]+`, ASCII only, made from the `r` of the masculine / first form: lower case, apostrophes dropped, spaces → `_`,
**no article** (the `w` has none either). If the same romanization is already used for another word, add a short
English hint: `ken` (yes) / `ken_nest`; `sefer` (book) / `safar_counted` is not needed because the r differs.

| w | r | id |
|---|---|---|
| שלום | shalom | `shalom` |
| תודה רבה | toda raba | `toda_raba` |
| בית | bayit | `bayit` |
| עיר | ir | `ir` |
| שעה | sha'a | `shaa` |
| תלמיד, תלמידה | talmid, talmida | `talmid` |
| לשאול | lish'ol | `lishol` |
| בית ספר | beit sefer | `beit_sefer` |
| מה שלומך | ma shlomkha / ma shlomekh | `ma_shlomkha` |
| ג'ינס | jins | `jins` |

Ids are unique across all 50 chapters, and so are grammar ids. Writers work in parallel and cannot see other
chapters, so: **build the word list by translating the Spanish chapter's word list** (Spanish ids are already unique
across the course). Where two Spanish words fall together in Hebrew (ser / estar, por / para, saber / conocer → לדעת /
להכיר is fine, but tú / usted → אתה), or the Hebrew word is plainly a basic word of an earlier chapter's topic, replace it
with another word of this section's topic (from `sections.json` "about") that a Hebrew learner needs: a root sibling
(מכתב next to לכתוב), a typical Israeli item (פיתה, חומוס, שכונה, מקלט, תעודת זהות), or a phrase.

### 1.5 Form of address, gender of speakers

- Hebrew has **no formal "you"**. Everyone – a waiter, a doctor, a clerk, a minister – is addressed as אתה / את,
  a group as אתם (mixed or all men) / אתן (all women). This is the default in every chapter.
- Politeness is made with words and verb forms, not pronouns: בבקשה, סליחה, תודה, אפשר...?, אני מבקש/ת, האם...?,
  the future as a soft request (תביא לי... "would you bring me"), the conditional הייתי רוצה "I would like" (from u24),
  רק רגע, אם לא קשה לך. Use them with strangers and in shops, hotels, offices. Formal written register
  (אדוני, גברתי, לכבוד, הנני, הינך, ברצוני) belongs to letters and official texts and is taught in u35, u38, u42.
- **The pet** (`"who": "pet"`) is male: אני רוצה, אני שמח, הלכתי (as in the Russian course, where the pet says «я думал»).
  The **local** is a man or a woman; make it clear in the first lines (a name, a verb form) and keep it consistent.
  Russian and English translations follow the same genders.
- **Gender in sentences.** A sentence that says "I" or "you" (sing.) needs a gender in Hebrew. If a name or the context
  fixes it, use that. If not, write one gender in `s` (alternate across the chapter: about half masculine, half
  feminine) and **put the other gender's version into `alt`**, so a learner who types the other form is right:
  `"s": "אני רוצה מים."`, `"alt": ["אני רוצה מים."]` is not needed (same spelling) – but
  `"s": "אני שמח לראות אותך."`, `"alt": ["אני שמחה לראות אותך."]`; `"s": "את גרה פה?"`, `"alt": ["אתה גר פה?"]`.
  For "we" and "you" plural without context, masculine plural is the default; feminine plural in `alt` is welcome.
- Past and future verbs show the person, so the pronoun is often dropped: put the version with / without the pronoun
  in `alt` (`"s": "הלכתי לים."`, `"alt": ["אני הלכתי לים."]`). In the present the pronoun is required (אני הולך).
- Russian translations: «ты» among friends and family, «вы» where a Russian would say it (shop, hotel, doctor, office,
  stranger), even though Hebrew says את / אתה in both.

### 1.6 Punctuation and quotes

- `. , ? ! : ;` as in English (shown on the left end of the line by the RTL layout; type them normally). No inverted
  marks. Ellipsis: three dots `...`.
- Direct speech in reading lines and examples: ASCII double quotes `"..."` (Israeli typing habit), with a colon
  before: `הוא אמר: "אני בא."` Do not use «» or „“ in Hebrew text.
- Commas are lighter than in Russian: no comma before ש־ clauses (אני חושב שהוא צודק), a comma before
  ש only in non-restrictive relative clauses and after a fronted כש־/אם clause (כשהגעתי, הוא כבר הלך.).
- Russian translations use «–» (en dash) and «ёлочки» for quotes; English uses straight or curly quotes as in the
  Spanish chapter.

### 1.7 Numbers in text

- Numbers that are being taught (u4, u7, u11, u19, u34) and all numbers up to 20 are written in words.
- Prices above 20, years, phone numbers, house numbers, percentages and big numbers may be digits: `זה עולה 45 שקל.`
  Keep the digits in `r` too: `Ze ole 45 shekel.`
- Counting: the feminine forms (אחת, שתיים, שלוש...) are the "counting" forms used for hours, house numbers, prices in
  speech and in shop talk. With nouns, the norm is masculine numbers with masculine nouns (שלושה ילדים) and feminine with
  feminine (שלוש בנות). Write the normative form in `s`; you may add the very common spoken form in `alt` (`שלוש שקל`
  next to `שלושה שקלים`). Note: שקל after a number is usually singular in speech (חמישים שקל) – both are fine.

### 1.8 Names and places

Use these (and similar simple Israeli names); spell them exactly so. Romanization in brackets.

Female (20): נועה (No'a), תמר (Tamar), מאיה (Maya), יעל (Ya'el), שירה (Shira), מיכל (Mikhal), עדי (Adi), רינה (Rina),
דנה (Dana), הילה (Hila), נוגה (Noga), טליה (Talya), אורית (Orit), איילת (Ayelet), ליאת (Li'at), אפרת (Efrat),
שרית (Sarit), גלית (Galit), רותי (Ruti), אביגיל (Avigail).

Male (20): דן (Dan), יוסי (Yossi → write `Yosi`), אבי (Avi), איתן (Eitan), עומר (Omer), יונתן (Yonatan), איתי (Itai),
אמיר (Amir), גיל (Gil), רון (Ron), אורי (Uri), עידו (Ido), נועם (No'am), אייל (Eyal), משה (Moshe), דוד (David),
אריאל (Ari'el), תומר (Tomer), שלמה (Shlomo), ניר (Nir).

Surnames when needed (from A2): כהן (Kohen), לוי (Levi), מזרחי (Mizrakhi), פרץ (Perets), ביטון (Biton), אברהם (Avraham),
פרידמן (Fridman), שפירא (Shapira).

Places (20): תל אביב (Tel Aviv), ירושלים (Yerushalayim), חיפה (Kheifa), באר שבע (Be'er Sheva), אילת (Eilat),
נתניה (Netanya), הרצליה (Hertsliya), רחובות (Rekhovot), אשדוד (Ashdod), טבריה (Tveriya), צפת (Tsfat), עכו (Ako),
נהריה (Nahariya), כרמיאל (Karmi'el), מודיעין (Modi'in), ראשון לציון (Rishon Letsiyon), פתח תקווה (Petakh Tikva),
זכרון יעקב (Zikhron Ya'akov), מצפה רמון (Mitspe Ramon), הגליל (hagalil, the Galilee).
Nature: הכנרת (the Sea of Galilee), ים המלח (the Dead Sea), הנגב (the Negev), הכרמל (Mount Carmel), הים (the sea, in
Tel Aviv / Haifa). Everyday Israeli scenes are welcome: the shuk, the beach promenade, a kibbutz, a bus station,
Friday dinner, a falafel stand, an ulpan class. Keep politics, army and religion out of A1–B1 except festivals
in u27; never use real living people or brand names (say "the bus company", "a phone app", not a name).

### 1.9 What the Spanish reference has that Hebrew does not, and what Hebrew adds

| Spanish / European feature | In Hebrew |
|---|---|
| Articles el / la / un / una | Only the definite prefix ה־, no indefinite article (אחד/אחת after a noun = "a certain"). Spanish article lessons become: ה־, definite adjective (הבית הגדול), את before a definite object. |
| ser / estar | No "to be" in the present: אני רופא, הבית גדול, דנה בבית. Past היה, future יהיה. Spanish ser/estar drills become nominal sentences, היה, יש/אין. A copula הוא/היא is used in definitions (הבעיה היא ש...) – teach at B1–B2 inside notes. |
| tener | יש לי / אין לי / היה לי / יהיה לי. |
| gender of nouns, adj. agreement | Same idea, but also **verbs and "you" have gender**: אתה הולך / את הולכת. Every present form has 4 forms (m/f, sg/pl). |
| conjugation by person | Present by gender and number only (no person); past and future by person and gender. |
| preterite / imperfect / perfect | One past tense. "Used to" = היה + present participle. "Already / not yet" = כבר / עוד לא. |
| reflexive verbs | Mostly the binyan hitpa'el (להתלבש, להתרחץ) or עצמי. |
| subjunctive | ש־ + future (אני רוצה שתבוא), כדי ש־, חשוב ש־. |
| conditional / si-clauses | היה + present participle (הייתי קונה); אם + future for real conditions; אילו / לו / אם + היה for unreal ones. |
| object pronouns lo / la | אותו, אותה (et + suffix); prepositions take suffixes: לי, ממני, עליו, בשבילך. |
| usted / tú | No T/V distinction; politeness through words (1.5). |
| voseo / leísmo (u50) | Spoken vs normative Hebrew: לא יש → אין, אני יגיד → אגיד, את ה → ת'..., accents. |

Hebrew-specific things the course must build up:
- **Roots and binyanim** (שורש ובניין): pa'al, pi'el, hif'il, hitpa'el in A1–A2, nif'al and the passives pu'al /
  huf'al in B1–B2, meaning shifts at C1. Grammar notes regularly point out the root (כ-ת-ב in לכתוב, מכתב, כתובת).
- **Construct state** (סמיכות): בית ספר, עוגת שוקולד, batei sefer, beit ha-sefer.
- **Prefixed particles**: ה, ו, ב, כ, ל, מ, ש, כש written joined; ב/ל/כ swallow ה (בבית = in the house).
- **Inflected prepositions and possessive suffixes**: לי, שלי, אותי, עליי, ממני; ביתי, ילדיו (formal).
- **The object marker את** before definite objects.
- **Dual** (‎־יים): ידיים, רגליים, שבועיים, פעמיים.
- **Number gender**: two sets of numbers.
- **Register**: spoken Hebrew vs written / formal Hebrew (אין / לא, אשר / ש, suffixes on nouns, Aramaic phrases).

---

## 2. Grammar plan (u1–u50)

Two topics per chapter (u1–u10 may use only the first if the chapter is crowded, but the plan gives two). Ids and
English titles are fixed; the Russian title is written by the chapter writer. Place each topic in the section of the
chapter where the Spanish chapter places its grammar (same section index), unless the theme of another section fits
much better. Notes stay short and plain; in A1–A2 every Hebrew form in a note is followed by its romanization in
brackets, and tables use 3 cells: `[form, romanization, meaning or person]`.

### A1

- **u1 · greetings, names, polite words – cafe**
  - `he_no_to_be` – *I'm Dan: pronouns and sentences without "to be"*. אני, אתה, את, הוא, היא; אני דן, היא מורה,
    the present has no "am / is"; negation לא (אני לא דן); questions by intonation and מי / מה.
  - `he_ata_at` – *Ata or at: talking to a man or a woman*. "You" has two forms; מה שלומך (shlomkha / shlomekh),
    מאיפה אתה / את, nationality adjectives ישראלי / ישראלית, רוסי / רוסייה; נעים מאוד.
- **u2 · people and family, "this is…" – home**
  - `he_ze_zot_shel` – *This is my…: ze, zot, ele and shel*. זה (m) / זאת (f) / אלה (pl) for "this is";
    possession with של and its forms שלי, שלך, שלו, שלה, שלנו, שלכם, שלהם; word order הבית שלי.
  - `he_adjective_agreement` – *Adjectives agree: gadol, gdola, gdolim, gdolot*. Adjective after the noun, four forms
    (‎־, ־ה/־ת, ־ים, ־ות); ילד נחמד, ילדה נחמדה; the vowel change in גדול → גדולה (gdola).
- **u3 · food and drink, ordering – bakery**
  - `he_present_four_forms` – *I want: the present tense in four forms*. Present = by gender and number, not by person:
    רוצה, רוצה, רוצים, רוצות; אוכל, אוכלת, אוכלים, אוכלות; שותה; pronoun always needed; לא before the verb.
  - `he_yesh_ein` – *There is, I have: yesh and ein*. יש לחם?, אין חלב; יש לי / אין לי / יש לך as fixed chunks
    (full ל־ forms in u9); question יש...? and answer כן, יש / לא, אין.
- **u4 · numbers 1–20, prices, buying – market**
  - `he_plurals` – *Plurals: -im and -ot*. ‎־ים for most masculine, ‎־ות for most feminine (‎־ה, ־ת); vowel changes
    (ילד → ילדים, דבר → דברים); common exceptions (שולחן → שולחנות, מילה → מילים, אישה → נשים).
  - `he_numbers_1_20` – *Numbers 1–20: two sets*. Feminine (counting, prices, hours) אחת... עשרים, and masculine
    אחד... עשרה, אחד עשר... תשעה עשר with masculine nouns; אחד/אחת after the noun, שתיים → שתי, שניים → שני before a noun; כמה זה עולה?
- **u5 · in town, where is…, places – post**
  - `he_definite_ha` – *The: ha- and the definite adjective*. ה־ joined to the noun; no "a"; the adjective takes ה־
    too (הבית הגדול) vs a sentence (הבית גדול); ב/ל + ה merge: בבנק, לדואר.
  - `he_eifo_location` – *Where is…? eifo and place words*. איפה ה...?, נמצא / נמצאת, ליד, מול, בין, על יד,
    מאחורי, לפני, קרוב ל־, רחוק מ־, ימינה, שמאלה, ישר.
- **u6 · travel and transport, tickets – station**
  - `he_infinitive` – *To go, to buy: the infinitive*. ל־ + verb (לנסוע, לקנות, לחכות); רוצה / צריך / צריכה +
    infinitive; אפשר לקנות כרטיס? as an impersonal question.
  - `he_motion_verbs` – *Going and arriving: holekh, nose'a, ba*. ללכת (on foot) vs לנסוע (by vehicle), לבוא, להגיע,
    with ל־ / אל "to" and מ־ "from"; ב־ for the means (באוטובוס, ברכבת); present forms of these.
- **u7 · days, time, daily routine – school**
  - `he_telling_time` – *What time is it? ha-sha'a…*. מה השעה?, השעה שלוש, וחצי, ורבע, רבע ל־, עשרה ל־; ב־ for "at"
    (בשמונה), בבוקר / בצהריים / בערב / בלילה, ביום ראשון... days counted from Sunday.
  - `he_present_binyanim` – *Medaber, matkhil, mitlabesh: three more verb groups*. Present of pi'el (מ־: מדבר,
    מבשל), hif'il (מ־...י: מתחיל, מזמין) and hitpa'el (מת־: מתלבש, מתרחץ), four forms each; routine verbs.
- **u8 · likes, hobbies, free time – park**
  - `he_ohev` – *I love: ohev + noun or infinitive*. אוהב / אוהבת / אוהבים; אני אוהב לשחות; לא כל כך אוהב;
    נהנה מ־; בא לי + infinitive as spoken "I feel like".
  - `he_et` – *Et: before a definite object*. את before a definite direct object (אוהב את הסרט, רואה את דנה), not
    before an indefinite one (רואה סרט); names count as definite; את ≠ the pronoun את.
- **u9 · clothes, colours, weather – shop**
  - `he_colours` – *Colours agree: adom, aduma, adumim, adumot*. Colour adjectives after the noun, the -o- → -u-
    pattern (כחול → כחולה, ירוק → ירוקה), שחור, לבן → לבנה; colours as names (אני אוהב כחול).
  - `he_le_suffixes` – *To me, to you: li, lekha, lakh…*. ל־ with suffixes: לי, לך, לך, לו, לה, לנו, לכם, להם;
    weather and feelings with ל־: קר לי, חם לה, נוח לך?; impersonal קר היום, יורד גשם.
- **u10 · at the hotel, requests, help – hotel**
  - `he_yakhol_efshar` – *Can I…? yakhol and efshar*. יכול / יכולה / יכולים + infinitive (אתה יכול לעזור לי?),
    impersonal אפשר + infinitive or noun (אפשר מגבת?), אי אפשר, polite questions.
  - `he_haya` – *Was, had: haya*. Past of "to be": הייתי, היית, היה, הייתה, היינו, הייתם, היו; היה לי / לא היה לי
    ("I had"), היה / הייתה agreeing with the thing (הייתה בעיה).

### A2

- **u11 · shopping and clothes – shop**
  - `he_demonstrative_after_noun` – *This shirt: ha-khultsa ha-zot*. Demonstrative after a definite noun: החולצה הזאת,
    המכנסיים האלה, הסוודר ההוא (that); colloquial הזו / הזה; זה as a pronoun (זה יקר) vs as a modifier.
  - `he_numbers_to_1000` – *Prices: numbers 20 to 1000*. עשרים... תשעים, מאה, מאתיים, שלוש מאות, אלף; ו in the last
    part (מאה ועשרים); שקל, אגורות, חצי; ‎"כמה עולה...?" with עולה / עולה / עולים agreeing.
- **u12 · cooking and recipes – market**
  - `he_imperative` – *Take, put, mix: commands and recipes*. Imperative of common verbs (קח / קחי / קחו, שים, תן,
    בוא, לך, תסתכל); in speech the future often serves as a command (תוסיף, תערבב), in written recipes the infinitive
    (לחתוך את הבצל).
  - `he_et_suffixes` – *It, them: oto, ota, otam, otan*. את with suffixes: אותי, אותך, אותו, אותה, אותנו, אתכם, אותם, אותן;
    replacing a definite object (חותכים אותו, שמים אותה בתנור).
- **u13 · body and health, at the doctor – pharmacy**
  - `he_koev_dual` – *It hurts: koev li and the dual*. כואב לי הראש / כואבת לי הבטן / כואבים לי הרגליים (verb agrees
    with the body part); dual ‎־יים for pairs (ידיים, עיניים, אוזניים, רגליים), most body pairs are feminine.
  - `he_past_pael` – *What happened: the past of pa'al*. Past of regular pa'al verbs with person endings
    (כתבתי, כתבת, כתב, כתבה, כתבנו, כתבתם, כתבו): הרגשתי? no – pa'al: אכלתי, שתיתי? (weak: u16), שכבתי, לקחתי, נפלתי.
    Pronoun can be dropped in 1st/2nd person.
- **u14 · holidays and travel plans – station**
  - `he_past_piel_hifil` – *Dibarti, hizmanti: past of pi'el and hif'il*. פיעל: דיברתי, ביקרנו, טיילו;
    הפעיל: הזמנתי, הגענו, החלטתם; recognising the binyan by the past form.
  - `he_kvar_od_lo` – *Already, not yet, never: kvar, od lo, af pa'am lo*. כבר הזמנתי, עוד לא ארזתי, אף פעם לא
    הייתי ב־, עדיין, פעם (ever / once): היית פעם באילת?
- **u15 · my town, directions, services – post**
  - `he_comparatives` – *Bigger, nearer: yoter… mi-*. יותר + adj + מ־ (יותר קרוב מהבנק), פחות, כמו, אותו דבר;
    מ־ merging with ה (מהדואר); comparing places and services.
  - `he_modals_impersonal` – *Must, mustn't, worth it: tsarikh, asur, mutar, kedai*. צריך (personal: צריכה, צריכים;
    impersonal: צריך למלא טופס), חייב, אסור, מותר, כדאי, אין צורך; all + infinitive.
- **u16 · last weekend, telling what happened – home**
  - `he_past_weak_roots` – *Kaniti, kamti, yatsati: past of tricky verbs*. ל"ה (קניתי, עשינו, ראו), ע"ו (קמתי, באתי,
    גרנו), פ"י / פ"נ (ישבתי, יצאנו, נסענו, נתתי), הלכתי; the 3rd person stress shift is ignored in writing.
  - `he_past_hitpael` – *Hitlabashti, hitkasharnu: past of hitpa'el*. התלבשתי, התקלחת, התארגנו, הסתובבנו;
    the s/sh/ts swap (הסתכלתי, השתמשנו, הצטערתי).
- **u17 · jobs and work – school**
  - `he_smikhut` – *Beit sefer: the construct state*. Two nouns as one: בית ספר, מנהל בית, עוגת גבינה; the first noun
    changes (‎־ה → ־ת: עבודה → עבודת; ‎־ים → ־י: עובדי המשרד); ה־ goes on the second noun (מנהל המשרד).
  - `he_job_titles` – *Rofe, rof'a: male and female job titles*. Feminine endings ‎־ה, ־ת, ־ית (מהנדס → מהנדסת,
    מורה → מורה, שוטר → שוטרת, מלצר → מלצרית), no article before a job (אני מורה), עובד ב־ / עובדת כ־.
- **u18 · weather and seasons, nature – park**
  - `he_superlative` – *The biggest: ha-khi*. הכי + adj (הכי חם, העונה הכי יפה), מאוד, ממש, כל כך, נורא (spoken
    "terribly" = very), ‎־ביותר as the written form (recognition).
  - `he_kshe_when` – *When it rains: kshe-*. כש־ joined to the next word (כשיורד גשם, כשהיינו בצפון), כאשר in writing;
    present for habits, past for stories; questions with מתי vs clauses with כש־.
- **u19 · sport and hobbies – park**
  - `he_frequency_duration` – *How often, how long: pa'am be-, kvar… she-*. פעם בשבוע, פעמיים ביום, כל יום / כל
    ה־, לפעמים, בדרך כלל; duration כבר שלוש שנים / מ־... עד, כמה זמן אתה משחק?
  - `he_ordinals` – *First, second: ordinal numbers*. ראשון / ראשונה... עשירי, after the noun with ה־ (המקום השני),
    beyond ten: מספר + number (המקום האחד עשר / מספר אחת עשרה); days of the week as ordinals.
- **u20 · plans, invitations, the future – hotel**
  - `he_future_pael` – *I'll write: the future of pa'al*. Prefixes א־ ת־ י־ נ־ (אכתוב, תכתוב, תכתבי, יכתוב, תכתוב,
    נכתוב, תכתבו, יכתבו); common irregulars אלך, אבוא, אהיה, אעשה; also הולך ל־ + infinitive for near plans.
  - `he_lets_invite` – *Let's go! bo nelekh and invitations*. בוא / בואי / בואו + we-future (בואו נלך לים),
    רוצה לבוא?, מה דעתך ש־...?, בשמחה, אולי בפעם אחרת, אני לא יכול, נדבר.

### B1

- **u21 · life experiences and memories – home**
  - `he_possessive_suffixes` – *Yalduti, beito: possessive suffixes*. Written / formal ownership: ביתי, ביתו, ילדותה,
    ילדיהם, construct-based forms (אבי, אחיו); spoken uses של; which nouns keep suffixes in speech (אשתי, בעלה, חבריי).
  - `he_used_to` – *Used to: haya + present*. הייתי הולך, היינו גרים, היא הייתה מבשלת for past habits;
    vs single past (הלכתי); פעם... (once, in the old days), תמיד, כל קיץ.
- **u22 · feelings and relationships – cafe**
  - `he_verb_prepositions` – *Mefakhed mi-, ka'us al: verbs and their prepositions*. Fixed prepositions: מפחד מ־,
    כועס על, מתגעגע ל־, מאמין ב־, מתאהב ב־, נפגש עם, סומך על, דואג ל־; questions with them (ממה? על מי?).
  - `he_hitpael_reciprocal` – *Each other: hitpa'el and ze et ze*. Reciprocal hitpa'el (התנשקו, התחבקו, התווכחו,
    התכתבנו), זה את זה / זה עם זה / אחד לשני; התחתנו, התגרשו.
- **u23 · studies and learning – school**
  - `he_future_binyanim` – *Adaber, askhil, etkonen: future of the other groups*. Future of pi'el (אדבר, תלמדי),
    hif'il (אסביר, נתחיל), hitpa'el (אתכונן, תתרכזו); vowel patterns per binyan.
  - `he_she_future` – *I want you to…: she- + future*. אני רוצה שתבוא, חשוב שתלמד, כדאי שתחזרי, כדי ש־ + future vs
    כדי + infinitive; the Hebrew answer to the subjunctive.
- **u24 · working life, a job interview – post**
  - `he_verbal_nouns` – *Ktiva, nihul, hadrakha: verbal nouns*. Shem pe'ula by binyan: pa'al ‎קְטִילָה (כתיבה,
    עבודה is irregular), pi'el קיטול (ניהול, טיפול), hif'il הקטלה (הדרכה, הצלחה), hitpa'el התקטלות (התפתחות);
    used in CVs: ניסיון בניהול צוות.
  - `he_would` – *Would: hayiti + present*. הייתי רוצה, הייתי שמח לעבוד, היית מסכים?; polite and hypothetical;
    the 4 forms of the participle still agree.
- **u25 · media, news, the internet – museum**
  - `he_reported_speech` – *He said that…: reported speech*. אמר ש־ / סיפרה ש־ / כתבו ש־ with the tense of the
    original kept (הוא אמר שהוא עייף = he said he was tired); pronouns change, tenses do not.
  - `he_impersonal_plural` – *They say, it's written: impersonal sentences*. Plural verb with no subject
    (אומרים ש־, מפרסמים, אפשר למצוא), כתוב ש־, נראה ש־, מישהו / אף אחד; Russian «говорят», English "people say / it is…".
- **u26 · environment and the city – park**
  - `he_negative_imperative` – *Don't throw it: al + future*. אל + future (אל תזרוק, אל תשכחי, אל תדאגו); signs with
    infinitive or אסור (לא לעשן, אסור לזרוק); never לא + imperative.
  - `he_im_future` – *If, when + future*. Real conditions with אם + future (אם נמחזר, נחסוך), כש־ + future (כשתגיע,
    תתקשר), עד ש־ + future; the main clause in future or imperative.
- **u27 · traditions, festivals, culture – market**
  - `he_relative_she` – *The festival that… : relative she-*. ש־ as "who / that / which" (החג שאני אוהב); resumptive
    pronouns (הבית שגרנו בו, החברה שדיברתי איתה); איפה ש־ / מה ש־ (preview).
  - `he_kol` – *Every, all, the whole: kol*. כל + indefinite = every (כל חג), כל + definite = the whole (כל החג),
    כולם, כולנו, הכול, כל אחד, כל מיני; Rosh Hashana / Pesach / Hanukkah greetings חג שמח, שנה טובה.
- **u28 · travel problems and complaints – station**
  - `he_passive_pual_hufal` – *It was cancelled: pu'al and huf'al*. Passives of pi'el and hif'il: בוטל, תוקן,
    שולם; הוזמן, הועבר, הוחזר; present מבוטל, מוזמן; agent rarely said.
  - `he_preposition_suffixes` – *Alav, mimeni, bishvili: prepositions with endings*. על (עליי, עלייך, עליו), אל, מ־
    (ממני, ממך, ממנו, ממנה), עם (איתי, איתך), בשביל, אצל; written vs spoken (אלייך).
- **u29 · health and lifestyle – pharmacy**
  - `he_past_modals` – *Should have: haya tsarikh, haya kedai*. היה צריך / הייתי צריך, היה כדאי, היה אסור, היה אפשר,
    לא היה צריך; regret and advice about the past.
  - `he_adverbs` – *How: adverbs*. Adjective as adverb (הוא אוכל בריא, רץ מהר), ב־ + noun (בזהירות, בשקט), באופן +
    adj (באופן קבוע), בצורה + adj; position after the verb.
- **u30 · stories, films and books – museum**
  - `he_reported_questions` – *He asked whether…: reported questions*. שאל אם, שאלה מה / איפה / למה / מתי ש... no —
    שאלה איפה הוא גר; tense kept; לא ידע אם, תהה אם.
  - `he_narrative_connectors` – *Then, suddenly, because: telling a story*. אז, אחר כך, פתאום, בסוף, בינתיים, ככה ש־,
    כי, בגלל + noun / בגלל ש־, לכן; sequencing a plot.

### B2

- **u31 · opinions and debate – cafe**
  - `he_concessive` – *Although: lamrot she-*. למרות ש־ / למרות + noun, אף על פי ש־, גם אם, בכל זאת, אבל / אולם (preview);
    conceding in a debate.
  - `he_hedging` – *It seems that: hedging an opinion*. נראה לי ש־, נדמה לי, כנראה, ייתכן ש־ + future, אולי, יש מצב (spoken),
    לדעתי / בעיניי vs אני בטוח ש־.
- **u32 · society and change – school**
  - `he_nifal` – *Nivna, nishtana: the nif'al*. Nif'al in all tenses (נכנס / ייכנס, נפגשנו, נשאר, נולד); passive
    (נבנה, נמכר) and change of state (נשבר, נפתח); infinitive ‎להיכנס, להיפגש.
  - `he_becoming` – *To become: nahafakh le-*. נהיה (spoken), הפך ל־, נעשה, התפתח ל־, הפך להיות; טוב יותר → השתפר;
    change verbs in hitpa'el (התחזק, התרחב).
- **u33 · science and technology – museum**
  - `he_passive_participles` – *Katuv, mekhupal, mutsa: passive participles*. פעול (כתוב, סגור, ידוע), מקוטל
    (מחובר, מעודכן), מוקטל (מוכר, מוצג) as adjectives and states; ‎"המכשיר מחובר".
  - `he_unreal_present` – *If I had…: unreal conditions now*. אילו / לו / אם + היה + participle, then הייתי + participle:
    אם היה לי זמן, הייתי לומד פיזיקה; spoken אם הייתי יודע; לולא (recognition).
- **u34 · money, economy, consumption – shop**
  - `he_ma_she` – *Whatever, whoever: ma she-, mi she-*. מה ש־, מי ש־, כל מה ש־, איפה ש־, מתי ש־, כמה ש־ (כמה שיותר
    זול); free relatives as subject and object.
  - `he_percent_fractions` – *Percent, halves, millions*. אחוז (עשרה אחוזים), חצי, שליש, רבע, שלושה רבעים, אלף / אלפיים /
    עשרת אלפים, מיליון, מיליארד; construct numbers (שלושת), agreement in sums and statistics.
- **u35 · law, rules, rights – post**
  - `he_formal_negation` – *Eino, einenu: formal negation*. אין with suffixes (אינני, אינך, אינו, אינה, איננו, אינם)
    + participle or adjective (החוזה אינו תקף), אין ל־ + infinitive (אין לעשן), אין צורך; spoken equivalent לא.
  - `he_formal_conditions` – *Unless, provided that: formal conditions*. בתנאי ש־, אלא אם כן, במקרה ש־ / במקרה של,
    כל עוד, למעט; legal-style sentences.
- **u36 · arts and literature – museum**
  - `he_ke_ilu` – *As if: ke'ilu*. כאילו + past / present (הוא מצייר כאילו הוא ילד), נראה כאילו, ספוקן כאילו as a filler
    (recognition), כמו ש־ vs כאילו.
  - `he_adjective_formation` – *Sifruti, omanuti: making adjectives*. ‎־י (ספרותי, אומנותי, היסטורי), ‎־ני (רוחני,
    מרכזי no — מרכזי is ־י), ‎־אי (מקצועי), patterns מקוטל (מעניין, מרגש); feminine ־ית.
- **u37 · history and memory – museum**
  - `he_unreal_past` – *If I had known: unreal past*. אילו / אם + הייתי + participle or past (אילו ידעתי), then הייתי
    + participle (הייתי בא); context decides past vs present meaning; לו... היה.
  - `he_dates_years` – *Centuries, decades and the Hebrew calendar*. המאה העשרים, שנות השישים, בשנת 1950, לפני
    הספירה / לספירה, the Hebrew year and months (תשרי, ניסן), dates ב־ + day + ב־ + month.
- **u38 · work: meetings, emails, negotiation – hotel**
  - `he_polite_haim` – *Polite questions: ha'im and the conditional*. האם (written / careful yes-no question),
    תוכל ל־?, הייתי מבקש, היה אפשר...?, אשמח אם, אודה לך אם; email openings and closings.
  - `he_reported_requests` – *She asked me to…: reported requests*. ביקש ש־ + future (ביקש שאשלח), ביקש ממני ל־ +
    infinitive, הורה, הציע ש־, דרש ש־.
- **u39 · global issues, climate, migration – station**
  - `he_time_clauses` – *Before, after, until, since: time clauses*. לפני ש־, אחרי ש־, עד ש־, מאז ש־, ברגע ש־, כל
    עוד; + infinitive or noun (לפני ההגירה, אחרי שעלו לארץ).
  - `he_ut_nouns` – *Abstract nouns in -ut*. ‎־ות nouns from adjectives and nouns: אחריות, עוני → no: עוני is not -ut;
    אזרחות, עצמאות, שוויוניות? Use: אחריות, אזרחות, עצמאות, יציבות, אפשרות, חשיבות, מודעות; feminine, plural ‎־ויות.
- **u40 · mind and wellbeing – pharmacy**
  - `he_atsmi` – *Myself: atsmi*. עצמי / עצמך / עצמו... as object (שומר על עצמו), emphasis (אני בעצמי), לבד vs בעצמי;
    hitpa'el vs את עצמו (התאפק / שולט בעצמו).
  - `he_aspect_verbs` – *Start, stop, keep on: phase verbs*. התחיל ל־, הפסיק ל־, המשיך ל־, חזר ל־, הספיק ל־,
    התרגל ל־, ניסה ל־ + infinitive; עוד / כבר לא.

### C1

- **u41 · idioms and figurative speech – cafe**
  - `he_smikhut_advanced` – *Batei sefer, beit ha-sefer ha-khadash: advanced construct*. Plural and dual construct
    (בתי ספר, עיני הילד), definiteness (בית הספר החדש), construct + suffix (בית ספרנו), idioms built as construct
    (שעת כושר, חוסר נעימות).
  - `he_aramaic_phrases` – *Davka, bedi'avad: Aramaic and old-form phrases*. Everyday Aramaic / Mishnaic phrases:
    דווקא, בדיעבד, לכתחילה, קל וחומר, אדרבה, תכלס, בלאו הכי, על אחת כמה וכמה; how they behave in a sentence.
- **u42 · register: formal and casual, politeness – hotel**
  - `he_formal_pronoun_forms` – *Hareni, hinkha: formal pronoun forms*. הנני / הנך / הינו (formal "I am / you are"),
    object suffixes on verbs in writing (ראיתיו, שלחתיה – recognition), ברצוני, הריני, לכבוד, בברכה.
  - `he_colloquial_speech` – *Spoken Hebrew: yalla, kaze, sababa*. Fillers and slang (כאילו, כזה, יאללה, סבבה, אחי,
    וואלה, נו), spoken shortcuts (ת'ספר for את הספר, אצלנו → אצלנו), when each register fits.
- **u43 · academic language, arguing a point – school**
  - `he_nominal_style` – *Nominal style: verbal noun + construct*. Turning clauses into noun phrases: כדי לשפר → לשם
    שיפור, הקמת הוועדה, בעקבות הפרסום; chains of construct; avoiding "I" in academic text.
  - `he_formal_connectors` – *Ulam, akhen, lefikhakh: formal connectors*. אולם, אכן, לפיכך, לכן, מכאן ש־, יתרה מזאת,
    זאת ועוד, עם זאת, כלומר, דהיינו; placement and punctuation.
- **u44 · politics and public life – post**
  - `he_asher` – *Asher: the formal relative*. אשר = ש־ in formal text, באשר ל־, כאשר, מאשר (in comparisons), כפי ש־;
    ש־ vs אשר in speeches and laws.
  - `he_passive_agent` – *By whom: al yedei and official passives*. Passive + על ידי (החוק אושר על ידי הכנסת),
    nif'al / pu'al / huf'al in news (נבחר, אושר, הוגש), avoiding agents.
- **u45 · humour, irony, wordplay – cafe**
  - `he_root_play` – *Roots and patterns: playing with words*. One root in several patterns (ספר, סיפור, מספר, ספרייה,
    ספָר), puns from shared roots and homographs without niqqud, blends (מדרחוב, רמזור).
  - `he_exclamations` – *What a…!: exclamations*. איזה + noun (איזה יופי!), כמה + adj (כמה חמוד!), מה זה + adj
    (מה זה טעים!), איך ש־ (spoken), אין כמו, ממש / לגמרי as intensifiers; ironic use.
- **u46 · philosophy and values – museum**
  - `he_generic_subject` – *One: generic statements*. Generic אתה (אתה עובד כל החיים ו־...), האדם, אדם, אין + infinitive
    (אין מה לעשות), יש ל־ + infinitive (יש לזכור), plural impersonal; Russian generic «ты».
  - `he_whatever_happens` – *Whatever happens: reduplicated concessions*. יהיה מה שיהיה, יקרה מה שיקרה, יהיו
    התוצאות אשר יהיו, בכל מקרה, ויהי מה, בין אם... ובין אם.
- **u47 · journalism and persuasion – museum**
  - `he_reportive` – *Allegedly: reporting without vouching*. לכאורה, כנראה, לפי הדיווחים, נמסר ש־, נטען ש־, על פי, לדברי,
    כביכול; the journalistic past in headlines (present-tense headlines: "השר מתפטר").
  - `he_fronting_cleft` – *It was the mayor who…: emphasis by word order*. Fronting (את הכסף הזה הוא לא קיבל),
    cleft sentences (זה היה ראש העירייה ש־ / מי ש־... הוא), דווקא and גם for focus; verb-subject order after a fronted adverb.
- **u48 · business and negotiation – hotel**
  - `he_mixed_conditionals` – *If we had signed then, we'd be rich now: mixed conditionals*. Past condition,
    present result and the reverse with אילו / אם + היה, + הייתי; לו... היינו; negative לולא.
  - `he_infinitive_with_preposition` – *Upon signing: be- + infinitive and noun*. Formal compact clauses:
    עם חתימת החוזה, בהגיעו, לאחר קבלת התשלום, לפני חתימה, בעת; ב/כ + infinitive with suffix (בצאתו).
- **u49 · psychology and human behaviour – pharmacy**
  - `he_binyan_meaning` – *Shavar, nishbar, hishtaber: one root, many binyanim*. Active / passive / reflexive / causative
    across binyanim (שבר – נשבר – השתבר; לבש – התלבש – הלביש; רגש – התרגש – ריגש – הרגיש).
  - `he_aspect_nuance` – *Ongoing, done, about to: aspect without aspect*. היה + participle for an ongoing past
    (היה עובד כשזה קרה), גמר / סיים ל־, עמד ל־ (about to), באמצע, כמעט, תוך כדי.
- **u50 · the language itself: dialects, slang, its history – market**
  - `he_word_formation` – *How Hebrew makes new words*. Roots in patterns (מחשב, מחשבון), new verbs from nouns and
    loans (לסמס, לפרגן, לגגל), acronyms with gershayim (דו"ח, רמטכ"ל), blends; the Academy and its coinings.
  - `he_spoken_vs_normative` – *Spoken vs normative Hebrew*. Common deviations: אני יגיד → אגיד, לא יש → אין, שלוש
    שקל, את ה → ת', ח/ע pronounced in Mizrahi speech, stress shifts in names; what to say, what to write.

Note on the plan: no topic is repeated; later chapters may reuse earlier forms freely in sentences.

---

## 3. Pitfalls to explain in grammar notes (for English and Russian speakers)

- **No "to be" in the present.** Russians find this natural (я врач), English speakers add הוא/היא as "is" – only
  correct in definitions (הבעיה היא ש...). Point it out in u1 and again with היה in u10.
- **"You" and verbs have gender.** English has none; Russian has gender only in the past. Hebrew marks it in the
  present, past, future and imperative: את הולכת, הלכת, תלכי, לכי. Learners talking to a woman use masculine forms.
- **The present has no person, the past and future do.** אני / אתה / הוא הולך are the same; Russians expect
  person endings in the present.
- **Two sets of numbers, "backwards" gender.** שלושה (looks feminine) goes with masculine nouns, שלוש with feminine.
  The feminine set is the default for counting and time.
- **ה is a prefix, not a word, and it hides after ב/ל/כ.** בבית = "in the house" (ב + ה); בית ספר + ה → בית הספר
  (article on the second noun of a construct).
- **The definite adjective needs its own ה.** הבית הגדול "the big house" vs הבית גדול "the house is big"; English
  speakers drop the second ה, Russians drop the first.
- **את before definite objects.** English and Russian have no such marker; it is needed with names and ה־ nouns, not
  with indefinite ones, and it is not the pronoun את.
- **Reading without vowels.** The same letters can be several words (ספר: sefer, sapar, sipper, safar). Teach to read
  from context and from the root; do not rely on letters for vowels (ו and י are only partial hints).
- **Word stress.** Most words are stressed on the last syllable, but many common ones are not (ילדה? no – ילדה is
  yalda, final; but בוקר boker, ערב erev, שמונה shmone are penultimate; names: Dana, Mikhal, Tamar vary). Listen to the
  audio; stress is not written.
- **Prepositions differ from English and Russian.** מפחד מ־ (afraid of), מתקשר ל־ (call), מחכה ל־ (wait for),
  עונה ל־, משתמש ב־, מתעניין ב־; learn each verb with its preposition.
- **Possession is a sentence: יש לי.** There is no verb "to have"; past היה לי agrees with the thing owned
  (הייתה לי מכונית, היו לי חברים), not with the owner.
- **Tense in reported speech stays as it was** (הוא אמר שהוא עייף). Russians already do this; English speakers
  shift back (said he was).
- **Ш־ + future instead of a subjunctive / "чтобы".** אני רוצה שתבוא – Russian «хочу, чтобы ты пришёл» uses the past;
  Hebrew uses the future.
- **Word order of adjectives and demonstratives.** Both follow the noun: הספר הזה, ספר טוב. Russians and English
  speakers put them in front.
- **Kh, ch and the guttural sounds.** ח and כ sound the same (kh) in standard speech, א and ע are mostly silent; the
  spelling must still be learnt. ר is a uvular r, closer to French than Russian.

---

## 4. Checklist for chapter writers

**Sizes – match the Spanish chapter.** Words and sentences within ±10% of the Spanish count; dialog lines, dialog
questions, reading lines and reading questions **exactly** the same number; the same number of sections with the same
`key`s (`uNs1`...) as `sections.json`; each grammar topic with at least as many examples (3) and drills (6–7) as the
Spanish ones.

| unit | es words | he words | es sentences | he sentences | dialog lines/q | reading lines/q | sections | examples/drills (both topics) |
|---|---|---|---|---|---|---|---|---|
| u1 | 64 | 58–70 | 30 | 27–33 | 9/2 | 10/2 | 4 | 6/13 |
| u2 | 70 | 63–77 | 30 | 27–33 | 8/2 | 9/2 | 4 | 6/14 |
| u3 | 71 | 64–78 | 30 | 27–33 | 8/2 | 9/2 | 4 | 6/12 |
| u4 | 69 | 62–76 | 30 | 27–33 | 9/2 | 9/2 | 4 | 6/14 |
| u5 | 78 | 70–86 | 30 | 27–33 | 8/2 | 10/2 | 4 | 6/13 |
| u6 | 74 | 67–81 | 30 | 27–33 | 9/2 | 9/2 | 4 | 6/14 |
| u7 | 65 | 58–72 | 30 | 27–33 | 8/2 | 9/2 | 4 | 6/14 |
| u8 | 78 | 70–86 | 30 | 27–33 | 8/2 | 9/2 | 4 | 6/14 |
| u9 | 84 | 76–92 | 30 | 27–33 | 8/2 | 10/2 | 4 | 6/14 |
| u10 | 67 | 60–74 | 30 | 27–33 | 9/2 | 10/2 | 4 | 6/13 |
| u11 | 53 | 48–58 | 36 | 32–40 | 10/2 | 10/2 | 4 | 6/14 |
| u12 | 65 | 58–72 | 36 | 32–40 | 9/2 | 11/3 | 4 | 6/14 |
| u13 | 77 | 69–85 | 36 | 32–40 | 10/3 | 10/2 | 4 | 6/14 |
| u14 | 71 | 64–78 | 36 | 32–40 | 9/2 | 10/3 | 4 | 6/14 |
| u15 | 62 | 56–68 | 36 | 32–40 | 9/3 | 10/3 | 4 | 6/14 |
| u16 | 52 | 47–57 | 36 | 32–40 | 9/3 | 11/3 | 4 | 6/14 |
| u17 | 72 | 65–79 | 36 | 32–40 | 9/3 | 10/2 | 4 | 6/14 |
| u18 | 61 | 55–67 | 36 | 32–40 | 9/3 | 10/2 | 4 | 6/14 |
| u19 | 68 | 61–75 | 36 | 32–40 | 9/3 | 11/3 | 4 | 6/14 |
| u20 | 70 | 63–77 | 37 | 33–41 | 9/3 | 10/3 | 4 | 6/14 |
| u21 | 114 | 103–125 | 40 | 36–44 | 12/3 | 11/3 | 5 | 6/14 |
| u22 | 121 | 109–133 | 40 | 36–44 | 12/3 | 11/3 | 5 | 6/14 |
| u23 | 125 | 112–138 | 40 | 36–44 | 12/3 | 11/3 | 5 | 6/14 |
| u24 | 115 | 104–127 | 40 | 36–44 | 13/3 | 12/3 | 5 | 6/14 |
| u25 | 130 | 117–143 | 40 | 36–44 | 12/3 | 11/3 | 5 | 6/14 |
| u26 | 125 | 112–138 | 40 | 36–44 | 12/3 | 10/2 | 5 | 6/14 |
| u27 | 133 | 120–146 | 40 | 36–44 | 12/3 | 11/2 | 5 | 6/14 |
| u28 | 125 | 112–138 | 40 | 36–44 | 12/3 | 10/2 | 5 | 6/14 |
| u29 | 123 | 111–135 | 40 | 36–44 | 13/3 | 10/2 | 5 | 6/14 |
| u30 | 121 | 109–133 | 40 | 36–44 | 12/3 | 10/2 | 5 | 6/14 |
| u31 | 150 | 135–165 | 48 | 43–53 | 13/2 | 10/2 | 5 | 6/14 |
| u32 | 157 | 141–173 | 48 | 43–53 | 13/2 | 11/2 | 5 | 6/14 |
| u33 | 150 | 135–165 | 48 | 43–53 | 12/2 | 10/2 | 5 | 6/14 |
| u34 | 151 | 136–166 | 48 | 43–53 | 12/3 | 10/2 | 5 | 6/14 |
| u35 | 149 | 134–164 | 48 | 43–53 | 12/3 | 11/2 | 5 | 6/14 |
| u36 | 152 | 137–167 | 49 | 44–54 | 12/2 | 11/2 | 5 | 6/14 |
| u37 | 148 | 133–163 | 48 | 43–53 | 12/3 | 12/2 | 5 | 6/14 |
| u38 | 155 | 140–170 | 48 | 43–53 | 12/3 | 10/2 | 5 | 6/14 |
| u39 | 153 | 138–168 | 48 | 43–53 | 12/3 | 10/2 | 5 | 6/14 |
| u40 | 143 | 129–157 | 48 | 43–53 | 12/2 | 11/2 | 5 | 6/14 |
| u41 | 166 | 149–183 | 58 | 52–64 | 12/3 | 10/2 | 6 | 6/14 |
| u42 | 172 | 155–189 | 65 | 58–72 | 11/2 | 11/2 | 6 | 6/14 |
| u43 | 197 | 177–217 | 79 | 71–87 | 12/3 | 10/3 | 6 | 6/14 |
| u44 | 169 | 152–186 | 63 | 57–69 | 12/2 | 11/2 | 6 | 6/14 |
| u45 | 164 | 148–180 | 55 | 50–61 | 12/3 | 10/2 | 6 | 6/14 |
| u46 | 165 | 148–182 | 56 | 50–62 | 12/2 | 11/2 | 6 | 6/14 |
| u47 | 166 | 149–183 | 56 | 50–62 | 13/3 | 11/2 | 6 | 6/14 |
| u48 | 171 | 154–188 | 56 | 50–62 | 12/2 | 11/2 | 6 | 6/14 |
| u49 | 173 | 156–190 | 56 | 50–62 | 12/3 | 10/2 | 6 | 6/14 |
| u50 | 175 | 158–193 | 55 | 50–61 | 12/3 | 11/2 | 6 | 6/14 |

Before you finish, check:

- [ ] `id`, `level`, `place` as in the Spanish chapter; `title` in en and ru written for Hebrew.
- [ ] Every word is listed in **exactly one** section's `words`; every grammar id in exactly one section's `grammar`;
      section `key`s match `sections.json`, and each section's words fit its "about".
- [ ] Word ids follow 1.4, are unique in the chapter and unlikely to clash with other chapters (translated from the
      Spanish list, no basic words of earlier chapters). Grammar ids exactly as in section 2.
- [ ] `w`, `g`, `r` follow 1.2–1.3: no niqqud, no maqaf, ASCII `'` for ג' ז' צ', nouns without ה, verbs as infinitives,
      `g` on every noun, `k` = `""`, `tok` = `[]`.
- [ ] `r` on every word, sentence, dialog line and reading line; sentence `r` word-for-word with `s`.
- [ ] Sentences use only words of this and earlier chapters and grammar taught so far (at most one new word), sizes by
      level (A1 3–9 words, A2 5–10, B1 6–14, B2 8–18, C1 8–22).
- [ ] Gender: unmarked "I"/"you" sentences alternate genders and carry the other gender in `alt`; dropped-pronoun
      variants in `alt`; the pet is male; the local's gender is clear and consistent.
- [ ] Dialog `who` = `pet` / `local`; reading `who` = `text`; questions have answers in both bases, `a` in range.
- [ ] Drills: exactly one `___`, answer in `opts`, 3–4 different options, `why` in en and ru.
- [ ] Notes 2–5 short sentences per base, A1–A2 with romanization in brackets; tables with 3 cells.
- [ ] Russian: natural, native, «–» never «—», «ты»/«вы» as in 1.5. English: natural, not word-for-word.
- [ ] No brand names, no real famous living people; names and places from 1.8.
- [ ] `python tools/check_course.py he --unit uN` shows no errors.
