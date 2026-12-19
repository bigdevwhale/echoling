# Dutch (nl): teaching plan for chapter writers

Course code `nl`, TTS `nl-NL`, Latin script, `spaces: true`, bases `en` and `ru`.
Target: standard Dutch of the Netherlands (Algemeen Nederlands as spoken in the Randstad), spelled by the
official word list (Groene Boekje, 2015 spelling). Flemish forms appear only in u50.

Every chapter writer reads three things: this plan, `docs/COURSE_FORMAT.md`, and the Spanish chapter with the
same number (`app/src/main/assets/course/es/uN.json`). The Spanish chapter gives the **shape and size** (sections,
how many words per section, sentences, dialog and reading lines, questions) and the **topic of each section**
(`sections.json`, shared by all languages). This plan gives everything that must be **Dutch and consistent**:
spelling, ids, articles, address, names, and the grammar of every chapter.

---

## 1. Conventions

### 1.1 Script, spelling, typography
- Latin alphabet; `"r": ""` and `"k": ""` everywhere. No romanization.
- Spelling of the Groene Boekje: `pannenkoek`, `zonneschijn`, `ideeën`, `België`, `geïnteresseerd`, `ruïne`,
  `café`, `één` (stressed "one"), `vóór` only where the stress really decides meaning (rare; avoid in drills).
- Apostrophe: always the straight ASCII `'`: `'s ochtends`, `'s avonds`, `auto's`, `foto's`, `menu's`, `baby's`,
  `zo'n`, `m'n` (m'n / z'n / 't only in informal dialog lines and in u50).
- `ij` is one letter: sentence start and names capitalise both: `IJs is lekker.`, `IJsland`, `IJmuiden`.
- Capitals: days and months lowercase (`maandag`, `mei`); languages, nationalities and their adjectives capitalised
  (`Nederlands`, `een Nederlandse`, `Engels`, `Russisch`); `u` is always lowercase, also in letters.
- Surnames with *tussenvoegsel*: `Sanne de Vries`, but without first name `mevrouw De Vries`, `meneer Van Dijk`.
- Compounds are written as one word: `het treinkaartje`, `de keukentafel`, `het ziekenhuis`; hyphen only where
  vowels collide or by rule: `zee-egel`, `auto-ongeluk`, `na-apen`, `e-mail`.
- Numbers: in A1 sentences write them in words (`twee euro vijftig`, `om half negen`). From A2 digits are fine for
  years, house numbers, prices and long numbers: `in 2019`, `€ 3,50` (space after €, decimal comma), `10.000`
  (point for thousands). Clock in text: `om 8.30 uur` or in words; never `8:30 PM`.
- Dates: `op 5 mei`, `maandag 3 juni 2024`; ordinals `de 1e/eerste`, `de 17de eeuw` / `de zeventiende eeuw`.

### 1.2 Punctuation and quotes
- No inverted `¿ ¡`. Question mark and exclamation mark at the end only.
- Comma between clauses when the subclause comes first (`Als het regent, blijf ik thuis.`) and before `maar`,
  `want`, `dus` when they join two main clauses. No comma before `dat` / `of` / relative clauses that restrict
  (`Ik denk dat hij komt.`, `de man die daar staat`). Commas around non-restrictive relatives.
- Direct speech in reading texts: double curly quotes `“…”`, inner quotes `‘…’`. Dialog lines carry no quotes.
- Russian translations use `«…»` and the en dash `–` (never `—`). English uses `"…"` or `‘…’` naturally.
- Ellipsis `…` (one character).

### 1.3 What goes into "w"
- **Nouns**: singular with the definite article: `de tafel`, `het huis`, `de appel`, `het meisje`.
  Plural-only or plural-meaning entries take `de`: `de ouders`, `de boodschappen`, `de hersenen`.
  Proper nouns without article (`Nederland`, `Utrecht`); with article only if Dutch always uses it (`de Veluwe`).
- **Gender pairs** (only where the Spanish chapter has a pair or the theme is a profession/person role):
  male form first, comma, female form: `de leraar, de lerares`, `de buurman, de buurvrouw`,
  `de verkoper, de verkoopster`, `de Nederlander, de Nederlandse`, `de student, de studente`.
  When Spanish lists two separate words (`el amigo` and `la amiga`) make two Dutch entries (`de vriend`, `de vriendin`).
- **Adjectives**: the bare uninflected form: `groot`, `rood`, `lekker` (never `grote`). No m/f pairs, Dutch has none.
  Spanish `inglés, inglesa` becomes the adjective/language `Engels`; the person is a separate noun pair.
- **Verbs**: the infinitive is the dictionary form: `werken`, `gaan`, `zijn`.
  Separable verbs written together: `opstaan`, `meenemen`, `afwassen` (never `op·staan`, never `sta op`).
  Reflexive verbs with `zich`: `zich voelen`, `zich herinneren`, `zich zorgen maken`.
  Verbs with a fixed preposition when the pair is what is taught: `houden van`, `wachten op`, `denken aan`.
- **Phrases** (greetings, set expressions, B2+ idioms) as one entry exactly as said: `goedemorgen`, `dank je wel`,
  `Hoe gaat het?`, `tot ziens`, `het erop wagen`, `de kat uit de boom kijken`. Capital and `?` only for whole
  questions/sentences; otherwise lowercase without final punctuation.
- No plural forms, no participles in "w"; irregular forms go into grammar tables.

### 1.4 "g" values
The app does not use "g" for logic; it documents the pronoun a noun takes in the Netherlands:
- `"n"`: every **het**-noun (`het huis`, `het meisje`, all diminutives `het broodje`).
- `"m"`: every **de**-noun for a thing, an idea, a male or mixed person (`de tafel`, `de liefde`, `de leraar`);
  in the Netherlands these are referred to with `hij/hem`. Gender pairs (`de leraar, de lerares`) take `"m"`.
- `"f"`: de-nouns for female persons and female animals only (`de moeder`, `de vriendin`, `de lerares`, `de koe`).
- `"pl"`: plural-only entries (`de ouders`, `de mensen`, `de kleren`).
- `""`: everything that is not a noun (verbs, adjectives, phrases, pronouns, proper nouns).

### 1.5 Word ids
`[a-z0-9_]`, ASCII only, unique in the **whole course**. Rules:
- Article included for nouns, joined with `_`: `de_tafel`, `het_huis`. Pairs use the first form: `de_leraar`.
- Lowercase; diacritics dropped (`é è ë ï ó` → `e e e i o`); `ij` stays `ij`; apostrophes and punctuation
  dropped; spaces → `_`.
- Phrases: all words, punctuation dropped: `hoe_gaat_het`, `dank_je_wel`, `s_ochtends`.
- Homographs: the first chapter that needs the word takes the bare id; a later, different word with the same
  spelling adds a short English tag: `zijn` (to be, u1) and `zijn_his` (u2); `een` (article) and `een_one`;
  `het` (article, used only in grammar) vs `het_it` (pronoun); `de_bank_money` vs `de_bank` (bench/sofa).
- Examples: `goedemorgen`, `de_koffie`, `het_broodje`, `opstaan`, `zich_voelen`, `houden_van`,
  `de_buurman` (for `de buurman, de buurvrouw`), `de_ideeen` (for `de ideeën`), `hoe_gaat_het`, `zo_n` (for `zo'n`),
  `het_cafe` (for `het café`), `s_avonds` (for `'s avonds`).

### 1.6 Ownership of core words (avoid duplicates across parallel chapters)
Spanish has some words that collapse into one Dutch word. The chapter below owns it; any **later** chapter whose
Spanish model lists the other Spanish word must replace it with a fresh Dutch word fitting the same section.
| Dutch | owner | later Spanish duplicate (replace it) |
|---|---|---|
| `zijn` (to be) | u1 | estar u5 → use `liggen` in u5 |
| `komen` (also `komen uit`) | u1 | venir u16 → replace with another word of that section |
| `goed` | u1 (bueno) | bien u2 → u2 uses `prima` |
| `slecht` | u1 (mal) | malo u27 → pick another theme word |
| `heel` | u1 (muy) | `erg` may be added in u8 |
| `nee`, `niet` | u1 (no) | `geen` belongs to u5 |
| `hebben` | u2 (tener) | haber u14 → replace with a travel word |
| `dit` | u2 (este) | `deze`, `die`, `dat` belong to u9 |
| `zijn_his`, `haar`, `mijn`, `jouw`, `ons`, `onze`, `hun` | u2 | |
| `drinken` | u3 (beber) | tomar u8 → replace |
| `ook`, `met`, `zonder`, `van` | u3 (también, con, sin, de) | `veel`, `weinig` belong to u8 |
| `er_is`, `er_zijn`, `waar` | u5 | |
| `nemen`, `gaan`, `naar` | u6 (coger, ir, a) | |
| `doen`, `maken` | u7 (hacer) | |
| `kunnen`, `mogen` | u10 | |
| `weten` | u11 (saber) · `kennen` u14 (conocer) | |
| `nog`, `al`, `nooit` | u14 | |
| `voor` | u6 (para) | `door` (by/through) u15 |
| `dragen` | u9 (llevar) | |
If in doubt whether a very common word (pronoun, preposition, basic verb) was already taught in an earlier chapter,
**do not list it** in your chapter; just use it in sentences.

### 1.7 Forms of address
- Default between peers, friends, family, children, and with the pet: `je/jij` (`jullie` for several).
- `u` for: service staff ↔ customer at first contact (café, hotel, shop, station, pharmacy, post), older strangers,
  doctor, officials, a job interview, formal letters and announcements. The local in a service role addresses the
  pet with `u`; the pet answers with `u` too. Young people in a casual café may switch: `Zeg maar je.` (teach in u42,
  allowed in any dialog from A2).
- `u` takes the jij-form of the verb: `u bent`, `u werkt`, `u heeft` (`u hebt` is also correct: write `u heeft` and
  put the `u hebt` version into `alt`; in drills never offer both as options). Possessive `uw`.
- Translations: `je/jij` → en "you", ru «ты»; `u` → en "you", ru «вы»; `jullie` → "you (all)", «вы».

### 1.8 People and places for sentences
Female (20): Sanne, Lotte, Emma, Anouk, Fleur, Femke, Noor, Eva, Iris, Lisa, Marieke, Ingrid, Anneke, Esther,
Mirjam, Ilse, Wilma, Yasmina, Fatima, Joke.
Male (20): Daan, Bram, Thijs, Sem, Lucas, Jeroen, Pieter, Joost, Ruben, Sander, Niels, Bas, Wouter, Maarten, Koen,
Jan, Henk, Kees, Youssef, Mehmet.
Surnames (for `meneer`/`mevrouw`): De Vries, Jansen, De Jong, Bakker, Visser, Smit, Meijer, Mulder, Bos, Van Dijk.
Places (20): Amsterdam, Rotterdam, Den Haag, Utrecht, Haarlem, Leiden, Delft, Gouda, Groningen, Maastricht,
Eindhoven, Zwolle, Nijmegen, Arnhem, Alkmaar, Deventer, Den Bosch, Texel, Scheveningen, de Veluwe.
Names are fictional ordinary people; no famous living people, no brands (no railway, supermarket, airline or app
names: say `de trein`, `de supermarkt`, `een app`). National customs are fine: Koningsdag, Sinterklaas,
pakjesavond, Oud en Nieuw, oliebollen, stroopwafels, hagelslag, de Elfstedentocht (as an event, no people).

### 1.9 Spanish features that Dutch does not have, and what to do instead
- **Two articles el/la → de/het**: teach de/het as Dutch "gender"; plural always `de`; diminutives always `het`.
- **Adjective gender agreement** (Spanish u4 adjective agreement, u9 colours): Dutch has instead the
  **adjective -e** (u9); u4 takes present tense.
- **ser/estar**: Dutch has only `zijn`. Where Spanish teaches estar (u5, u10, u27), Dutch teaches `er is/zijn`,
  posture verbs `staan/liggen/zitten/hangen` (u15), and other topics from the plan.
- **Subject pronoun dropping**: never in Dutch; every sentence has its subject.
- **Subjunctive** (B1–C1 in Spanish): Dutch uses indicative `dat`-clauses, modal verbs, `zou`, `laten`, imperatives.
  Translate the meaning of Spanish model sentences, never imitate the mood.
- **Preterite vs imperfect**: Dutch contrasts **perfect vs simple past** (u14–u18, u30) and it works differently.
- **Gerund / estar + gerund**: Dutch `aan het` + infinitive, `zitten/staan/liggen te` (u17).
- **por/para**: `voor`, `door`, `om … te`, `vanwege`.
- **Clitic pronouns (me lo, se lo)**: Dutch object pronouns stand after the verb (u11); the slot goes to
  pronominal adverbs (u22).
- **tú/usted**: `je/u` (u1, u42); **voseo/leísmo** (es u50): Flemish `gij/ge` and spoken Dutch (u50).

Dutch-specific things this course adds: de/het; **verb second** and inversion; **verb-final** subclauses and
verb clusters with the **double infinitive**; **separable verbs**; the many uses of **er** and **pronominal
adverbs** (`erop`, `daarmee`, `waarover`); **diminutives**; **adjective -e**; **'t kofschip** spelling of past
forms; `zijn` vs `hebben` in the perfect; **posture verbs**; **modal particles** (`even`, `maar`, `toch`, `wel`,
`hoor`); stressed vs unstressed pronouns (`jij/je`, `zij/ze`, `wij/we`, `mij/me`); `vinden` vs `denken`.

### 1.10 Writing the grammar notes
- Notes: 2–5 plain sentences per base language, written for that reader (compare with English for `en`, with
  Russian for `ru`; e.g. Russian readers have no articles, English readers have no verb-second rule).
- Use the Dutch term in italics-free plain text with a translation the first time: "separable verbs (scheidbare
  werkwoorden)". Russian terms to use consistently: артикль de/het, «de-слова» и «het-слова», инверсия, глагол на
  втором месте, придаточное предложение, отделяемая приставка, уменьшительная форма, перфект, имперфект (простое
  прошедшее), причастие, сильные/слабые глаголы, модальные частицы, местоименные наречия (erop, daarmee),
  возвратные глаголы, двойной инфинитив, пассив (страдательный залог).
- Tables: 2–3 cells per row, Dutch forms (`["ik", "ben"]`, `["de tafel", "de tafels"]`).
- Drills: exactly one `___`; the gap is one word or a separable particle (`Ik sta om zeven uur ___.` → `op`);
  3–4 options that are real Dutch forms of the same kind; `why` is one short line (`jij → bent`,
  `het-слово с een → без -e`).

---

## 2. Grammar plan (u1–u50)

Format: chapter · level · place · theme (flavour) → topics. Each topic: **id** · English title · Russian title,
then *covers*. Ids are fixed: use them exactly. Attach each topic to the section of the chapter where it fits best
(if unsure, the section where the Spanish chapter attaches its first/second topic).

### A1

**u1 · A1 · cafe · greetings, names, polite words** (hallo, goedemorgen, dank je wel / dank u wel, alsjeblieft / alstublieft, sorry, pardon; countries and languages)
- **nl_zijn** · To be: ik ben, jij bent, wij zijn · Глагол zijn – «быть»
  covers: all present forms (ik ben, jij/je bent, u bent, hij/zij/het is, wij/we zijn, jullie zijn, zij/ze zijn); questions by putting the verb first (`Ben jij Sanne?`, the jij-form loses -t); `Ik kom uit…`.
- **nl_heten_jij_u** · My name is: heten, and je or u · Как вас зовут: heten, je или u
  covers: ik heet, jij heet, u heet; `Hoe heet je?` / `Hoe heet u?`; je for friends and peers, u for strangers and staff; jij (stressed) vs je (unstressed).

**u2 · A1 · home · people and family, "this is…"** (gezin vs familie: the household vs relatives)
- **nl_de_het** · Two articles: de, het and een · Артикли de, het и een
  covers: de for most nouns and almost all people words, het for about a third (het huis, het kind, het meisje); een for both; plurals always de; learn every noun with its article; `Dit is…` + any noun.
- **nl_hebben_possessives** · To have: hebben; mijn, jouw, zijn, haar · Глагол hebben и притяжательные слова
  covers: ik heb, jij hebt (heb jij?), u heeft, hij heeft, wij/jullie/zij hebben; mijn, je/jouw, uw, zijn, haar, ons/onze (ons huis, onze kat), jullie, hun; `de fiets van Sanne`, `Sannes fiets`.

**u3 · A1 · bakery · food and drink, ordering** (broodje, hagelslag, kaas, een kopje koffie)
- **nl_plural** · Plurals: -en and -s · Множественное число: -en и -s
  covers: -en by default; -s after unstressed -el, -er, -en, -je (appels, bakkers, broodjes); 's after a, i, o, u, y (foto's); spelling: one vowel/double consonant (de kop – koppen, het brood – broden), f→v, s→z (de brief – brieven, het huis – huizen); het ei – eieren.
- **nl_willen_graag** · I'd like: ik wil graag, mag ik…? · Я бы хотел: ik wil graag
  covers: willen (ik wil, jij wilt/wil, hij wil, wij willen); `graag` makes it polite; `Mag ik een broodje kaas?`; `Ik neem…`; the second verb goes to the end (`Ik wil graag betalen`).

**u4 · A1 · market · numbers 1–20, prices, buying** (kilo, pond, een halve kilo, per stuk)
- **nl_numbers** · Numbers 0–20 and prices · Числа 0–20 и цены
  covers: nul–twintig (veertien, not "viertien"); één vs een; `Hoeveel kost…?`, kost/kosten; `twee euro vijftig` = € 2,50; preview of eenentwintig (ones before tens).
- **nl_present_regular** · Present tense: ik werk, jij werkt · Настоящее время
  covers: stem = infinitive minus -en; ik + stem, jij/u/hij + -t, wij/jullie/zij + -en; spelling (kopen → ik koop, leven → ik leef, reizen → ik reis); no extra -t after -t (hij eet) but hij vindt; jij loses -t after the verb (`Woon jij hier?`); short irregulars gaan, staan, doen, zien, slaan.

**u5 · A1 · post · in town, where is…, places**
- **nl_er_is_zijn** · There is: er is, er zijn · «Есть»: er is, er zijn
  covers: `Er is een apotheek in de straat`, `Er zijn twee bakkers`; `Is er een postkantoor hier?`; `Waar is…?` – `Het is daar`; er is (exists) vs het is (identifies).
- **nl_niet_geen** · Not: niet or geen · Отрицание: niet или geen
  covers: geen instead of een or no article (`Er is geen bank`), niet for everything else (`Het museum is niet open`, `Ik zie de bank niet`); niet goes to the end of a simple clause but before adjectives and prepositional phrases.

**u6 · A1 · station · travel and transport, tickets** (perron, spoor, enkele reis / retour, de fiets)
- **nl_verb_second** · The verb comes second · Глагол на втором месте
  covers: in a main clause the verb is the 2nd element; when time/place starts the sentence the subject follows the verb (`Morgen ga ik naar Utrecht`); yes/no questions start with the verb; question word + verb (`Hoe laat vertrekt de trein?`).
- **nl_gaan_met_naar** · Going places: gaan, naar, met · Куда и на чём: gaan, naar, met
  covers: gaan (ga, gaat, gaan; `Ga jij?`); naar + place, met de trein/bus/fiets, lopend; nemen and rijden; order time – manner – place (`Ik ga morgen met de trein naar Gouda`).

**u7 · A1 · school · days, time, daily routine**
- **nl_clock_time** · Telling the time: half negen, kwart over drie · Который час
  covers: `Hoe laat is het?` `Het is drie uur`; kwart over/voor; half + the NEXT hour (half negen = 8:30); tien voor half negen; om … uur; 's ochtends, 's middags, 's avonds, 's nachts; op maandag, maandags.
- **nl_separable_verbs** · Separable verbs: opstaan → ik sta op · Отделяемые приставки
  covers: the prefix goes to the end of the main clause (`Ik sta om zeven uur op`), stays attached as infinitive (`Ik moet vroeg opstaan`); stress on the prefix; opstaan, aankomen, ophalen, meenemen, terugkomen, uitgaan, opbellen.

**u8 · A1 · park · likes, hobbies, free time**
- **nl_graag_leuk_vinden** · I like: graag, leuk vinden, houden van · «Мне нравится»
  covers: verb + graag (`Ik zwem graag`, `niet graag`); `Ik vind tennis leuk`, `lekker` for food; `houden van` for strong liking and nouns; preview liever / het liefst.
- **nl_gaan_infinitive** · Plans: gaan + infinitive · Планы: gaan + инфинитив
  covers: `Ik ga zwemmen`, `Wat ga je zaterdag doen?`; infinitive at the end; present + time word for the future (`Morgen speel ik tennis`).

**u9 · A1 · shop · clothes, colours, weather** (weather as phrases: het regent, het waait, het is koud)
- **nl_adjective_e** · Adjective endings: de rode jas, een rood shirt · Окончание -e у прилагательных
  covers: before a noun add -e (de blauwe trui, een blauwe trui, blauwe sokken) except a singular het-noun with een/geen/no article (een wit overhemd vs het witte overhemd); no -e after the verb (`De jas is rood`); spelling groot → grote, wit → witte, grijs → grijze.
- **nl_demonstratives** · This and that: deze, die, dit, dat · Указательные: deze, die, dit, dat
  covers: de-nouns and plurals: deze / die; het-nouns: dit / dat; `Ik neem deze`; `Dit zijn mijn schoenen`.

**u10 · A1 · hotel · requests, help**
- **nl_kunnen_mogen** · Can and may: kunnen, mogen · Можно ли: kunnen и mogen
  covers: ik kan, jij kunt/kan, u kunt; ik mag, jij mag; infinitive at the end (`Kunt u mij helpen?`, `Mag ik hier parkeren?`); ability vs permission.
- **nl_imperative** · Do it: the imperative and polite requests · Повелительное наклонение и вежливые просьбы
  covers: imperative = stem (`Kom binnen!`, `Wacht even!`); polite `Komt u binnen`, `Wilt u…?`, `Kunt u…?`; softeners even and maar in requests (`Kijk maar`).

### A2

**u11 · A2 · shop · shopping and clothes** (paskamer, maat, korting, uitverkoop)
- **nl_object_pronouns** · Him, her, it, them: object pronouns · Местоимения-дополнения
  covers: me/mij, je/jou, u, hem, haar, het, ons, jullie, ze/hen; things: de-noun → hem (`Ik neem hem`), het-noun → het, plural → ze; after the verb; stressed forms for contrast.
- **nl_er_quantity** · Two of them: er with numbers · Er с количеством
  covers: `Ik neem er twee`, `Hoeveel wilt u er?`, `Ik heb er geen`, `Er zijn er nog drie`; Dutch needs er where English says "of them" and Russian just the number.

**u12 · A2 · market · cooking and recipes**
- **nl_moeten_hoeven** · Must: moeten, and hoeven niet te · Нужно: moeten и hoeven
  covers: moeten + infinitive at the end; "don't have to" = `niet hoeven te` (`Je hoeft niet te roeren`), `moet niet` = must not; `nodig hebben`.
- **nl_diminutive** · Little things: the diminutive -je · Уменьшительная форма -je
  covers: -je, -tje (after vowels and after l/n/r following a long vowel: theetje, stoeltje), -pje (boom → boompje), -etje (after a short vowel + l/m/n/r/ng: balletje, pannetje), koning → koninkje; always het; plural -s; small, cosy or a portion (een stukje kaas, een kopje).

**u13 · A2 · pharmacy · body and health, at the doctor**
- **nl_reflexive_verbs** · Reflexive verbs: zich voelen · Возвратные глаголы
  covers: me, je, zich, ons, jullie (je), zich; u → zich/u; `Ik voel me niet lekker`, zich wassen, zich aankleden, zich haasten, zich vergissen; where Dutch is reflexive but English is not.
- **nl_want_omdat** · Because: want and omdat · Потому что: want и omdat
  covers: want + normal order (`…want ik ben ziek`), omdat + verb at the end (`…omdat ik ziek ben`); `Waarom?`; dus (so), with or without inversion.

**u14 · A2 · station · holidays and travel plans**
- **nl_perfect_hebben** · What I've done: the perfect with hebben · Перфект с hebben
  covers: hebben + ge-stem-t/d at the end; 't kofschip (t, k, f, s, ch, p → -t: gewerkt; else -d: gewoond); no ge- after be-, ge-, ver-, her-, ont-, er- (betaald, vertaald); separable: opgebeld; Dutch uses the perfect for finished events with a past time (`Gisteren heb ik gewerkt`).
- **nl_perfect_zijn** · Ben gegaan: the perfect with zijn · Перфект с zijn
  covers: zijn for movement to a goal and change of state: gaan, komen, vertrekken, aankomen, worden, blijven, zijn (ben geweest); `heb gefietst` vs `ben naar Delft gefietst`.

**u15 · A2 · post · my town, directions, services** (rechtdoor, linksaf, de eerste straat rechts, langs, door)
- **nl_comparative** · Bigger, closer: the comparative · Сравнительная степень
  covers: -er (groter, kleiner), -der after r (duurder, verder), dan; goed – beter, veel – meer, weinig – minder, graag – liever; even … als (as … as); adjective -e still applies (een grotere stad).
- **nl_positional_verbs** · Stands, lies, sits: staan, liggen, zitten, hangen · Стоит, лежит, сидит, висит
  covers: where things are: `Het postkantoor staat op de hoek`, `Zwolle ligt aan de IJssel`, `De sleutel zit in mijn tas`, `De kaart hangt aan de muur`; when plain zijn is fine.

**u16 · A2 · home · last weekend, telling what happened**
- **nl_perfect_strong** · Gegeten, gezien: strong participles · Сильные причастия
  covers: common participles in -en with vowel change: eten – gegeten, zien – gezien, doen – gedaan, nemen – genomen, komen – gekomen, blijven – gebleven, drinken – gedronken, schrijven – geschreven, zijn – geweest, hebben – gehad; time words gisteren, vorige week, afgelopen weekend.
- **nl_past_was_had** · Was and had: simple past of zijn, hebben and modals · Was и had: прошедшее zijn и hebben
  covers: was/waren, had/hadden, kon/konden, moest, wilde (wou), mocht; for states in the past (`Het was gezellig`); the perfect for events, was/had for how it was.

**u17 · A2 · school · jobs and work**
- **nl_past_weak** · Werkte, woonde: simple past of regular verbs · Имперфект слабых глаголов
  covers: stem + -te/-ten after 't kofschip consonants, else -de/-den (werkte, woonde, reisde, leefde: z/v count as in the infinitive); for habits and background (`Vroeger werkte ik in een winkel`).
- **nl_aan_het** · Right now: aan het + infinitive · Прямо сейчас: aan het + инфинитив
  covers: `Ik ben aan het werken`; zitten/staan/liggen/lopen + te + infinitive (`Hij zit te lezen`); the plain present also means "is doing".

**u18 · A2 · park · weather and seasons, nature**
- **nl_past_strong** · Liep, zag: simple past of strong verbs · Имперфект сильных глаголов
  covers: vowel change, -en in the plural (liep/liepen, zag/zagen, kwam/kwamen, ging/gingen, bleef, scheen, vroor, viel); describing past weather and scenes (`De zon scheen en het waaide`).
- **nl_superlative** · The best, the coldest: superlatives · Превосходная степень
  covers: -st (de mooiste dag, het koudste seizoen), best, meest, minst; adverbial het + -st (`In juli is het het warmst`); meest with long adjectives (meest logisch).

**u19 · A2 · park · sport and hobbies**
- **nl_al_sinds_geleden** · For how long: al, sinds, geleden · Как долго: al, sinds, geleden
  covers: present + al / sinds for things still going on (`Ik voetbal al tien jaar`, `sinds 2019`); geleden for a past point (`twee jaar geleden`); `Hoe lang al?`; how often: nooit, soms, vaak, altijd, twee keer per week.
- **nl_dat_clause** · I think that…: dat-clauses, verb at the end · Придаточные с dat
  covers: `Ik denk dat hij komt`, `Ik weet dat ze tennist`; all verbs go to the end; dat cannot be left out as in English.

**u20 · A2 · hotel · plans, invitations, the future**
- **nl_zullen_future** · Will and shall: zullen · Zullen: будущее и предложения
  covers: ik zal, jij zult/zal, wij zullen; promises (`Ik zal je helpen`), offers and proposals (`Zal ik…?`, `Zullen we…?`); everyday future usually present or gaan.
- **nl_zou_polite** · Would you like: zou and zin hebben · Вежливые приглашения: zou и zin hebben
  covers: `Ik zou graag … willen`, `Zou je … kunnen?`; `Heb je zin in een feestje?`, `Heb je zin om te komen?`; accepting and declining politely.

### B1

**u21 · B1 · home · life experiences and memories**
- **nl_toen_als_wanneer** · When: toen, als, wanneer · Когда: toen, als, wanneer
  covers: toen = one moment/period in the past (`Toen ik klein was…`); als/wanneer = present, future or repeated (`Vroeger, als het sneeuwde, …`); wanneer in questions; subclause first → inversion in the main clause.
- **nl_pluperfect** · Had done: the past perfect · Плюсквамперфект
  covers: had/was + participle (`Ik had hem nooit eerder gezien`, `Ze was al vertrokken`); ordering past events; nog nooit, al.

**u22 · B1 · cafe · feelings and relationships**
- **nl_verb_prepositions** · Fixed prepositions: denken aan, wachten op · Глаголы и прилагательные с предлогами
  covers: verliefd op, boos op, trots op, bang voor, blij met, jaloers op, denken aan, wachten op, praten over, houden van; learnt as a unit, often not as in English or Russian.
- **nl_pronominal_adverbs** · Erop, daaraan, waarover · Местоименные наречия
  covers: preposition + it/that/what (things) → er/daar/waar + preposition (`Ik denk eraan`, `Daar ben ik blij mee`, `Waar denk je aan?`); split in the sentence (`Ik heb er lang over nagedacht`); met → mee, tot → toe.

**u23 · B1 · school · studies and learning**
- **nl_te_infinitive** · Te + infinitive: ik probeer te leren · Инфинитив с te
  covers: te after proberen, beginnen, vergeten, hopen, besluiten, durven, hoeven; no te after modals, gaan, laten, blijven, komen; te inside separable verbs (`op te staan`).
- **nl_om_te** · In order to: om … te · Чтобы: om … te
  covers: purpose (`Ik studeer om arts te worden`); after adjectives and nouns (`Het is moeilijk om…`, `tijd om te lezen`); zodat when the subject changes; not voor + infinitive.

**u24 · B1 · post · working life, a job interview**
- **nl_relative_die_dat** · The job that…: relative die and dat · Относительные местоимения die и dat
  covers: die for de-nouns and plurals, dat for het-nouns, verb at the end (`de baan die ik zoek`, `het bedrijf dat ik ken`); people after a preposition: met wie, voor wie.
- **nl_indirect_questions** · Could you tell me whether…: indirect questions · Косвенные вопросы
  covers: of (= whether) and question words + verb at the end (`Ik weet niet of ik de baan krijg`, `Kunt u zeggen wanneer het gesprek begint?`); polite questions in an interview.

**u25 · B1 · museum · media, news, the internet**
- **nl_passive_present** · It is read: the passive with worden · Пассив с worden
  covers: worden + participle (`Het nieuws wordt online gelezen`); door + the doer; word/wordt/worden; impersonal `Er wordt veel over gepraat`.
- **nl_reported_speech** · She says that…: reported speech · Косвенная речь
  covers: zeggen/schrijven/melden dat + clause; pronoun shift (ik → hij); vragen of / vragen wat; volgens + source (`volgens de krant`).

**u26 · B1 · park · environment and the city**
- **nl_er_uses** · Er, er, er: its jobs · Все значения er
  covers: place (`Ik woon er al jaren`), existence (`Er staat een boom`), quantity (`Er zijn er veel`), with prepositions (`erin`), passive (`Er wordt gerecycled`); two jobs in one clause → only one er.
- **nl_relative_waar_prep** · The bin in which…: waar + preposition · Относительные с waar + предлог
  covers: things: preposition + relative → waar + preposition (`de container waarin je glas gooit`, `het park waar ik wandel`); people: met wie; waar for places.

**u27 · B1 · market · traditions, festivals, culture** (Koningsdag, Sinterklaas, pakjesavond, Oud en Nieuw)
- **nl_relative_wat** · Everything that…: relative wat · Относительное wat
  covers: after alles, iets, niets, veel, het enige, a superlative (`het mooiste wat ik ken`); wat about a whole clause (`Hij kwam te laat, wat niemand verbaasde`).
- **nl_men_je_ze** · One, you, they: general statements · Обобщённые высказывания: men, je, ze
  covers: men (formal), je (people in general: `Met Sinterklaas geef je cadeautjes`), ze (`Ze zeggen dat…`); the passive as an alternative.

**u28 · B1 · station · travel problems and complaints**
- **nl_cause_effect** · Doordat, daardoor, dus: cause and effect · Причина и следствие
  covers: doordat (a cause) vs omdat (a reason); daardoor/daarom + inversion; zodat; `Doordat de trein vertraging had, miste ik mijn aansluiting`.
- **nl_modal_perfect** · Had moeten, heeft niet kunnen: modals in the perfect · Модальные глаголы в перфекте
  covers: double infinitive instead of a participle (`Ik heb niet kunnen slapen`, `De trein had er al moeten zijn`); also with laten, blijven, gaan (`Ik ben gaan zitten`).

**u29 · B1 · pharmacy · health and lifestyle**
- **nl_als_real_condition** · If you rest…: als and real conditions · Реальное условие с als
  covers: als + present, main clause inverted (`Als je meer slaapt, voel je je beter`); zodra; als (if) vs of (whether).
- **nl_zou_advice** · You should: advice with zou · Советы с zou
  covers: `Je zou meer moeten bewegen`; `Als ik jou was, zou ik…`; `Het zou goed zijn als…`; `Het is beter om…`.

**u30 · B1 · museum · stories, films and books**
- **nl_past_choice** · Werkte or heeft gewerkt: telling a story · Имперфект или перфект в рассказе
  covers: perfect for single finished facts and in conversation, simple past for a chain of events, background and habits; the usual mix: open with the perfect, go on in the simple past.
- **nl_time_connectors** · Before, after, while: voordat, nadat, terwijl · Временные союзы
  covers: voordat, nadat (+ perfect or pluperfect), terwijl, zodra, totdat, sinds; adverbs daarna, daarvoor, ondertussen with inversion.

### B2

**u31 · B2 · cafe · opinions and debate**
- **nl_opinion_verbs** · Vinden or denken: giving an opinion · Vinden или denken: как высказать мнение
  covers: vinden for judgements (`Ik vind het een slecht idee`), denken/geloven for beliefs, menen, vermoeden; short answers `ik denk het wel/niet`, `ik vind van wel/niet`; volgens mij; agreeing and disagreeing.
- **nl_hoewel_toch** · Although: hoewel, toch, ondanks · Уступка: hoewel, toch, ondanks
  covers: hoewel + verb at the end; toch with inversion; ondanks + noun; al with inversion (`Al is het duur, …`); weliswaar … maar.

**u32 · B2 · school · society and change**
- **nl_hoe_hoe_steeds** · The more…, the more…: hoe … hoe, steeds · Чем…, тем…: hoe … hoe, steeds
  covers: `Hoe ouder je wordt, hoe meer je weet` (verb final, then inversion), hoe … des te; steeds + comparative (`steeds meer mensen`).
- **nl_passive_past** · Was built: the passive in the past · Пассив в прошедшем
  covers: werd/werden + participle; perfect passive is/zijn + participle (worden drops: `is gebouwd`); pluperfect was + participle; action vs result (`De wet is veranderd`).

**u33 · B2 · museum · science and technology**
- **nl_passive_modal_er** · Can be used: passive with modals and er · Пассив с модальными глаголами и er
  covers: kan/moet/mag + worden + participle (`kan worden hergebruikt` / `hergebruikt kan worden`); `Er wordt onderzoek gedaan naar…`.
- **nl_participle_adjective** · A growing problem: participles as adjectives · Причастия в роли прилагательных
  covers: past participle + -e (`de ontwikkelde methode`, `het gestolen wachtwoord`); present participle stem + -end(e) (`een groeiend probleem`, `de stijgende kosten`); same -e rules as adjectives.

**u34 · B2 · shop · money, economy, consumption**
- **nl_irreal_present** · If I were rich: unreal conditions · Нереальное условие в настоящем
  covers: `Als ik meer geld had, zou ik een huis kopen` / `kocht ik een huis`; wishes `Had ik maar…`, `Was het maar…`.
- **nl_future_perfect** · Will have paid; it must be: zullen for guessing · Будущее совершенное и предположения
  covers: zal hebben + participle (`Over vijf jaar zal ik de lening hebben afbetaald`); guesses `Dat zal wel duur zijn`, `Hij zal het vergeten zijn`.

**u35 · B2 · post · law, rules, rights**
- **nl_laten** · Let and have done: laten · Глагол laten
  covers: let/allow (`Laat me gaan`), have something done (`Ik laat het contract controleren`), `Laten we…`; perfect with double infinitive (`Ik heb het laten nakijken`); laten zien, laten weten.
- **nl_zijn_te** · Can be done, is to be done: zijn te, valt te · Конструкция zijn + te + инфинитив
  covers: `Het formulier is online te downloaden`, `De regel is niet te begrijpen`; `Daar valt niets aan te doen`; `Je hebt je aan de regels te houden`; `Het is verboden om…`.

**u36 · B2 · museum · arts and literature**
- **nl_alsof** · As if: alsof · Как будто: alsof
  covers: alsof + verb at the end, usually past forms for the unreal (`Hij doet alsof hij de schrijver kent`, `Het leek alsof…`); doen alsof; `het lijkt erop dat`.
- **nl_verb_clusters** · Dat ze had willen schrijven: verb clusters · Цепочки глаголов в придаточном
  covers: order of 2–3 verbs at the end (`dat ze het heeft gelezen` / `gelezen heeft`, both fine); with a modal (`dat ze het had kunnen schrijven`); separable prefix in a cluster (`dat hij wilde opgeven` / `op wilde geven`).

**u37 · B2 · museum · history and memory**
- **nl_irreal_past** · If I had known: the unreal past · Нереальное условие в прошлом
  covers: `Als ik het had geweten, had ik het gedaan` / `zou ik het hebben gedaan`; `Had ik dat maar geweten`; `Zonder die brug zou de stad nooit zijn gegroeid`.
- **nl_dates_periods** · In 1648, in the 17th century: dates and periods · Даты и эпохи
  covers: how years are read (zestienachtenveertig, tweeduizend vierentwintig); ordinals (eerste, derde, achtste, negentiende, honderdste); de zeventiende eeuw, de jaren zestig, op 5 mei 1945, rond 1600, tot, vanaf.

**u38 · B2 · hotel · work: meetings, emails, negotiation**
- **nl_formal_letters** · Geachte…, met vriendelijke groet: formal emails · Деловые письма
  covers: openings and closings (Geachte heer De Vries, Beste Sanne, Met vriendelijke groet); u/uw; set phrases (Naar aanleiding van, In de bijlage vindt u, Ik hoor graag van u); `Neemt u gerust contact op`.
- **nl_reported_requests** · She asked if…: reporting questions and requests · Передача вопросов и просьб
  covers: vroeg of / wat; zei dat ik moest/mocht/zou; verzocht om … te; tense shift in the past (`Hij zei dat hij het verslag zou sturen`); morgen → de volgende dag.

**u39 · B2 · station · global issues, climate, migration**
- **nl_formal_cause** · Due to, as a result: formal cause and consequence · Книжные причина и следствие
  covers: vanwege, door, dankzij (good result), als gevolg van, ten gevolge van, waardoor (relative), met als gevolg dat; noun phrase vs clause.
- **nl_tenzij_mits** · Unless, provided that: tenzij, mits · Условные союзы: tenzij, mits
  covers: tenzij, mits, op voorwaarde dat, indien, zolang, in geval van; verb at the end.

**u40 · B2 · pharmacy · mind and wellbeing**
- **nl_reflexive_prepositions** · Zich zorgen maken over: reflexives with prepositions · Возвратные глаголы с предлогами
  covers: zich ergeren aan, zich zorgen maken over, zich concentreren op, zich schamen voor, zich herinneren vs herinneren aan; zichzelf for emphasis (`Hij kent zichzelf goed`).
- **nl_aspect_verbs** · Raken, blijven, gaan: change and duration · Изменение состояния и длительность
  covers: raken (in paniek raken, gewend raken aan), worden (moe worden), blijven + infinitive (`blijven piekeren`), gaan + posture (`gaan liggen`), beginnen te, ophouden met, stoppen met.

### C1

**u41 · C1 · cafe · idioms and figurative speech**
- **nl_modal_particles** · Toch, maar, even, wel, hoor: modal particles · Модальные частицы
  covers: even/eens soften (`Kun je even helpen?`), maar encourages (`Kom maar`), toch insists or reproaches, wel reassures or contrasts, hoor (`Dat is goed, hoor`), nou, gewoon; stacks (`Kijk maar eens even`); compare Russian -ка, же, ведь.
- **nl_idioms_er_het** · Het erop wagen: idioms with er and het · Идиомы с er и het
  covers: het erop wagen, ervandoor gaan, het ermee eens zijn, het druk hebben, het naar je zin hebben, er slecht aan toe zijn; where the parts go in a sentence.

**u42 · C1 · hotel · register: formal and casual, politeness**
- **nl_address_register** · Je or u: choosing how to address someone · Je или u: как обращаться
  covers: who gets u and who gets je today (workplace, ads, service, older people), switching (`Zeg maar je`), u with the jij-form (u bent, u hebt/heeft) and uw; jullie as a polite plural.
- **nl_formal_words** · Ontvangen, verzoeken, ten behoeve van: formal word choice · Книжная лексика
  covers: neutral vs formal pairs (krijgen – ontvangen, vragen – verzoeken, willen – wensen, omdat – aangezien, ook – eveneens); fossil case forms ten, ter (ten slotte, ter informatie, ten behoeve van); gelieve + infinitive.

**u43 · C1 · school · academic language, arguing a point**
- **nl_nominal_style** · Het verbeteren van: nominal style · Номинальный стиль
  covers: verb → noun (verbeteren → het verbeteren van, de verbetering van), -ing, het + infinitive; heavy noun phrases with van; when it helps and when it hurts.
- **nl_formal_connectors** · Echter, bovendien, derhalve: academic connectors · Связки в академическом тексте
  covers: echter (usually not first), bovendien, daarnaast, enerzijds … anderzijds, derhalve, immers, niettemin, kortom; their effect on word order.

**u44 · C1 · post · politics and public life**
- **nl_participle_clauses** · Eenmaal gekozen…: participle clauses · Причастные обороты
  covers: participle phrases in front (`Eenmaal gekozen, …`), absolute phrases (`De stemmen geteld, …`), gezien / gelet op / afgezien van as prepositions.
- **nl_te_attributive** · De te nemen maatregelen: te + infinitive as an adjective · Te + инфинитив в роли определения
  covers: de te volgen procedure, het nog te betalen bedrag; long attributes before the noun (`de door de regering voorgestelde wet`).

**u45 · C1 · cafe · humour, irony, wordplay**
- **nl_exclamations** · Wat een dag!: exclamations and emphasis · Восклицания
  covers: `Wat een…!`, `Wat is dat mooi!` and `Wat ben jij groot geworden!`, `Hoe kun je zo dom zijn!`, `Zo'n…!`, `Dat was me het dagje wel`.
- **nl_diminutive_nuance** · A little problem: diminutives with attitude · Уменьшительные с оттенком
  covers: irony and understatement (een probleempje, een dingetje, een prijsje), affection (een feestje), contempt (dat baantje), on adverbs (eventjes, zachtjes).

**u46 · C1 · museum · philosophy and values**
- **nl_ook_concessive** · Whatever, however: wat … ook · Что бы ни: wat … ook
  covers: wat/wie/waar/hoe … ook + verb at the end (`Wat je ook doet`, `Hoe moeilijk het ook is`); the main clause after it keeps normal order (`Wat er ook gebeurt, ik blijf`).
- **nl_subjunctive_remnants** · Het zij zo: old subjunctive forms · Остатки конъюнктива
  covers: fixed forms to recognise and use in set phrases: het zij zo, leve de vrijheid, moge het…, men neme, ware het niet dat, God zij dank.

**u47 · C1 · museum · journalism and persuasion**
- **nl_zou_hearsay** · Zou hebben: unconfirmed claims · Zou для непроверенных сведений
  covers: `De wethouder zou hebben gelogen` (allegedly); naar verluidt, volgens ingewijden, het zou gaan om; vs the conditional zou.
- **nl_cleft_focus** · Het is de burgemeester die…: cleft sentences and focus · Выделение главного
  covers: het is/was X die/dat…; `Wat ik bedoel is…`, `Waar het om gaat is…`; putting the focus first (`Dat had niemand verwacht`); juist, nota bene.

**u48 · C1 · hotel · business and negotiation**
- **nl_inverted_conditions** · Mocht u vragen hebben: conditions without als · Условие без als
  covers: verb-first conditions (`Mocht u vragen hebben, …`, `Had ik dat geweten, …`, `Zou het zo zijn dat…`), in het geval dat.
- **nl_hedging** · In principe, eventueel: softening and hedging · Смягчение высказываний
  covers: in principe, eigenlijk, enigszins, wellicht, eventueel (= possibly), min of meer; `Wij zouden kunnen voorstellen…`; saying no indirectly.

**u49 · C1 · pharmacy · psychology and human behaviour**
- **nl_negation_scope** · Niet eens, nooit meer, nergens: negation in depth · Тонкости отрицания
  covers: niet before what it contrasts (`Niet hij, maar zij`), niet … maar, geen … meer vs niet meer, nergens, niemand, niet eens, helemaal niet; litotes (`niet onverstandig`).
- **nl_maken_doen_causative** · It makes me angry: maken, doen, zorgen voor · Каузативные конструкции
  covers: iemand blij/boos maken, doen + infinitive (`Dat doet me denken aan…`), zorgen dat / voor, iemand ertoe brengen om te, aanzetten tot.

**u50 · C1 · market · the language itself: dialects, slang, history**
- **nl_flemish_variation** · Netherlands and Flanders · Нидерланды и Фландрия
  covers: Belgian Dutch to recognise: gij/ge (ge zijt), -ke diminutives, word pairs (fiets – velo, schoonmaken – kuisen), soft g in the south; one shared standard spelling; Frisian is a language of its own.
- **nl_spoken_dutch** · 'k, d'r, hun hebben: spoken and non-standard Dutch · Разговорный и ненормативный нидерландский
  covers: reductions ('k, 't, d'r, m'n, z'n, ff = even in chats); common non-standard forms (hun hebben, groter als); slang and English loans; recognise them, write the standard.

---

## 3. Pitfalls to explain in grammar notes

- **de or het** cannot be guessed reliably: learn each noun with its article. Russian has no articles at all;
  English has one "the". Diminutives are always het, plurals always de.
- **Verb second**: `Morgen ga ik`, never `Morgen ik ga` (English habit). Russian free order does not help either.
- **Verb at the end** of every subclause (dat, omdat, als, die…), and the whole verb cluster goes there.
- **want vs omdat**: same meaning, different word order.
- **Separable verbs** split in main clauses (`Ik bel je op`), join in infinitives and subclauses, take ge- in the
  middle (`opgebeld`) and te in the middle (`op te bellen`).
- **jij loses -t** after the verb: `Jij werkt` but `Werk jij?`; `u` keeps it: `Werkt u?`.
- **Spelling of open and closed syllables** governs plurals, verbs and adjectives: maan – manen, man – mannen,
  groot – grote, wit – witte; f/v and s/z alternate (leven – leef, huis – huizen).
- **Adjective -e** is dropped only with a singular het-noun after een/geen/nothing: `een groot huis`, `het grote huis`.
- **niet vs geen**, and where niet goes.
- **Perfect vs simple past** do not match English: Dutch says `Gisteren heb ik gewerkt` where English says
  "I worked yesterday"; and zijn vs hebben depends on movement to a goal or a change of state.
- **half acht = 7:30**, not 8:30 (counts toward the next hour, like Russian «половина восьмого»).
- **er** is everywhere: `Ik heb er twee`, `Er wordt gedanst`, `Ik denk eraan`; English and Russian have nothing like it.
- **kennen vs weten** (both «знать», "know"): kennen people/places/things, weten facts and clauses.
- **False friends**: for English: eventueel (possibly), door (through/by), als (if/when/as), bellen (to phone),
  slim (smart), brand (fire), kind (child), wild (wild/game); for Russian: de familie (relatives, not фамилия),
  het magazijn (warehouse, not магазин), het kabinet (government or cupboard, not кабинет), de artiest (any
  performer, not only an actor), de bank (bank or sofa).
- **Pronouns for things**: de-nouns are hij/hem in the Netherlands (`De tafel? Hij is nieuw.`), het-nouns het,
  not "it" for everything; unstressed je/ze/we/me are normal in speech, stressed forms only for contrast.
- **Modal particles** (even, maar, toch, wel) cannot be translated word for word; leaving them out makes requests
  sound blunt.

---

## 4. Checklist for chapter writers

1. Read `docs/COURSE_FORMAT.md`, this plan, and `es/uN.json`. Your file is `app/src/main/assets/course/nl/uN.json`:
   one unit object with keys `id, level, place, title, words, grammar, sentences, dialog, reading, sections`,
   `level` and `place` as in the Spanish chapter.
2. **Sizes**: number of words and of sentences within ±10% of the Spanish chapter; **dialog lines and reading lines
   exactly as many** as in Spanish; the same number of dialog and reading questions; the same number of sections
   with the same keys (`uNs1…`) and about the same number of words per section.
3. **Grammar**: exactly the topics listed for your chapter here, with these ids; ≥3 examples and ≥6 drills each
   (Spanish has 3 and 7: match it); each id listed in the `grammar` of one section only.
4. **Words**: every word id in exactly one section's `words`; ids follow §1.5 and are unique across the course
   (see §1.6 for words that belong to other chapters); nouns carry de/het in "w" and "g" by §1.4; verbs in the
   infinitive; `"r": ""`, `"k": ""`; `pic` only with a key from `tools/pics.py`.
5. **Section topics** come from `sections.json` (`about`): fill each section with Dutch words for that topic,
   adapting Spanish words that do not exist or are not natural in Dutch.
6. **Sentences, dialog, reading**: natural Netherlands Dutch at the level's length; use only this chapter's words,
   earlier chapters' vocabulary and grammar already taught (at most one new word per sentence); names and places
   from §1.8; address by §1.7; dialog `who` is `pet` or `local`, reading `who` is `text`; `tok: []`, `r: ""`.
   Use `alt` for real alternatives (je/jij, u heeft/u hebt, word order variants like `gelezen heeft`).
7. **Translations**: en and ru natural, 1–3 variants in `t` lists; ru with «–» and «…», never «—».
8. No brand names, no real famous living people.
9. Write JSON with Python (`encoding="utf-8"`, `ensure_ascii=False`, `indent=1` like the Spanish files), then run
   `python tools/check_course.py nl --unit uN` and fix every error.
