<div align="center">

<img src="docs/logo.png" width="96" alt="Echoling logo" />

# Echoling

### Learn a language from zero to C1 – free, with pets that grow along

[Website](https://bigdevwhale.github.io/stillcraft/apps/echoling/) · [Download APK](https://github.com/bigdevwhale/echoling/releases/latest/download/Echoling.apk) · [Русский](README.ru.md) · [Changelog](CHANGELOG.md)

[![Android CI](https://github.com/bigdevwhale/echoling/actions/workflows/android.yml/badge.svg)](https://github.com/bigdevwhale/echoling/actions/workflows/android.yml)
![Android 9+](https://img.shields.io/badge/Android-9%2B-3C9D50?logo=android&logoColor=white)
![UI](https://img.shields.io/badge/UI-EN%20%7C%20RU-6C77B6)
[![License: MIT](https://img.shields.io/badge/license-MIT-4C7A35)](LICENSE)

</div>

Echoling teaches a language from the first word to C1: words, grammar, listening, speaking, reading and short dialogues, with spaced repetition for everything you learn. Each language is a town across the river, and every lesson is a step down its streets. Your pets are words that are hard to translate: Japanese komorebi (sunlight through leaves), Spanish sobremesa (the long talk at the table after a meal), Russian toska. They eat what you learn, grow up and start talking with you. No ads, no account, no paywall.

<p align="center">
<img src="docs/screenshots/en/1-shore.png" width="200" alt="Your terrace in the town">
<img src="docs/screenshots/en/2-course.png" width="200" alt="The course">
<img src="docs/screenshots/en/3-lesson.png" width="200" alt="A lesson">
</p>

## Languages

Spanish, French, German, Italian, Portuguese, Turkish, Japanese, Korean, Chinese, Arabic, Hindi, Dutch, Polish, Swedish, Greek, Hebrew and Thai, from English or from Russian. English is studied from Russian, and Russian from English. The interface speaks the language you learn from.

Every course runs from A1 to C1 in 50 chapters: about 5,800 words, 2,100 sentences, 100 grammar topics with drills, a dialogue and a reading text in every chapter. Japanese, Chinese, Korean, Arabic, Hindi, Greek, Hebrew and Thai also teach their writing, sign by sign, inside the word lessons.

## How it works

- **Short lessons of many kinds.** New words with pictures and audio, picking the meaning, listening, matching pairs, building a sentence from tiles, typing a translation or a dictation, filling a gap in a rule, speaking (through the phone's own recogniser), dialogues and reading with questions.
- **Mistakes are explained.** A wrong answer says what went wrong – the word order, a missing article, another form of the word, a slip in the letters – and comes back at the end of the lesson.
- **Spaced repetition.** Every word, sentence, rule and sign is a card scheduled by FSRS. *Practice* gathers what is due, your mistakes, listening, speaking and grammar drills.
- **A placement test.** Already know some? Take the test and start where you are, or test out of any chapter.
- **Your own decks.** Import an Anki deck (.apkg, .colpkg) or a CSV/TSV table and study it with the same scheduler. Share a word from any app, or select text and pick *Echoling*, to add it to *My words*.
- **Pets.** 63 species, three per language plus wanderers. Each has a knack: Komorebi brings more food in the morning, Nunchi hints at the right choice. A team of three eats what you learn, grows from baby to grown up, and goes from babbling to words to phrases from your own course.
- **Eggs come from moments.** Rain in your town, a full moon, a lesson after dinner, a hard test. An egg hatches after three lessons.
- **No guilt.** The weekly flame wants five days of study out of seven, not every day. Feathers buy new views of your town, and the pets send a note every day and a longer letter at weekends.

<p align="center">
<img src="docs/screenshots/en/4-reading.png" width="200" alt="Reading">
<img src="docs/screenshots/en/5-practice.png" width="200" alt="Practice">
<img src="docs/screenshots/en/6-pets.png" width="200" alt="Pets">
</p>

## Install

Download [Echoling.apk](https://github.com/bigdevwhale/echoling/releases/latest/download/Echoling.apk) on a phone with Android 9 or newer, open it and allow installs from that source when Android asks.

## Privacy

Everything stays on the phone. The only network request is the weather for eggs, and only if you pick a town (Open-Meteo, with just its coordinates). Speech goes through the phone's own recogniser and voice. See [PRIVACY.md](PRIVACY.md).

**Lingvale** is our own app, a village where the pets of all our apps live together. If it is installed, Echoling answers it and only it, checked by its signature: it sends the pets, the minutes of study per day and the last week's lessons, never your words or answers.

## Building

```
./gradlew assembleDebug                  # app.echoling.dev
./gradlew assembleDebug -Pdemo           # weeks of study and a grown team (app.echoling.demo)
./gradlew assembleDebug -Pdemo -Pshots   # the same, without tips or motion, for screenshots
python tools/check_course.py             # checks every course in app/src/main/assets/course
python tools/coverage.py                 # every word a sentence uses is taught before it
python tools/gen_art.py [sheet]          # draws art sheets with Codex
python tools/cut.py [sheet]              # cuts the sheets into drawables
```

Courses follow [docs/COURSE_FORMAT.md](docs/COURSE_FORMAT.md). The art was drawn with Codex image generation, and the course texts were written and checked for this app.

Part of [StillCraft](https://bigdevwhale.github.io/stillcraft/) – small free apps without ads.

## License

MIT
