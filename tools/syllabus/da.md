# Danish course (da) – teaching plan

Course code `da`, TTS `da-DK`, `"spaces": true`, bases `en` and `ru`. Standard Danish (rigsdansk), modern spelling.
Every chapter writer reads: this plan, `docs/COURSE_FORMAT.md` and the matching Spanish chapter `es/uN.json`.
The Spanish chapter gives the **shape** (sections, sizes, kinds of scenes); this plan gives the **Danish choices**.
Where they differ, this plan wins.

---

## 1. Conventions

### 1.1 Script and spelling
- Latin alphabet with **æ ø å** (capitals Æ Ø Å). Always write them in `"w"`, `"s"` and all Danish text; never "ae/oe/aa"
  in Danish text, except in place names whose official spelling uses aa: **Aarhus, Aalborg**.
- Spelling follows the official Danish dictionary (Retskrivningsordbogen). Where two spellings are allowed, use:
  `selvom` (not "selv om"), `e-mail`, `okay`, `weekend`, `cykel`, `rigtig` as adverb (`rigtig godt`).
- Nouns are **lowercase** (unlike German). Lowercase also: days (`mandag`), months (`januar`), languages and
  nationality adjectives (`dansk`, `russisk`), nationality nouns (`en dansker`, `en englænder`).
  Capitals: names, places, sentence start, `I` (you, plural), and formal `De / Dem / Deres` (only u42).
- Numbers in sentences: digits for prices, times, years and numbers above 20 (`Det koster 45 kroner.`), words for small
  numbers in ordinary text (`to børn`, `tre dage`). Chapters u4 (1–20) and u11 (21–100) list the number words.
  Decimal comma: `2,5 kilo`. Time with a dot: `kl. 14.30`. Dates: `den 3. maj`. Currency: `kroner` / `kr.`, `øre`.
- No romanization: `"r": ""`, `"k": ""`, `"tok": []` everywhere.

### 1.2 What goes into "w"
- **Nouns: with the indefinite article** `en` (common gender) or `et` (neuter): `en bil`, `et hus`, `en kop`, `et æble`.
  The definite form (bilen, huset) is never in "w"; it is grammar (u9).
- **Mass nouns** that are not normally counted: bare form, gender still in "g": `vand` (g n), `mælk` (c), `smør` (n),
  `sukker` (n), `kaffe` (c), `musik` (c). If the counted use is the point (ordering *a* coffee), use the article: `en kaffe`.
  Pick one per word and keep it; do not list both.
- **Plural-only nouns**: bare plural, g `pl`: `forældre`, `penge`, `bukser`, `briller`, `søskende`.
- **Gender pairs**: Danish job and people nouns are mostly one form for both sexes (`en lærer`, `en læge`, `en kok`,
  `en journalist`). Spanish pairs like "el profesor / la profesora" become ONE entry. Give a pair only where a female
  form is in real everyday use: `en ven, en veninde`, `en kæreste` (single form), `en værtinde` (rare). Write it as
  `"w": "en ven, en veninde"`, id from the first form (`en_ven`). Kinship words are separate entries (`en bror`, `en søster`).
- **Verbs: the infinitive without "at"**, as the dictionary lists it: `spise`, `drikke`, `være`, `have`, `gå`, `stå op`,
  `glæde sig til`. Reflexive verbs with `sig` (`sætte sig`, `føle sig`); particle verbs with the particle
  (`tage på`, `give op`); fixed prepositions after the verb when they are part of the meaning (`vente på`, `tænke på`).
- **Adjectives**: the basic (common-gender, indefinite) form: `stor`, `god`, `ny`, `lille`, `dansk`. Irregular forms
  (`små`, `godt`) are explained in grammar, not listed as words.
- **Days, months, languages, countries, towns**: bare, g "": `mandag`, `januar`, `dansk`, `Danmark`, `Rusland`.
- **Phrases** (greetings, set expressions, idioms at B2–C1): the whole phrase, `w` = `god morgen`, `tak for mad`,
  `have det godt`, `slå to fluer med ét smæk`.

### 1.3 "g" values
- `c` – common gender (en-word): `en bil` → g `c`
- `n` – neuter (et-word): `et hus` → g `n`
- `pl` – plural-only nouns: `forældre`, `penge`
- `""` – everything else (verbs, adjectives, adverbs, phrases, names, days, gender pairs written as "en ven, en veninde").
Never use `m` or `f` in this course: Standard Danish nouns have no masculine/feminine.

### 1.4 Word ids
- `[a-z0-9_]` only, ASCII. Transliterate: **æ → ae, ø → oe, å → aa**, é → e. Spaces, hyphens, commas → `_`.
- **Nouns: article included** (`en_` / `et_`), as the German course does. This keeps nouns apart from verbs
  of the same spelling and makes the id say the gender. Mass and plural-only nouns: no article in the id.
- Verbs: the infinitive (without "at"), particles and `sig` included.
- Examples (8):
  `en_bil` (en bil) · `et_hus` (et hus) · `et_aeble` (et æble) · `en_soester` (en søster) · `foraeldre` (forældre) ·
  `staa_op` (stå op) · `saette_sig` (sætte sig) · `tak_for_mad` (tak for mad).
  More: `koebe` (købe), `groen` (grøn), `god_morgen`, `en_ven` (en ven, en veninde), `vaere` (være), `en_have` (a garden) vs `have` (to have).
- Ids are unique across the WHOLE course. A word belongs to the **earliest chapter whose section "about" names it**
  (sections.json). Do not list basic words that an earlier chapter's theme obviously covers (pronouns, numbers,
  colours, days, family, food basics, everyday verbs): just use them. When you need a near-homonym, make the id
  more specific (`en_regning` bill at a restaurant vs `en_faktura` invoice), never add `_2`.
- Owners of high-risk basic words (do not list them elsewhere):
  u1 pronouns `jeg du han hun vi I de den det`, `være`, `hedde`, `komme`, `og`, `men`, `eller`, `ja`, `nej`, `tak`,
  `hvad`, `hvem`, `hvor`, `hvordan`, `Danmark`, `dansk`, `godt`, `meget`; u2 `have`, `min`, `din`, `en_mand`, `en_kvinde`,
  `et_barn`, `bo`, `gammel`, `ung`; u3 `spise`, `drikke`, `gerne`, `et_broed`, `kaffe`, `vand`, `maelk`;
  u4 numbers 0–20, `koste`, `en_krone`, `koebe`, `billig`, `dyr`, `mange`, `lidt`; u5 `i`, `paa`, `ved_siden_af`,
  `over_for`, `ligge`, `til_venstre`, `til_hoejre`, `ligeud`, `stor`, `lille`, `ny`; u6 `tage`, `koere`, `rejse`,
  `skulle`, `ikke`, `et_tog`, `en_bus`; u7 days, `klokken`, `halv`, `kvart`, `staa_op`, `arbejde`, `altid`, `aldrig`,
  `tit`, `nogle_gange`; u8 `kunne_lide` (kan lide), `synes`, `tro`, `mene`, `at` (infinitive marker), `fordi`;
  u9 colours, `regne`, `sne`, `blaese`, `en_sol`, `koldt`-type weather words (listed as `kold`, `varm`); u10 `kunne`, `maatte`, `et_vaerelse`; u11 numbers 21–100, `denne`;
  u18 months and seasons.

### 1.5 Form of address
- Default: **`du`** everywhere – friends, shops, cafés, hotels, the doctor, the bank, job interviews, emails at work.
  This is how Danes really speak; `De` would sound odd or cold.
- Plural "you": `I` (subject), `jer` (object), `jeres` (possessive). Use it whenever two or more people are addressed.
- `De / Dem / Deres` appear only in u42 (register), plus at most a line in u48 if a very formal letter needs it:
  very old people, formal official letters, the royal context. Explain that it is rare.
- Greetings: `hej` (all day, everyone), `godmorgen`/`god morgen`, `goddag` (formal-ish), `hej hej` / `vi ses` (bye),
  `farvel`. Use `god morgen` as two words in this course.
- Letters and emails: `Kære Anne,` / `Hej Anne,` … `Med venlig hilsen` / `Mange hilsner` / `Kh` (only casual, u42+).

### 1.6 Punctuation and quotes
- Full stop, comma, `?` and `!` as in English; no inverted marks. Questions end with `?` even when short (`Kaffe?`).
- **Commas**: put a comma before a subordinate clause and after a fronted one:
  `Jeg tror, at han kommer.` · `Hvis det regner, bliver vi hjemme.` · `Manden, som bor her, er læge.`
  Comma between two main clauses with their own subject: `Jeg er træt, men jeg går med.` Use this style in every chapter.
- Quotes in reading texts: Danish guillemets pointing inwards **»…«** (`Hun sagde: »Kom nu!«`). Avoid quotes in short sentences.
- Apostrophe: NOT in the genitive (`Annes bil`, `Danmarks hovedstad`); only after s/x/z (`Lars' cykel`, `Thomas' mor`).
- Dash in Danish text: the en dash with spaces `–`. In Russian translations always `–`, never `—`.
- Abbreviations: `kl.`, `kr.`, `fx` (for example), `bl.a.`, `osv.`; avoid them outside reading texts and emails.

### 1.7 Names and places
Female (20): Anne, Mette, Sofie, Ida, Emma, Freja, Laura, Camilla, Louise, Signe, Karen, Lone, Maja, Clara, Astrid,
Julie, Line, Hanne, Birgitte, Nanna.
Male (20): Lars, Søren, Mads, Rasmus, Jens, Niels, Anders, Mikkel, Jonas, Kasper, Morten, Henrik, Peter, Thomas, Oliver,
William, Magnus, Christian, Bo, Emil.
Surnames when needed: Jensen, Nielsen, Hansen, Pedersen, Andersen, Larsen, Sørensen, Rasmussen, Christensen, Poulsen.
Titles: `hr. Jensen`, `fru Hansen` (only in u10/u42-style formal scenes; Danes normally use first names).

Places (20): København, Aarhus, Odense, Aalborg, Esbjerg, Roskilde, Helsingør, Ribe, Skagen, Vejle, Silkeborg,
Svendborg, Randers, Kolding, Horsens, Bornholm, Fyn, Jylland, Sjælland, Møn.
Note the prepositions: `i København`, `i Aarhus`, `i Jylland`, but `på Fyn`, `på Bornholm`, `på Sjælland`, `på Møn`
(islands take `på`). Neighbours you may mention: Sverige, Norge, Tyskland, Rusland, England, Spanien.
Spread names: a chapter uses 2–4 names; prefer names not used in the previous chapter (the Spanish chapter's
Ana/Pablo become Danish names, not translations of them). The pet's friend in dialogs is "local"; the pet itself has no name.
Culture you may use freely: hygge, smørrebrød, rugbrød, wienerbrød, frikadeller, æbleskiver, flæskesteg, cykler,
jul, nytår, fastelavn, Sankt Hans, sommerhus, havnebad, kolonihave, studenterhue. No brands, no real living famous people.

### 1.8 Spanish features Danish does not have – and what to teach instead
Replace the Spanish chapter's grammar entirely by the topics in section 2; reuse only its themes and scene types.
- **Person endings** (soy/eres/es): Danish verbs do not change for person: `jeg er, du er, hun er, vi er`.
  Tables show **tenses** (`spise – spiser – spiste – har spist`) or contrasts, not six persons.
- **ser / estar**: one verb `være` (er). Location often uses `ligge / stå / sidde` (u5).
- **Gender m/f, agreement**: two genders `en`/`et`; adjectives add `-t` (neuter) and `-e` (plural/definite).
- **Articles**: indefinite before (`en bil`), **definite as an ending** (`bilen`, `huset`, `bilerne`), but with an
  adjective the article moves in front: `den store bil` (u9, u11). This is the core Danish noun grammar.
- **Subjunctive** (all its Spanish chapters): Danish has none in living use. Those chapters get word order of
  subordinate clauses, `at`-clauses, `hvis` with past tense for unreal situations, modal verbs, `som om`, etc.
- **Preterite vs imperfect**: one simple past (datid); the real Danish contrast is **simple past vs perfect** (u18).
- **tú / usted**: `du` by default; `De` is a C1 register topic (u42).
- **Pronoun clitics, se, leísmo, voseo**: replaced by object pronoun placement (object shift, u28), `sig/sin` (u13, u27),
  dialects and spoken forms (u50).
**Add instead (Danish-specific)**: V2 word order and inversion (u7); position of `ikke` and other sentence adverbs
(u6) and in subordinate clauses (u22); the definite suffix and double definiteness (u9, u11); vigesimal numbers
(u11); `halv tre` clock times (u7); `hjem/hjemme` motion vs place (u15); `synes/tror/mener` (u8); `har`/`er` in the
perfect (u14); `da/når/hvornår` (u21); `sin/hans` (u27); the s-passive and s-verbs (u25, u40); particle verbs and their
stress (u19); modal particles `jo, nu, da, vel, nemlig` (u31); `må ikke` vs `behøver ikke` (u26).
Pronunciation (soft d, silent letters, stød) is not a grammar topic; mention it in a note when a word in the chapter
shows it (`mad`, `godt`, `hvad`), at most one sentence.

---

## 2. Grammar plan (u1–u50)

Format: `uN · theme · place` then the topics: `id` – English title – what it covers.
Attach each topic to the section where it fits best (Spanish usually puts topic 1 in an early section and topic 2 later;
follow that pattern). Grammar ids below are final: use them exactly.

### A1 (u1–u10)

**u1 · greetings, names, polite words · cafe**
- `da_er_pronouns` – To be: jeg er, du er – personal pronouns jeg/du/han/hun/vi/I/de + `er`, the same form for everyone; `Jeg er Anne.` `Er du dansker?`
- `da_hedder_questions` – What's your name? Hvad hedder du? – `hedder`, `kommer fra`; questions by putting the verb first (`Taler du dansk?`) and with hv-words (`Hvor kommer du fra?`).

**u2 · people and family, "this is…" · home**
- `da_en_et` – A or a: en and et – two genders; `en mor, en bror, et barn, et hus`; learn every noun with its article; `Det er…` for "this is" regardless of gender.
- `da_har_possessives` – To have: har, and min, mit, mine – `har` for all persons; possessives agree with the noun: `min bror, mit hus, mine børn`; `din/dit/dine`, `hans, hendes, vores, jeres, deres`; genitive -s without apostrophe: `Annes mor`.

**u3 · food and drink, ordering · bakery**
- `da_plural_nouns` – More than one: -er, -e and no ending – `en kage → kager`, `et brød → brød`, `en bolle → boller`, `et æble → æbler`, `et rundstykke → rundstykker`; common irregulars `barn → børn`, `mand → mænd`.
- `da_present_r` – I eat, she drinks: the present in -r – infinitive + `-r` for all persons (`spiser, drikker, bager`); irregular `er, har, gør, ved`; ordering with `Jeg vil gerne have…` / `Jeg tager…` as a fixed phrase.

**u4 · numbers 1–20, prices, buying · market**
- `da_numbers_1_20` – Numbers 1–20 – `en/et` for "one" (`en banan, et æble`), `to, tre … tyve`; prices `Det koster 12 kroner`; `Hvor meget koster…?`
- `da_adjective_t_e` – A big one: stor, stort, store – indefinite adjectives: `en stor tomat`, `et stort æble`, `store tomater`; no `-t` after `-sk` (`et dansk æble`) and on words in `-t`; `lille → små`, `ny → nyt → nye`.

**u5 · in town, where is…, places · post**
- `da_der_er_ligger` – There is: der er, der ligger – `Der er en bank her`; location with `ligge/stå` (`Posthuset ligger på torvet`); `Hvor ligger…?`
- `da_place_prepositions` – In, on, next to: i, på, ved – `i byen, på posthuset, på torvet, i banken, ved siden af, over for, bag, foran`; `på` with many buildings and squares.

**u6 · travel and transport, tickets · station**
- `da_skal_til` – I'm going to Odense: skal til – `skal` for plans and going somewhere, often without a verb of motion (`Jeg skal til Aarhus`); `tage toget/bussen`; modal + bare infinitive (`Jeg skal købe en billet`).
- `da_ikke_adverbs` – Not: where ikke goes – in a main clause `ikke` comes right after the verb (`Toget kører ikke`); with a modal after the modal (`Jeg kan ikke komme`); the same place for `altid, aldrig, også, kun, tit`.

**u7 · days, time, daily routine · school**
- `da_telling_time` – What time is it? Klokken er halv tre – `Hvad er klokken?`; `kvart over to`, `halv tre` (= 2:30!), `kvart i tre`, `fem over halv tre`; `kl. 7.15`; `om morgenen` (habitual), `på mandag` (next), `om mandagen` (every).
- `da_v2_inversion` – Verb second: I morgen står jeg op kl. 7 – the verb is always the second element; when a time word or anything else comes first, the subject moves after the verb (`Om aftenen læser jeg`).

**u8 · likes, hobbies, free time · park**
- `da_kan_lide` – I like: kan godt lide – `Jeg kan godt lide at læse`, `Jeg kan ikke lide fodbold`; `elske`, `hade`, `have lyst til` later; `godt` drops in negatives; `at` + infinitive after `lide`.
- `da_synes_tror_mener` – Think: synes, tror or mener? – `synes` = personal opinion/taste (`Jeg synes, det er sjovt`), `tror` = belief/guess (`Jeg tror, han kommer`), `mener` = considered view; with `fordi` for reasons.

**u9 · clothes, colours, weather · shop**
- `da_definite_suffix` – The: bilen, huset, bilerne – the definite article is an ending: `-en/-et` (`jakken, tørklædet`), `-n/-t` after `-e` (`kjolen, æblet`), plural `-ne/-erne` (`skoene, bukserne`).
- `da_det_weather` – It's raining: det regner, det er koldt – `det` as empty subject: `Det regner/sner/blæser`, `Solen skinner`; `Det er koldt/varmt` (neuter `-t`); colours agree: `en rød hat, et rødt tørklæde, røde sko`.

**u10 · at the hotel, requests, help · hotel**
- `da_modal_verbs` – Can I…? kan, må, vil, skal – present forms `kan, må, vil, skal` + bare infinitive (no `at`); polite requests `Kan jeg få…?`, `Må jeg…?`, `Vil du…?`; `må` = may, `kan` = can.
- `da_imperative` – Do it: the imperative – the stem without `-e`: `Kom ind! Vent lidt! Ring til receptionen!`; softened with `lige`/`gerne`/`bare` (`Tag bare en stol`); negative `Ryg ikke her`.

### A2 (u11–u20)

**u11 · shopping and clothes · shop**
- `da_numbers_21_100` – Numbers 21–100: enogtyve, halvtreds – unit before ten (`fireogtyve`); the tens `tyve, tredive, fyrre, halvtreds, tres, halvfjerds, firs, halvfems`; `(et) hundrede`; prices `299 kroner`.
- `da_den_det_de_adjective` – The red one: den røde jakke, den her – definite with adjective: `den/det/de` + adjective in `-e` + noun WITHOUT ending (`den blå skjorte`, `det store spejl`, `de nye sko`); `den her / den der`, `denne/dette/disse`.

**u12 · cooking and recipes · market**
- `da_object_pronouns` – Him, it, them: mig, dig, ham, den, det, dem – object forms `mig, dig, ham, hende, den, det, os, jer, dem`; `den/det` follow the noun's gender (`Skær løget og steg det`).
- `da_man_generic` – One adds salt: man – `man` for people in general and in recipes (`Man skærer løget fint`); `man skal`, `man må ikke`; quantities `lidt/meget` (mass) vs `få/mange` (count).

**u13 · body and health, at the doctor · pharmacy**
- `da_har_ondt_i` – It hurts: jeg har ondt i hovedet – `have ondt i` + body part in the definite form (not "my": `Jeg har ondt i ryggen`, `Hun brækkede armen`); `have det dårligt/godt`, `have feber`.
- `da_reflexive_sig` – Myself: mig, dig, sig – reflexive verbs `føle sig, sætte sig, skynde sig, lægge sig, vaske sig`; `mig, dig, sig, os, jer, sig`; `Jeg føler mig syg`; `Sæt dig ned`.

**u14 · holidays and travel plans · station**
- `da_perfect_har` – I have travelled: har + -et/-t – perfect = `har` + participle (`har købt, har booket, har været`); `allerede`, `endnu ikke`, `aldrig`, `nogensinde`: `Har du nogensinde været på Bornholm?`
- `da_perfect_er` – She has left: er rejst, er kommet – `er` + participle for movement to a place and change of state (`er kommet, er rejst, er blevet, er flyttet`); `Jeg har gået en tur` vs `Hun er gået` (has left).

**u15 · my town, directions, services · post**
- `da_comparative` – Bigger, better: større, bedre – `-ere` (`billigere`), irregular `stor/større, god/bedre, gammel/ældre, lille/mindre, mange/flere, meget/mere`; `end`; `mere` with long adjectives (`mere interessant`); `lige så … som`.
- `da_hjem_hjemme` – Going home, being at home: hjem / hjemme – motion vs place pairs `hjem/hjemme, ud/ude, ind/inde, op/oppe, ned/nede, hen/henne, over/ovre`; `Jeg går hjem` vs `Jeg er hjemme`.

**u16 · last weekend, telling what happened · home**
- `da_past_weak` – What I did: the past in -ede and -te – group 1 `-ede` (`spillede, lavede, ryddede op`), group 2 `-te` (`købte, spiste, læste, kørte`); the group cannot be seen from the infinitive, so the table lists each verb; `i går, i weekenden, i lørdags, sidste uge`.
- `da_past_strong` – I went, I saw: irregular pasts – `var, havde, gik, så, tog, kom, fik, gjorde, sagde, sov, drak, skrev, fandt, gav, sad, lå` with their participles.

**u17 · jobs and work · school**
- `da_er_ved_at` – I'm working on it: er ved at, sidder og skriver – progressive meanings: `er ved at` + infinitive; `sidder/står/ligger og` + the same tense (`Hun sidder og skriver`, `Han stod og ventede`); professions without article (`Jeg er sygeplejerske`).
- `da_plejede_at` – Used to: plejede at – past habits `Jeg plejede at arbejde om natten`; present `plejer at` = usually; `før i tiden`, `dengang`.

**u18 · weather and seasons, nature · park**
- `da_superlative` – The biggest: størst, den største – `-est/-st` (`koldest`, `størst`, `bedst`), `mest` with long adjectives; predicative `Søen er dybest her` vs attributive `den dybeste sø`, `det smukkeste sted`.
- `da_past_vs_perfect` – Lived or have lived? past or perfect – finished time → past (`I sidste vinter sneede det meget`); up to now or no time given → perfect (`Jeg har boet her i fem år`, `Har du set havørne?`).

**u19 · sport and hobbies · park**
- `da_time_prepositions` – For two years, two years ago: i, for … siden, om – `i to år` (duration), `for to år siden` (ago), `om en uge` (in a week), `på en time` (within), `siden maj`; `hver dag`, `to gange om ugen`.
- `da_particle_verbs` – Get up, give up: verbs with a small word – `stå op, tage med, give op, melde sig ind, holde op`; the particle is stressed; it goes after a pronoun object (`Tag den på`, `Tag jakken på`).

**u20 · plans, invitations, the future · hotel**
- `da_future` – What will be: skal, vil, kommer til at, bliver – present + time word (`I morgen spiller vi`), `skal` for plans, `vil` for will/intention, `kommer til at` for predictions, `bliver` (`Det bliver sjovt`).
- `da_invitations` – Fancy coming? Har du lyst til at…? – `Har du lyst til at…?`, `Skal vi…?`, `Kunne du tænke dig at…?`; answers `Ja, gerne!`, `Det vil jeg rigtig gerne`, `Desværre kan jeg ikke`, `Måske en anden gang`.

### B1 (u21–u30)

**u21 · life experiences and memories · home**
- `da_pluperfect` – Had done: havde / var + participle – `Jeg havde aldrig set havet før`, `Vi var lige flyttet`; same har/er choice as the perfect.
- `da_da_naar_hvornaar` – When: da, når or hvornår? – `da` = one time in the past (`Da jeg var barn…`), `når` = every time or future (`Når jeg tænker på det…`), `hvornår` = question; inversion after a fronted clause (`Da jeg var ti, flyttede vi`).

**u22 · feelings and relationships · cafe**
- `da_subclause_word_order` – That he doesn't come: ikke in subordinate clauses – after `at, fordi, hvis, når, selvom, som` the adverb goes BEFORE the verb (`…at han ikke kommer`, `…fordi hun altid er glad`); no inversion inside the clause.
- `da_feeling_prepositions` – Glad about, angry with: glad for, sur på – `glad for, ked af, bange for, sur/vred på, forelsket i, gift med, stolt af, træt af, jaloux på`; + `at`-clause (`Jeg er glad for, at du kom`).

**u23 · studies and learning · school**
- `da_indirect_questions` – I don't know if…: om and hv-words – `Jeg ved ikke, om…` (om = whether, never `hvis`); `Ved du, hvor…?`; `hvem der`/`hvad der` when the question word is the subject (`Ved du, hvem der underviser?`); subclause word order.
- `da_burde_advice` – You should: burde, skulle, det er vigtigt at – advice `Du burde læse mere`, `Du skulle prøve at…`, `Hvis jeg var dig…` (fixed phrase), `Det er en god idé at…`, `Det er vigtigt, at du…`.

**u24 · working life, a job interview · post**
- `da_ville_conditional` – Would: ville, kunne, skulle – present conditional/politeness: `Jeg ville gerne arbejde hjemme`, `Det ville være dejligt`, `Kunne du forestille dig…?`; ville ≠ English "will".
- `da_har_lige` – Just: har lige, er lige, lige ved at – recent past `Jeg har lige fået svar`, `Hun er lige startet`; `lige ved at` (almost), `netop` (written).

**u25 · media, news, the internet · museum**
- `da_reported_speech` – She says that…: reported speech – `Han siger, at…`, `De skriver, at…`, `Ifølge avisen…`; subordinate word order (`…at regeringen ikke vil…`); `der står i avisen, at…`.
- `da_s_passive` – Is read, is sold: the s-passive – infinitive/present + `-s`: `Avisen læses af mange`, `Her tales dansk`, `Filen kan downloades`; with modals (`skal sendes`); used for general, repeated actions.

**u26 · environment and the city · park**
- `da_blive_passive` – Was built: blive + participle – `Huset blev bygget i 1920`, `Affaldet bliver sorteret`; impersonal `Der bliver bygget meget`; s- vs blive passive in brief (blive = one concrete event).
- `da_maa_ikke_behoever_ikke` – Mustn't or needn't? må ikke, behøver ikke – `må ikke` = not allowed (`Man må ikke smide glas her`); `behøver ikke (at)` / `skal ikke` = not necessary; `skal` = must, `må gerne` = may.

**u27 · traditions, festivals, culture · market**
- `da_relative_som_der` – Who, which: som and der – `som` for subject and object, `der` only for subject; `som` dropped as object (`maden (som) vi spiser til jul`); prepositions at the end (`den by, jeg kommer fra`).
- `da_sin_hans` – His own: sin, sit, sine vs hans – reflexive possessive refers back to the subject of the same clause: `Peter fejrer jul med sin familie` (his own) vs `med hans familie` (someone else's); never in the subject itself.

**u28 · travel problems and complaints · station**
- `da_prepositional_verbs` – Complain about, wait for: verbs with prepositions – `klage over, vente på, spørge om, lede efter, passe på, tænke på, betale for, kigge på`; questions with the preposition at the end (`Hvad venter vi på?`).
- `da_object_shift` – I haven't found it: where pronouns go – an unstressed pronoun object comes before `ikke` with a simple verb (`Jeg fandt den ikke`), but after it with two verbs (`Jeg har ikke fundet den`) or a noun (`Jeg fandt ikke kufferten`).

**u29 · health and lifestyle · pharmacy**
- `da_hvis_real` – If you rest, you'll feel better: hvis + present – `Hvis du sover mere, får du det bedre` (inversion in the main clause), condition last without inversion; `i tilfælde af` (light), `ellers`.
- `da_nok_vel_vist` – He's probably tired: nok, vel, vist, sikkert – guessing adverbs placed like `ikke`: `Han er nok træt` (probably), `Det er vel ikke farligt?` (I suppose/surely), `Hun er vist syg` (apparently), `sikkert`, `måske`.

**u30 · stories, films and books · museum**
- `da_reported_past` – He said he was tired: reporting in the past – `Han sagde, at han var træt`; questions `Hun spurgte, om…/hvor…`; tense usually moves back; `fortælle, at`, `forklare, at`.
- `da_story_connectors` – So, then, still: story connectors and word order – conjunctions `og, men, for, så` (no inversion) vs adverbs `derfor, alligevel, bagefter, pludselig, til sidst, så (then)` (inversion: `Derfor gik hun hjem`).

### B2 (u31–u40)

**u31 · opinions and debate · cafe**
- `da_modal_particles` – Jo, da, nu, vel, nemlig: small words that colour a sentence – `Det er jo rigtigt` (as we know), `Det er da klart` (surely), `Kom nu!`, `Han er nemlig syg` (you see), `altså`; place like `ikke`; used to agree, insist, soften.
- `da_concession` – Even though, still: selvom, alligevel, ganske vist – `Selvom det er dyrt, er det en god idé`; `Det er dyrt. Alligevel…`; `ganske vist … men`, `på den ene side … på den anden side`, `trods`.

**u32 · society and change · school**
- `da_hypothetical_hvis` – If I were…: hvis + past, ville – unreal present: `Hvis jeg var minister, ville jeg…`, `Hvis flere boede på landet, ville…`; past tense of `have/være` after `hvis`; `Gid…!` (if only).
- `da_adjective_as_noun` – The young, the old: de unge, de ældre – adjectives as nouns: `de unge, de ældre, de arbejdsløse, en voksen, de rige`; `det nye ved…`, `det vigtigste er…`.

**u33 · science and technology · museum**
- `da_passive_tenses` – Was invented by…: the passive in all tenses – `er blevet opfundet`, `blev opdaget af`, `vil blive brugt`, `kan måles`; agent with `af`; impersonal `Der forskes meget i…`; choosing s- or blive passive.
- `da_compound_nouns` – One long word: compound nouns – written as one word (`solcelleanlæg`); the last part gives gender and meaning (`et bord` + `en lampe` → `en bordlampe`); linking `-s-` and `-e-` (`sundhedssystem`, `børnehave`); never split them.

**u34 · money, economy, consumption · shop**
- `da_nogen_nogle_ingen` – Some, any, none: nogen, nogle, ingen – `nogle` = some (plural, positive), `nogen` = any (questions, negatives), `noget` (neuter/mass), `ingen/intet` vs `ikke nogen/ikke noget` (the latter in compound tenses: `Jeg har ikke fået nogen penge`).
- `da_egen_selv` – My own, by myself: egen, eget, egne, selv – `min egen konto, sit eget firma, vores egne penge`; `selv` (`Jeg betaler selv`), `selve` (the … itself); `hver/hvert`, `alle`, `enhver`.

**u35 · law, rules, rights · post**
- `da_lade_faa_til_at` – They won't let us: lade and få … til at – `Udlejeren lader os ikke holde hund`, `Lad mig forklare`, `Hun fik mig til at underskrive`; `tillade`, `forbyde`, `kræve, at`.
- `da_modal_perfect` – Should have done: burde have, skulle have, kunne have – regrets and duties in the past: `Du burde have læst kontrakten`, `Jeg skulle have ringet`, `Vi kunne have vundet sagen`; `måtte` = had to (`Han måtte betale bøde`).

**u36 · arts and literature · museum**
- `da_som_om` – As if: som om – `Hun maler, som om hun var et barn igen` (unreal → past), `Det ser ud, som om…` (real impression → present also fine); `ligesom` (like) with nouns.
- `da_present_participle` – Exciting, smiling: the -ende form – `spændende, rørende, overvældende, en voksende interesse`; adverbial `Hun kom løbende`; `den kommende udstilling`; not a progressive tense (pitfall for English).

**u37 · history and memory · museum**
- `da_counterfactual_past` – If they had known…: past unreal conditions – `Hvis de havde vidst det, ville de have…`; spoken short form `…havde de handlet anderledes`; `Gid jeg havde…` (I wish I had).
- `da_participle_adjective` – A ruined town: past participles as adjectives – `en ødelagt by, den ødelagte by, de glemte breve, et lukket arkiv`; agreement `-t/-e` and the `-ede` plural (`de besatte områder`).

**u38 · work: meetings, emails, negotiation · hotel**
- `da_polite_requests` – Could you…? Would you mind…?: polite requests – `Kunne du sende…?`, `Ville du have noget imod at…?`, `Jeg vil gerne bede om…`, `Jeg ville sætte pris på, hvis…`, `Må jeg foreslå…?`.
- `da_reported_requests` – She asked me to…: reporting requests and orders – `Hun bad mig (om) at sende rapporten`, `Chefen sagde, at vi skulle…`, `foreslå, at…`, `opfordre til at`.

**u39 · global issues, climate, migration · station**
- `da_time_clauses` – Before it's too late: time clauses – `inden/før det er for sent`, `efter at vi havde…`, `indtil`, `så snart`, `mens`, `siden`; tense choice (present for future in time clauses).
- `da_jo_desto` – The more, the better: jo … jo / desto – `Jo før, jo bedre`, `Jo mere vi venter, desto dyrere bliver det` (inversion in the second half).

**u40 · mind and wellbeing · pharmacy**
- `da_s_verbs` – Verbs in -s: synes, lykkes, mødes, hinanden – deponent verbs (`lykkes, mindes, findes, trives, skændes`), reciprocal `-s` (`vi ses, mødes, enes`) and `hinanden`; `Det lykkedes mig at…`.
- `da_aspect_verbs` – Start, stop, keep on: begynde at, holde op med at – `begynde at, holde op med at, blive ved med at, vænne sig til at, prøve at`; `blive` = become (`blive stresset, blive bedre`).

### C1 (u41–u50)

**u41 · idioms and figurative speech · cafe**
- `da_bare_noun_phrases` – Go to bed, take the bus: phrases without an article – `gå i seng, tage bussen, have bil, spille klaver, være i tvivl, ved bordet`; idioms keep their form (`have en finger med i spillet`).
- `da_particle_idioms` – Particle shifts meaning: slå op, gå op i – `slå op` (look up) vs `slå op med` (break up), `gå op i` (be passionate about), `komme an på`, `finde ud af`, `tage fejl`, `holde af`, `se op til`.

**u42 · register: formal and casual, politeness · hotel**
- `da_du_de` – Du or De?: choosing how to address someone – `du` as the norm; `De/Dem/Deres` (capitalised) in very formal settings; `I/jer/jeres` for groups; first names, `hr./fru`; greetings and email closings by register.
- `da_register_words` – Casual or formal: choosing the right words – formal `modtage, foretage, henvende sig, venligst, endvidere` vs casual `fedt, vildt, sgu, gider, ik'`; how service staff phrase things.

**u43 · academic language, arguing a point · school**
- `da_formal_connectors` – However, consequently: formal connectors – `imidlertid, derimod, dog, følgelig, således, desuden, endvidere, til gengæld`; fronted (inversion) or as sentence adverbs.
- `da_nominal_style` – Turning verbs into nouns: nominal style – `at undersøge → undersøgelsen af`, `-else, -ning, -hed, -tion`; light verbs `foretage, gennemføre, tage stilling til`; when it helps and when it is heavy.

**u44 · politics and public life · post**
- `da_participle_attribute` – The bill passed by parliament: long participle phrases – formal `det af Folketinget vedtagne lovforslag` vs everyday `lovforslaget, som Folketinget har vedtaget`; recognise, then unpack.
- `da_ved_at_uden_at` – By voting, without asking: ved at, uden at, i stedet for at – `ved at` + infinitive (means), `uden at` (without), `i stedet for at`, `for at` (in order to), `efter at have…`.

**u45 · humour, irony, wordplay · cafe**
- `da_exclamations` – How funny you are!: exclamations – `Hvor er du sjov!`, `Sikke en dag!`, `Sådan en …!`, `Hvor var det dog dumt!`, `Gud, hvor pinligt!`; word order with `hvor` (no inversion in `Hvor er det sjovt` vs question).
- `da_epistemic_have` – He must have misunderstood: må have, kan have – guesses about the past: `Han må have misforstået det`, `Hun kan have glemt det`, `Det har nok været en joke`, `Det skulle vist være sjovt`.

**u46 · philosophy and values · museum**
- `da_whatever` – Whatever happens: hvad der end sker, uanset hvad – `hvad (der) end`, `hvem som helst, hvor som helst, når som helst`, `uanset om/hvad`; `lige meget hvad`.
- `da_formal_relatives` – Which, whose: hvilket, hvis, hvor – `hvilket` for a whole clause (`…, hvilket overraskede alle`), `hvis` = whose (`en filosof, hvis tanker…`), `hvor` = where/when, `hvorved, hvorfor` in formal prose.

**u47 · journalism and persuasion · museum**
- `da_skulle_hearsay` – Reportedly: skulle (have), angiveligt – `Ministeren skal have kendt til sagen` (is said to), `efter sigende`, `angiveligt`, `ifølge kilder`; the journalist's distance.
- `da_cleft` – It was the mayor who…: det er … der/som – cleft sentences `Det var borgmesteren, der…`, `Det er derfor, (at)…`, `Det er ikke pengene, det handler om`; fronting for emphasis.

**u48 · business and negotiation · hotel**
- `da_conditions_no_hvis` – Should problems arise: conditions without hvis – inversion `Skulle der opstå problemer, …`, `Havde vi vidst det, …`; `medmindre`, `forudsat at`, `såfremt`, `i tilfælde af at`.
- `da_mixed_conditionals` – If we had signed then, we'd be rich now: mixed conditionals – past condition / present result and vice versa: `Hvis vi havde skrevet under dengang, ville vi være rige nu`.

**u49 · psychology and human behaviour · pharmacy**
- `da_fronting` – That I understand: fronting for focus – object or complement first with inversion: `Det kan jeg godt forstå`, `Ham stoler jeg ikke på`, `Glad er han ikke`; `det` fronted as a link to the previous sentence.
- `da_komme_naa_faa` – Happened to, managed to, got done: komme til at, nå at, få + participle – `kom til at sige det` (accidentally), `nåede ikke at…` (didn't manage in time), `fik ryddet op` (got it done), `turde ikke`.

**u50 · the language itself: dialects, slang, history · market**
- `da_spoken_danish` – How Danes really speak: stød, soft d and reductions – `at` and `og` both said "å", `ik'`, `nå`, `sgu`; stød as meaning-bearer (`hun`/`hund`); dialect forms (Western Jutland `æ hus` with the article before, `a` = jeg), København vs Jylland; the 70/80/90 numerals' history.
- `da_writing_norms` – Writing it right: commas, og/at and spelling norms – the official dictionary, comma before subordinate clauses (optional start comma), the typical `og/at` and `-ende/-ene` mistakes, `nogle/nogen` in writing, loanwords and their spelling.

### Grammar topic details (for all chapters)
- 3 examples, 6–7 drills per topic (as in Spanish). Drill options are Danish forms of the same word or the same
  slot: `en / et`, `stor / stort / store`, `bilen / bilerne / bil`, `ikke kommer / kommer ikke`, `har / er`,
  `da / når / hvornår`, `sin / hans`, `synes / tror / mener`. Each drill has exactly one `___`.
- Tables: 2–3 cells per row, Danish forms (e.g. `["en bil", "bilen", "biler", "bilerne"]` is too wide – use
  `["en bil", "bilen"]`, `["biler", "bilerne"]`). For verbs: `["spise", "spiser", "spiste"]`, `["har spist", …]`.
- Notes: 2–5 plain sentences per base language, beginner-friendly at A1–A2, precise at B2–C1. Russian notes are
  written by a native speaker for Russians (compare with Russian where it helps: no articles in Russian, free word
  order in Russian, «свой» ↔ `sin`); English notes compare with English where it helps (V2 vs English SVO, `vil` ≠ will).

---

## 3. Pitfalls to explain in grammar notes

- **Definite article as an ending** (`huset` = the house) – neither English nor Russian does this; with an adjective it
  moves to the front: `det store hus`, never `det store huset` (that is Norwegian/Swedish) and never `store huset`. (u9, u11)
- **en/et cannot be guessed** for most nouns: learn every noun with its article; about three quarters are en-words.
  The adjective `-t` and the pronoun `den/det` follow it. (u2, u4, u12)
- **Verb second**: after a fronted time or place word the verb comes before the subject (`I dag regner det`).
  English speakers say `I dag det regner`; Russians, used to free order, forget it. (u7)
- **ikke and other adverbs**: after the verb in main clauses, before the verb in subordinate clauses
  (`Han kommer ikke` / `…at han ikke kommer`). (u6, u22)
- **No person endings**: `jeg er, du er, de er` – Russian speakers look for endings that are not there; English speakers
  add an -s that is not there. The `-r` marks present tense, not person. (u1, u3)
- **vil is not "will"**: `Jeg vil hjem` = I want to go home; future is `skal`, `kommer til at`, `vil` only for intention or
  formal prediction. `ville` = would/wanted. (u3, u20, u24)
- **Modals take a bare infinitive** (`Jeg kan svømme`), most other verbs take `at` (`Jeg prøver at svømme`). (u10)
- **Numbers**: `enogtyve` = one-and-twenty; `halvtreds, tres, halvfjerds, firs, halvfems` must simply be learned.
  **Clock**: `halv tre` = 2:30 (half to three), like Russian «полтретьего», not English "half three". (u7, u11)
- **har or er** in the perfect: movement to a place and change of state take `er` (`Hun er rejst`), like German. (u14)
- **Past vs perfect**: a finished time word demands the simple past (`I går så jeg…`, never `I går har jeg set`). (u18)
- **synes / tror / mener**: all "think"; `synes` only for your own impression or taste. (u8)
- **da / når / hvornår**: Russian «когда» and English "when" split three ways. (u21)
- **sin vs hans/hendes**: like Russian «свой» but only for third person and never inside the subject;
  English has no equivalent. (u27)
- **hjem/hjemme, ud/ude…**: motion vs place, like Russian «домой/дома», English has one word. (u15)
- **om, not hvis, for "whether"**: `Jeg ved ikke, om han kommer` (Russian «ли»). (u23)
- **må ikke vs behøver ikke**: `må ikke` = must not / not allowed; "don't have to" is `behøver ikke`. Russian «не должен»
  covers both. (u26)
- **Prepositions** do not map: `på arbejde, på biblioteket, på Fyn, i skole, i København, i tre år, for to år siden`;
  learn them with the noun. (u5, u19)
- **False friends** to flag in notes when they occur: `eventuelt` (possibly), `aktuel` (current), `fart` (speed),
  `gift` (married / poison), `kind` (cheek), `brav` (good, well-behaved), `blive` (become, also stay), `rar` (nice).
- **Spelling vs sound**: many letters are silent or soft (`mad, hvad, godt, selv`); tell learners to trust the audio.

---

## 4. Checklist for chapter writers

1. Read `docs/COURSE_FORMAT.md`, this plan, and `es/uN.json`. Copy the unit's `id`, `level`, `place` and the section
   keys from the Spanish chapter; `title` is your own Danish-friendly title (en + ru), close to the Spanish one.
2. **Sizes**: number of words and number of sentences within ±10% of the Spanish chapter; dialog lines and reading
   lines EXACTLY the same count as in Spanish; the same number of dialog and reading questions; 2 grammar topics
   (exactly the ids in section 2), each 3+ examples and 6–7 drills, a table where Spanish has one.
3. **Sections**: the same number and keys as the Spanish chapter (= sections.json); every word id in exactly one
   section's `words`; each section has a Danish equivalent of the Spanish section's words (adapt, do not translate
   blindly: drop gender pairs and Spanish-only words, add Danish-typical ones); each grammar id in exactly one section.
4. **Words**: `"w"` with `en/et` for nouns, infinitive without `at` for verbs; `"g"` = `c`/`n`/`pl`/`""`;
   `"r": ""`, `"k": ""`; ids by 1.4 (ASCII, article included); reuse the Spanish `"pic"` key when the Danish word is
   the same thing; 1–3 translations per base, first = main.
5. **No re-teaching**: do not list words owned by earlier chapters (1.4) or obviously covered by an earlier theme;
   use them freely. B2–C1 may list set phrases and idioms as words.
6. **Sentences**: Danish, natural, at the chapter's level (A1 3–9 words … C1 8–22); use only this and earlier grammar;
   `"alt"` for real alternatives (`Jeg vil gerne have en kaffe` / `Må jeg få en kaffe?`), `"tok": []`, `"r": ""`.
7. **Dialog**: `who` = `pet` / `local`, `du` form, one little scene of its own; **reading**: `who` = `text`, a short
   story or text with the chapter's theme. Danish names and places from 1.7.
8. **Russian** reads as native Russian, en dash `–` only, never `—`; English natural, not word-for-word.
9. Commas, quotes `»…«`, lowercase nouns/days/languages as in 1.6; no brands, no real living famous people.
10. Write with python (UTF-8, `ensure_ascii=False`, indent 2) to `app/src/main/assets/course/da/uN.json`, then run
    `python tools/check_course.py da --unit uN` and fix every error.
