# Echoling course format

One folder per target language: `app/src/main/assets/course/<lang>/` with `course.json` (the head: everything below except "units")
and one file per unit, `u1.json`, `u2.json`, … (each file is ONE unit object as in "units" below). UTF-8, pretty-printed.
`<lang>` is one of `en es fr de ja it ko zh ru pt tr ar hi nl pl sv el he th`. Each file serves both base languages (`en` and `ru`);
the target language itself is never a base (the English course has only `ru`, the Russian course only `en`).
Check with `python tools/check_course.py <lang>`.

The app builds all exercises (pick the meaning, listen and pick, build the sentence from tiles,
type the translation, say it aloud, fill the gap, match pairs, dialogs) from these pieces; the file holds content only.

```jsonc
{
  "lang": "es",
  "tts": "es-ES",            // BCP-47 tag for speech (en-US, es-ES, fr-FR, de-DE, ja-JP, it-IT, ko-KR, zh-CN, ru-RU, pt-PT, tr-TR, ar-SA, hi-IN, nl-NL, pl-PL, sv-SE, el-GR, he-IL, th-TH)
  "spaces": true,            // false for ja, zh and th: every sentence then needs "tok"
  "bases": ["en", "ru"],
  "units": [
    {
      "id": "u1",                     // u1, u2, … in order
      "level": "A1",
      "place": "cafe",                // one of: cafe bakery station post market school home park museum hotel pharmacy shop
      "title": {"en": "Hello!", "ru": "Привет!"},
      "words": [
        {
          "id": "hola",               // unique in the file, [a-z0-9_]; for non-Latin scripts use the romanization
          "w": "hola",                // as written (ja: normal kanji/kana spelling; zh: simplified characters)
          "r": "",                    // romanization: ja romaji (Hepburn), zh pinyin with tone marks, ko Revised Romanization, ru transliteration; "" for Latin-script languages
          "k": "",                    // ja only: the reading in hiragana/katakana; "" otherwise
          "g": "",                    // grammatical gender/article when it matters: "m", "f", "n", "pl" ("" otherwise). For de/fr/es/it/pt nouns put the article into "w" too ("el café", "der Bahnhof", "la mer")
          "t": {"en": ["hello", "hi"], "ru": ["привет", "здравствуйте"]},   // first = main meaning; all are accepted
          "pic": ""                   // optional picture key from tools/pics.py (apple, bread, water, coffee, …) when the word IS that thing
        }
      ],
      "grammar": [
        {
          "id": "ser_present",
          "title": {"en": "To be: ser", "ru": "Глагол ser – «быть»"},
          "note": {"en": "2–5 short plain sentences explaining the rule for a beginner.", "ru": "То же по-русски, естественным языком."},
          "table": [["yo", "soy"], ["tú", "eres"]],          // optional: rows of 2–3 cells, target forms
          "examples": [{"s": "Soy Ana.", "t": {"en": "I'm Ana.", "ru": "Я Ана."}}],
          "drills": [
            {
              "s": "Yo ___ Ana.",          // exactly one ___ gap
              "a": "soy",                  // the right answer; must be in opts
              "opts": ["soy", "eres", "es"],   // 3–4 options
              "t": {"en": "I am Ana.", "ru": "Я Ана."},
              "why": {"en": "yo → soy", "ru": "yo → soy"}   // one short line shown after a mistake
            }
          ]
        }
      ],
      "sentences": [
        {
          "s": "Hola, soy Ana.",
          "tok": [],                  // ja/zh: the sentence cut into word tiles, joined they give "s" exactly; [] for languages with spaces
          "r": "",                    // romanization of the whole sentence for ja/zh/ko/ru
          "alt": [],                  // other correct ways to say it in the target language (accepted when typed)
          "t": {"en": ["Hello, I'm Ana.", "Hi, I am Ana."], "ru": ["Привет, я Ана."]}   // first = main; all accepted
        }
      ],
      "dialog": {
        "title": {"en": "At the café", "ru": "В кафе"},
        "lines": [
          {"who": "pet", "s": "¡Hola!", "tok": [], "r": "", "t": {"en": "Hi!", "ru": "Привет!"}},
          {"who": "local", "s": "…", "tok": [], "r": "", "t": {"en": "…", "ru": "…"}}
        ],
        "questions": [
          {"q": {"en": "What does Ana order?", "ru": "Что заказывает Ана?"},
           "opts": {"en": ["coffee", "tea", "water"], "ru": ["кофе", "чай", "воду"]}, "a": 0}
        ]
      }
    }
  ]
}
```

## Content rules
- A1 = 10 units with these themes and places (same order in every language):
  1 greetings, names, polite words – cafe · 2 people and family, "this is…" – home · 3 food and drink, ordering – bakery ·
  4 numbers 1–20, prices, buying – market · 5 in town, where is…, places – post · 6 travel and transport, tickets – station ·
  7 days, time, daily routine – school · 8 likes, hobbies, free time – park · 9 clothes, colours, weather – shop ·
  10 at the hotel, requests, help – hotel.
- Per unit: 14–18 words, 1–2 grammar topics (each 3+ examples, 6+ drills), 14–18 sentences, one dialog of 6–10 lines with 2 questions.
- Sentences use only words from this and earlier units plus the grammar taught so far, at most one new word. Short (3–9 words), natural, everyday.
- Grammar order follows how the language is really taught (es: ser/estar, gender, -ar verbs…; de: sein/haben, articles, verb second…; ja: です, は/が, を, ます-forms, counters…; zh: 是, 吗, 的, measure words…).
- Translations: natural, not word-for-word. Russian must read as native Russian; use the en dash «–», not «—». Give 1–3 variants.
- Words: put the articles in "w" for languages with gender. Verbs in the dictionary form. Give "pic" only for keys listed in tools/pics.py.
- The courses ar hi nl pl sv el he th follow their plan in tools/syllabus/<lang>.md. "r" is required for ar, he, hi, th, el;
  "tok" for th. Arabic and Hebrew are written right to left (the app lays their tiles out that way); Arabic short vowels and Hebrew points are never required in answers.
- ja: "w" in normal writing with kanji where a beginner meets them, "k" in kana, "r" in romaji. Every ja/zh sentence and dialog line has "tok".
- ko: spaces as in normal Korean, "r" filled. ru (the Russian course): "r" transliteration, stress is not marked.
- No brand names, no real famous people. Names of people are local and simple.

## Levels A2–C1 (units u11–u50)
Five levels of ten units each; the unit number fixes the level:
u1–u10 A1 · u11–u20 A2 · u21–u30 B1 · u31–u40 B2 · u41–u50 C1.
Each level builds on everything before it: never re-teach a word already listed in an earlier unit (word ids are unique across
the whole course, so are grammar ids), and use earlier vocabulary freely in sentences and dialogs.

Themes and places (same in every language; places only pick the building on the course map):
- **A2**: 11 shopping and clothes – shop · 12 cooking and recipes – market · 13 body and health, at the doctor – pharmacy ·
  14 holidays and travel plans – station · 15 my town, directions, services – post · 16 last weekend, telling what happened – home ·
  17 jobs and work – school · 18 weather and seasons, nature – park · 19 sport and hobbies – park · 20 plans, invitations, the future – hotel.
- **B1**: 21 life experiences and memories – home · 22 feelings and relationships – cafe · 23 studies and learning – school ·
  24 working life, a job interview – post · 25 media, news, the internet – museum · 26 environment and the city – park ·
  27 traditions, festivals, culture – market · 28 travel problems and complaints – station · 29 health and lifestyle – pharmacy ·
  30 stories, films and books – museum.
- **B2**: 31 opinions and debate – cafe · 32 society and change – school · 33 science and technology – museum ·
  34 money, economy, consumption – shop · 35 law, rules, rights – post · 36 arts and literature – museum ·
  37 history and memory – museum · 38 work: meetings, emails, negotiation – hotel · 39 global issues, climate, migration – station ·
  40 mind and wellbeing – pharmacy.
- **C1**: 41 idioms and figurative speech – cafe · 42 register: formal and casual, politeness – hotel · 43 academic language, arguing a point – school ·
  44 politics and public life – post · 45 humour, irony, wordplay – cafe · 46 philosophy and values – museum ·
  47 journalism and persuasion – museum · 48 business and negotiation – hotel · 49 psychology and human behaviour – pharmacy ·
  50 the language itself: dialects, slang, its history – market.

Sizes per unit: A2 18–20 words · B1 20–22 · B2 22–24 · C1 22–24; always 2 grammar topics (6+ drills each, 3+ examples),
16–18 sentences, one dialog (A2 8–10 lines, B1+ 10–14 lines) with 2–3 questions.
- Sentences grow with the level: A2 5–10 words, B1 6–14, B2 8–18, C1 8–22. Natural, the way people really talk or write at that level.
- Grammar follows how the language is really taught at that CEFR level (e.g. es A2 pretérito/imperfecto, B1 subjuntivo presente,
  B2 subjuntivo imperfecto and conditionals, C1 nuance of aspect, register, connectors; de A2 Perfekt, Dativ, B1 Nebensätze, Konjunktiv II,
  B2 Passiv, Partizipialattribute, C1 Nominalstil; ja A2 て-form uses, plain form, B1 conditionals ば/たら/なら, passive, B2 causative-passive,
  keigo, C1 written style, nuance particles; zh A2 了/过/着, 比, B1 把/被, complements, B2 formal connectors, 成语 basics, C1 written register, 成语).
- At B2–C1 a unit may have set phrases and idioms as "words" (w = the whole phrase, id in snake_case).
- Do not repeat example names and situations from earlier units more than needed; keep each unit's dialog its own little scene.

## tips.json (one per language)
Advice for living with the language outside the app, by level: what to watch, listen to, read, how to speak and write, habits.
```jsonc
{ "tips": [
  { "level": "A1",                       // A1 A2 B1 B2 C1
    "kind": "watch",                     // watch listen read speak write habit
    "text": {"en": "…", "ru": "…"},      // 1–3 sentences: concrete and doable today, why it helps
    "find": "…" }                        // optional: what to search for (a real, well-known show, podcast, channel, book or site
                                         // you are certain exists and suits the level; otherwise leave "" and describe the kind of thing)
]}
```
8–10 tips per level (40–50 in all), mixed kinds. No links. Never invent a resource: if unsure, describe the kind
("children's cartoons you already know, dubbed into Spanish", "a podcast for learners with slow speech") instead of naming one.

## Articles: guide/articles.json (general) and course/<lang>/guide.json (per language)
Short readable articles on *how* to learn, shown in the in-app library «Читальня». Same shape in both files:
```jsonc
{ "articles": [
  { "id": "spacing",                       // unique, snake_case
    "topic": "memory",                     // memory input output habit level  (per-language files: script sound trap practice culture)
    "level": "",                           // "" = for everyone, or the level it becomes useful from: A1 A2 B1 B2 C1
    "min": 4,                              // minutes to read, 2–6
    "title": {"ru": "…", "en": "…"},
    "lead":  {"ru": "…", "en": "…"},       // one or two sentences: why read this
    "body":  {"ru": ["…"], "en": ["…"]},   // blocks: plain paragraph; "## " a subheading; "- " a bullet; "> " the key idea, shown highlighted
    "try":   {"ru": "…", "en": "…"} }      // one concrete thing to do today, in or out of the app
]}
```
Body 250–600 words per language. Native, warm, plain language, no hype, no links; cite research only in general words
("experiments on memory show…") unless the finding is famous and certain (Ebbinghaus forgetting curve, testing effect).
Per-language guide.json is written only in the bases the course is studied from (en: only ru; ru: only en; others both).
Russian uses «–», never «—».
