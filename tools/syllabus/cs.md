# Czech course (cs) – teaching plan

The plan for writing `app/src/main/assets/course/cs/u1.json … u50.json`. Each chapter writer reads this file,
`docs/COURSE_FORMAT.md` and the matching Spanish chapter `es/uN.json`, and nothing else. The Spanish chapter gives
the size, the sections (`sections.json`), the kind of scenes and the vocabulary areas; this plan gives the Czech
conventions and the grammar. Where they disagree, this plan wins.

Target: **Standard Czech (spisovná čeština)** in its neutral spoken form, as in a good modern textbook.
Bases: `en` and `ru`. `course.json` already exists (`"lang": "cs"`, `"tts": "cs-CZ"`, `"spaces": true`).

---

## 1. Conventions

### 1.1 Script and spelling
- Latin script with Czech diacritics: á é í ó ú ů ý, č ď ě ň ř š ť ž. Always write them; a word without its
  háček or čárka is a different word or a mistake (`být` "to be" vs `byt` "flat", `rada` "advice" vs `ráda` "glad").
- Spelling follows Pravidla českého pravopisu / Internetová jazyková příručka (ÚJČ). Use ů inside words (`dům`,
  `stůl`), ú at the start of a word and in prefixes (`úterý`, `nedůvěra` but `neúspěch`).
- Capitals: sentence start and proper names only. Days, months, languages and adjectives of nationality are lower case
  (`pondělí`, `leden`, `čeština`, `český`); nouns of nationality are capitalised (`Čech`, `Češka`, `Rus`, `Angličan`).
  `Vánoce`, `Velikonoce`, `Štědrý den`, `Nový rok` are capitalised.
- Where Standard Czech allows doublets, use these forms in `"s"` and put the other one in `"alt"`:
  - 1st person sg. of `-ovat` verbs and similar: **-u** (`pracuju`, `jmenuju se`, `píšu`, `můžu`); alt `pracuji`,
    `jmenuji se`, `píši`, `mohu`. Grammar tables show both: `pracuju / pracuji`.
  - 3rd person pl.: the standard `-í/-ou` (`pracují`, `můžou / mohou` → use `můžou` in speech, `mohou` in formal text).
  - Infinitive always in `-t` (`dělat`, `moct`, `pomoct`, `říct`); never the archaic `-ti`. Dictionary form for
    "can" is `moct` (also standard `moci`, give it only as alt in drills if needed).
  - `chleba` (not `chléb`), `brzo` / `brzy` both fine (use `brzo` in speech), `líp` in speech, `lépe` in writing.
- No obecná čeština (`dobrej`, `vokno`, `mlíko`, `s holkama`, `sem` for `jsem`) in words, sentences or grammar until
  u42, where it is taught; after that, use it only in casual dialog lines of young friends, and always with the
  standard form in `"alt"` for sentences. Mild colloquial words that every Czech uses are fine from A1:
  `ahoj`, `čau`, `jo` (in dialogs among friends), `fajn`, `prima`, `super`.

### 1.2 Romanization
Czech is written in Latin script: `"r": ""`, `"k": ""`, `"tok": []` everywhere. No romanization is needed.

### 1.3 What goes into `"w"`
Czech has no articles. Put **no** article and **no** `ten/ta/to` into `"w"`; the gender goes into `"g"`.
- **Nouns**: nominative singular. `"w": "nádraží"`, `"g": "n"`.
- **Nouns of people with a feminine pair**: masculine first, then feminine, comma-separated, like Spanish
  `el vecino, la vecina`: `"w": "soused, sousedka"`, `"g": "m"`; `učitel, učitelka`; `lékař, lékařka`;
  `Čech, Češka`; `prodavač, prodavačka`; `kamarád, kamarádka`. If only one sex is meant, one form.
- **Pluralia tantum and plural-only meanings**: plural, `"g": "pl"`: `Vánoce`, `kalhoty`, `dveře`, `narozeniny`,
  `noviny`, `brýle`, `peníze`, `lidé`, `rodiče`, `děti`.
- **Adjectives**: masculine nominative singular only (`nový`, `jarní`, `český`), `"g": ""`. Agreement is taught in
  grammar, not listed in words.
- **Small agreeing words** that learners must see in all forms get them all, comma-separated, `"g": ""`:
  `jeden, jedna, jedno`; `dva, dvě`; `ten, ta, to`; `tenhle, tahle, tohle`; `můj, moje`; `tvůj, tvoje`;
  `rád, ráda`; `sám, sama`; `celý` stays one form (it is an ordinary adjective).
- **Verbs**: the infinitive is the dictionary form, with its reflexive `se`/`si` after it: `dělat`, `jmenovat se`,
  `dát si`, `vzít si`, `bát se`. **One aspect per entry**: `udělat` and `dělat` are two words (two ids). Put the
  aspect into the translation only when needed (`ru` maps one to one: `dělat` → `делать`, `udělat` → `сделать`).
  Never write pairs like `dělat / udělat` in `"w"`.
- **Phrases and set expressions**: as said, lower case, no final punctuation: `dobrý den`, `na shledanou`,
  `mám se dobře`, `to je jedno`, `mít kliku`.
- **Prepositions**: the bare preposition (`bez`, `kvůli`, `vedle`); the case they take is taught in grammar notes.
- **Pronouns**: nominative (`já`, `ty`, `on`, `ona`, `ono`, `my`, `vy`, `oni`); clitic forms (`mi`, `ho`, `ji`)
  appear in grammar tables, not as separate words, unless the Spanish chapter lists the matching pronoun.
- `"pic"` only for keys that exist in `tools/pics.py`, when the word IS that thing.

### 1.4 `"g"` values
`"m"`, `"f"`, `"n"` for every noun (also for `soused, sousedka` → `"m"`); `"pl"` for pluralia tantum;
`""` for everything else (verbs, adjectives, adverbs, phrases, numerals, pronouns). Animacy (masculine animate vs
inanimate) is not marked in `"g"`; it is explained in grammar notes (u3, u9, u18).

### 1.5 Word ids
- ASCII only, `[a-z0-9_]`: take `"w"` (for pairs: the first form), lower case, strip diacritics
  (á→a, č→c, ď→d, é→e, ě→e, í→i, ň→n, ó→o, ř→r, š→s, ť→t, ú→u, ů→u, ý→y, ž→z), spaces and hyphens → `_`,
  drop commas and other punctuation. `ch` stays `ch`. No article or gender suffix in ids.
- Examples:
  `dobrý den` → `dobry_den` · `na shledanou` → `na_shledanou` · `jmenovat se` → `jmenovat_se` ·
  `soused, sousedka` → `soused` · `čtvrtek` → `ctvrtek` · `nádraží` → `nadrazi` · `šťastný` → `stastny` ·
  `dát si` → `dat_si` · `jeden, jedna, jedno` → `jeden` · `Vánoce` → `vanoce` · `mít kliku` → `mit_kliku`.
- Clashes after stripping: the word below on the **left** keeps the plain id, the other gets `_` + a short English
  gloss. Known pairs: `být` → `byt`, `byt` (flat) → `byt_flat`; `ráda` is inside `rád, ráda` → `rad`, `rada` (advice)
  → `rada`, `rada` (council) → `rada_council`; `pas` (passport) → `pas`, `pás` (belt) → `pas_belt`;
  `vila` (villa) → `vila`, `víla` (fairy) → `vila_fairy`; `bít` (to beat) → `bit_beat`; `les` → `les`.
  If you meet another clash inside your chapter, use the same scheme.
- Ids are unique across the whole course. Words that many Spanish words collapse into belong to the chapter listed
  in 1.11; do not list them again later, use them freely.

### 1.6 Form of address
- Czech distinguishes **ty** (tykání, informal) and **vy** (vykání, polite to one person, and plural).
- Default: the pet and a local stranger, staff, a doctor, an official, a teacher, an older person → **vy**.
  Friends, family, children, classmates, colleagues of the same age who have agreed → **ty**.
  Each dialog picks one and keeps it, unless the scene is about switching ("Můžeme si tykat?").
- Polite vy with one person: verb in plural, l-participle and short adjective in singular with the person's gender:
  `Vy jste byl v Praze?` (to a man), `Byla jste…?` (to a woman), `Jste unavený?`. Never `byli jste` to one person.
- Sentences: when English "you" does not decide, use the form that fits the scene and add the other one in `"alt"`
  (`Kde bydlíš?` alt `Kde bydlíte?`). The `ru` translation must use ты/вы exactly as the Czech does.
- Address a named person in the **vocative** (taught u17; before that use set forms only: `pane`, `Jano`, `Petře`).
  Women's surnames in -ová/-á do not change: `paní Nováková`; men's do: `pane Nováku`, `pane Dvořáku`.

### 1.7 The pet and gender
Czech past tense, `rád/ráda`, short adjectives and the conditional show the speaker's gender. Pet lines in
dialogs **avoid 1st-person gendered forms** (`byl jsem`, `ráda bych`, `jsem unavená`): the pet asks, comments,
uses present, future, 1st person plural (`byli jsme` is fine) or impersonal turns. Learner-facing sentences in
1st person may be either gender: alternate between sentences, and put the other gender in `"alt"`
(`Byl jsem unavený.` alt `Byla jsem unavená.`). The `ru` translation follows the Czech gender (был / была).

### 1.8 Punctuation, numbers, quotes
- Quotes: Czech „…“ (low-high), inner ‚…‘. In reading lines: `Paní u pokladny: „Dobrý den, co si dáte?“`
  A comma or full stop of the quoted sentence stays inside: `„Pojď sem,“ řekla máma.`
- Commas are **obligatory** before subordinate clauses: `že`, `který`, `protože`, `když`, `aby`, `jestli`, `kde`,
  `co`, `až`, `než` (`Myslím, že…`, `Nevím, kde je.`). No comma before simple `a`, `i`, `nebo` (but before
  `a proto`, `a to`, `ale`, `jenže`).
- No inverted marks; `?` and `!` as in English. Dash: en dash with spaces ` – `, never «—» (also in Czech text).
  Ellipsis `…`.
- Decimal comma: `2,5 kila`. Prices in words or digits + `korun/Kč` (`stojí 45 korun`; `Kč` only in reading lines).
  Write numbers up to 9999 without a space (`1500`); larger numbers in words or avoid them (tiles split on spaces).
- Time: `v 7:30` or in words (`v půl osmé`); dates with an ordinal dot: `24. prosince`, `1. května`, `v roce 1989`.
  Ordinal dot: `3. patro`, `2. třída`.

### 1.9 Names and places
Use these, in varied pairs; do not reuse the same pair as the Spanish chapter's characters in every scene.

Female (20): Jana, Eva, Lucie, Tereza, Petra, Kateřina, Martina, Lenka, Veronika, Hana, Markéta, Barbora, Klára,
Zuzana, Michaela, Alena, Monika, Anna, Eliška, Adéla.

Male (20): Jan, Petr, Tomáš, Martin, Jakub, Pavel, Lukáš, Ondřej, Jiří, Josef, Karel, Milan, Vojtěch, David,
Filip, Michal, Matěj, Radek, Zdeněk, Marek.

Surnames (m / f): Novák / Nováková, Svoboda / Svobodová, Dvořák / Dvořáková, Černý / Černá, Procházka /
Procházková, Kučera / Kučerová, Veselý / Veselá, Horák / Horáková, Marek / Marková, Pokorný / Pokorná.
Nicknames (dialogs among friends): Honza (Jan), Pepa (Josef), Kuba (Jakub), Míša (Michal/Michaela), Káťa, Bára, Verča.

Vocatives you will need: Jano, Evo, Lucie, Terezo, Petro, Kateřino, Hano, Kláro, Aleno, Anno, Eliško; Jane / Honzo,
Petře, Tomáši, Martine, Jakube / Kubo, Pavle, Lukáši, Ondřeji, Jiří, Josefe, Karle, Milane, Davide, Filipe,
Michale, Matěji, Radku, Zdeňku, Marku.

Places (20), with the forms "in / to": Praha (v Praze, do Prahy) · Brno (v Brně, do Brna) · Ostrava (v Ostravě,
do Ostravy) · Plzeň f (v Plzni, do Plzně) · Olomouc f (v Olomouci, do Olomouce) · Liberec (v Liberci, do Liberce) ·
České Budějovice pl (v Českých Budějovicích, do Českých Budějovic) · Hradec Králové (v Hradci Králové, do Hradce
Králové) · Pardubice pl (v Pardubicích, do Pardubic) · Zlín (ve Zlíně, do Zlína) · Jihlava (v Jihlavě) ·
Karlovy Vary pl (v Karlových Varech, do Karlových Varů) · Český Krumlov (v Českém Krumlově) · Kutná Hora
(v Kutné Hoře) · Telč f (v Telči) · Tábor (v Táboře) · Znojmo (ve Znojmě) · Krkonoše pl (v Krkonoších, do Krkonoš) ·
Šumava (na Šumavě, na Šumavu) · řeka Vltava (na Vltavě). Also `Česko / Česká republika` (v Česku, do Česka),
`Čechy` pl (v Čechách), `Morava` (na Moravě), `Slovensko` (na Slovensku). Real streets and squares may appear
generically (`na náměstí`, `v Husově ulici` style names are fine; no shops, brands or real companies).

### 1.10 Spanish things Czech does not have, and what to teach instead
| Spanish reference has | Czech chapter does instead |
|---|---|
| articles el/la/un/una | no articles; gender with `ten/ta/to` (u2); "a/the" is left to context or `nějaký`/`ten` |
| ser vs estar | one verb `být` (u1); location also `být` / `nacházet se` (formal) |
| gender of nouns m/f | three genders m/f/n, masculine animate vs inanimate (u2, u3, u18) |
| plurals in -s | plural by gender and stem (u18), and after numerals 2–4 vs 5+ (u4) |
| verb classes -ar/-er/-ir | -ám, -ím, -uju, -e classes (u5, u8; irregulars as words) |
| tú / usted | ty / vy (u1 note, u42 in depth); past participle agreement with vy |
| preterite vs imperfect | **aspect**: perfective vs imperfective (u16, u20, u21, u26, u29, u49) |
| present perfect | ordinary past tense (u16); `už` / `ještě ne` |
| progressive estar + gerund | plain present (`Právě vařím.`) |
| subjunctive | `aby` + l-form (u22, u35), `kdyby` (u33, u37), conditional `bych` (u24) |
| object pronouns lo/la/le, se lo | clitics `ho, ji, mu, jí, se, si` in second position (u11, u13, u47) |
| reflexive verbs | `se` (accusative) vs `si` (dative) (u13) |
| por / para | `pro`, `kvůli`, `za`, `díky`, `o` with their cases (taught inside case topics) |
| voseo, leísmo | obecná čeština, dialects, i/y spelling (u42, u50) |
Czech-specific things to add: the **seven cases** (one at a time, A1–B1), the **vocative**, numerals with cases,
**aspect pairs**, **verbs of motion** (`jít/jet`, `chodit/jezdit`, prefixes), **clitic order**, **svůj**,
**double negation**, **word order by topic and focus**, **particles** (`vždyť, přece, totiž, prý, snad`).

### 1.11 Shared words: which chapter owns them
Several Spanish words map to one Czech word. The owner chapter lists it; later chapters use it and pick another
word for their own list.
- u1: `být`, `já, ty, on, ona, ono, my, vy, oni`, `a`, `ale`, `nebo`, `ano`, `ne`, `prosím`, `děkuju`, `promiňte`,
  `jmenovat se`, `jak`, `kdo`, `co`, `odkud`, `velmi`, `dobře`, `pan`, `paní`, `slečna`
- u2: `mít`, `ten, ta, to`, `můj, moje`, `tvůj, tvoje`, `náš`, `váš`, `jeho`, `její`, `jejich`, `tady`, `tam`
- u3: `chtít`, `dát si`, `jíst`, `pít`, `dobrý`, `kolik`
- u4: numbers 1–20, `stát` (to cost), `koruna`, `levný`, `drahý`
- u5: `kde`, `dělat`, `mluvit`, `rozumět`, `vlevo`, `vpravo`, `rovně`, `hledat`, `znát`, `vědět`, `daleko`, `blízko`
- u6: `jít`, `jet`, `kam`, `přijet`, `odjet`, `čekat`
- u7: `hodina`, `den`, `týden`, the weekdays, `vždycky`, `někdy`, `nikdy`, `často`
- u8: `rád, ráda`, `líbit se`, `hrát` (`dělat` belongs to u5)
- u10: `moct`, `pomoct`, `potřebovat`
- u12: `muset`, `smět`
- u13: `bolet`, `cítit se`
- u20: `pozvat`, `pozvánka`

---

## 2. Grammar plan (u1–u50)

Line format: chapter · place · theme, then each topic: `id` – English title – what it covers.
Every chapter uses exactly these ids and titles (the `ru` title is the writer's natural translation).
Case names in notes: en *nominative, genitive, dative, accusative, vocative, locative, instrumental*; ru
*именительный, родительный, дательный, винительный, звательная форма, предложный (местный), творительный*.
Aspect: en *imperfective / perfective*, ru *несовершенный / совершенный вид*. Do not number the cases (1.–7. pád)
except in u50.

### A1 (u1–u10)
**u1** · cafe · greetings, names, polite words
- `cs_byt_present` – To be: být – jsem, jsi, je, jsme, jste, jsou; pronoun usually dropped; negation `nejsem, není`;
  yes/no questions by intonation (`Jste Petr?`); chunk `Jsem z Prahy` (no case explained yet).
- `cs_jmenovat_se` – My name is: jmenuju se – `Jak se jmenuješ / jmenujete?`, `Jmenuju (jmenuji) se…`;
  `se` stands second in the sentence; ty vs vy question forms; `Těší mě`.

**u2** · home · people and family, "this is…"
- `cs_gender_ten_ta_to` – He, she, it: three genders and ten, ta, to – gender by ending (consonant m, -a f,
  -o/-í n; -e and soft consonants mostly f: `ulice, postel`); `To je…` never changes; `ten/ta/to` as "this/that";
  possessives `můj/moje, tvůj/tvoje, náš/naše, váš/vaše` in the nominative; `jeho, její, jejich` never change.
- `cs_mit_present` – To have: mít – mám, máš, má, máme, máte, mají; `nemám`; `Mám bratra / sestru` as chunks
  (the accusative comes in u3); age: `Je mi dvacet let`, `Kolik je ti let?` as chunks.

**u3** · bakery · food and drink, ordering
- `cs_accusative_sg` – What I want: the accusative – `Chci kávu, Dám si rohlík`; f -a → -u (káva → kávu),
  f -e and soft unchanged, m inanimate and n = nominative, m animate -a (`bratra`); `chtít` full present
  (chci, chceš, chce, chceme, chcete, chtějí); `dát si` for ordering.
- `cs_adjective_agreement` – Adjectives agree: dobrý, dobrá, dobré – hard -ý/-á/-é, soft -í for all genders
  (`čerstvý chleba, čerstvá káva, čerstvé mléko`, `jarní`); nominative only; adjective before the noun.

**u4** · market · numbers 1–20, prices, buying
- `cs_numbers_1_20` – Numbers 1–20 – `jeden/jedna/jedno` and `dva/dvě` agree in gender; 3–20 fixed;
  `Kolik to stojí? – Stojí to patnáct korun.`
- `cs_numbers_noun_form` – One roll, two rolls, five rolls – 1 + nominative sg, 2–4 + nominative pl, 5 and more
  + genitive pl as fixed forms (`koruna / koruny / korun`, `rohlík / rohlíky / rohlíků`, `kilo / kila / kil`);
  with 5+ the verb is neuter singular (`Je tam pět jablek`, past `Stálo to dvacet korun`), with 2–4 plural
  (`Jsou tam dvě jablka`).

**u5** · post · in town, where is…, places
- `cs_locative_sg` – Where: v Praze, na poště – `kde?` + v/na + locative; endings -e/-ě (with consonant changes
  `Praha → v Praze`, `banka → v bance`, `pošta → na poště`), -u (`v parku, v hotelu`), -i (`v Plzni`), -í unchanged
  (`na nádraží`); which places take `na` (pošta, nádraží, náměstí, úřad, univerzita).
- `cs_present_am_im` – Present tense: dělám, mluvím – the -at class (`dělat, hledat, znát, ptát se`: -ám, -áš,
  -á, -áme, -áte, -ají) and the -it/-et class (`mluvit, rozumět, vidět, bydlet`: -ím … -í/-ějí); negation `ne-`
  written together with the verb (`nevím, nerozumím`).

**u6** · station · travel and transport, tickets
- `cs_jit_jet` – Going: jít or jet – `jít` on foot (jdu, jdeš…), `jet` by vehicle (jedu, jedeš…); `kde?` vs `kam?`;
  `kam?` + `do` (`do Brna, do školy`) or `na` + accusative (`na nádraží, na poštu`) as chunks.
- `cs_instrumental_transport` – By train, by tram: the instrumental – `jet vlakem, autobusem, autem, metrem,
  tramvají`; m/n -em, f -ou; `s kufrem` (s + instrumental) as the first use.

**u7** · school · days, time, daily routine
- `cs_time_days` – At five on Monday: time and days – `Kolik je hodin? Je jedna / Jsou dvě / Je pět hodin`;
  `v kolik?` – `v jednu, ve dvě, v pět`; `půl šesté` = 5:30, `čtvrt na sedm`, `tři čtvrtě na osm`;
  `v pondělí, ve středu, v sobotu` (v + accusative); `ráno, dopoledne, odpoledne, večer`.
- `cs_double_negation` – Never, nobody, nothing: double negation – `nikdy, nikdo, nic, nikde` always with a negated
  verb (`Nikdy nevstávám brzo. Nikdo tam není.`); `vždycky, často, někdy, obvykle` in second/third position.

**u8** · park · likes, hobbies, free time
- `cs_rad_libi_se` – I like: rád, mám rád, líbí se mi – `rád/ráda/rádi` + verb (`Rád plavu`), `mít rád` + accusative
  (`Mám rád hudbu`), `líbí se mi` (I like how it is/looks), `nerad`, `nejradši`; rád agrees with the subject.
- `cs_verbs_ovat` – Verbs in -ovat: cestuju, tancuju – -ovat → -uju/-uji, -uješ, -uje, -ujeme, -ujete, -ují
  (`cestovat, sportovat, tancovat, fotografovat, kupovat`); `hrát` (hraju): `hrát fotbal` but `hrát na kytaru`.

**u9** · shop · clothes, colours, weather
- `cs_adjective_accusative` – A red coat: adjectives in the accusative – `Mám červenou bundu / černý kabát /
  bílé tričko`; f -ou, m inanimate and n unchanged, m animate -ého (`Mám nového psa`); colours agree.
- `cs_weather` – It's raining, it's cold: talking about weather – `prší, sněží, fouká vítr, svítí slunce`;
  `je zima, je teplo, je hezky, je ošklivo` (adverb, not adjective); `Je mi zima` vs `Je zima`; `Jaké je počasí?`

**u10** · hotel · at the hotel, requests, help
- `cs_moct` – Can you…? moct + infinitive – můžu/mohu, můžeš, může, můžeme, můžete, můžou/mohou;
  `Můžete mi pomoct?`, `Můžu platit kartou?`; `umět` (know how) vs `moct` (be able / allowed).
- `cs_chtel_bych` – I would like: chtěl bych – `chtěl / chtěla bych`, `chtěli bychom`, `mohl / mohla byste…?` as polite
  set phrases; the l-form agrees with the speaker's gender (full conditional in u24).

### A2 (u11–u20)
**u11** · shop · shopping and clothes
- `cs_numbers_big` – Numbers to 1000 and prices – 21–99 (`dvacet jedna` / `jednadvacet`), `sto, dvě stě, tři sta,
  pět set, tisíc, dva tisíce, pět tisíc`; `korun` after 5+; reading prices `99,90` = devadesát devět korun devadesát.
- `cs_this_one_it` – This one, that one, it: tenhle, tamten, ho, ji – `tenhle/tahle/tohle`, `tamten`, `který?`,
  `jaký?`; their accusative (`Vezmu si tuhle`); object pronouns `ho, ji, je, to`; the clitic stands second
  (`Beru si ho.`).

**u12** · market · cooking and recipes
- `cs_imperative` – Cut it, add salt: the imperative – formed from the 3rd person pl. present: `krájí → krájej,
  krájejte`, `vaří → vař, vařte`, `přidají → přidej`; `pojď / pojďme / pojďte`; instructions use perfective verbs
  (`nakrájej, přidej, zamíchej`).
- `cs_muset_nesmet` – Must, don't have to, must not – `musím` + infinitive; `nemusíš` = you don't have to;
  `nesmíš` = you mustn't; `potřebovat` + accusative/infinitive; quantities `kilo mouky, trochu soli` as chunks.

**u13** · pharmacy · body and health, at the doctor
- `cs_bolet_dative` – It hurts: bolí mě, je mi špatně – `Bolí mě hlava / zuby` (`bolí` for sg and pl);
  accusative pronouns `mě, tě, ho, ji, nás, vás, je`; dative pronouns `mi, ti, mu, jí, nám, vám, jim` in
  `je mi špatně / líp`, `Doktor mi dal lék`.
- `cs_reflexive_se_si` – Reflexive verbs: se and si – `se` = oneself (`cítit se, oblékat se, mýt se`), `si` = to or for
  oneself (`vzít si lék, lehnout si, čistit si zuby, myju si ruce`); verbs that only exist with `se` (`bát se,
  smát se`); both stand second in the sentence.

**u14** · station · holidays and travel plans
- `cs_future_budu` – What will be: budu + infinitive – `budu, budeš, bude, budeme, budete, budou` + imperfective
  infinitive (`budu cestovat`); `být` → just `budu` (never `budu být`); `Budu mít dovolenou`.
- `cs_motion_future` – I'll go: pojedu, půjdu, poletím – motion verbs make the future with `po-`/`pů-`
  (`pojedu, půjdu, poletím, poplavu, ponesu`); never `budu jet`; `pojedu do Itálie, půjdu na výlet`.

**u15** · post · my town, directions, services
- `cs_genitive_sg` – From, near, without: the genitive – endings m -u/-a (`z obchodu, od doktora`), f -y/-e
  (`z pošty, z ulice`), n -a/-e (`z města, z nádraží`); after `do, z, od, u, bez, vedle, blízko, kolem, podle,
  místo`; `z` (out of a place) vs `od` (from a person or side); adjective -ého/-é.
- `cs_comparatives` – Bigger, quieter: comparing – `-ější`/`-ší`/`-čí` (`tišší, levnější, hezčí`), irregular `lepší,
  horší, větší, menší, delší`; adverbs `blíž, dál, víc, míň, líp`; `než`; `stejně … jako`, `tak … jako`.

**u16** · home · last weekend, telling what happened
- `cs_past_tense` – What happened: the past tense – l-form + `jsem/jsi/jsme/jste`, no auxiliary in the 3rd person;
  endings -l, -la, -lo, -li, -ly; irregular `byl, měl, šel/šla, jel, četl, jedl, viděl, chtěl`; reflexive
  `Učil jsem se`, `Ty ses / sis`; negation `nebyl jsem`.
- `cs_aspect_past` – Did it or got it done: aspect in the past – imperfective for process or repetition
  (`Celý den jsem uklízel`), perfective for a finished result (`Uklidil jsem byt`); pairs `dělat/udělat,
  vařit/uvařit, číst/přečíst, psát/napsat, uklízet/uklidit`.

**u17** · school · jobs and work
- `cs_instrumental_sg` – With a colleague, as a doctor: the instrumental – `s kolegou, se šéfem, s kolegyní`
  (m/n -em, f -ou, adjective -ým/-ou); `být / stát se` + instrumental (`Chci být lékařem`) vs neutral `Je lékař`;
  `pracovat jako` + nominative; `před, za, nad, pod, mezi` + instrumental for place.
- `cs_vocative` – Pane doktore! The vocative – first names (`Petře, Pavle, Tomáši, Jano, Lucie, Marku`),
  `pane` + vocative (`pane Nováku, pane řediteli, pane doktore`), `paní` + nominative surname but vocative title
  (`paní Nováková`, `paní doktorko`); when it is used (every direct address).

**u18** · park · weather and seasons, nature
- `cs_plural_nom_acc` – Mountains, forests, birds: plurals – nominative/accusative plural: m inanimate -y/-e
  (`lesy, stromy, kameny`), m animate -i with consonant change (`ptáci, kluci, Češi`) and acc. -y, f -y/-e/-i
  (`hory, řeky, ulice, kosti`), n -a/-e/-í (`jezera, moře, nádraží`); adjectives -é / animate -í
  (`velké hory, malí ptáci`).
- `cs_months_seasons` – In January, in summer – Czech month names (`leden … prosinec`, not Latin), `v lednu,
  v únoru, v květnu`; `v zimě, v létě, na jaře, na podzim`; `celý rok, každé léto`.

**u19** · park · sport and hobbies
- `cs_chodit_jezdit` – I go swimming every week: chodit and jezdit – `chodit / jezdit` for habit and round trips
  (`Chodím plavat. Jezdím na kole.`) vs `jít / jet` for one trip now; `každý den, dvakrát týdně, jednou za měsíc`;
  `Hraju tenis už pět let` (present with `už`).
- `cs_superlatives` – The best, the fastest – `nej-` + comparative (`nejlepší, nejrychlejší`), adverbs `nejvíc,
  nejlíp, nejradši`; `ze všech`, `v týmu`; `vyhrát / prohrát` in examples.

**u20** · hotel · plans, invitations, the future
- `cs_aspect_future` – I'll call you: the perfective future – the present of a perfective verb is future
  (`zavolám, koupím, přijdu`) vs `budu volat` (process); never `budu zavolat`.
- `cs_pronouns_prepositions` – With us, for you: pronouns after prepositions – `s námi, k nám, pro tebe, bez tebe`;
  n-forms after prepositions (`s ním, s ní, pro něj, k němu, u nich`); stressed forms `mně, tobě, jemu`
  (`Mně se to líbí, tobě ne?`); invitations `Půjdeš s námi?`.

### B1 (u21–u30)
**u21** · home · life experiences and memories
- `cs_aspect_pairs` – How aspect pairs are made – prefixes (`psát/napsat, pít/vypít, učit se/naučit se`),
  suffix changes (`dávat/dát, kupovat/koupit, vracet se/vrátit se, zapomínat/zapomenout`), different words
  (`brát/vzít, říkat/říct, klást/položit`); prefixes that also change meaning (`přepsat, opsat`).
- `cs_genitive_plural` – Many years, lots of memories: the genitive plural – m -ů (`kamarádů, roků`), zero ending
  for f/n with inserted -e- (`vzpomínek, fotek, měst`), `rok → let`, soft -í (`náměstí`) and f -í (`kostí`);
  after `mnoho, hodně, několik, málo`, 5+; adjectives -ých.

**u22** · cafe · feelings and relationships
- `cs_aby_wish` – I want you to come: chci, aby… – `aby` + l-form, with `abych, abys, aby, abychom, abyste`;
  different subject → `aby` (`Chci, abys přišel`), same subject → infinitive (`Chci přijít`); after `chtít, přát
  si, prosit, říct` (request).
- `cs_svuj` – My own, his own: svůj – `svůj/svoje/své` refers back to the subject of its clause in every person
  (`Mám rád svou práci`, `Petr mluví se svou ženou` vs `s jeho ženou` = someone else's); never in the subject
  itself; forms `svůj, svá/svoje, své/svoje, svou/svoji`.

**u23** · school · studies and learning
- `cs_dative_sg` – To the teacher: the dative – m -ovi for people (`Petrovi, kamarádovi`), -i/-u otherwise
  (`učiteli, panu, k obchodu`), f -e/-ě/-i (`Janě, kamarádce, Lucii`), n -u/-i; after `k/ke, kvůli, díky, proti, naproti`;
  verbs `pomáhat, rozumět, věřit, radit, věnovat se, učit (koho čemu)`; adjective -ému/-é.
- `cs_mel_bys` – You should: měl bys – `měl / měla bych, bys, by…` + infinitive (should); `radím ti, abys…`,
  `doporučuju` + accusative/infinitive, `je důležité` + infinitive, `bylo by lepší` + infinitive.

**u24** · post · working life, a job interview
- `cs_conditional_present` – Would: the conditional – `bych, bys, by, bychom, byste` + l-form; polite
  (`Mohl byste…?`, `Rád bych…`) and hypothetical (`To bych nedělal`); `bych` is a second-position clitic;
  vy + one person keeps singular l-form (`Kdy byste mohla nastoupit?`).
- `cs_duration_time` – For three years, a year ago, in a month – `Pracuju tady už tři roky` (present, unlike
  English), `právě jsem přišel`, `před rokem` (ago: před + instrumental), `za měsíc` (in: za + accusative),
  `od roku 2019, do pátku, během léta, celý rok`.

**u25** · museum · media, news, the internet
- `cs_reported_speech` – She says that…: reported speech – `že`, `jestli / zda`, question words; **no backshift**
  (`Řekl, že je unavený` = he said he was tired); shift of persons and pronouns; `Ptala se, kdy přijdu`.
- `cs_reflexive_passive` – Se říká: the reflexive passive – `Tady se mluví česky`, `Píše se, že…`, `Jak se to
  píše?`; verb agrees with the thing (`Noviny se prodávají v trafice`); impersonal `se` (`Šlo se pěšky`).

**u26** · park · environment and the city
- `cs_imperative_aspect` – Don't throw it away: the negative imperative – positive mostly perfective (`Vyhoď to,
  zavři okno, vypni světlo`), negative imperfective (`Nevyhazuj to, nezavírej, nevypínej`); negative perfective
  only as a warning (`Nezapomeň! Neupadni!`).
- `cs_az_future` – When I have time: až and když – `až` + future for a future moment (`Až budu mít čas, pojedu…`),
  `když` for general or past (`Když prší, jezdím tramvají`); `až` with perfective (`Až to dočtu, zavolám`).

**u27** · market · traditions, festivals, culture
- `cs_relative_ktery` – The festival that…: který – `který/která/které` take gender and number from the noun,
  case from their role (`svátek, který slavíme`, `město, ve kterém žiju`, `lidé, kterým pomáháme`); comma always;
  spoken `co` (`ten člověk, co tam stál`); `kde` for places.
- `cs_dates_ordinals` – On 24 December: ordinals and dates – `první, druhý, třetí, čtvrtý … dvacátý čtvrtý`;
  `24. prosince` (genitive of the month), `Dnes je pátého května`, `v roce 1918`; pluralia tantum `Vánoce,
  Velikonoce, narozeniny` (`o Vánocích, na Velikonoce`).

**u28** · station · travel problems and complaints
- `cs_passive_state` – It's cancelled, it's broken: passive participles – short forms `zrušen/zrušena/zrušeno,
  je zavřeno, je obsazeno`; long adjectival forms `zrušený let, rozbitý kufr`; formation -n/-en/-t
  (`zavřít → zavřen, ztratit → ztracen, rozbít → rozbit`).
- `cs_plural_oblique` – In hotels, with suitcases: plural cases – dative -ům/-ám/-ím, locative -ech/-ách/-ích
  (`v hotelech, v Čechách, na letištích`), instrumental -y/-ami/-emi/-mi (`s kufry, s taškami, s lidmi, s dětmi`);
  adjectives -ým/-ých/-ými.

**u29** · pharmacy · health and lifestyle
- `cs_real_conditions` – If you rest, you'll feel better: jestli, když, pokud – real conditions with present or
  future (`Když budeš víc spát, bude ti líp`, `Jestli máš horečku, zůstaň doma`); `jestli` = if / whether;
  `pokud` (more neutral, written).
- `cs_phase_verbs` – Start running, stop smoking: začít, přestat – phase verbs take only imperfective infinitives
  (`začít cvičit, přestat kouřit, zvyknout si vstávat brzo`); `zkusit` and `zapomenout` take either.

**u30** · museum · stories, films and books
- `cs_prefixed_motion` – Came in, went out: prefixed verbs of motion – `při-, od-, v(e)-, vy-, pře-, pro-, do-,
  za-, ob-, s(e)-` with `jít/jet/běžet/letět/nést`; perfective `přijít, odejít, vejít, vyjet` vs imperfective
  `přicházet, odcházet, vcházet, vyjíždět`; matching prepositions (`vejít do, vyjít z, přijít k`).
- `cs_narrative_connectors` – First, then, suddenly: linking a story – `nejdřív, potom/pak, najednou, mezitím,
  nakonec, zatímco, protože, proto, takže, ale, však` (second position: `Bylo však pozdě`).

### B2 (u31–u40)
**u31** · cafe · opinions and debate
- `cs_opinion` – In my opinion: myslím, že; podle mě – `myslím, že / nemyslím si, že` (no mood change), `podle mě,
  podle + genitive`, `zdá se mi, že`, `mám dojem / pocit, že`, `souhlasím s` + instrumental, `co se týče` + genitive.
- `cs_particles_discourse` – Vždyť, přece, totiž: discourse particles – `vždyť` (but look, after all), `přece`
  (surely, as we know), `totiž` (you see; never first), `ovšem`, `sice …, ale`, `prostě`, `no`; how they change tone.

**u32** · school · society and change
- `cs_becoming` – To become: stát se and verbs of change – `stát se` + instrumental (`stát se běžným, stát se
  učitelem`), `změnit se, zlepšit se, zhoršit se, zvýšit se, snížit se, růst`; aspect of change verbs.
- `cs_cim_tim` – The more…, the more: čím…, tím… – `čím dál tím` + comparative (`čím dál víc lidí`), `čím …, tím …`,
  `stále / pořád víc`, `o hodně / o něco` + comparative (by how much).

**u33** · museum · science and technology
- `cs_passive_byt` – It was invented: the passive with být – `být` + passive participle in all tenses (`byl objeven,
  byla vynalezena, budou testovány`), agent in the instrumental (`objeven vědcem`); written style vs reflexive
  passive and active turns.
- `cs_kdyby_present` – If I had a time machine: kdyby – `kdybych, kdybys, kdyby, kdybychom, kdybyste` + l-form, main
  clause in the conditional (`Kdybych měl čas, pomohl bych ti`); unreal present and future; `kdyby` vs `jestli`.

**u34** · shop · money, economy, consumption
- `cs_numerals_cases` – Two thousand crowns, by ten percent: numerals in cases – declined `dvou, dvěma, třech/tří,
  pěti` (`se dvěma kartami, ze tří obchodů`), `procento / procenta / procent`, `o 10 procent`, `tisíc, milion,
  miliarda` + genitive; fractions `polovina, třetina, čtvrtina`.
- `cs_indefinite_pronouns` – Someone, anything, whatever: indefinite words – `ně-` (`někdo, něco, někde, nějaký`),
  `-koli(v)` (`kdokoli, cokoli, jakýkoli, kdykoli`), `lec-/málo-` (`leccos, málokdo`), `všichni/všechno, každý`;
  their declension (`s někým, o něčem`).

**u35** · post · law, rules, rights
- `cs_permission_obligation` – Allowed, forbidden, required – `smět / nesmět`, `mít` + infinitive as duty (`Máte se
  dostavit`), `nechat` + infinitive (`Nechal si opravit auto`, `Nech mě mluvit`), `dovolit / zakázat` + dative +
  infinitive, `je zakázáno / povoleno` + infinitive.
- `cs_conditional_conjunctions` – So that, unless, provided that – purpose `aby` (`Přišel jsem, abych…`), `pokud,
  jestliže` (formal if), `ledaže`, `za předpokladu, že`, `v případě, že`, `pokud ne`, `jen když`.

**u36** · museum · arts and literature
- `cs_jako_by` – As if: jako by – `jako by / jako kdyby` + l-form (`Díval se, jako by mě neznal`), spelled apart;
  vs `jakoby` (seemingly, one word); in descriptions of art and feelings.
- `cs_conditional_past` – I would have: the past conditional – `byl bych přišel / byla bych řekla` (written,
  literary), in speech often the present conditional with context (`To bych si nekoupil`); negation `nebyl bych`.

**u37** · museum · history and memory
- `cs_kdyby_past` – If it had happened: unreal past conditions – `Kdyby to byl věděl, nebyl by tam šel` (formal),
  `Kdyby to věděl, nešel by tam` (speech, time from context); `bývalo` (`bylo by bývalo lepší`).
- `cs_centuries_decades` – In the 19th century, in the 1920s – `v 19. (devatenáctém) století`, `ve dvacátých letech
  (20. století)`, `v letech 1939–1945`, `na přelomu století`, `před naším letopočtem / našeho letopočtu`; reading
  years aloud (`tisíc devět set osmnáct`).

**u38** · hotel · work: meetings, emails, negotiation
- `cs_polite_formal` – Dear Sir or Madam: formal letters and requests – `Vážený pane řediteli / Vážená paní
  Nováková` (vocative of titles), `S pozdravem`, `Dovolte mi…`, `Byl byste tak laskav…`, `Prosím o zaslání…`,
  `V příloze posílám…`; vy-agreement (`Vy jste byl / byla`).
- `cs_at_reported_commands` – Tell him to call: ať and aby – `Řekni mu, ať zavolá` (ať + present), `Šéf chce,
  abychom…`, reported orders `Řekla mi, ať / abych…`; `ať` as a 3rd-person command (`Ať přijde zítra`).

**u39** · station · global issues, climate, migration
- `cs_concessive` – Although, even if – `přestože, ačkoli(v), i když` (real), `i kdyby` (hypothetical), `sice …, ale`,
  `přesto`, `navzdory` + dative, `bez ohledu na` + accusative.
- `cs_time_clauses` – Before, until, as soon as: time clauses – `než` (+ perfective future: `než to skončí`),
  `dokud` (while) and `dokud ne-` (until: `Počkej, dokud nepřijde`), `jakmile, zatímco, sotva, poté co, od té doby, co`.

**u40** · pharmacy · mind and wellbeing
- `cs_verb_valency` – Depend on, get rid of: verbs and their cases – `záviset na` + locative, `starat se o`,
  `soustředit se na`, `zbavit se` + genitive, `vyhýbat se` + dative, `bát se` + genitive, `těšit se na`,
  `zajímat se o`, `myslet na`, `stěžovat si na`.
- `cs_dative_experiencer` – I miss you, I'm doing fine: the dative of experience – `chybíš mi, je mi líto, daří se mi,
  vadí mi, stýská se mi, je mi do pláče, jde mi to`; the person who feels is in the dative, not the subject.

### C1 (u41–u50)
**u41** · cafe · idioms and figurative speech
- `cs_involuntary_se` – It just broke: things that happen to you – dative of the person + reflexive verb
  (`Rozbil se mi telefon, Ztratily se mi klíče, Udělalo se mi zle, Povedlo se mi to, Nechce se mi`).
- `cs_similes` – Healthy as a turnip: fixed similes – `zdravý jako řípa, chudý jako kostelní myš, mlčet jako hrob,
  spát jako dudek, tvrdý jako kámen`; adjective/verb + `jako` + nominative; `jako by` contrast.

**u42** · hotel · register: formal and casual, politeness
- `cs_tykani_vykani` – Ty or vy: tykání and vykání – who offers ty (older to younger, woman to man, senior to
  junior), `Můžeme si tykat?`, `Nebudeme si tykat?`; vy with first name in casual offices; singular agreement
  with vy; returning to vy.
- `cs_obecna_cestina` – Common Czech: how people really talk – `ý → ej` (`dobrej`), `é → ý/í` (`dobrý pivo, mlíko`),
  prothetic `v-` (`vokno, von`), instrumental pl `-ama/-ema` (`s holkama`), `-l` dropped (`řek, moh`), `sem, seš`
  for `jsem, jsi`, 3rd pl `-ou` (`dělaj`); where it is normal (Bohemia, speech) and where not (writing, offices).

**u43** · school · academic language, arguing a point
- `cs_formal_connectors` – However, therefore: formal connectors – `avšak, nicméně, tudíž, tedy, neboť, jelikož,
  poněvadž, čímž, přičemž, kdežto, ba`; their position (`však` and `tedy` second) and commas.
- `cs_nominal_style` – Nominal style: verbal nouns – `-ní/-tí` nouns (`zkoumání, zjištění, přijetí`), verb + noun
  phrases (`provést analýzu, dospět k závěru, mít vliv na`), genitive chains, `z hlediska, v rámci, na základě` + genitive.

**u44** · post · politics and public life
- `cs_active_participles` – The ruling party: participles as adjectives – present `-ící/-oucí` (`hlasující,
  vládnoucí`), past `-vší` (`zvítězivší`, written), long passive (`zvolený`); participle phrases instead of
  `který`-clauses (`strana vládnoucí v zemi`).
- `cs_transgressives` – Old forms: přechodníky – recognising `maje, jsa, vida, řka, nemaje`, fixed phrases
  (`chtě nechtě, takřka, vyjma, nevyjímaje`); legal, literary and ironic use; never produced in speech.

**u45** · cafe · humour, irony, wordplay
- `cs_exclamations` – What a…!: exclamations and emphasis – `To je ale…!`, `Jak je to krásné!`, `Takový…!`,
  `To snad ne!`, `No to je dost!`, `Ten má ale nápady!`; ironic `To se ti povedlo!`, `To bych se divil`.
- `cs_conjecture` – He must have forgotten: guessing – `asi, nejspíš, snad, možná, určitě`, `musel zapomenout`
  (must have), `mohl zapomenout` (might have), future of probability (`To bude tím, že…`, `Bude mu tak padesát`).

**u46** · museum · philosophy and values
- `cs_relative_jenz` – Jenž, jehož, což: formal relatives – `jenž, jež` and their cases (`jehož, jemuž, nějž, o němž`),
  `jehož / jejíž` (whose), `což, čehož, čímž` referring to a whole clause.
- `cs_whatever` – Whatever happens: ať…, ať… – `ať se stane cokoli`, `ať už …, nebo …`, `ať je to jakkoli`,
  `kdokoli, kdekoli, jakkoli` in concessive sentences.

**u47** · museum · journalism and persuasion
- `cs_reportative` – Reportedly: prý, údajně, mít – `prý, údajně, údajný, podle informací`, `mít` + infinitive as
  "is said to" (`Ministr měl přijmout úplatek`), `má se za to, že`; how journalists keep distance.
- `cs_word_order_focus` – New information last: Czech word order – topic first, new information at the end
  (aktuální členění); emphasis by moving to the end or by stress and `právě`, `to` (`Právě starosta to rozhodl`)
  instead of English clefts; clitic order `jsem/bych – se/si – dative – accusative` (`Dal jsem mu ho`).

**u48** · hotel · business and negotiation
- `cs_conditions_without_kdyby` – Without your help…: conditions without kdyby – `Bez vaší pomoci bychom…`,
  `V případě nedodržení…`, `Při splnění podmínek…`, `Jinak…`, `Nebýt` + genitive (`Nebýt tebe, nepodepsali bychom`).
- `cs_mixed_conditionals` – If we had signed then, we'd be rich now – `kdyby` + past reference with present result
  and the other way round, time marked by adverbs (`tehdy, teď, dnes`); `kdyby bylo bývalo`.

**u49** · pharmacy · psychology and human behaviour
- `cs_aspect_nuance` – Who opened the window? Aspect beyond the basics – general-factual imperfective (`Už jsi
  to četl?`, `Kdo otvíral okno?` = result undone), perfective present for typical behaviour (`Vždycky něco
  zapomene`), aspect after negation and in questions about experience.
- `cs_iteratives` – Used to: bývat, chodívat – iterative verbs in -ávat/-ívat (`bývat, chodívat, říkávat,
  mívat`) for habits in the past and present; their tone (storytelling, nostalgia).

**u50** · market · the language itself: dialects, slang, history
- `cs_dialects` – Bohemia, Moravia, Silesia: Czech dialects – Bohemian Common Czech vs Moravian speech (no `v-`,
  `dobré` for `dobrý` in Haná, short vowels in Ostrava), Brno's slang (`šalina` = tram), regional words
  (`brambory / zemáky / erteple`), diminutives; the seven cases by number (1.–7. pád) as Czechs learn them.
- `cs_spelling_history` – Y or i, ů or ú: spelling and its history – hard/soft consonants and `i/y`, the listed
  words (vyjmenovaná slova after b f l m p s v z), `ů` from old `ó` (`kůň – koně`), `ě`, the háček and čárka from the
  medieval reform, loanwords adapted (`džus, víkend, šampon`).

---

## 3. Pitfalls to explain in grammar notes

For English speakers (en notes):
- **Cases change the end of the word**: one noun has up to 14 forms; learn chunks first (`v Praze, do Prahy`),
  then the rule. Prepositions decide the case.
- **Vowel length is meaning**, not stress: `být/byt`, `pás/pas`, `ráda/rada`. Stress is always on the first
  syllable, even on long vowels later in the word.
- **ř** and syllabic `r`/`l` (`krk, vlk, Brno`) – give a sound tip when the word appears.
- **Aspect**: English tense does not tell you which verb to use; ask "process or result?" and use the imperfective
  after `budu`, phase verbs and negative imperatives.
- **Second-position clitics**: `jsem, se, si, mi, ho, bych` go second, not next to their verb (`Včera jsem se ho
  ptal`).
- **Double negation** is correct and required: `Nikdo nic neví.`
- **No progressive and no perfect**: `Právě čtu` = I'm reading; `Bydlím tu tři roky` = I've lived here three years.
- **Gender shows in the past tense** for I and you: `byl jsem / byla jsem`.

For Russian speakers (ru notes):
- **False friends**: `čerstvý` = свежий (not чёрствый), `pozor` = внимание, `vonět` = хорошо пахнуть (воняет =
  `smrdí`), `zapomenout` = забыть, `úžasný` = потрясающий, `rodina` = семья, `život` = жизнь, `ovoce` = фрукты
  (овощи = `zelenina`), `chytrý` = умный, `zakázat` = запретить (заказать = `objednat`), `sklep` = погреб,
  `kapusta` = савойская капуста (капуста = `zelí`), `starost` = забота, `jahody` = клубника, `čas` ok but
  `hodina` = час. Explain each where the word first appears.
- **Numbers 2–4 take the plural**, not the genitive singular: `dva rohlíky` (два рогалика), and `dvě` for f/n.
- **The past tense needs `jsem/jsi`**: `Byl jsem doma`, not just `Byl doma` (that is 3rd person).
- **Present of `být` is used**: `Jsem student` (in Russian the copula is dropped).
- **`mít` for possession**: `Mám bratra` (у меня есть брат); negation keeps the accusative: `Nemám čas`
  (у меня нет времени).
- **`se/si` are separate words that move**, not a suffix -ся; `si` has no Russian match (`dát si kávu`).
- **No vowel reduction and fixed first-syllable stress**: `Praha` is [praha], `dobrý` is stressed on do-.
  `h` in Czech corresponds to Russian `г` (`hora` – гора, `hlava` – голова).
- **Vocative** exists and is obligatory in address: `Petře!`, `paní doktorko`.
- **`na` vs `v` differs**: `na poště` like на почте, but `v Česku`, `na Slovensku`, `na Moravě`, `v Čechách`.

---

## 4. Checklist for chapter writers

- File `app/src/main/assets/course/cs/uN.json`, one unit object with keys in the Spanish order:
  `id, level, place, title, words, grammar, sentences, dialog, reading, sections`. `level` and `place` as in
  `es/uN.json` and section 2 above.
- **Sizes**: count words and sentences in `es/uN.json`; yours are within ±10%. Dialog has the **same** number of
  lines and questions as the Spanish one; reading has the **same** number of lines and questions.
- **Sections**: the same keys in the same order as `sections.json` for this chapter (`uNs1…`); fill each by its
  `about`. **Every word is in exactly one section**; every grammar id is listed in exactly one section (the one
  where it fits best, as in the Spanish chapter).
- **Grammar**: exactly the 2 ids and titles from section 2 (A1 chapters too); each topic has 3+ examples and 6+
  drills (Spanish chapter count is the target); `table` rows of 2–3 cells with Czech forms; notes 2–5 plain
  sentences in en and in ru, adapted to each audience (ru may lean on Russian parallels and warn about false
  friends). Drills: exactly one `___`, 3–4 options, the answer in `opts`, a short `why`.
- **Ids**: ASCII `[a-z0-9_]` from 1.5; never reuse a word listed by an earlier chapter (see 1.11) and never re-teach
  grammar of an earlier chapter. Grammar ids start with `cs_`.
- **Words**: `w` per 1.3, `g` per 1.4, `r`/`k` empty, translations natural, 1–3 variants, first = main.
- **Sentences**: only words of this and earlier chapters plus grammar taught so far (at most one new word);
  lengths by level (A1 3–9, A2 5–10, B1 6–14, B2 8–18, C1 8–22 words); `alt` holds the other gender, ty/vy and
  -u/-i forms where relevant, and natural word-order variants.
- **Dialog**: `who` is `pet` or `local`; pet avoids 1st-person gendered forms; one address form per dialog (1.6);
  names and places from 1.9; a scene of its own, not a copy of the Spanish plot with Czech names.
- **Reading**: `who: "text"`, Czech quotes „…“, a small story with its own characters.
- **Russian**: natural native Russian, en dash «–», never «—». English: natural, not word-for-word.
- **No** brand names, real companies, or famous living people. Standard Czech; obecná only from u42 and marked.
- Run `python tools/check_course.py cs --unit uN` (with `PYTHONIOENCODING=utf-8`) and fix every error.
