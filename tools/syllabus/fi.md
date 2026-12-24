# Finnish course plan – `fi`

Course head: `{"lang": "fi", "tts": "fi-FI", "spaces": true, "bases": ["en", "ru"]}`.
Every chapter writer reads this file, `docs/COURSE_FORMAT.md` and the Spanish chapter with the same number
(`app/src/main/assets/course/es/uN.json`). The Spanish chapter gives the **shape and size** (sections, number of words,
sentences, dialog and reading lines, kinds of scenes); this file gives the **Finnish choices**. Where the two disagree,
this file wins. Section keys, titles and topics come from `app/src/main/assets/course/sections.json` (shared by all languages):
copy the Spanish chapter's `sections` keys and fill them with your own word ids and grammar ids.

---

## 1. Conventions

### 1.1 Written norm: standard Finnish (kirjakieli), spoken Finnish explained

The course teaches **standard written Finnish** (*kirjakieli*, also the neutral form of careful speech, *yleiskieli*) – what the
`fi-FI` voice reads, what is in newspapers and on signs. Real Finns, however, talk in **puhekieli** (`mä oon`, `sä tuut`, `me mennään`).
The fixed choices:

| Where | Form | Example |
|---|---|---|
| `w`, `sentences`, `reading`, drills, examples | kirjakieli only | `Minä olen kotona.` `Me menemme kauppaan.` |
| Dialogs u1–u41 | kirjakieli, but the everyday speech words listed below are fine | `Moi! Kiitti, ihan hyvin.` |
| Dialogs u42, u45, u50 (casual speakers only) | puhekieli, consistent inside one speaker | `Mä en tiiä. Onks sulla aikaa?` |
| Grammar notes from u1 on | one extra line "In speech you will hear…" where it matters | `minä olen → mä oon`, `me menemme → me mennään` |

Everyday speech words that may appear in any dialog (and be taught as words with a "colloquial" hint in `t`): `moi`, `moikka`,
`hei hei`, `kiitti`, `joo`, `juu`, `no`, `niin`, `ai`, `okei`, `tosi` (= very), `kiva`, `ihan` (= quite, totally), `aika` (= rather).
Never write `mä, sä, oon, -ks, mun, sun, me mennään (as "we go")` outside u42/u45/u50 lines and grammar-note side remarks.

Spelling details:
- Always write `ä ö` (never `a o`, `ae oe`); `å` only in Swedish-origin names (`Åbo` is not used – write `Turku`).
- **Vowel length and double consonants are meaning** (`tuli` fire / came, `tuuli` wind, `tulli` customs; `kuka` who, `kukka` flower):
  double-check every word.
- Lower case: weekdays, months, languages, nationalities, festivals as common nouns: `maanantai`, `tammikuu`, `suomi` (the language),
  `suomalainen`, `joulu`, `juhannus`, `vappu`. Capital: countries, towns, names: `Suomi` (the country), `Venäjä`, `Helsinki`, `Anna`.
  `itsenäisyyspäivä` lower case.
- Dates: `6.12.` or `6. joulukuuta`, `kuudes joulukuuta`; time: `kello kahdeksan`, `klo 14.30` (full stop, not colon);
  decimal comma `2,5 kiloa`; prices `3,50 euroa` (write `euroa`, not `€`, in A1–A2 sentences).
- In A1 write numbers 1–20 as words in sentences (`kolme omenaa`); prices and larger numbers may use digits.
- Pronoun drop: Finnish may drop `minä, sinä, me, te` (the ending shows the person); `hän, he` are never dropped.
  **u1–u5**: write the pronoun in `s` (`Minä olen Anna.`) and put the dropped version into `alt` (`Olen Anna.`).
  **From u6 on**: write it the natural way (pronoun usually dropped unless stressed: `Menen kotiin.`) and put the version with the
  pronoun into `alt`.

### 1.2 Romanization
None. Finnish uses the Latin alphabet: `"r": ""`, `"k": ""`, `"tok": []` everywhere.

### 1.3 What goes into `"w"`
Finnish has **no articles and no grammatical gender**. The dictionary form is:
- **Nouns and adjectives: nominative singular**: `talo`, `kahvi`, `iso`, `punainen`.
  If the inflection stem is not simply nominative + ending (consonant gradation, `-e` / `-nen` / `-si` / `-s` / `-is` / `-us` / `-in` / `-ton`
  words, old e-stems), add **genitive and partitive singular in brackets** (brackets are ignored by the app):
  `kauppa (kaupan, kauppaa)`, `käsi (käden, kättä)`, `vesi (veden, vettä)`, `huone (huoneen, huonetta)`, `nainen (naisen, naista)`,
  `vieras (vieraan, vierasta)`, `kaunis (kauniin, kaunista)`, `työtön (työttömän, työtöntä)`. Regular words (`talo`, `kahvi`, `omena`) get no brackets.
- **Plural-only nouns**: nominative plural: `housut`, `sakset`, `farkut`, `silmälasit`, `häät`, `kasvot`, `rappuset` (g = `pl`).
- **Verbs: the first infinitive** (`-a/-ä`, `-da/-dä`, `-la/-lä`, `-na/-nä`, `-ra/-rä`, `-ta/-tä`): `puhua`, `olla`, `syödä`, `tulla`,
  `haluta`, `tarvita`, `vanheta`. Brackets: **u1–u15** add the minä-form when it is not just the stem + `-n` of a plain type 1 verb:
  `tehdä (teen)`, `ottaa (otan)`, `tulla (tulen)`, `haluta (haluan)`; plain `puhua`, `asua` get none.
  **From u16 on** every new verb gets `(minä-form, hän-past)`: `puhua (puhun, puhui)`, `tehdä (teen, teki)`, `ostaa (ostan, osti)`.
- **Gender pairs**: Finnish person nouns cover both sexes: Spanish `el vecino, la vecina` → `naapuri` (one entry, translated
  "neighbour" / «сосед, соседка»). Only real pairs get two entries: `äiti / isä`, `poika / tyttö`, `veli / sisko`, `mies / nainen`,
  `täti / setä, eno` (`setä` father's brother, `eno` mother's brother). Never `-tar` forms (`opettajatar`, `myyjätär`).
  Nationalities: `suomalainen` (person, also adjective), language `suomi` – two different words.
- **Phrases**: as said: `hyvää huomenta`, `ole hyvä`, `kiitos paljon`, `anteeksi`, `mitä kuuluu`, `hauska tutustua`, `minulla on`.
- **Postpositions** are words in their own right: `vieressä`, `edessä`, `takana`, `kanssa`, `ilman`, `jälkeen`, `ennen`, `takia`.
  Case endings are never words.
- **`f` (very important in Finnish)**: the app finds a word in a sentence only by exact whole forms. For every word list in `"f"`
  every other form (lower case, with clitics as written) that occurs in **this chapter's** sentences, dialog and reading:
  `kauppa` → `f: ["kaupassa", "kauppaan", "kaupasta"]`, `olla` → `["olen", "olet", "on", "onko", "ole"]`, `minä` → `["minun", "minulla", "minua"]`.
  Forms in brackets in `w` are not matched: repeat them in `f` if they occur. A form shared by two words (`tuli`: fire / came)
  goes to the word it means there.

### 1.4 `"g"` values
- `"pl"` – plural-only nouns written in the plural: `housut`, `sakset`, `häät`, `kasvot`.
- `""` – everything else. Finnish has no gender: never `m`, `f` or `n`.

### 1.5 Word ids
`[a-z0-9_]`, ASCII only, lower case, spaces → `_`. Letters: **ä → a, ö → o, å → a**, é → e. No articles exist. Brackets are left out;
clitics written as part of a fixed phrase stay. Examples:

| w | id |
|---|---|
| talo | `talo` |
| käsi (käden, kättä) | `kasi` |
| hyvää huomenta | `hyvaa_huomenta` |
| tehdä (teen) | `tehda` |
| jäätelö | `jaatelo` |
| ole hyvä | `ole_hyva` |
| housut | `housut` |
| mitä kuuluu? | `mita_kuuluu` |
| pitää huolta | `pitaa_huolta` |
| hauska tutustua | `hauska_tutustua` |

- Homographs and ASCII clashes: the first meaning taught gets the plain id; a later one adds a short English gloss:
  `kuusi` (six) → `kuusi_spruce`, `kuu` (moon) → `kuu_month`, `palaa` (burn) → `palaa_return`, `voi` (oh!) vs `voi_butter`
  (the verb is `voida`); `tuli` (fire) is free because the verb's id is `tulla`. The same rule settles ASCII clashes
  (`tähti` star vs `tahti` pace → `tahti` for the first one taught, `tahti_pace` for the later).
- Ids are unique across the **whole course**. You only see your chapter, so: translate the Spanish chapter's words (that list is already
  unique across the Spanish course) and, where two Spanish words collapse into one Finnish word that an earlier chapter must already
  have taught, **do not list it again**: replace it with another word that fits the same section. Known collapses:
  `ser/estar → olla`, `tú → sinä`, `usted/ustedes/vosotros → te`, `hay → on`, `tener → minulla on` (u2 phrase), `tomar/coger → ottaa`,
  `llevar → viedä / kantaa / pitää päällä` (choose by meaning), `mucho/muy → paljon / hyvin / tosi`, `su/sus → hänen / heidän`.
  Spanish prepositions `en, a, de, con, por, para` and articles `el, la, un, una` are **not words** in Finnish: replace them with a
  section word (`kanssa` and `ilman` are real postposition/preposition words; `kanssa` belongs to u2, `ilman` to u3).
  Finnish distinguishes some pairs Spanish also has: `saber / conocer → tietää / tuntea`, `jugar / tocar → pelata, leikkiä / soittaa`,
  `pedir / preguntar → pyytää / kysyä` – keep both.
- Basic words owned by u1–u3 only: `olla`, `ja`, `ei`, `kyllä`, `minä`, `sinä`, `hän`, `me`, `te`, `he`, `se`, `tämä`, `mikä`, `kuka`,
  `mutta`, `tai` (u1); `minulla on`, `kanssa`, `minun`, `sinun`, `hänen` (u2); `ilman`, `vähän`, `paljon` (u3).

### 1.6 Address: `sinä` by default
Modern Finland uses **`sinä` with almost everybody**: colleagues, the boss, neighbours, shop staff, doctors, teachers.
`Te` (formal "you", verb in 2nd plural: `Voisitteko auttaa?`) is used to elderly strangers, in some formal service settings and in
very formal letters; it is taught in u42 and may appear earlier only in a hotel or official dialog line if the Spanish scene uses
`usted` with an elderly person. Service staff often avoid both with passive or zero-person forms: `Saako olla muuta?`
`Mitä saisi olla?` – use these in shop and café dialogs. Plural you is `te`.
Politeness comes from the conditional (`Saisinko…?`, `Voisitko…?`, `Haluaisin…`), `kiitos`, `ole hyvä`, `anteeksi`.
**Translations**: render `sinä` to a stranger, a shop assistant, a doctor or an official as «вы» in Russian (natural Russian),
and `sinä` between friends, family and children as «ты». English "you" as usual.

### 1.7 Punctuation and quotes
- Quotes in readings: Finnish `”…”` (the same right-hand mark on both sides): `Hän sanoi: ”Tule sisään!”`
  Russian translations use «…», English "…".
- No `¿ ¡`. Ordinary `?` and `!`; Finns use `!` sparingly – prefer `.` in calm statements and greetings (`Hei.` / `Hei!` both fine).
- **Comma before every subordinate clause**: `että, kun, koska, jos, vaikka, joka, mikä, missä, kunnes, jotta, ettei`, and before
  indirect questions (`En tiedä, missä hän asuu.`). Comma before `mutta`, `vaan`, `sillä`. **No comma before `ja` and `tai`**
  (even between two main clauses).
- Ellipsis `...` as in the Spanish files; dash in Finnish text: ` – ` (en dash with spaces).
- Russian text: en dash «–» only, never «—».

### 1.8 Names and places
Female (20): Aino, Liisa, Sanna, Eeva, Laura, Helmi, Kaisa, Riikka, Tiina, Satu, Minna, Hanna, Elina, Kirsi, Venla, Siiri, Johanna, Pirjo, Marjatta, Aila.
Male (20): Mikko, Matti, Jussi, Pekka, Antti, Juha, Ville, Lauri, Teemu, Janne, Eero, Heikki, Tuomas, Olli, Kalle, Aleksi, Jari, Sami, Topi, Veikko.
Surnames if needed: Virtanen, Korhonen, Nieminen, Mäkinen, Hämäläinen, Laine, Heikkinen, Koskinen, Järvinen, Lehtonen.
Names inflect: `Mikon äiti`, `Annalle`, `Pekalla`, `Liisan kanssa` – list the inflected forms of names only in sentences, never as words.
Spread the names: u1–u10 mainly the first five of each list, u11–u20 the next five, u21–u30 the next five, u31–u50 the last five
plus surnames (3–5 names per chapter; others may appear in passing).

Places (20) with their cases – **learn the `-lla` places**:

| Place | where (missä) | to (mihin) | from (mistä) |
|---|---|---|---|
| Helsinki | Helsingissä | Helsinkiin | Helsingistä |
| Espoo | Espoossa | Espooseen | Espoosta |
| Tampere | **Tampereella** | Tampereelle | Tampereelta |
| Turku | Turussa | Turkuun | Turusta |
| Oulu | Oulussa | Ouluun | Oulusta |
| Jyväskylä | Jyväskylässä | Jyväskylään | Jyväskylästä |
| Kuopio | Kuopiossa | Kuopioon | Kuopiosta |
| Lahti | Lahdessa | Lahteen | Lahdesta |
| Pori | Porissa | Poriin | Porista |
| Joensuu | Joensuussa | Joensuuhun | Joensuusta |
| Rovaniemi | **Rovaniemellä** | Rovaniemelle | Rovaniemeltä |
| Vaasa | Vaasassa | Vaasaan | Vaasasta |
| Porvoo | Porvoossa | Porvooseen | Porvoosta |
| Hämeenlinna | Hämeenlinnassa | Hämeenlinnaan | Hämeenlinnasta |
| Savonlinna | Savonlinnassa | Savonlinnaan | Savonlinnasta |
| Lappeenranta | Lappeenrannassa | Lappeenrantaan | Lappeenrannasta |
| Kotka | Kotkassa | Kotkaan | Kotkasta |
| Hanko | Hangossa | Hankoon | Hangosta |
| Inari | Inarissa | Inariin | Inarista |
| Lappi (region) | Lapissa | Lappiin | Lapista |

Countries: `Suomessa, Ruotsissa, Virossa, Englannissa`, but **`Venäjällä, Venäjälle, Venäjältä`**. Also the outdoors and Finnish life:
`mökki, sauna, järvi, metsä, saari, tunturi, ranta`.
Never use real famous people or brand names (no shop chains, no car makes, no apps): `kauppa`, `kahvila`, `verkkokauppa`, `ruokakauppa`.

### 1.9 Spanish things Finnish does not have – and what to do

| Spanish reference has | In Finnish chapters |
|---|---|
| `el/la/un/una`, gender agreement | No articles, no gender. Definiteness is shown by word order and case (`Pöydällä on kirja` a book / `Kirja on pöydällä` the book) and by `se`, `tämä`. |
| ser vs estar | One verb `olla`. Ser/estar slots become cases and existential sentences (see plan). |
| `tener` | No verb "have": `minulla on` (adessive + `on`). |
| Prepositions `en, a, de, con, para` | **Cases**: `-ssa, -sta, -Vn/-hVn/-seen, -lla, -lta, -lle, -na, -ksi`; postpositions with genitive (`talon edessä`). |
| Personal endings | Yes, like Spanish: `puhun, puhut, puhuu, puhumme, puhutte, puhuvat`; plus a **conjugated negative verb** `en, et, ei, emme, ette, eivät`. |
| Subjunctive (all of B1–B2) | No subjunctive. Its slots are filled by the **conditional** `-isi-`, `jotta`, `että` + conditional, participle constructions, `kunpa`. |
| Preterite vs imperfect, aspect | One past tense (imperfekti) plus perfect and pluperfect. Aspect is shown by the **object case**: `Luin kirjaa` (was reading) / `Luin kirjan` (read it through). |
| Future tense | None: present + time word, total object, `aikoa`, formal `tulla + -maan`. |
| `gustar` | `pitää` + elative (`Pidän kahvista`), colloquial `tykätä` + elative. |
| Clitic pronouns lo, la, se lo | Object pronouns `minut, sinut, hänet, meidät, teidät, heidät`, `sen`, `ne`; no clitic doubling. |
| Reflexive `se` | Derived verbs `-UtUA` (`pukeutua`, `istuutua`) and `itse`. |
| `se` impersonal / passive with `se` | The **Finnish passive** (`Suomessa juodaan paljon kahvia`) and the **zero person** (`Täällä voi uida`). |
| tú/usted, vosotros/ustedes | `sinä`, `te` (see 1.6). |
| Spanish food, places, festivals | Finnish ones: `ruisleipä, karjalanpiirakka, pulla, korvapuusti, lohikeitto, mustikkapiirakka, mämmi, laskiaispulla, joulutorttu`, `sauna, mökki, kesämökki, kota`, `juhannus, vappu, joulu, pääsiäinen, itsenäisyyspäivä, laskiainen`, `talkoot, jokamiehenoikeus, kaamos, ruska, sisu`. |

Finnish-specific things the plan adds: **vowel harmony**, **consonant gradation**, the 15 cases (6 locatives, partitive, genitive,
essive, translative; abessive, instructive, comitative at C1), the **partitive** (mass, quantity, negation, ongoing action),
**total vs partial object**, the **negative verb**, six **verb types**, **possessive suffixes**, **clitics** `-ko/-kö, -kin/-kaan, -han/-hän, -pa/-pä`,
four **infinitives** and six **participles** (sentence-shortening constructions), the **passive** and the **zero person**, the
**potential mood**, word order for focus, and puhekieli. Stress is always on the first syllable – mention it, never mark it.

### 1.10 Grammar notes, examples, drills
- Titles: English as in the plan; Russian natural (e.g. «Партитив: kahvia, vettä», «Где? Падежи на -ssa и -lla»).
- Notes: 2–5 plain sentences per base, with the rule, one Finnish example and, where useful, a comparison with English or Russian
  (Russians know cases: say which Russian case a Finnish one resembles, and where it doesn't).
- Write endings with capital harmony letters only in tables and notes: `-ssA` = `-ssa/-ssä`, `-UtUA`; in drills and examples always the real form.
- Tables: rows of 2–3 cells of Finnish forms: `["talo", "talossa", "talosta"]`, `["minä", "olen", "en ole"]`.
- Drills: one `___`; 3–4 options that are **real Finnish forms** of the same word (`kaupassa / kauppaan / kaupasta`), the right one
  among them; `why` one short line (`missä? → -ssa`, `gradation: pp → p`, `negation → partitive`).
- Russian terms to use consistently: падеж; партитив, генитив, номинатив, инессив (-ssa), элатив (-sta), иллатив (-Vn), адессив (-lla),
  аблатив (-lta), аллатив (-lle), эссив (-na), транслатив (-ksi), абессив, инструктив, комитатив; гармония гласных; чередование
  ступеней согласных (сильная/слабая ступень); тип глагола; отрицательный глагол; тотальный/частичный объект; притяжательный суффикс;
  клитика (частица -ko, -kin, -han); имперфект, перфект, плюсквамперфект; кондиционал (условное наклонение); императив; потенциал;
  пассив; нулевое лицо; причастие (активное/пассивное, агентивное); инфинитив I–IV; конструкция-заместитель придаточного
  (lauseenvastike); разговорный язык (puhekieli).
- Translations: natural, not word for word. Finnish perfect `Olen asunut täällä viisi vuotta` → "I have lived here for five years" /
  «Я живу здесь пять лет». `hän` → he or she from context; if unclear, choose by the name in the scene.

---

## 2. Grammar plan (u1–u50)

Format: **uN · level · theme – place** (Spanish sizes: words · sentences · dialog lines · reading lines), then the topics:
`id` – English title – what it covers. Ids are final; do not rename them. Put each grammar id into the section that fits it.
Nothing may be re-taught as a topic later; later chapters use earlier grammar freely.

### A1 (u1–u10)

**u1 · A1 · greetings, names, polite words – cafe** (es: 64 w · 30 s · dialog 9 · reading 10)
- `fi_olla_present` – I am: pronouns and olla – `minä olen, sinä olet, hän on, me olemme, te olette, he ovat`; `Minä olen Anna`, `Olen suomalainen`; negative `en ole, ei ole` as set forms; `Nimeni on…` / `Minun nimeni on…` as a phrase.
- `fi_ko_questions` – Are you…? Questions with -ko/-kö and question words – the clitic on the verb (`Oletko sinä Mikko?`, `Onko hän suomalainen?`), answering with the verb (`Olen.` / `En ole.`); `kuka, mikä, mitä kuuluu, mistä olet kotoisin`; vowel harmony of `-ko/-kö` (first look).

**u2 · A1 · people and family, "this is…" – home** (70 · 30 · 8 · 9)
- `fi_minulla_on` – I have: minulla on – no verb "have": `minulla, sinulla, hänellä, meillä, teillä, heillä` + `on`; `Onko sinulla sisko?`, `Minulla ei ole lasta` (negation: `ei ole` + partitive as a set chunk); like Russian «у меня есть».
- `fi_genitive_possession` – Anna's mother: the genitive -n – `Annan äiti`, `Mikon koira`; `minun, sinun, hänen, meidän, teidän, heidän`; `minun äitini`, `sinun isäsi` as fixed pairs (full possessive suffixes in u22); `Tämä on…` to introduce people.

**u3 · A1 · food and drink, ordering – bakery** (71 · 30 · 8 · 9)
- `fi_partitive_mass` – Some coffee: the partitive – mass nouns and "some" take `-a/-ä, -ta/-tä` (`kahvia, vettä, teetä, leipää, maitoa`); `Haluan kahvia`, `Saanko teetä?`, `kuppi kahvia`, `pala kakkua`, `vähän / paljon` + partitive; like Russian «воды», «немного хлеба».
- `fi_present_endings` – I want, you take: personal endings – stem + `-n, -t, -V, -mme, -tte, -vat/-vät` on types 1–2 (`ottaa, ostaa, syödä, juoda`); `haluta → haluan` as a word to learn; the negative `en ota, et juo, ei syö` (negative verb + stem); stress on the first syllable.

**u4 · A1 · numbers 1–20, prices, buying – market** (69 · 30 · 9 · 9)
- `fi_numbers_partitive` – Two apples: numbers and the partitive – `yksi … kaksikymmentä`, `-toista` for 11–19; after numbers 2+ the noun is partitive singular (`kaksi omenaa, kolme euroa`) but the verb with a number subject is singular; `Paljonko se maksaa? Se maksaa viisi euroa`; `kilo omenoita` only as a chunk.
- `fi_negative_verb` – I don't buy: the negative verb – `en, et, ei, emme, ette, eivät` + the stem for all verbs met so far (`En osta`, `Eivät ne maksa paljon`); `Ei kiitos`; in a negative sentence the object goes partitive (`En osta omenaa`).

**u5 · A1 · in town, where is…, places – post** (78 · 30 · 8 · 10)
- `fi_missa_inessive_adessive` – Where? -ssa and -lla – `Missä posti on?`, inside/in a town `-ssa/-ssä` (`postissa, Helsingissä`), on a surface/at an open place `-lla/-llä` (`torilla, asemalla, kadulla, Tampereella`); vowel harmony `a/ä`; existential order `Torilla on kahvila` vs `Kahvila on torilla`.
- `fi_consonant_gradation` – Kauppa, kaupassa: consonant gradation – `kk → k, pp → p, tt → t, k → – , p → v, t → d, nk → ng, nt → nn, lt → ll`: strong grade in the nominative, weak before a closed syllable (`kauppa → kaupassa`, `katu → kadulla`, `pankki → pankissa`, `Turku → Turussa`).

**u6 · A1 · travel and transport, tickets – station** (74 · 30 · 9 · 9)
- `fi_mihin_illative_allative` – Where to? -Vn and -lle – illative `-Vn, -hVn, -seen` (`Helsinkiin, Turkuun, kauppaan, maahan, Espooseen`) and allative `-lle` (`asemalle, laiturille, Tampereelle`); `Mihin juna menee?`; `matkustaa junalla/bussilla` (by means: `-lla`).
- `fi_mista_elative_ablative` – Where from? -sta and -lta – `Helsingistä, junasta, asemalta, laiturilta, Rovaniemeltä`; `lähteä, tulla, nousta junaan / junasta`; the three-way system missä – mihin – mistä for inner and outer places in one table.

**u7 · A1 · days, time, daily routine – school** (65 · 30 · 8 · 9)
- `fi_clock_time` – What time is it? – `Paljonko kello on? Mitä kello on?`, `kello on kahdeksan`, `puoli yhdeksän` (= 8:30!), `varttia yli / vaille`, `kymmentä yli kolme`; days with `-na/-nä` (`maanantaina`), `aamulla, illalla, yöllä`, `tänään, huomenna`.
- `fi_verb_types` – Wake up, get up: verb types 3–6 – how to find the present stem: type 3 `tulla → tulen, nousta → nousen, mennä → menen`, type 4 `herätä → herään, haluta → haluan`, type 5 `tarvita → tarvitsen`, type 6 `vanheta → vanhenen`; routine verbs in all persons.

**u8 · A1 · likes, hobbies, free time – park** (78 · 30 · 8 · 9)
- `fi_pitaa_elative` – I like music: pitää + elative – `Pidän musiikista`, `Pidätkö jalkapallosta?`, `tykätä` (`Tykkään lukea`, everyday speech), `rakastaa` + partitive, `inhota`; why "like" needs `-sta`; `Mitä teet vapaa-ajalla?`.
- `fi_osata_voida` – Can: osata, voida, pystyä – know how (`Osaan uida`, `Osaatko soittaa kitaraa?`), be able/allowed (`Voin tulla`, `Voinko?`), manage (`pystyä` + `-maan`, as a chunk only: `En pysty tulemaan`; the form is taught in u15); verbs + first infinitive (`Haluan pelata`).

**u9 · A1 · clothes, colours, weather – shop** (84 · 30 · 8 · 10)
- `fi_plural_t_adjectives` – Red shoes: plural -t and adjective agreement – nominative plural `-t` on the weak stem (`kenkä → kengät, takki → takit`), `-nen → -set` (`punaiset`); the adjective takes the same case and number as the noun (`punainen takki, punaiset kengät, punaisessa takissa`); `Minkä värinen?`.
- `fi_weather_sataa` – It's raining: weather without a subject – `Sataa. Sataa lunta. Tuulee. Paistaa (aurinko).`, `On kylmä / kuuma`, `Ulkona on pakkasta`, `Millainen sää tänään on?`; no `se` and no `it` (trap for English speakers).

**u10 · A1 · at the hotel, requests, help – hotel** (67 · 30 · 9 · 10)
- `fi_postpositions_place` – Under the bed, next to the window: postpositions – genitive + `alla, päällä, vieressä, edessä, takana, välissä, lähellä, keskellä` (`sängyn alla, ikkunan vieressä`), and their `-lle/-lta` forms in a few chunks (`pöydälle, pöydän alle`).
- `fi_polite_requests` – Could you…? Polite requests – fixed conditional forms `Voisitko…?, Saisinko…?, Haluaisin…, Olisiko…?` (full conditional in u23), `kiitos, ole hyvä, anteeksi`; `voida` + first infinitive; politeness without `Te`.

### A2 (u11–u20)

**u11 · A2 · shopping and clothes – shop** (53 · 36 · 10 · 10)
- `fi_demonstratives_cases` – This, that: tämä, tuo, se – `tämä/tuo/se, nämä/nuo/ne` in the cases used in shops (`tätä paitaa, tuossa, tässä, tämän, nämä housut`); `tämä` close, `tuo` over there, `se` already mentioned (and "it").
- `fi_object_total_partial` – I'll take this one: the object – total object in genitive `-n` (`Otan tämän paidan` – the whole thing, the result) vs partitive (`Sovitan tätä takkia` – ongoing, partial, negative); plural total object in `-t` (`Ostan nämä kengät`); pronoun objects `minut, sinut, hänet`.

**u12 · A2 · cooking and recipes – market** (65 · 36 · 9 · 11)
- `fi_imperative` – Cut the onion! The imperative – 2nd singular = present stem without `-n` (`leikkaa, sekoita, lisää, keitä`), plural `-kaa/-kää` (`leikatkaa`), negative `älä/älkää` + stem/`-ko` (`älä polta, älkää unohtako`); object in the imperative is nominative (`Leikkaa sipuli!`) – preview, full rule u28.
- `fi_necessive_taytyy` – You must, you need: täytyy, pitää, tarvitse – genitive subject + `täytyy/pitää/on pakko` + infinitive (`Minun täytyy ostaa maitoa`), `ei tarvitse` = no need (`Sinun ei tarvitse tulla`), `ei saa` = must not.

**u13 · A2 · body and health, at the doctor – pharmacy** (77 · 36 · 10 · 10)
- `fi_health_expressions` – My head hurts: health phrases – `Päätä särkee`, `Minulla on kuumetta / flunssa`, `Jalkaan sattuu`, `Kurkku on kipeä`; `Miltä tuntuu?` + ablative (`Tuntuu pahalta`, `Näytät väsyneeltä`); no possessive with body parts when it's clear.
- `fi_noun_stem_types` – Käsi, käden: noun stem types – old e-stems (`käsi → käden, kättä`, `vesi`, `polvi → polven`), `-e` words (`huone → huoneen`), `-s` words with reversed gradation (`hammas → hampaan`, `rikas → rikkaan`), `-nen → -sen`; find the stem from the genitive.

**u14 · A2 · holidays and travel plans – station** (71 · 36 · 9 · 10)
- `fi_perfect` – I have booked: the perfect – `olla` + past participle `-nut/-nyt` (pl. `-neet`): `olen varannut, olet käynyt, olemme olleet`; negative `en ole käynyt`; `jo, vielä, koskaan, ikinä` (`Oletko koskaan käynyt Lapissa?`).
- `fi_partitive_plural` – Some clothes, many books: the partitive plural – `-ja/-jä, -ita/-itä` (`vaatteita, kirjoja, kenkiä, tuliaisia`); `paljon` + partitive plural (`paljon kirjoja`) vs `monta` + partitive singular (`monta kirjaa`); packing lists (`Otan mukaan sukkia`).

**u15 · A2 · my town, directions, services – post** (62 · 36 · 9 · 10)
- `fi_comparative` – Bigger, quieter: comparing – `-mpi` (`isompi, hiljaisempi, kalliimpi`), irregular `parempi, enemmän, vähemmän`, `kuin` (`Tampere on isompi kuin Turku`), comparative in cases (`isommassa kaupungissa`).
- `fi_ma_infinitive` – I'm going to buy stamps: the -maan/-masta form – verbs of motion + third infinitive: `Menen postiin hakemaan pakettia`, `Tulen pankista maksamasta laskua`, `Lähden kävelemään`; `käydä + -massa` for short visits (`Kävin kaupassa ostamassa leipää`).

**u16 · A2 · last weekend, telling what happened – home** (52 · 36 · 9 · 11)
- `fi_past_positive` – What I did: the past tense – the past marker `-i-` and its stem changes (`puhua → puhui`, `ostaa → osti`, `antaa → antoi`, `syödä → söi`, `tulla → tuli`, `haluta → halusi`, `tietää → tiesi`); `eilen, viime viikonloppuna, viime viikolla`.
- `fi_past_negative` – I didn't go: the negative past – `en/et/ei` + `-nut/-nyt`, plural `emme/ette/eivät` + `-neet` (`En käynyt ulkona`, `Emme siivonneet`); `ei ollut`, `ei ollut ketään` (chunk).

**u17 · A2 · jobs and work – school** (72 · 36 · 9 · 10)
- `fi_olla_massa_progressive` – I'm working on it: olla + -massa – `Olen töissä / kokouksessa`, `Hän on syömässä`, `Olen juuri lähdössä`, `parhaillaan`; Finnish usually needs no -ing: present tense covers it, `-massa` for "away doing".
- `fi_essive_translative` – As a teacher, to become a doctor: -na and -ksi – essive role/state (`Työskentelen opettajana`, `Olin lapsena…`), translative change/goal (`Haluan lääkäriksi`, `valmistua insinööriksi`, `tulla johtajaksi`); `ennen` + "used to" with the past (`Ennen tein yövuoroja`).

**u18 · A2 · weather and seasons, nature – park** (61 · 36 · 9 · 10)
- `fi_superlative` – The coldest: superlatives – `-in` (`kylmin, kaunein, pisin`), irregular `paras, eniten, vähiten`, `kaikkein`, in cases (`kylmimpänä päivänä`, `Suomen suurin järvi`).
- `fi_dates_ordinals` – In July, on the 5th: dates and ordinals – months `tammikuu…joulukuu` with `-ssa` (`heinäkuussa`), seasons with `-lla` (`talvella, keväällä, kesällä, syksyllä`), ordinals `ensimmäinen, toinen, kolmas … kahdeskymmenes`, dates `viides heinäkuuta`, `viidentenä heinäkuuta`.

**u19 · A2 · sport and hobbies – park** (68 · 36 · 9 · 11)
- `fi_habits_tapana` – Usually, used to: habits – `yleensä, usein, joskus, aina, ei koskaan`; `Minulla on tapana` + infinitive, `Minulla oli tapana` (used to), `käyn uimassa kahdesti viikossa`; adverbs in `-sti` (`nopeasti, hyvin`).
- `fi_duration_time` – For two years, two years ago: time expressions – duration partitive (`Pelasin kaksi vuotta`, `kaksi tuntia`), `sitten` (ago), `päästä` / `kuluttua` (in, from now), `-ssa` = within (`tunnissa`), `asti/saakka`, `alkaen`, `jo kolme vuotta`.

**u20 · A2 · plans, invitations, the future – hotel** (70 · 37 · 9 · 10)
- `fi_future_meaning` – I'll come tomorrow: talking about the future – no future tense: present + time word (`Tulen huomenna`), total object = will finish (`Luen kirjan huomenna`), `aikoa` + infinitive (plan), `tulla` + `-maan` (formal prediction, recognise only).
- `fi_lets_passive` – Let's go! Mennäänkö? – the passive form as "let's" (`Mennään kahville!`, `Lähdetään!`, `Mennäänkö elokuviin?`), inviting with `Haluaisitko…? Tuletko mukaan?`, answers `Mielelläni!`, `Kiitos, mutta en valitettavasti pääse`.

### B1 (u21–u30)

**u21 · B1 · life experiences and memories – home** (114 · 40 · 12 · 11)
- `fi_pluperfect` – Had done: the pluperfect – `olin/olit/oli` + `-nut/-neet` (`Kun tulimme, juna oli jo lähtenyt`), negative `en ollut nähnyt`; order of past events, `sen jälkeen kun`, `jo`.
- `fi_perfect_vs_past` – Olen asunut or asuin? – perfect for time up to now (`Olen asunut täällä kymmenen vuotta` = still here; Russian present), past for finished, dated time (`Asuin Oulussa vuonna 2010`), perfect for experience (`Olen käynyt Lapissa`).

**u22 · B1 · feelings and relationships – cafe** (121 · 40 · 12 · 11)
- `fi_possessive_suffixes` – My friend: possessive suffixes – `-ni, -si, -nsa/-nsä (-Vn), -mme, -nne, -nsa` on the stem (`ystäväni, ystävällesi, kotonaan`), the pronoun may drop for 1st/2nd person (`ystäväni`), 3rd person: `hänen ystävänsä` (someone else) vs `ystävänsä` (his/her own, = Russian «свой»).
- `fi_emotion_verbs_cases` – Afraid of, in love with: feelings and their cases – `pelätä` + partitive, `rakastaa` + partitive, `ihastua / rakastua` + illative, `suuttua` + allative, `olla vihainen` + allative, `olla ylpeä / huolissaan` + elative, `minulla on ikävä` + partitive, `kaivata`.

**u23 · B1 · studies and learning – school** (125 · 40 · 12 · 11)
- `fi_conditional` – Would, should: the conditional – `-isi-` in all persons and types (`opiskelisin, voisit, tekisi, olisimme`), negative `en opiskelisi`; advice `Sinun pitäisi lukea enemmän`, `Kannattaisi…`, `Olisi hyvä, että…`; wishes `Haluaisin oppia`.
- `fi_relative_joka` – The course which…: the relative pronoun joka – `joka, jonka, jota, jossa, josta, johon, jolle, jolta, jolla`, plural `jotka, joita, joissa…`; the case comes from its own clause (`kurssi, jota käyn`; `opettaja, jolta kysyin`); comma before it.

**u24 · B1 · working life, a job interview – post** (115 · 40 · 13 · 12)
- `fi_plural_cases` – In many companies: plural cases – the plural `-i-` before case endings (`yrityksissä, kielillä, taidoista, asiakkaille`), stem changes `a → o/–`, `i → e`, genitive plural `-en, -iden/-itten, -jen` (`asiakkaiden, kielten/kielien`).
- `fi_minen_nouns` – Teamwork, serving customers: -minen nouns – verb → noun `-minen` (`palveleminen, oppiminen`), as a subject (`Uiminen on terveellistä`) and with cases (`Pidän asiakkaiden palvelemisesta`, `Olen kiinnostunut kehittämisestä`); `-us/-ys` nouns as fixed words (`kokemus, koulutus`).

**u25 · B1 · media, news, the internet – museum** (130 · 40 · 12 · 11)
- `fi_indirect_speech` – She says that…: reported speech and questions – `Hän sanoo, että…`, `Hän kysyy, onko…` (`-ko` moves into the clause), `Tiedätkö, mitä/missä…`, `kertoa, väittää, kirjoittaa`; no tense change in the present.
- `fi_passive_present` – People say, it is downloaded: the passive – `-taan/-tään, -daan/-dään` (`puhutaan, tehdään, ladataan, sanotaan`), negative `ei puhuta`; no agent; generic statements (`Suomessa luetaan paljon uutisia`), `Sanotaan, että…`.

**u26 · B1 · environment and the city – park** (125 · 40 · 12 · 10)
- `fi_passive_past_perfect` – Was built, has been recycled: the passive in the past – `-ttiin/-tiin` (`rakennettiin, avattiin, syötiin`), negative `ei rakennettu`, perfect `on kierrätetty / ei ole kierrätetty`; `Puisto avattiin vuonna 2015`.
- `fi_zero_person` – If you sort waste…: the zero person – 3rd person verb without subject for "one / you" (`Täällä voi uida`, `Jos lajittelee jätteet, säästää rahaa`, `Kaupungissa ei saa ajaa nopeasti`); difference from the passive; signs and rules.

**u27 · B1 · traditions, festivals, culture – market** (133 · 40 · 12 · 11)
- `fi_compound_nouns` – Joulupöytä, juhannuskokko: compound nouns – written as one word, only the last part inflects (`joulupöydällä`), first part nominative or genitive (`kansanperinne`, `pääsiäismuna`), a hyphen only where the same vowel meets itself (`linja-auto`, `kahvi-ilta`), otherwise together (`kesäilta`).
- `fi_relative_mika_jolloin` – What, when, where: mikä, jolloin, missä as relatives – `mikä/mitä` after a whole clause or `kaikki, se, jotain` (`Se, mitä söimme, oli herkullista`; `Kaikki, mikä…`), `jolloin` for time (`juhannus, jolloin…`), `missä/jossa` for place.

**u28 · B1 · travel problems and complaints – station** (125 · 40 · 12 · 10)
- `fi_indefinite_pronouns` – Nobody, nothing, someone: indefinites – `joku/jokin`, `kukaan/mikään` only with negation (`Kukaan ei auttanut`, `En löytänyt mitään`), `ei mitään, ei missään, ei koskaan`, `jotain`, `jossain`; `-kaan/-kään` "either".
- `fi_nominative_object` – Fill in the form! Object without -n – the total object is nominative after the imperative (`Täytä lomake`), in the passive (`Laukku löydettiin`), with necessive and zero-person verbs (`Minun täytyy täyttää lomake`, `Lomake pitää palauttaa`); a table of when.

**u29 · B1 · health and lifestyle – pharmacy** (123 · 40 · 13 · 10)
- `fi_jos_conditions` – If you slept more…: conditions with jos – real (`Jos nukut enemmän, jaksat paremmin`), unreal present with conditional on both sides (`Jos nukkuisit enemmän, jaksaisit paremmin`), `jos` vs `kun` (`Kun tulen kotiin…` = when, sure).
- `fi_probability_taitaa` – He's probably tired: guessing – `varmaan, luultavasti, ehkä, kai, todennäköisesti`, `taitaa` + infinitive (`Taidan olla sairas`), `näyttää siltä, että`, `taitaa olla` in guesses (Spanish futuro de probabilidad).

**u30 · B1 · stories, films and books – museum** (121 · 40 · 12 · 10)
- `fi_indirect_speech_past` – She said she was tired: reported speech in the past – `Hän sanoi, että hän oli väsynyt`, `Hän kysyi, olimmeko nähneet elokuvan`; tense shift present → past, perfect → pluperfect; time words `seuraavana päivänä, edellisenä iltana`.
- `fi_story_connectors` – Although, so, finally: linking a story – `koska, siksi, sen takia, vaikka, kuitenkin, sitten, lopulta, kun, ennen kuin, sen jälkeen kun, sillä välin`; comma before conjunctions, adverbs without it.

### B2 (u31–u40)

**u31 · B2 · opinions and debate – cafe** (150 · 48 · 13 · 10)
- `fi_referative_construction` – I think he's right: the että-replacing participle – `Luulen hänen olevan oikeassa` (= `Luulen, että hän on…`), present `-vAn`, past `-neen`, with possessive suffix for the same subject (`Uskon olevani oikeassa`), verbs `luulla, uskoa, väittää, huomata, kuulla`.
- `fi_concession_vaikka` – Granted, but…: conceding – `vaikka`, `siitä huolimatta, että`, `-sta huolimatta`, `tosin … mutta`, `toisaalta … toisaalta`, `joka tapauksessa`, `kuitenkin` (position in the sentence).

**u32 · B2 · society and change – school** (157 · 48 · 13 · 11)
- `fi_translative_change` – It has become more common: change with -ksi – `muuttua, kasvaa, tulla` + translative (`Kaupunki on muuttunut kansainvälisemmäksi`), `tulla` with an elative source (`Hänestä tuli opettaja`, `Etätyöstä on tullut yleistä`), `yhä` + comparative (`yhä useampi`, `yhä vanhempi`), `vähitellen, koko ajan`.
- `fi_mita_sita` – The more…, the more: mitä…sitä – `Mitä vanhemmaksi tulee, sitä enemmän…`, `mitä pikemmin sen parempi`; comparative forms in both halves and comma.

**u33 · B2 · science and technology – museum** (150 · 48 · 12 · 10)
- `fi_participles_attributive` – A growing number, a developed device: participles as adjectives – active `-vA` (`kasvava`), active past `-nUt` (`kehittynyt`), passive past `-ttU` (`kehitetty laite`), passive present `-ttAvA` (`tutkittava asia`); they inflect like adjectives (`kasvavassa määrässä`).
- `fi_agent_participle` – A discovery made by researchers: the agent participle -mA – genitive agent + `-mA` (`tutkijoiden tekemä löytö`, `tekoälyn kirjoittama teksti`, `minun lukemani artikkeli`); replaces a relative clause.

**u34 · B2 · money, economy, consumption – shop** (151 · 48 · 12 · 10)
- `fi_temporal_construction` – When prices rise, after paying: the temporal construction – simultaneous `-essA` + genitive subject (`Hintojen noustessa kulutus laskee`, `Ostaessani…`), prior `-tUA` (`Maksettuani laskun…`, `Hinnan noustua…`) with possessive suffixes for the same subject.
- `fi_abessive_ilman` – Without money: ilman, -ttA and -tOn – `ilman` + partitive (`ilman korkoa`), the abessive `-ttA` in fixed phrases (`maksutta, rahatta, syyttä`), adjectives `-tOn/-tÖn` (`veroton, koroton, työtön`).

**u35 · B2 · law, rules, rights – post** (149 · 48 · 12 · 11)
- `fi_obligation_permission` – Must be filled in, is allowed: obligation and permission – `saa / ei saa`, `on kielletty / sallittu`, `on velvollinen` + illative/inf., the necessive passive participle `on täytettävä` (`Lomake on täytettävä`), `ei tarvitse`, `on oikeus` + illative/inf.
- `fi_purpose_jotta` – So that, unless: purpose and conditions – `jotta, jotta ei/ettei` + often conditional, final infinitive `-kseen` (`Hän säästää ostaakseen asunnon`), `mikäli`, `ellei`, `sillä ehdolla, että`, `paitsi jos`.

**u36 · B2 · arts and literature – museum** (152 · 49 · 12 · 11)
- `fi_ikaan_kuin` – As if: kuin + conditional – `Hän maalaa kuin olisi lapsi`, `ikään kuin`, `Näyttää siltä, kuin…`, `tuntuu siltä, että`; comparisons `samanlainen kuin, kuten`.
- `fi_conditional_perfect` – I would have…: the conditional perfect – `olisin maalannut, olisit tehnyt, ei olisi`, negative `en olisi`; regret and evaluation of works (`Olisin lopettanut kirjan toisin`).

**u37 · B2 · history and memory – museum** (148 · 48 · 12 · 12)
- `fi_unreal_past` – If they had known…: unreal past conditions – `Jos he olisivat tienneet, he olisivat…` (conditional perfect in both halves), short `Jos olisin tiennyt!`, `ilman sotaa` + conditional.
- `fi_wishes_kunpa` – I wish I had…: wishes – `kunpa, jospa` + conditional (`Kunpa olisin kysynyt isoisältä`), the clitic `-pA` (`Olisinpa tiennyt!`), `Toivoisin, että…`, `olisi pitänyt`.

**u38 · B2 · work: meetings, emails, negotiation – hotel** (155 · 48 · 12 · 10)
- `fi_reported_requests` – She asked me to…: requests and orders – `pyytää, käskeä, kehottaa, neuvoa` + object/allative + `-mAAn` (`Hän pyysi minua lähettämään raportin`), `ehdottaa, että…` + conditional, `muistuttaa jotakuta` + elative.
- `fi_softening_requests` – Would it be possible…? Softening in work talk and email – `Olisiko mahdollista…`, `Voisitko ystävällisesti…`, `Pyydämme…`, `Ystävällisin terveisin`, `Hei`, `Arvoisa`; conditional + `-han` (`Voisitkohan…?`), passive for "we" in offices (`Palataan asiaan huomenna`).

**u39 · B2 · global issues, climate, migration – station** (153 · 48 · 12 · 10)
- `fi_time_clauses` – Before it's too late: time conjunctions and postpositions – `ennen kuin, sen jälkeen kun, kunnes, heti kun, sitä mukaa kuin, siihen asti kun`; `ennen` + partitive, `jälkeen, aikana` + genitive (`sodan jälkeen`, `vuosikymmenen aikana`).
- `fi_cause_consequence` – Because of, therefore: cause and effect – `koska, sillä` (clause) vs `takia/vuoksi/johdosta` + genitive (`ilmastonmuutoksen takia`), `siksi, sen vuoksi, joten, minkä vuoksi, sen seurauksena`.

**u40 · B2 · mind and wellbeing – pharmacy** (143 · 48 · 12 · 11)
- `fi_reflexive_verbs_utua` – Calm down, focus: -UtUA verbs – pairs of transitive `-ttAA` and reflexive/automative `-UtUA` (`rauhoittaa / rauhoittua`, `kehittää / kehittyä`, `keskittää / keskittyä`, `väsyttää / väsyä`), with their cases (`keskittyä` + illative).
- `fi_itse_oma` – Yourself, your own: itse and oma – `itse` in cases + possessive suffix (`itseäni, itselleen, itsestäsi`), emphatic `itse` (`tein sen itse`), `oma` (`omat rajat`, `omassa tahdissa`), `pitää huolta itsestään`.

### C1 (u41–u50)

**u41 · C1 · idioms and figurative speech – cafe** (166 · 58 · 12 · 10)
- `fi_idiom_case_frames` – Fixed forms in idioms – idioms keep their case and number: `olla pihalla` (be clueless), `vetää herneet nenään`, `heittää lusikka nurkkaan`, `ottaa rennosti`, `olla kuin kala kuivalla maalla`; do not "correct" them, learn the case frame (`pitää jotakuta silmällä`).
- `fi_instructive_comitative` – With bare hands, with all his family: the rare cases – instructive `-in` (`omin käsin, paljain jaloin, jalan, kaikin keinoin, toisin sanoen`), comitative `-ine` + possessive (`lapsineen, kaikkine tavaroineen`); recognise, use in set phrases.

**u42 · C1 · register: formal and casual, politeness – hotel** (172 · 65 · 11 · 11)
- `fi_te_formal` – Sinä or Te: forms of address – `Te` + 2nd plural verb (`Voisitteko…?`, `Saanko tarjota Teille…?`), capital `Te` in letters, when to use it (elderly strangers, formal service), avoiding both with passive/zero person (`Saako olla muuta?`), titles rarely used.
- `fi_puhekieli` – How Finns really talk: puhekieli – `mä, sä, se (= hän), me mennään, ne (= he)`, `oon, oot, on`, `-ks` (`onks`), shortened forms (`mun, sun, tääl, tos`, `ei oo`, `mä tuun`), `-ttiin → -ttii`, `joo`, `kiitti`; written chat style; kirjakieli ↔ puhekieli table.

**u43 · C1 · academic language, arguing a point – school** (197 · 79 · 12 · 10)
- `fi_formal_connectors` – However, consequently: academic connectors – `näin ollen, siten, toisin sanoen, sen sijaan, puolestaan, kun taas, eli, nimittäin, lisäksi, toisaalta, kaiken kaikkiaan`; their place and comma use.
- `fi_nominal_style` – Nominal style – verbal nouns `-minen, -US, -ntA` and long noun chains (`tutkimuksen toteuttaminen`, `tarkastelun kohteena on`, `-n osalta`, `-n kannalta`), recognising heavy officialese and rewriting it with verbs.

**u44 · C1 · politics and public life – post** (169 · 63 · 12 · 11)
- `fi_manner_en_infinitive` – Smiling, taking into account: the -en form – second infinitive instructive for manner and accompanying action (`hymyillen, huomioiden, ottaen huomioon, lukuun ottamatta`), and `-mAisillAAn` "about to" (`Hallitus oli kaatumaisillaan`).
- `fi_extended_participles` – The law passed by parliament last week: long participle phrases – participle phrases before the noun (`eduskunnan viime viikolla hyväksymä laki`, `vaaleissa valitut edustajat`, `hallituksen esittämässä ehdotuksessa`); unpacking them into relative clauses.

**u45 · C1 · humour, irony, wordplay – cafe** (164 · 55 · 12 · 10)
- `fi_clitics_han_pa` – Of course, really: the clitics -han, -pa, -kin – `-han/-hän` (shared knowledge, softening: `Sehän on hauskaa`, `Tulehan tänne`), `-pa/-pä` (emphasis, surprise: `Onpa kylmä!`, `Sepä se`), `-kin/-kaan` (also, even), stacked `-pahan`.
- `fi_exclamations` – What a day! Exclamations and ironic tone – `Mikä päivä!`, `Kuinka hauskaa!`, `Voi että!`, `Onpa…!`, ironic `No kiva.`, `Just joo.`, `Ihan sama.`; understatement (`Ei hassumpi` = very good).

**u46 · C1 · philosophy and values – museum** (165 · 56 · 12 · 11)
- `fi_potential_mood` – It may well be: the potential – `-ne-` (`lienee, tullee, mennee`), mostly `lienee` in written argument (`Totuus lienee jossain välissä`), negative `ei liene`; compare `varmaan, ehkä`.
- `fi_whatever_tahansa` – Whatever, whoever: free-choice pronouns – `mikä tahansa, kuka tahansa, missä tahansa, milloin tahansa, mikä hyvänsä`, `mitä ikinä, kuka ikinä` + verb, `-kaan` in concessive generalisations (`teki mitä tahansa`).

**u47 · C1 · journalism and persuasion – museum** (166 · 56 · 13 · 11)
- `fi_hearsay_reportedly` – Reportedly: distance from a claim – `kuulemma`, `väitetään, kerrotaan` + referative (`Ministerin kerrotaan sanoneen…`), `-n mukaan`, `väitetysti`, `ilmeisesti`, `tiettävästi`.
- `fi_word_order_focus` – It was the mayor who…: focus by word order – Finnish puts the new information last and the known first (`Kirjan kirjoitti Pekka` vs `Pekka kirjoitti kirjan`), fronting for contrast, `juuri, nimenomaan, vasta, jopa`, `-han/-kin` on the focus.

**u48 · C1 · business and negotiation – hotel** (171 · 56 · 12 · 11)
- `fi_mixed_conditionals` – If we had signed then, we'd be rich now – mixed times: conditional perfect + present conditional (`Jos olisimme allekirjoittaneet silloin, olisimme nyt rikkaita`), `olisi pitänyt`, `olisi voinut`.
- `fi_maton_matta` – Unpaid bills, without asking: -mAtOn and -mAttA – negative participle (`maksamaton lasku, allekirjoittamaton sopimus, ennennäkemätön`) and "without doing" (`ilmoittamatta, kysymättä, lukematta`); vs `ilman` + noun.

**u49 · C1 · psychology and human behaviour – pharmacy** (173 · 56 · 12 · 10)
- `fi_causative_verbs` – Make someone do, it makes me tired: causatives – `-ttAA` (`teettää, juoksuttaa, naurattaa`), affect verbs with a partitive experiencer (`Minua väsyttää / pelottaa / harmittaa / jännittää`), `saada joku tekemään`, `antaa jonkun tehdä`.
- `fi_verb_derivation_nuance` – Ask around, glance: verb derivation – frequentative `-ile-/-ele-/-skele-` (`kysellä, katsella, ajatella`), momentary `-ahtA-/-AistA` (`naurahtaa, vilkaista, huudahtaa`), and what nuance they give in descriptions of behaviour.

**u50 · C1 · the language itself: dialects, slang, its history – market** (175 · 55 · 12 · 11)
- `fi_dialects_slang` – How Finland really sounds – eastern vs western dialects (`mie/sie` vs `mä/sä`, `-ee` vs `-ea`), Helsinki slang (`stadi, skidi, fiilis`), youth words, Swedish and English loans in speech; Finnish-Swedish and Sámi as neighbours.
- `fi_spelling_norms` – Writing it right – compounds together (`yhdyssanat`), commas before `että, joka, kun`, capitals (`suomi` / `Suomi`), loanword spelling (`kahvi` from Swedish, `-ia/-io`), old forms in fixed phrases (`minut`, `kaikin puolin`), where kirjakieli came from (a 16th-century church language reshaped in the 19th century).

(Total: 100 grammar topics, every id unique, prefixed `fi_`.)

---

## 3. Pitfalls to explain in grammar notes

- **Vowel length and double consonants change the word**: `tuli / tuuli / tulli`, `kuka / kukka`, `muta / mutta`, `tapaan / tapan`.
  English speakers ignore length, Russians ignore double consonants. Listen and repeat.
- **Vowel harmony**: back vowels `a o u` and front `ä ö y` never mix in one simple word; endings follow (`talossa` but `kylässä`).
  `e, i` are neutral (`kirjeessä`). Writing `-ssa` on a front word is the most common beginner mistake.
- **`ä` is not Russian «я» and not English "a"**: it is the vowel of "cat"; `y` is German ü, not Russian «ы». Stress is always on the first syllable.
- **Consonant gradation**: the stem changes before endings (`kauppa → kaupassa`, `katu → kadulla`, `ottaa → otan`) – and the other way
  round in some words (`hammas → hampaan`, `tavata → tapaan`). Learn words with their genitive (the brackets in `w`).
- **No verb "to have"**: `Minulla on auto` – Russians have «у меня есть», English speakers try to find a verb.
- **The partitive** has no direct match: mass/"some" (`vettä`), after numbers (`kaksi kahvia`), in negation (`En juo kahvia`),
  unfinished action (`Luen kirjaa`). Russians: it often matches the genitive of quantity («воды», «двух кофе» – but Finnish uses the singular!).
- **Total vs partial object is aspect**: `Luin kirjan` («прочитал») vs `Luin kirjaa` («читал»). Russians get a head start; English speakers need many drills.
- **The negative is a verb**: `en, et, ei, emme, ette, eivät` + the stem, and the main verb loses its ending (`en puhu`, never `en puhun`);
  in the past `en puhunut`, never `en puhui`.
- **Ten ways to say "in/at/to"**: inner (`-ssa/-sta/-Vn`) vs outer (`-lla/-lta/-lle`) places is not always logical:
  `torilla, asemalla, Tampereella, Venäjällä` but `Helsingissä, Ruotsissa, kaupassa`. Learn places with their case.
- **`hän` is both he and she**; puhekieli `se` is "he/she" too. Russians and English speakers often mix gendered translations: choose by context.
- **No future tense**, but the object can mark completion: `Luen kirjan` = I'll read the book (through).
- **Liking takes the elative**: `Pidän kahvista` (lit. "I hold from coffee") – not partitive, not a direct object.
- **False friends and homonyms**: `home` = mould, `into` = enthusiasm, `lava` = stage/platform, `kassa` = checkout, `kuusi` = six/spruce,
  `kuu` = moon/month, `tuli` = fire/came, `voi` = can/butter/oh!, `pelata` = play a game (an instrument: `soittaa`, children: `leikkiä`),
  `mies` = man and husband, `vaimo` = wife, `elää` = live (be alive) vs `asua` = live (reside), `tuntea` = know a person / feel vs `tietää` = know a fact.
- **`puoli yhdeksän` = 8:30** (half to nine), like Russian «половина девятого» – a trap for English speakers.
- **Written vs spoken**: learners hear `mä oon, sä tuut, me mennään, onks` but must write `minä olen, sinä tulet, me menemme, onko`.
  Grammar notes add one "in speech" line; u42 and u50 explain the system.

---

## 4. Checklist for chapter writers

1. Read `docs/COURSE_FORMAT.md`, this plan and the Spanish `es/uN.json` of your chapter number; copy `id`, `level`, `place`.
   Title: your own natural en/ru title (may echo the Spanish one).
2. **Sizes**: words and sentences within ±10% of the Spanish chapter's counts (see the numbers in section 2); **dialog lines and reading
   lines exactly the same number** as Spanish; questions: the same count as Spanish (dialog 2–3, reading 2–3, `a` = index of the right option).
3. **Grammar**: exactly the topics of your chapter in section 2, with these ids; each 3+ examples and 6–7 drills (Spanish has 7).
   Do not teach a later chapter's topic as a rule; use it only as a fixed phrase if unavoidable.
4. **Sections**: the same keys as Spanish (from `sections.json`); **every word id in exactly one section**, no section empty, words fit the
   section's `about`; each grammar id in exactly one section (the one that fits; the others `[]`).
5. **Ids**: `[a-z0-9_]`, ä→a, ö→o, å→a, no articles, brackets dropped (`kasi`, `hyvaa_huomenta`); unique across the whole course –
   never list a word an earlier chapter must already have (see 1.5), never reuse a grammar id.
6. **Words**: nouns/adjectives in the nominative singular (with `(genitive, partitive)` when the stem changes), plural-only nouns in the plural
   with `g` = `pl`, otherwise `g` = `""`; verbs as first infinitive with `(minä-form)` / from u16 `(minä-form, hän-past)`;
   `r`, `k` = `""`; `pic` only for keys from `tools/pics.py` when the word is that thing; `t.en`/`t.ru` lists, main meaning first.
7. **`f`**: list every inflected form of each new word that appears in this chapter's sentences, dialog and reading (lower case, clitics included).
8. **Sentences**: only words from this and earlier chapters (any word a Spanish chapter ≤ N teaches may be assumed known) plus at most one
   new word; length per level (A1 3–9 words, A2 5–10, B1 6–14, B2 8–18, C1 8–22 – Finnish words are long, count words, not syllables);
   `alt` for real alternatives (pronoun dropped/added per 1.1, natural word-order variants, `-ko` on another word, synonym verbs like
   `pitää / tykätä`); never puhekieli in `s` or `alt` except in u42/u45/u50 sentences that teach it; 1–3 translations per base.
9. **Norm** (1.1): kirjakieli in words, sentences, readings; `sinä` by default (Russian «вы» to strangers), `Te` only per 1.6;
   commas before every subordinate clause, none before `ja`; quotes `”…”` in Finnish text.
10. **Dialog**: `who` = `pet` (the learner's pet) or `local`; a little scene of its own, Finnish setting, names and places from 1.8;
    reading lines `who` = `text`.
11. **Russian**: natural native Russian, «–» never «—», «…» quotes; English natural, not word for word.
12. No brand names, no real famous people, no politics of real living persons.
13. Write UTF-8 JSON with `ensure_ascii=False`, indent 2; run `python tools/check_course.py fi --unit uN` (set `PYTHONIOENCODING=utf-8`)
    and fix every error.
