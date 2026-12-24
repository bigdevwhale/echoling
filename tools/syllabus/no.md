# Norwegian (Bokmål) course plan – `no`

Course head: `{"lang": "no", "tts": "nb-NO", "spaces": true, "bases": ["en", "ru"]}`.
Every chapter writer reads this file, `docs/COURSE_FORMAT.md` and the Spanish chapter with the same number
(`app/src/main/assets/course/es/uN.json`). The Spanish chapter gives the **shape and size** (sections, number of words,
sentences, dialog and reading lines, kinds of scenes); this file gives the **Norwegian choices**. Where the two disagree,
this file wins. Section keys, titles and topics come from `app/src/main/assets/course/sections.json` (shared by all languages):
copy the Spanish chapter's `sections` keys and fill them with your own word ids and grammar ids.

---

## 1. Conventions

### 1.1 Written norm: one consistent, moderate-conservative Bokmål

Norwegian has two written standards (Bokmål, Nynorsk) and Bokmål itself allows many optional forms. This course uses
**Bokmål with two genders in writing** (common gender `en` + neuter `et`), the norm of most newspapers, official texts and the
`nb-NO` voice. Never mix forms inside the course. The fixed choices:

| Point | We write | We never write |
|---|---|---|
| Indefinite article | `en bil`, `en jente`, `et hus` | `ei jente` |
| Definite singular | `bilen`, `jenten`, `boken`, `huset` | `jenta`, `boka` (see the alt rule below) |
| Possessive with en-words | `min`, `din`, `sin` for all en-words (`jenten min`) | `mi`, `di`, `si` |
| Past of `-et` verbs | `snakket`, `jobbet`, `kastet`, `har snakket` | `snakka`, `kasta` |
| Pronouns | `hun / henne`, `han / ham`, `de / dem`, `jeg`, `ikke`, `noe` | `ho`, `ikkje`, object `han` |
| Numbers | `sju`, `tjue`, `tretti`, `førti`; new counting: `tjueen`, `trettifem` | `syv`, `tyve`, `en og tjue` (old system only as u50 material) |
| Assorted | `etter`, `nå`, `frem`, `fremtid`, `mellom`, `hvordan`, `synes`, `slik` (written) / `sånn` (spoken, dialogs ok) | `efter`, `nu`, `syns` |
| Clock | `klokken` (`Hva er klokken?`) | – (`klokka` only as alt) |

**The -a alt rule.** In real speech and much writing, a few very common nouns take `-a` in the definite form. When one of these
appears in the definite singular in a sentence, add the `-a` version to `"alt"` so a typed answer with it is accepted:
`jente → jenta`, `kone → kona`, `bok → boka`, `dør → døra`, `hytte → hytta`, `uke → uka`, `klokke → klokka`, `avis → avisa`,
`seng → senga`, `gate → gata`, `kake → kaka`, `søster → søstera`, `mor → mora`, `datter → dattera`, `jakke → jakka`, `tid → tida`.
Do this only in `sentences[].alt`, never in `w`, dialogs or readings.

Spelling details:
- Always write `æ ø å` (never `ae oe aa`) in `w`, sentences, dialogs, readings, drills.
- Lower case for weekdays, months, holidays-as-common-nouns, languages and nationalities: `mandag`, `mai`, `norsk`, `en nordmann`.
  Capital for countries, towns, names: `Norge`, `Russland`, `England`, `Bergen`. Festivals: `jul`, `påske`, `17. mai`.
- Dates `17. mai`, ordinals with a full stop: `den 3. juni`. Time: `klokken åtte`, `kl. 14.30`, `halv ni` (= 8:30!).
- Decimal comma: `2,5 kilo`, prices: `45 kroner`, `kr 45` (write `kroner` in A1–A2 sentences).
- In A1 write the numbers 1–20 as words in sentences (`tre epler`); prices and larger numbers may use digits.

### 1.2 Romanization
None. Norwegian uses the Latin alphabet: `"r": ""`, `"k": ""`, `"tok": []` everywhere.

### 1.3 What goes into `"w"`
- **Nouns: with the indefinite article**, like `el café` in Spanish: `en bil`, `en jente`, `et hus`, `et eple`.
  The app strips `en|ei|et` when matching and when the user types the bare noun.
- **Plural-only or usually-plural nouns**: bare plural, no article: `foreldre`, `klær`, `penger`, `briller`, `søsken` (g = `pl`).
- **Uncountables** still take the article of their gender: `en melk`? No – mass nouns get the article too, because it tells the gender:
  `et vann`, `en kaffe`, `et smør`, `en musikk`. (Same as Spanish `el aceite`.)
- **Irregular nouns**: from A2 on, an irregular plural may follow in brackets (brackets are ignored by the app):
  `en mann (menn)`, `et barn (barn)`, `en bok (bøker)`, `en fot (føtter)`, `en bror (brødre)`. In A1 no brackets.
- **Verbs: the bare infinitive without `å`**: `snakke`, `være`, `ha`, `gå`, `spise`. (This is the Norwegian dictionary headword;
  `å` is taught as a grammar point and as its own word `å` in u8.) From u16 on, a **new** strong or irregular verb may show its past
  forms in brackets: `skrive (skrev, har skrevet)`, `gå (gikk, har gått)`. Reflexive verbs with `seg`: `føle seg`, `legge seg`.
  Particle verbs as a whole: `stå opp`, `gå av`, `ta på seg`.
- **Adjectives: the base (en-word) form**: `stor`, `fin`, `dyr`. Irregular ones show the other forms in brackets:
  `liten (lite, små)`, `god (godt)`, `blå (blått, blå)`, `gammel (gammelt, gamle)`.
- **Gender pairs**: most Norwegian person nouns cover both sexes (`en lærer`, `en lege`, `en nabo`, `en student`, `en kokk`) – one entry,
  translated "neighbour"/«сосед, соседка». Only real pairs get two entries: `en venn` / `en venninne`, `en sønn` / `en datter`,
  `en onkel` / `en tante`, `en gutt` / `en jente`. Where Spanish has `el vecino, la vecina` write just `en nabo`.
- **Phrases**: as said: `god morgen`, `vær så snill`, `takk for maten`, `ha det bra`, `hvor mye koster`.
- **`f` (optional)**: other written forms met in this chapter's sentences that do not start with the `w` spelling: `gikk, gått` for `gå`,
  `var, vært, er` for `være`, `bøker` for `en bok`, `menn` for `en mann`, `meg` for `jeg`. Regular endings need no `f`.

### 1.4 `"g"` values
- `"m"` – every **en-word** (common gender; in this two-gender norm feminine nouns behave as masculine): `en bil`, `en jente`.
- `"n"` – every **et-word**: `et hus`, `et eple`.
- `"pl"` – plural-only nouns written bare: `foreldre`, `klær`, `penger`.
- `""` – everything else (verbs, adjectives, adverbs, pronouns, phrases, names of countries).
- Never `"f"` in this course.

### 1.5 Word ids
`[a-z0-9_]`, ASCII only, lower case, spaces → `_`. Letters: **æ → ae, ø → o, å → aa**, é → e. **The article is part of the id**
(as in Spanish `el_cafe`). Drop brackets and `seg`-less? No: keep `seg` (`legge_seg`). Examples:

| w | id |
|---|---|
| en bil | `en_bil` |
| et hus | `et_hus` |
| en gulrot | `en_gulrot` |
| et smørbrød | `et_smorbrod` |
| vær så snill | `vaer_saa_snill` |
| gå (gikk, har gått) | `gaa` |
| føle seg | `fole_seg` |
| foreldre | `foreldre` |
| ha det bra | `ha_det_bra` |
| hyggelig | `hyggelig` |

- Homographs: the first meaning taught gets the plain id; a later one adds a short English gloss: `for` (for) → `for_too` (= too),
  `vel` (particle) → `vel_well`, `da` (then) → `da_when`. The article/number `en` is one word "a, one" with id `en`; `et` likewise.
- Ids are unique across the **whole course**. You only see your chapter, so: translate the Spanish chapter's words (that list is already
  unique across the Spanish course) and, where two Spanish words collapse into one Norwegian word that an earlier chapter must already
  have taught (`ser/estar → være`, `tú/usted → du`, `saber → vite`, `tomar/coger → ta`, `jugar/tocar → spille`, `por/para → for`,
  `hay → det er`), **do not list it again**: replace it with another word that fits the same section. Basic words that any earlier
  chapter obviously needed (`være`, `ha`, `og`, `ikke`, `jeg`, `en`, `et`, `det`) belong to u1–u3 only.

### 1.6 Address: `du` everywhere
Modern Norwegian uses **`du` with everybody**: strangers, shop staff, doctors, officials, the boss, customers. `De` (formal "you")
is practically gone; it appears only in u42 (register) and as an old-fashioned touch in u50. Politeness comes from other means:
`vær så snill`, `takk`, `kan du…?` → `kunne du…?`, `jeg vil gjerne…`, `unnskyld`, past-tense softening (`Det hadde vært fint om…`).
Plural you is `dere`. Spanish `usted` lines simply become `du`.
**Translations**: render `du` to a stranger, a shop assistant, a doctor or an official as «вы» in Russian (natural Russian), and `du`
between friends, family and children as «ты». English "you" as usual.

### 1.7 Punctuation and quotes
- Quotes in readings: Norwegian guillemets `«…»` (`Hun sa: «Kom inn!»`). Russian translations use «…» too; English uses "…".
- No `¿ ¡`. Ordinary `?` and `!`; Norwegians use `!` sparingly – prefer `.` in calm statements.
- Commas: after a fronted subordinate clause (`Når jeg kommer hjem, spiser jeg.`), before `men` and before a clause after `og` with
  its own subject (`Jeg er trøtt, men jeg jobber.`). **No comma before `at`** and before a short object clause (`Jeg tror at han kommer.`).
- Ellipsis `...` as in the Spanish files; dash in Norwegian text: ` – ` (en dash with spaces).
- Russian text: en dash «–» only, never «—».

### 1.8 Names and places
Female (20): Ingrid, Kari, Sigrid, Astrid, Solveig, Marit, Hilde, Nora, Emma, Ingeborg, Silje, Tone, Liv, Guro, Tuva, Maja, Ida, Hanne, Randi, Ragnhild.
Male (20): Ola, Lars, Per, Knut, Bjørn, Erik, Håkon, Magnus, Sindre, Even, Jonas, Henrik, Arne, Geir, Sverre, Trond, Torbjørn, Eirik, Kjetil, Odd.
Surnames if needed: Hansen, Johansen, Olsen, Larsen, Andersen, Berg, Haugen, Dahl, Bakken, Lie.
Places (20): Oslo, Bergen, Trondheim, Stavanger, Tromsø, Bodø, Kristiansand, Ålesund, Drammen, Lillehammer, Fredrikstad, Molde,
Narvik, Alta, Røros, Voss, Geilo, Hamar, Lofoten, Nordkapp. Also the outdoors: `fjellet`, `fjorden`, `hytta`/`hytten`, `skogen`.
Prepositions: `i Oslo`, `i Bergen`, `i Lofoten`, but **`på Voss`, `på Geilo`, `på Røros`, `på Hamar`** (fixed `på`-places); `til` for direction.
Spread the names: each chapter picks 3–5 names, preferring ones the number of the chapter suggests (u1–u10 the first five of each list,
u11–u20 the next five, u21–u30 the next five, u31–u50 the last five plus surnames) so scenes don't all star Kari and Ola.
Never use real famous people or brand names (no shop chains, no car makes, no apps): `butikken`, `kafeen`, `nettbutikken`.

### 1.9 Spanish things Norwegian does not have – and what to do
| Spanish reference has | In Norwegian chapters |
|---|---|
| `el/la`, gender agreement on everything | Two genders `en/et`; the definite article is a **suffix** (`bilen`). Adjectives agree only `-/‑t/‑e`. |
| ser vs estar | One verb `være`. Spanish ser/estar topics are replaced (see plan). Use `ligge / stå / sitte` for location. |
| Personal endings (hablo, hablas…) | None: `jeg snakker, du snakker, vi snakker`. The pronoun is **never dropped**. |
| Subjunctive (all of B1–B2) | No subjunctive. Its slots are filled by modal verbs, conditionals with `ville/skulle/hadde`, word order in sub-clauses, conjunctions. |
| Preterite vs imperfect | One past tense (preteritum) plus perfect. Aspect slots become preteritum vs perfektum, `pleide å`, `holdt på å`. |
| Gustar construction | Ordinary verb: `Jeg liker kaffe`, `Jeg liker å lese`. |
| Clitic pronouns lo, la, se lo | Object pronouns after the verb (`Jeg ser ham`), `seg` reflexives, **particle verbs**. |
| tú/usted, vosotros/ustedes | `du`, `dere` only (see 1.6). |
| Free word order | Strict **verb-second (V2)** in main clauses, inversion after a fronted element, **ikke-placement** in sub-clauses (`at han ikke kommer`). |
| Spanish places, foods, festivals | Norwegian ones: `brunost`, `vafler`, `lefse`, `skolebrød`, `fårikål`, `17. mai`, `jul`, `påske`, `St. Hans`, `hytte`, `dugnad`, `matpakke`, `allemannsretten`. |

Norwegian-specific things the plan adds: suffixed definite forms and **double definiteness** (`den store bilen`), V2 and inversion,
`ikke`-placement, the **s-passive** and bli-passive, `sin/sitt/sine` vs `hans/hennes`, particle verbs, `ligge/legge`-pairs,
`da/når`, `synes/tror/mener`, modal particles `jo, vel, da, nå`, hearsay `skal ha gjort`, compounding, `på`-places,
and (mentioned, not drilled) **pitch accent** (`bønder` vs `bønner`) and dialect variety.

### 1.10 Grammar notes, examples, drills
- Titles: English as in the plan; Russian natural (e.g. «Определённая форма: bilen, huset»). Notes: 2–5 plain sentences per base,
  with the rule, one Norwegian example and, where useful, a comparison with English or Russian.
- Tables: rows of 2–3 cells of Norwegian forms (e.g. `["en bil", "bilen", "biler", "bilene"]` split into 2–3 cell rows).
- Drills: one `___`; 3–4 options which are real Norwegian forms (`bilen / bil / bilene`), the right one among them; `why` one short line
  (`et-word → huset`, `V2: verb before subject`).
- Russian terms to use consistently: определённая/неопределённая форма, род en/et (общий/средний), инверсия, порядок слов V2,
  придаточное предложение, модальный глагол, претеритум, перфект, плюсквамперфект, страдательный залог (s-пассив, пассив с bli),
  возвратный глагол, фразовый глагол (глагол с частицей), причастие.
- Translations: natural, not word for word. Norwegian present perfect (`Jeg har bodd her i fem år`) → "I have lived here for five years"
  / «Я живу здесь пять лет».

---

## 2. Grammar plan (u1–u50)

Format: **uN · level · theme – place** (Spanish sizes: words · sentences · dialog lines · reading lines), then the topics:
`id` – English title – what it covers. Ids are final; do not rename them. Put each grammar id into the section that fits it.

### A1 (u1–u10)

**u1 · A1 · greetings, names, polite words – cafe** (es: 64 w · 30 s · dialog 9 · reading 10)
- `no_vaere_pronouns` – I am: pronouns and være – jeg, du, han, hun, vi, dere, de + `er` for all; `Jeg er Kari.`; negative `er ikke`.
- `no_present_questions` – One verb form for everyone; yes/no questions – present in -r (`heter, kommer, snakker`) same for all persons; questions by putting the verb first (`Snakker du norsk?`) and with `hva, hvem, hvor` (`Hva heter du? Hvor kommer du fra?`).

**u2 · A1 · people and family, "this is…" – home** (70 · 30 · 8 · 9)
- `no_en_et` – A or an: en and et – two genders, learn the noun with its article; `Dette er en bror / et barn`; most nouns are en-words.
- `no_possessives` – My, your: min, mitt, mine – possessives before the noun agree with it (`min bror, mitt hus, mine barn`), `hans, hennes, vår, deres`, the `-s` genitive (`Karis mor`).

**u3 · A1 · food and drink, ordering – bakery** (71 · 30 · 8 · 9)
- `no_definite_singular` – The bun: bollen, brødet – definite form as an ending: `-en` for en-words, `-et` for et-words (`en bolle → bollen`, `et brød → brødet`); when to use it.
- `no_modals_kan_vil` – Can I have…? kan, vil + infinitive – `Kan jeg få en kaffe?`, `Jeg vil ha…`, `Jeg vil gjerne ha…`; the modal is followed by a bare infinitive without `å`.

**u4 · A1 · numbers 1–20, prices, buying – market** (69 · 30 · 9 · 9)
- `no_numbers_1_20` – Numbers 1–20 and kroner – null to tjue, `Hvor mye koster…?`, `Det koster femti kroner`, `en krone, to kroner`.
- `no_plural_indefinite` – Two apples: plural -er – en-words and long et-words take `-er` (`epler, gulrøtter`), short et-words no ending (`to egg`); `mange` with plurals vs `mye` with mass nouns.

**u5 · A1 · in town, where is…, places – post** (78 · 30 · 8 · 10)
- `no_det_er_ligger` – Where is it? Det er…, ligger – `Hvor er postkontoret?`, `Det ligger i sentrum`, `Det er en bank her`: `det er` for "there is", `ligge` for buildings and towns.
- `no_prepositions_place` – In, on, next to: i, på, ved – `i byen, på kafeen, på posten, ved siden av, foran, bak, mellom, til venstre`; `i` vs `på` with places, `til` for direction.

**u6 · A1 · travel and transport, tickets – station** (74 · 30 · 9 · 9)
- `no_skal_destination` – I'm going to Bergen: skal til – `Jeg skal til Bergen` (no motion verb needed), `Hvor skal du?`, `ta toget/bussen`, `med tog`.
- `no_particle_verbs_basic` – Get on, get off: verbs with a particle – `gå på, gå av, stå på, komme frem, komme tilbake`; the particle is stressed and stays after the verb.

**u7 · A1 · days, time, daily routine – school** (65 · 30 · 8 · 9)
- `no_clock_time` – What time is it? – `Hva er klokken?`, `klokken åtte`, `kvart over / kvart på`, `halv ni` (= 8:30), `om morgenen, på mandag, i dag`.
- `no_v2_inversion` – Verb second: I dag jobber jeg – the verb is always the second element; when a time word or place starts the sentence, subject comes after the verb (`Om kvelden leser jeg`).

**u8 · A1 · likes, hobbies, free time – park** (78 · 30 · 8 · 9)
- `no_liker_aa` – I like reading: liker + å – `Jeg liker fotball`, `Jeg liker å lese`, `har lyst til å`, `elsker`, `hater`; the infinitive marker `å` (not after modals).
- `no_negation_ikke` – Not: where ikke goes – after the finite verb (`Jeg liker ikke kaffe`), before the infinitive with modals (`Jeg kan ikke svømme`), `ikke … heller`.

**u9 · A1 · clothes, colours, weather – shop** (84 · 30 · 8 · 10)
- `no_adjective_agreement` – A red coat, a red sweater: adjective endings – base / `-t` with et-words / `-e` in plural (`en rød jakke, et rødt skjerf, røde sko`), `blå, grå` without `-e`, `liten/lite/små`.
- `no_weather_det` – It's raining: det as empty subject – `Det regner, det snør, det er kaldt, det blåser`; `Hvordan er været?`; `det` cannot be dropped.

**u10 · A1 · at the hotel, requests, help – hotel** (67 · 30 · 9 · 10)
- `no_kunne_du_polite` – Could you…? Polite requests – `Kunne du hjelpe meg?`, `Jeg vil gjerne…`, `vær så snill`, `takk`; politeness by the past modal, not by `De`.
- `no_object_pronouns` – Me, him, them: object pronouns – `meg, deg, ham, henne, den, det, oss, dere, dem`; place after the verb (`Kan du vise meg rommet?`).

### A2 (u11–u20)

**u11 · A2 · shopping and clothes – shop** (53 · 36 · 10 · 10)
- `no_noun_four_forms` – The shirts: all four noun forms – indefinite/definite × singular/plural (`en skjorte, skjorten, skjorter, skjortene`; `et skjerf, skjerfet, skjerf, skjerfene`).
- `no_demonstratives_double_def` – This red jacket: denne, den, and double definiteness – `denne/dette/disse`, `den/det/de` + adjective in `-e` + definite noun (`den røde jakken`, `det store skjerfet`).

**u12 · A2 · cooking and recipes – market** (65 · 36 · 9 · 11)
- `no_imperative` – Cut the onion! The imperative – the stem of the infinitive (`skjær, kok, bland, tilsett`; `vent!`, `ikke glem!`); softened with `bare` and `gjerne`.
- `no_maa_bor` – You must, you should: må, bør, trenger ikke – obligation `må`, advice `bør`, no need `trenger ikke å` / `må ikke` = must not (trap for English speakers).

**u13 · A2 · body and health, at the doctor – pharmacy** (77 · 36 · 10 · 10)
- `no_vondt_i_body` – My head hurts: har vondt i – `Jeg har vondt i hodet/magen`; body parts take the definite form, not a possessive (`Jeg brakk armen`).
- `no_reflexive_seg` – Reflexive verbs: føle seg, legge seg – `meg, deg, seg, oss, dere, seg`; `Jeg føler meg syk`, `Hun legger seg tidlig`, `sette seg, skade seg, hvile seg`.

**u14 · A2 · holidays and travel plans – station** (71 · 36 · 9 · 10)
- `no_perfect_weak` – I have booked: the perfect of regular verbs – `har` + participle; the four weak classes (`har snakket, har kjøpt, har prøvd, har bodd`).
- `no_perfect_strong_ever` – Have you ever been…? Strong participles – `har vært, har sett, har gått, har tatt`; `noen gang, aldri, allerede, ennå ikke`.

**u15 · A2 · my town, directions, services – post** (62 · 36 · 9 · 10)
- `no_comparative` – Bigger, quieter: comparing – `-ere` (`større, roligere`), `mer` with long adjectives (`mer praktisk`), irregulars `bedre, verre, eldre`, `enn`, `like … som`.
- `no_subclause_word_order` – …because it's not far: word order in sub-clauses – after `at, fordi, hvis, når, om` the order is subject–(ikke)–verb (`fordi det ikke er langt`); a fronted sub-clause makes the main clause invert (`Hvis du går rett frem, ser du posten`).

**u16 · A2 · last weekend, telling what happened – home** (52 · 36 · 9 · 11)
- `no_preterite_weak` – What I did: past of regular verbs – `snakket, kjøpte, prøvde, bodde`; time words `i går, i helgen, forrige uke`.
- `no_preterite_strong` – Went, saw, was: strong pasts – `var, gikk, så, kom, tok, drakk, sov, fikk, gjorde, sa`; past vs perfect in short (`I går gikk jeg…` vs `Jeg har gått…`).

**u17 · A2 · jobs and work – school** (72 · 36 · 9 · 10)
- `no_progressive` – I'm working: holder på å, sitter og – no -ing form; `holder på å skrive`, `sitter og leser`, `står og venter`, `er i gang med`.
- `no_som_relative` – A person who…: som – `en lege er en som…`, `jobben som jeg har`; `som` can be dropped when it is the object (`jobben jeg har`).

**u18 · A2 · weather and seasons, nature – park** (61 · 36 · 9 · 10)
- `no_superlative` – The coldest: superlatives – `-est/-st` (`kaldest, størst, best`), `mest` with long adjectives, definite `den kaldeste dagen`.
- `no_da_naar` – When: da or når – `da` for one event in the past (`Da jeg var liten…`), `når` for the present, future and repeated past (`Når det snør, går vi på ski`).

**u19 · A2 · sport and hobbies – park** (68 · 36 · 9 · 11)
- `no_pleier_aa` – Usually: pleier å, ofte, alltid – `Jeg pleier å trene på mandager`; frequency adverbs and their place (`Jeg trener ofte`, `fordi jeg ofte trener`); `pleide å` = used to.
- `no_time_prepositions` – For two years, two years ago – `i to år` (duration), `for to år siden` (ago), `om en uke` (in a week), `på mandag`, `siden 2020`, `i det siste`.

**u20 · A2 · plans, invitations, the future – hotel** (70 · 37 · 9 · 10)
- `no_future_forms` – Will: skal, kommer til å, vil – plan `skal`, prediction `kommer til å`, present + time word (`Jeg reiser i morgen`); `vil` = want, not will (trap).
- `no_invitations` – Would you like to…? – `Har du lyst til å…?`, `Skal vi…?`, `Blir du med?`, answers `Gjerne!`, `Det høres fint ut`, `Dessverre kan jeg ikke`.

### B1 (u21–u30)

**u21 · B1 · life experiences and memories – home** (114 · 40 · 12 · 11)
- `no_pluperfect` – Had done: hadde + participle – `Da vi kom, hadde toget gått`; order of past events, `etter at`, `allerede hadde`.
- `no_preterite_vs_perfect` – Har bodd or bodde? – perfect for time up to now (`Jeg har bodd her i ti år` = I still live here; Russian present), preterite for finished, dated time (`Jeg bodde i Bergen i 2010`).

**u22 · B1 · feelings and relationships – cafe** (121 · 40 · 12 · 11)
- `no_sin_hans` – His own: sin/sitt/sine vs hans/hennes – reflexive possessive refers to the subject of the same clause (`Per elsker kona si`? no: `konen sin`) vs someone else's (`konen hans`).
- `no_feeling_prepositions` – Fond of, afraid of: feelings with fixed prepositions – `glad i, redd for, sint på, lei av, forelsket i, stolt av, bry seg om, glede seg til, gru seg til`.

**u23 · B1 · studies and learning – school** (125 · 40 · 12 · 11)
- `no_indirect_questions` – Do you know where…? Indirect questions – `Vet du hvor han bor?`, `Jeg lurer på om…`; `om` for yes/no; sub-clause order with `ikke` before the verb; `hvem som`/`hva som` when the question word is the subject.
- `no_advice_burde` – You ought to: advice – `Du burde…`, `Det er lurt å…`, `Det lønner seg å…`, `Jeg anbefaler deg å…`, `Hvis jeg var deg, ville jeg…` (preview).

**u24 · B1 · working life, a job interview – post** (115 · 40 · 13 · 12)
- `no_ville_conditional` – Would: ville + infinitive – `Jeg ville gjerne jobbe…`, `Hva ville du gjort?`, `Det ville vært fint`; `skulle gjerne` for wishes.
- `no_nettopp_akkurat` – I've just arrived: nettopp, akkurat – `har nettopp/akkurat`+ participle, `skal akkurat til å` (about to), `har jobbet her i tre år` (still doing).

**u25 · B1 · media, news, the internet – museum** (130 · 40 · 12 · 11)
- `no_reported_speech` – She says that…: reported speech – `Hun sier at…`, `Han spør om…`, `De lurer på hva…`; pronouns and word order change, no tense change in the present.
- `no_man_impersonal` – People say: man and det står – `man/en` (generic "one"), `Det står i avisen at…`, `Det sies at…`, `det` + verb as an impersonal statement.

**u26 · B1 · environment and the city – park** (125 · 40 · 12 · 10)
- `no_s_passive` – Must be recycled: the s-passive – `-s` added to the infinitive/present (`Flasker må pantes`, `Plast sorteres her`), common after modals, on signs and in rules.
- `no_bli_passive` – Was built: the bli-passive – `blir/ble/har blitt` + participle (`Parken ble åpnet i 2015`); which one to choose (single event → bli; rules, general → s).

**u27 · B1 · traditions, festivals, culture – market** (133 · 40 · 12 · 11)
- `no_compound_nouns` – Julebord, bursdagskake: compounds – written as one word, gender from the last part (`et bord → et julebord`), linking `-s-`/`-e-` (`bursdagskake`, `barnehage`).
- `no_relative_prepositions` – The party we were looking forward to: relatives with a preposition – preposition at the end (`festen som vi gledet oss til`), `der/hvor` for places, `det som` = what.

**u28 · B1 · travel problems and complaints – station** (125 · 40 · 12 · 10)
- `no_ingen_ikke_noe` – Nobody, nothing: ingen, ingenting, ikke noe – `Ingen hjalp oss`; with compound verbs and in sub-clauses use `ikke noen / ikke noe` (`Jeg har ikke fått noe svar`), not `ingen`.
- `no_skulle_ha` – It should have left: skulle ha, burde ha – `Toget skulle ha gått klokken åtte`, `Dere burde ha sagt fra`; expectations and blame about the past.

**u29 · B1 · health and lifestyle – pharmacy** (123 · 40 · 13 · 10)
- `no_hvis_real` – If you sleep more…: real conditions – `Hvis du sover mer, blir du…`, `om` = if, conditional without hvis by inversion (`Sover du for lite, blir du sliten`), comma and V2 after it.
- `no_nok_vel_guess` – He's probably tired: nok, sikkert, vel, kanskje – degrees of certainty, place after the verb (`Han er nok sliten`), `vel` in guess-questions.

**u30 · B1 · stories, films and books – museum** (121 · 40 · 12 · 10)
- `no_reported_speech_past` – She said she was tired: backshift – `Hun sa at hun var sliten`, `Han spurte om vi hadde sett filmen`, `skal → skulle`, `vil → ville`, time words (`dagen etter`).
- `no_story_connectors` – Although, still, so: linking a story – `men, likevel, derfor, selv om, mens, etter at, før, til slutt`; `derfor/likevel` cause inversion (`Derfor gikk hun`).

### B2 (u31–u40)

**u31 · B2 · opinions and debate – cafe** (150 · 48 · 13 · 10)
- `no_synes_tror_mener` – Three ways to "think": synes, tror, mener – `synes` from experience/taste, `tror` = believe/suppose, `mener` = hold an opinion, argue; `Det synes jeg ikke`, `Jeg tror ikke det`.
- `no_concession` – Granted, but…: conceding – `selv om, til tross for (at), riktignok … men, uansett, på den ene siden … på den andre`.

**u32 · B2 · society and change – school** (157 · 48 · 13 · 11)
- `no_bli_change` – It has become more common: bli for change – `blir stadig flere`, `har blitt vanligere`, `bli til`, `stadig` + comparative, `etter hvert`.
- `no_jo_desto` – The more…, the more: jo … desto/jo – `Jo eldre man blir, desto mer…`; word order (subject before verb in both halves) and comparative forms.

**u33 · B2 · science and technology – museum** (150 · 48 · 12 · 10)
- `no_passive_perfect_agent` – Has been discovered by…: passive in every tense – `har blitt oppdaget`, `ble oppfunnet av`, `kan ha blitt`, the agent with `av`; active vs passive in reports.
- `no_hypothetical_present` – If I had a time machine: unreal present – `Hvis jeg hadde…, ville jeg…`, `Hvis jeg var deg`, `hadde vært` with no ha (`Det hadde vært fint`).

**u34 · B2 · money, economy, consumption – shop** (151 · 48 · 12 · 10)
- `no_perfect_participle_adj` – A used car, reduced prices: participles as adjectives – agreement (`en brukt bil, et brukt kort, brukte biler`), strong ones (`en stjålet bil`? `stjålne` in plural), `nedsatt, betalt, solgt`.
- `no_present_participle` – Rising prices: the -ende form – `stigende priser, voksende gjeld, kommende år`, as an adverb (`overraskende billig`), with `bli`/`komme` (`kom løpende`); not a progressive.

**u35 · B2 · law, rules, rights – post** (149 · 48 · 12 · 11)
- `no_permission_obligation` – Allowed to, don't have to: få lov, slippe – `ha/få lov til å`, `det er forbudt/tillatt å`, `slippe å` (= not have to, with relief), `være nødt til å`, `pålegge`.
- `no_purpose_condition_conjunctions` – So that, unless: for at, med mindre – `for at, slik at, med mindre, forutsatt at, så lenge, i tilfelle`; all with sub-clause order.

**u36 · B2 · arts and literature – museum** (152 · 49 · 12 · 11)
- `no_som_om` – As if: som om + past – `Hun maler som om hun var et barn`, `Det ser ut som om…`; preterite / pluperfect after `som om`.
- `no_conditional_perfect` – I would have…: ville ha + participle – `Jeg ville ha malt det annerledes`, short `ville gjort`, `hadde gjort` in speech; regret and evaluation.

**u37 · B2 · history and memory – museum** (148 · 48 · 12 · 12)
- `no_unreal_past` – If they had known…: unreal past conditions – `Hvis de hadde visst det, ville de ha…`, `hadde … hadde` in speech (`Hvis han hadde kommet, hadde vi vunnet`).
- `no_skulle_onske` – I wish I had…: skulle ønske, bare – `Jeg skulle ønske (at) jeg hadde…`, `Bare jeg hadde visst!`, `Hadde det bare vært…`.

**u38 · B2 · work: meetings, emails, negotiation – hotel** (155 · 48 · 12 · 10)
- `no_reported_requests` – She asked me to…: reporting requests and orders – `be noen om å`, `Hun sa at jeg skulle…`, `foreslå at`, `minne noen på å`.
- `no_polite_softening` – Would you mind…? Softening in emails and meetings – `Jeg lurer på om…`, `Det hadde vært fint om…`, `Kunne du tenke deg å…`, `Vi ber om at…`, `Vennligst…`, email openings and closings (`Hei`, `Med vennlig hilsen`).

**u39 · B2 · global issues, climate, migration – station** (153 · 48 · 12 · 10)
- `no_time_clauses` – Before it's too late: time conjunctions – `før, etter at, inntil, så snart, innen, mens, helt siden`; tenses inside them (`når`/`så snart` + present for the future).
- `no_cause_consequence` – Because of, therefore: cause and effect – `fordi` (clause) vs `på grunn av` (noun), `ettersom, siden, derfor, dermed, som følge av, slik at`.

**u40 · B2 · mind and wellbeing – pharmacy** (143 · 48 · 12 · 11)
- `no_phase_verbs` – Start, stop, keep on: phase verbs – `begynne å/på`, `slutte å/med`, `fortsette å/med`, `holde opp med`, `ta til å`, `bli ved å`.
- `no_seg_selv_egen` – Yourself, your own: seg selv, egen – `seg` vs `seg selv` (`vaske seg` vs `tenke på seg selv`), `sin egen / sitt eget / sine egne`, `ta vare på seg selv`.

### C1 (u41–u50)

**u41 · C1 · idioms and figurative speech – cafe** (166 · 58 · 12 · 10)
- `no_figurative_particle_verbs` – Particle verbs with new meanings – `gå ut på, få til, slå opp, ta opp, gi opp, legge merke til, finne ut av`; object placement (`slå det opp` / `slå opp ordet`).
- `no_idiom_fixed_forms` – Fixed forms in idioms – idioms keep their own form and article: `ta beina fatt, på stående fot, slå to fluer i én smekk, ikke være helt god`; do not "correct" them.

**u42 · C1 · register: formal and casual, politeness – hotel** (172 · 65 · 11 · 11)
- `no_address_forms` – Du, De and titles – why everyone says `du`, rare `De/Dem/Deres` (very old people, ceremonial letters), `dere` to a group, first names, greetings and sign-offs by register.
- `no_register_words` – Formal vs everyday words – `dersom/hvis, samt/og, erholde/få, grunnet/på grunn av, benytte/bruke`; `sånn/slik`, written vs spoken.

**u43 · C1 · academic language, arguing a point – school** (197 · 79 · 12 · 10)
- `no_formal_connectors` – However, consequently: formal connectors – `imidlertid, følgelig, derimot, dessuten, ettersom, idet, for øvrig`; adverbs cause V2 inversion, conjunctions don't.
- `no_nominal_style` – Turning verbs into nouns – `-ing, -else, -het, -sjon` (`gjennomføringen av, forståelse, tilgjengelighet`); recognising "substantivsyke" and rewriting it with verbs.

**u44 · C1 · politics and public life – post** (169 · 63 · 12 · 11)
- `no_infinitive_constructions` – By voting, without asking: infinitive phrases – `ved å, uten å, etter å ha, i stedet for å, for å`; `etter å ha stemt` (perfect infinitive).
- `no_extended_attributes` – The recently adopted law: extended participle phrases – `den nylig vedtatte loven`, `de folkevalgte representantene`, `det av regjeringen fremlagte forslaget` (formal, written).

**u45 · C1 · humour, irony, wordplay – cafe** (164 · 55 · 12 · 10)
- `no_modal_particles` – Jo, vel, da, nå: tone particles – `Det vet du jo` (as we know), `Du er vel ikke sint?` (I hope), `Kom da!` (impatient), `Nå må du gi deg`, `altså, liksom`.
- `no_exclamations` – What a day! Exclamations – `For en dag!`, `Så morsomt!`, `Hvor dum går det an å være?`, `Den var god!`, `Typisk!`, ironic `Flott, da.`

**u46 · C1 · philosophy and values – museum** (165 · 56 · 12 · 11)
- `no_generic_man_en` – One, you, we: generic subjects – `man` vs `en` (`ens egen`, `gjør en`), generic `du`, `vi`; consistency within a text.
- `no_whatever_enn` – Whatever, wherever: hva enn, hvem som helst – `hva enn, hvem enn, uansett hva, hvor som helst, når som helst, hva det enn måtte være`.

**u47 · C1 · journalism and persuasion – museum** (166 · 56 · 13 · 11)
- `no_hearsay_skal_ha` – Reportedly: skal ha gjort – `Ministeren skal ha sagt…` (= is said to have), `angivelig, visstnok, etter sigende, ifølge`; distance from a claim.
- `no_cleft_sentences` – It was the mayor who…: cleft sentences – `Det var ordføreren som…`, `Det er nettopp dette som…`, `Det var først da at…`? (`Det var ikke før da at` → keep `Det var først da…`); focusing for emphasis.

**u48 · C1 · business and negotiation – hotel** (171 · 56 · 12 · 11)
- `no_conditions_inverted` – Should problems arise: conditions without hvis – `Skulle det oppstå problemer, …`, `Hadde vi visst det, …`, `Om så skulle skje`, `I så fall`.
- `no_mixed_conditionals` – If we had signed then, we'd be rich now – mixed time conditions (`Hvis vi hadde signert da, ville vi vært rike nå`), `ville ha`/`hadde` in both halves.

**u49 · C1 · psychology and human behaviour – pharmacy** (173 · 56 · 12 · 10)
- `no_causatives` – Make someone do: få, la, gjøre – `få noen til å`, `la noen gjøre`, `gjøre noen glad/usikker`, `lure noen til å`.
- `no_verb_pairs_ligge_legge` – Lie or lay, sit or set: verb pairs – `ligge/legge, sitte/sette, stå/stille, henge/henge (hang/hengte), falle/felle, synke/senke`; figurative uses (`legge merke til, sette i gang, stille krav`).

**u50 · C1 · the language itself: dialects, slang, its history – market** (175 · 55 · 12 · 11)
- `no_written_norms` – Bokmål, Nynorsk and the optional forms – two written standards, radical vs conservative Bokmål (`jenta/jenten, kastet/kasta, ei`), old counting (`en og tjue`), `De`.
- `no_dialect_features` – How Norway really sounds – dialect pronouns (`eg, æ, je, ho`), `ikkje/itte`, rolling vs back `r`, pitch accent (`bønder/bønner`), `-a` endings, youth words (`kebabnorsk` features: `wolla, sjofe`), respect for dialects.

(Total: 100 grammar topics, every id unique, prefixed `no_`.)

---

## 3. Pitfalls to explain in grammar notes

- **The definite article is an ending, not a word**: `huset`, not `det hus`. A separate `den/det/de` appears only before an adjective
  (`det store huset`) – and then the noun keeps its ending too (double definiteness). Russians have no articles at all, English speakers
  put "the" in front; both need drills here.
- **Gender cannot be guessed** from meaning or ending (`et barn`, `en jente`, `et eple`): learn every noun with `en/et`.
- **Verb second, always**: `I dag går jeg`, never `I dag jeg går` (English) and no free order (Russian). After a fronted sub-clause too:
  `Når jeg kommer, ringer jeg.`
- **`ikke` moves**: after the verb in main clauses (`Han kommer ikke`), before the verb in sub-clauses (`fordi han ikke kommer`).
- **No personal endings and no pronoun-drop**: `vi snakker`, `de snakker`; Russians tend to drop `jeg`, which Norwegian never allows. Also
  the empty `det` (`Det regner`, `Det er kaldt`) must be there.
- **Modal verbs take no `å`**: `Jeg kan svømme`, but `Jeg liker å svømme`. English "to" is not always `å`.
- **False friends**: `vil` = want (not will), `må ikke` = must not (not "don't have to" – that is `trenger ikke`, `slipper å`), `eventuelt`
  = possibly, `aktuell` = relevant, `fabrikk` ≠ ткань, `gift` = married (and poison as `en gift`), `rar` = strange (≠ редкий).
- **Perfect vs past**: `Jeg har bodd her i fem år` = I still live here; Russians say «Я живу здесь пять лет» (present), English speakers
  over-use the past. `I går har jeg…` is wrong: a past time word needs the preterite.
- **`da` vs `når`**: one past occasion = `da`; repeated past, present, future = `når`. English "when" and Russian «когда» cover both.
- **`sin` vs `hans`**: `Per tok bilen sin` (his own) vs `Per tok bilen hans` (someone else's). Russian «свой» helps; English speakers need it spelled out.
- **`synes / tror / mener`** – three verbs for "think", chosen by kind of thinking.
- **`i` vs `på`** with places and institutions is not logical: `på kontoret, på skolen, på posten, på Voss` but `i banken, i Oslo, i byen`.
  Learn them with the noun.
- **Body parts and clothing take the definite form**: `Jeg har vondt i hodet`, `Han tok på seg jakken` – not "my head", «мою голову».
- **`halv ni` = 8:30** (half before nine), like German and Russian «половина девятого» – but a trap for English speakers.
- **Spelling vs sound**: silent letters (`hv-`, `-d` in `god`, `-g` in `deilig`), `meg/deg/seg` said like "mai/dai/sai", `kj-/sj-/skj-` sounds,
  and pitch accent (two "tones"); the app's voice helps – encourage listening and repeating.

---

## 4. Checklist for chapter writers

1. Read `docs/COURSE_FORMAT.md`, this plan and the Spanish `es/uN.json` of your chapter number; copy `id`, `level`, `place`.
   Title: your own natural en/ru title (may echo the Spanish one).
2. **Sizes**: words and sentences within ±10% of the Spanish chapter's counts; **dialog lines and reading lines exactly the same number**
   as Spanish; questions: same count as Spanish (dialog 2–3, reading 2–3, `a` = index of the right option).
3. **Grammar**: exactly the topics of your chapter in section 2, with these ids; each 3+ examples and 6–7 drills (Spanish has 7).
4. **Sections**: the same keys as Spanish (from `sections.json`); **every word id in exactly one section**, no section empty, words fit the
   section's `about`; each grammar id in exactly one section (the one that fits; the others `[]`).
5. **Ids**: `[a-z0-9_]`, æ→ae, ø→o, å→aa, article included (`en_bil`); unique across the whole course – never list a word an earlier
   chapter must already have (see 1.5), never reuse a grammar id.
6. **Words**: nouns with `en/et` and `g` = `m`/`n` (`pl` for bare plurals, never `f`); verbs as bare infinitive; adjectives in base form;
   `r`, `k` = `""`; `pic` only for keys from `tools/pics.py` when the word is that thing; `t.en`/`t.ru` lists, main meaning first.
7. **Sentences**: only words from this and earlier chapters (any word a Spanish chapter ≤ N teaches may be assumed known) plus at most one
   new word; length per level (A1 3–9 words, A2 5–10, B1 6–14, B2 8–18, C1 8–22); `alt` for real alternatives (word order with fronted
   adverb, `-a` forms from 1.1, `som` dropped); 1–3 translations per base.
8. **Norm** (1.1): `en jente / jenten`, `snakket`, `hun`, `ikke`, `tjueen`, `sju`, `frem`, `klokken`. Always `du` (Russian «вы» to strangers).
9. **Dialog**: `who` = `pet` (the learner's pet) or `local`; a little scene of its own, Norwegian setting, names from 1.8;
   reading lines `who` = `text`, quotes `«…»`.
10. **Russian**: natural native Russian, «–» never «—», «…» quotes; English natural, not word for word.
11. No brand names, no real famous people, no politics of real living persons.
12. Write UTF-8 JSON with `ensure_ascii=False`, indent 2; run `python tools/check_course.py no --unit uN` (set `PYTHONIOENCODING=utf-8`)
    and fix every error.
