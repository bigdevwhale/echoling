# Polish course (pl) – teaching plan

Course code `pl`, TTS `pl-PL`, `spaces: true`, bases `en` and `ru`. Standard Polish (the norm of current dictionaries),
neutral, the way educated people in Warsaw or Kraków speak and write today.

Every chapter writer reads three things: this plan, `docs/COURSE_FORMAT.md`, and the Spanish chapter with the same number
(`app/src/main/assets/course/es/uN.json`). The Spanish chapter gives the **size, shape, sections, scenes and vocabulary
field**; this plan gives the **Polish grammar, spelling and conventions**. Spanish grammar topics are never translated:
the Polish topics below replace them. Check your file with `python tools/check_course.py pl --unit uN`.

---

## 1. Conventions

### 1.1 Script and spelling
- Latin alphabet with Polish letters: ą ć ę ł ń ó ś ź ż (and capitals Ą Ć Ę Ł Ń Ó Ś Ź Ż). Always write them; never
  "dziekuje" for "dziękuję" in any `s`, `w`, `alt`, example or drill.
- Spelling follows the current norm (PWN dictionaries): ó/u, rz/ż, ch/h as in the dictionary; "nie" is written apart
  from verbs (nie lubię) and together with adjectives and adverbs in their basic use (niedobry, niedaleko);
  "nie ma" is two words.
- Capital letters: names of people, towns, countries, regions, rivers, mountains (Wisła, Tatry, Mazury), nationality
  nouns (Polak, Polka, Hiszpan), holidays (Boże Narodzenie, Wigilia, Wielkanoc, Sylwester).
  Lowercase: days and months (poniedziałek, maj), adjectives of nationality and languages (polski, po polsku),
  inhabitants of towns (krakowianin, warszawianka), "pan / pani / państwo" inside dialogs and sentences.
- Courtesy capitals (Pan, Pani, Państwo, Ty, Ciebie) only in letters, e-mails and messages written to the person
  (from u38 on, and in any reading text that quotes a letter).
- Numbers: in A1–A2 sentences write numbers that matter for grammar as words ("dwa złote", "pięć złotych",
  "o ósmej"); digits are fine for years, phone numbers, prices in reading texts and from B1 on. Decimal comma:
  "2,50". Currency: złoty / grosz, written out in sentences (no "zł" in sentences and dialogs). Time with a colon:
  "8:30". Dates: "3 maja" or "trzeciego maja". No abbreviations (ul., np., itd., godz.) in sentences and dialogs.
- Stress is not marked anywhere (it is regular: the second-to-last syllable).

### 1.2 Romanization
Polish uses the Latin script: `"r": ""` for every word, sentence, dialog and reading line. `"k": ""`, `"tok": []`.

### 1.3 What goes into "w"
- **Nouns**: nominative singular, no article (Polish has none), e.g. `"w": "chleb"`, `"g": "m"`. Plural-only nouns in
  the nominative plural: `"drzwi"`, `"spodnie"`, `"okulary"`, `"urodziny"`, `"wakacje"`, `"pieniądze"`, `"rodzice"`,
  `"Niemcy"`, `"Włochy"` with `"g": "pl"`.
- **People with a male and a female form** (Spanish "el vecino / la vecina"): follow the Spanish chapter. Where it
  has two entries, make two entries (`"sąsiad"` m and `"sąsiadka"` f); where it has one combined entry
  ("el payaso, la payasa"), write `"w": "błazen, błaznica"`-style pairs in one entry, masculine first, `"g": "m"`.
  Feminine forms: the normal ones (nauczycielka, lekarka, studentka, kelnerka, sprzedawczyni, aktorka); for titles
  that have no settled feminine (minister, profesor, dyrektor, prezes) teach "pani minister" etc. as phrases.
- **Adjectives**: masculine nominative singular only (`"duży"`, `"tani"`, `"polski"`), as Spanish gives "alto".
  The agreement is taught in grammar.
- **Pronoun and determiner sets**: one entry with the forms by gender, like Spanish "este, esta":
  `"ten, ta, to"`, `"mój, moja, moje"`, `"jeden, jedna, jedno"`, `"dwa, dwie"`, `"który, która, które"`.
- **Verbs**: the dictionary form is the **infinitive** (czytać, mówić, iść). Reflexive verbs keep "się":
  `"nazywać się"`, `"uczyć się"`. One entry = one aspect: the imperfective and the perfective of a pair are **two
  separate words** (kupować, kupić), each with its own id. List the form(s) your chapter's sentences really use. In
  A1–A2 chapters before u16, list whichever infinitive the sentences need (often perfective after modals: "chcę
  kupić", "muszę zapłacić" is normal Polish). From u16 on, when a chapter introduces a new verb whose pair is
  useful, list both members next to each other in the same section.
- **Governing preposition**: may be added in parentheses when it is the point of the word, like Spanish
  "estar de acuerdo (con)": `"czekać (na)"`, `"tęsknić (za)"`. Prepositions only: no case labels and no
  placeholders like "czymś / kogoś" in `w` (cases are explained in grammar notes).
- **Set phrases** (from B2 on, and polite formulas at every level): the whole phrase as said:
  `"dzień dobry"`, `"na razie"`, `"mieć rację"`, `"nie ma za co"`, `"wyjść na prostą"`.
- **Countries and towns** may be words where the Spanish chapter has them (Polska, Hiszpania, Anglia, Kraków).

### 1.4 "g" values
`"m"` for every masculine noun (personal, animate and inanimate alike, including mężczyzna, kolega, tata, poeta),
`"f"`, `"n"` (including -um nouns: muzeum, centrum, and verbal nouns: czytanie), `"pl"` for plural-only nouns.
Phrases with a head noun take the head's gender ("dworzec kolejowy" m). `""` for everything else (verbs, adjectives,
adverbs, pronouns, numerals, phrases without a head noun).

### 1.5 Word ids
`[a-z0-9_]`, ASCII only, built from `w`:
lowercase; ą→a, ć→c, ę→e, ł→l, ń→n, ó→o, ś→s, ź→z, ż→z; spaces → `_`; drop punctuation and anything in parentheses;
for sets like "ten, ta, to" use only the first form; long phrases: the first 3–4 meaningful words. No articles exist,
so nothing to include or drop.

| w | id |
|---|---|
| dzień dobry | `dzien_dobry` |
| dziękuję | `dziekuje` |
| żółty | `zolty` |
| książka | `ksiazka` |
| nazywać się | `nazywac_sie` |
| mój, moja, moje | `moj` |
| czekać (na) | `czekac` |
| przyjść | `przyjsc` |
| Niemcy | `niemcy` |
| mieć rację | `miec_racje` |

Homonyms: the most basic meaning gets the bare id, any other meaning adds `_` + one English word:
`pokoj` (room) / `pokoj_peace`; `jezyk` (language) / `jezyk_tongue`; `zamek` (castle) / `zamek_lock`;
`zostac` (stay) / `zostac_become`; `lodz` (boat) – the city Łódź as a word would be `lodz_city`.
Same rule when stripping diacritics makes two different words collide (laska / łaska → `laska`, `laska_grace`).
Ids are unique across the **whole** course: the Polish word list follows the Spanish chapter concept by concept, so
the Spanish course's uniqueness carries over; do not add basic everyday words (jestem, mieć, dom, dobry…) to a later
chapter just because a sentence needs them – they belong to the early chapter that teaches them.

### 1.6 Form of address
- **Default: informal "ty"** between friends, family, children, classmates, young people of the same age, colleagues
  who are on first-name terms, and in most single sentences (like Spanish tú).
- **Formal "pan / pani / państwo" + verb in the 3rd person** ("Czy pan jest z Krakowa?", "Co pani poleca?",
  "Czy państwo mają rezerwację?") with strangers, in every service situation (café, bakery, shop, market stall, post
  office, station, hotel, pharmacy, doctor, offices), with older people, teachers, bosses, in interviews, meetings and
  official letters. In Polish this is much more pervasive than Spanish usted: a shop assistant never says "ty" to
  an adult customer. In dialogs where the `local` serves the `pet`, both use pan / pani.
- Plural "wy" is only for two or more people you address as ty; never "wy" as a polite singular.
- Calling someone: "Proszę pana!" / "Proszę pani!"; from u10 the vocative of first names (Kasiu!, Tomku!) and
  "panie Marku", "pani Ewo".
- Translations: ty → en "you", ru «ты»; pan / pani / państwo (and wy) → en "you", ru «вы». In ru translations of
  pan/pani do not write «господин»; use «вы» or the name.
- **The pet's gender**: as in the Spanish course, the pet speaks of itself in the **masculine** (byłem, zmęczony,
  chciałbym). Every sentence where "I" or "you (sg)" has a gendered form gets the other gender in `alt`
  ("Jestem zmęczony." alt "Jestem zmęczona."; "Byłeś tam?" alt "Byłaś tam?"); the same for pan ↔ pani in
  formal questions ("Czy pan…?" alt "Czy pani…?").

### 1.7 Punctuation and quotes
- Quotes: „…” (low opening, high closing); a quote inside a quote: «…». Reading lines with speech follow the Spanish
  pattern: `Kasia: „Cześć! Jak się masz?”` – no dialog dashes.
- A comma always goes before subordinate conjunctions and relative words: że, żeby, bo, ponieważ, gdy, kiedy (in a
  clause), jeśli, który, gdzie, czy (in indirect questions), and before "ale", "a", "lecz", "więc" between clauses.
  No comma before "i", "oraz", "albo", "lub" joining simple parts.
- Questions end with "?" only (no Spanish ¿¡). Yes/no questions start with "czy" in writing ("Czy masz czas?");
  spoken dialogs may drop it from A2 on ("Masz czas?").
- Ellipsis "…" (one character). Dash with spaces " – " (en dash). Exclamation marks are normal after greetings and
  vocatives ("Cześć, Kasiu!").

### 1.8 People and places
First names (diminutive in brackets is how friends say it; vocative after the slash – use it in direct address
from u10 on):

| Female | Male |
|---|---|
| Anna (Ania) / Aniu | Piotr / Piotrze |
| Katarzyna (Kasia) / Kasiu | Tomasz (Tomek) / Tomku |
| Magdalena (Magda) / Magdo | Paweł / Pawle |
| Ewa / Ewo | Marek / Marku |
| Agnieszka / Agnieszko | Jakub (Kuba) / Kubo |
| Marta / Marto | Michał / Michale |
| Aleksandra (Ola) / Olu | Krzysztof / Krzysztofie |
| Barbara (Basia) / Basiu | Adam / Adamie |
| Zofia (Zosia) / Zosiu | Bartosz (Bartek) / Bartku |
| Monika / Moniko | Wojciech (Wojtek) / Wojtku |
| Joanna (Asia) / Asiu | Łukasz / Łukaszu |
| Karolina / Karolino | Jan (Janek) / Janku |
| Natalia / Natalio | Andrzej / Andrzeju |
| Urszula (Ula) / Ulu | Grzegorz / Grzegorzu |
| Dorota / Doroto | Stanisław (Staszek) / Staszku |
| Julia / Julio | Kamil / Kamilu |
| Hanna (Hania) / Haniu | Jacek / Jacku |
| Małgorzata (Gosia) / Gosiu | Szymon / Szymonie |
| Weronika / Weroniko | Antoni (Antek) / Antku |
| Jadwiga (older) / Jadwigo | Józef (older) / Józefie |

Surnames: Nowak, Kowalski / Kowalska, Wiśniewski / Wiśniewska, Wójcik, Kamiński / Kamińska, Zieliński / Zielińska,
Mazur, Krawczyk, Pawlak, Dąbrowski / Dąbrowska (the -ski surnames agree: pani Kowalska, państwo Kowalscy).
Never combine names into a famous living person (no Andrzej Duda, Robert Lewandowski, Iga Świątek, Olga Tokarczuk,
Kamil Stoch, Lech Wałęsa…). Long-dead historical figures (Kopernik, Maria Skłodowska-Curie, Chopin, Mickiewicz) may
appear in u33, u36, u37 and u50 only as history.

Places (with "where" and "where to" – writers need both):

| Place | Gdzie? (where) | Dokąd? (where to) |
|---|---|---|
| Warszawa | w Warszawie | do Warszawy |
| Kraków | w Krakowie | do Krakowa |
| Gdańsk | w Gdańsku | do Gdańska |
| Wrocław | we Wrocławiu | do Wrocławia |
| Poznań | w Poznaniu | do Poznania |
| Łódź | w Łodzi | do Łodzi |
| Lublin | w Lublinie | do Lublina |
| Toruń | w Toruniu | do Torunia |
| Szczecin | w Szczecinie | do Szczecina |
| Białystok | w Białymstoku | do Białegostoku |
| Katowice (pl) | w Katowicach | do Katowic |
| Zakopane (n, adj.) | w Zakopanem | do Zakopanego |
| Sopot | w Sopocie | do Sopotu |
| Rzeszów | w Rzeszowie | do Rzeszowa |
| Olsztyn | w Olsztynie | do Olsztyna |
| Kazimierz Dolny | w Kazimierzu Dolnym | do Kazimierza Dolnego |
| Mazury (pl, lakes) | na Mazurach | na Mazury |
| Tatry (pl, mountains) | w Tatrach | w Tatry |
| Hel (peninsula) | na Helu | na Hel |
| Bałtyk / morze | nad Bałtykiem, nad morzem | nad Bałtyk, nad morze |

Town scenery: Stare Miasto, rynek, dworzec, przystanek, osiedle, działka, bar mleczny, kiosk, Wisła (nad Wisłą).
Food and culture to replace Spanish items: pierogi, żurek, barszcz, bigos, gołąbki, kotlet schabowy, placki
ziemniaczane, pączek, sernik, makowiec, kiełbasa, ogórki kiszone, oscypek, kompot; Wigilia (opłatek, twelve dishes,
karp), Wielkanoc (święconka, pisanki, śmigus-dyngus), Tłusty Czwartek, Andrzejki, imieniny, Wszystkich Świętych
(znicze), Sylwester, matura, studniówka. No brand names (no shops, banks, beers, chocolate makers, apps, cars).
Keep the Spanish scene's function (ordering, a recipe, a festival) and make it Polish.

### 1.9 What Spanish has that Polish does not – and what Polish adds
- **Articles** (el, la, un, una): none. Drop Spanish article words ("un", "el") from the word list; use "ten, ta, to"
  or "jakiś" only when the meaning needs "this / some". Replace those slots with words the Polish grammar needs.
- **ser / estar / hay**: one verb być. "Hay" = "jest / są", "no hay" = "nie ma" + genitive.
- **Gender**: three genders in the singular (m, f, n), and in the plural a split into virile (groups with a man:
  oni, byli, ci studenci) and non-virile (one, były, te książki). Taught gradually (u2, u4, u17, u23, u44).
- **Subjunctive**: Polish uses żeby + past form (wishes, purpose, doubt), the conditional (-bym, gdyby), or the
  plain indicative. Spanish subjunctive chapters map to żeby / conditional / gdyby topics below.
- **Preterite / imperfect / perfect tenses**: Polish has one past tense; the difference is carried by **aspect**
  (robiłem / zrobiłem). Pluperfect, perfect and future perfect become past or perfective future + time words
  (już, jeszcze nie, wcześniej, zanim).
- **Progressive (estar + gerund)**: plain present of an imperfective verb (Teraz czytam).
- **Impersonal se / passive**: się-forms (mówi się), -no/-to forms (zrobiono), zostać + participle.
- **Object clitics lo, la, le**: go, ją, mu, jej…; Spanish "se" (reflexive) mostly → się / siebie.
- **por / para**: prepositions with cases (dla, za, przez, o, na, żeby).
- **Voseo, leísmo**: replaced by regional Polish and norm-versus-usage topics (u50).
- **Polish adds**: seven cases (nominative, genitive, dative, accusative, instrumental, locative, vocative) with
  noun, adjective and pronoun endings; aspect pairs; verbs of motion (iść / chodzić, jechać / jeździć) and their
  prefixes; numeral agreement (dwa złote / pięć złotych, dwaj / dwóch); pan / pani address; the vocative;
  diminutives; particles (przecież, chyba, -że, no); się and siebie; the mobile conditional "by"; free word order
  with second-position clitics.

### 1.10 What may appear before it is taught (timeline)
Sentences use only grammar taught so far, plus these memorised chunks:

| Thing | Productive from | Allowed earlier as fixed chunks |
|---|---|---|
| Nominative sg | u1 | – |
| Accusative sg (nouns) | u3 | u2: mam brata, mam siostrę, mam psa, mam kota |
| Nominative plural (non-virile) | u3 | – |
| Genitive sg | u5 | u1: z Polski, z Hiszpanii; u2: nie mam brata / siostry |
| Locative sg | u5 | u1–u4: w domu, w Krakowie, w kawiarni |
| Accusative of adjectives | u9 | – |
| Vocative | u10 | proszę pana, proszę pani (genitive chunk) |
| Accusative pronouns | u11 | u7–u10: lubię cię, kocham cię |
| Genitive plural | u12 | u4: pięć złotych, kilo jabłek after numbers |
| Instrumental sg | u17 | u3: kawa z mlekiem, herbata z cytryną; u6: pociągiem, autobusem; u8: interesuję się muzyką |
| Dative sg | u20 | u8: podoba mi się; u9: jest mi zimno / ciepło; u13: co ci jest? |
| Virile plural (nouns, adjectives) | u23 | ludzie, rodzice, państwo; u17: byli, pracowali |
| Instrumental / dative plural | u24 | z dziećmi, z przyjaciółmi |
| Locative plural | u26 | place names: w Tatrach, na Mazurach, w Katowicach, w górach (u14) |
| Future with będę | u14 | jutro jestem… (present for near plans) |
| Past tense | u16 | – (no past before u16; use present and "teraz") |
| Perfective future | u20 | perfective infinitives after modals from u1 (chcę kupić) |
| Imperative | u12 | przepraszam, proszę, poczekaj!, chodź!, zobacz! as words |
| Conditional | u24 | chciałbym / chciałabym, chciałby pan / pani (u3 on) |
| żeby clauses | u22 | – |
| Predicate noun "Jestem studentem" | u17 | before u17 say "To jest lekarz", "Jestem z…" or use adjectives |

---

## 2. Grammar plan (u1–u50)

Format: **unit · place · theme** – Spanish reference sizes (W words, S sentences, D dialog lines, R reading lines,
sections). Then the two topics: `id` – English title – what exactly it covers. Attach each topic to the section of
the chapter where it fits best (`sections[].grammar`), usually the section the Spanish chapter attaches its topic to.

### A1 (u1–u10)

**u1 · cafe · greetings, names, polite words** – es W64 S30 D9 R10, 4 sections
- `pl_byc_present` – To be: być – jestem, jesteś, jest, jesteśmy, jesteście, są; pronouns ja, ty, on, ona, ono, my,
  wy, oni, one, usually dropped; "nie" before the verb; yes/no questions with "czy"; "Jestem Ania", "Jestem z Polski".
- `pl_nazywac_sie_pan_pani` – What's your name? nazywać się, ty and pan / pani – nazywam się / mam na imię; Jak się
  nazywasz? vs Jak się pan / pani nazywa? (3rd person verb for formal "you"); Skąd jesteś / Skąd pan jest?;
  mówić po polsku / po angielsku as a chunk.

**u2 · home · people and family, "this is…"** – es W70 S30 D8 R9, 4 sections
- `pl_noun_gender` – He, she or it: noun gender – masculine (consonant), feminine (-a), neuter (-o, -e, -ę, -um);
  exceptions mężczyzna, tata, kolega (m), noc, rzecz (f); "To jest…"; ten / ta / to; mój / moja / moje,
  twój, nasz, wasz; invariant jego, jej, ich.
- `pl_miec_present` – To have: mieć – mam, masz, ma, mamy, macie, mają; "Mam brata / siostrę" as chunks; age:
  Ile masz lat? Mam dwadzieścia lat (age with mieć, not być); "nie mam brata / siostry" as a chunk.

**u3 · bakery · food and drink, ordering** – es W71 S30 D8 R9, 4 sections
- `pl_accusative_sg` – Poproszę kawę: the accusative – the direct object after poproszę, biorę, jem, piję, chcę,
  mam: feminine -a → -ę (kawa → kawę), masculine inanimate and neuter unchanged (chleb, ciastko), masculine animate
  -a (psa); -ę/-esz verbs jeść, pić, chcieć, brać shown in a table.
- `pl_plural_nominative` – Bułki, jabłka: plural of things – non-virile nominative plural: hard m/f -y / -i
  (rogaliki, bułki, pączki, herbaty), soft stems -e (owoce, kawiarnie), neuter -a (ciastka, jajka); "to są"; adjectives -e in the plural (świeże bułki).

**u4 · market · numbers 1–20, prices, buying** – es W69 S30 D9 R9, 4 sections
- `pl_numbers_1_20` – Numbers 1–20 and "how much" – jeden / jedna / jedno, dwa / dwie, trzy…dwadzieścia; Ile
  kosztuje? / Ile kosztują?; noun after numbers: 1 złoty, 2–4 złote, 5–20 złotych; jabłko, dwa jabłka, pięć jabłek
  as patterns (the full genitive plural comes in u12); grosz / grosze / groszy.
- `pl_adjective_agreement` – Tani, tania, tanie: adjectives agree – nominative singular -y / -i (m), -a (f), -e (n),
  plural non-virile -e; adjective normally before the noun (świeży chleb, tania kawa, drogie truskawki); jaki,
  jaka, jakie?; adjective after "jest / są" (Pomidory są tanie).

**u5 · post · in town, where is…, places** – es W78 S30 D8 R10, 4 sections
- `pl_locative_sg` – Where? w banku, na poczcie: the locative – w / na + locative; -e with consonant changes
  (sklep → w sklepie, poczta → na poczcie, miasto → w mieście, apteka → w aptece), -u after k, g, ch and soft stems
  (w banku, w hotelu), soft feminine -i (w kawiarni); places that take "na" (poczta, dworzec, rynek, ulica, plac,
  przystanek); adjective -ym / -ej.
- `pl_jest_nie_ma` – Jest / nie ma: there is, there isn't – "Tu jest bank" vs "Tu nie ma banku": nie ma + genitive;
  genitive singular m -a / -u, f -y / -i, n -a; negated verbs take the genitive (Nie widzę poczty); position words
  + genitive: obok, blisko, koło, naprzeciwko, niedaleko (obok apteki).

**u6 · station · travel and transport, tickets** – es W74 S30 D9 R9, 4 sections
- `pl_present_conjugation` – Three present patterns – -am / -asz (czekać, pytać, mieszkać), -ę / -isz / -ysz
  (mówić, robić, kupić→ kupię, słyszeć), -ę / -esz (pisać → piszę, jechać → jadę, jedziesz); -ować → -uję
  (kupować, podróżować); a full table for each pattern.
- `pl_isc_jechac` – On foot or by car: iść and jechać – iść (idę) on foot vs jechać (jadę) by vehicle, both "now /
  one trip"; dokąd? do + genitive (do Krakowa, do domu), na + accusative (na dworzec, na peron); czym? pociągiem,
  autobusem, tramwajem as chunks.

**u7 · school · days, time, daily routine** – es W65 S30 D8 R9, 4 sections
- `pl_telling_time` – What time is it? – Która (jest) godzina? feminine ordinals pierwsza…dwunasta; O której? o
  ósmej; wpół do dziewiątej, kwadrans po, za pięć; official time "czternasta trzydzieści"; days: w poniedziałek,
  we wtorek, w środę; rano, po południu, wieczorem.
- `pl_reflexive_sie` – Myję się: verbs with się and how often – budzić się, myć się, ubierać się, uczyć się, kłaść
  się (kładę się); się never first and usually right after the first stressed word; zawsze, często, czasem, rzadko,
  nigdy + double negation: nigdy nie…, nic nie…, nikt nie….

**u8 · park · likes, hobbies, free time** – es W78 S30 D8 R9, 4 sections
- `pl_lubic` – Lubię pływać: liking – lubić + accusative (Lubię kawę) or + infinitive (Lubię czytać); nie lubię +
  genitive (Nie lubię kawy); kochać, uwielbiać (+ acc), nienawidzić (+ gen); "podoba mi się" as a chunk;
  dlaczego? – bo… / ponieważ….
- `pl_grac_w_na` – Grać w piłkę, grać na gitarze – grać w + accusative for games and sports (w tenisa, w szachy,
  w karty), grać na + locative for instruments (na gitarze, na pianinie); chodzić do kina / na koncert as chunks;
  interesować się muzyką as a chunk.

**u9 · shop · clothes, colours, weather** – es W84 S30 D8 R10, 4 sections
- `pl_accusative_adjectives` – Noszę czarną kurtkę: adjectives in the accusative – feminine -ą (czerwoną sukienkę),
  masculine inanimate = nominative (czarny płaszcz), masculine animate -ego (białego kota), neuter -e; non-virile
  plural = nominative (nowe buty); colours as adjectives; Jaki kolor?; nosić, mieć na sobie.
- `pl_weather` – Pada deszcz, jest zimno: weather – pada deszcz / śnieg, świeci słońce, wieje wiatr, jest pochmurno;
  jest + adverb in -o (zimno, ciepło, gorąco, ładnie) vs adjective (zimny dzień); "jest mi zimno" as a chunk;
  Ile jest stopni? Jaka jest pogoda?

**u10 · hotel · at the hotel, requests, help** – es W67 S30 D9 R10, 4 sections
- `pl_moc_czy` – Czy mogę…? Czy może pan…?: can and polite questions – móc (mogę, możesz, może, możemy, możecie,
  mogą) + infinitive; Czy mogę prosić o + accusative (o klucz, o ręcznik); "Proszę klucz"; chciałbym /
  chciałabym + noun or infinitive as a polite chunk.
- `pl_vocative` – Pani Ewo! Tomku!: calling someone (the vocative) – first names (Aniu, Kasiu, Ewo, Tomku, Piotrze,
  Marku), pan → panie, pani → pani (panie Marku, pani Ewo); "Proszę pana / pani!" to get attention; soft
  names take -u (Zosiu, Haniu, Olu), hard ones -o (Ewo, Marto, Julio).

### A2 (u11–u20)

**u11 · shop · shopping and clothes** – es W53 S36 D10 R10, 4 sections
- `pl_numbers_to_1000` – Twenty to a thousand: prices – dwadzieścia…dziewięćdziesiąt, sto, dwieście, trzysta,
  czterysta, pięćset…, tysiąc; compound numbers; agreement goes by the last word: 22 złote but 25 złotych, 12–14
  złotych; sizes (rozmiar trzydzieści osiem); Ile to kosztuje?
- `pl_object_pronouns` – Biorę ją: him, her, it, them – accusative pronouns mnie, cię / ciebie, go / jego, ją, nas,
  was, je (non-virile), ich (virile); short forms normally, long forms for emphasis and at the start; after
  prepositions n-forms: na niego, dla niej, bez nich.

**u12 · market · cooking and recipes** – es W65 S36 D9 R11, 4 sections
- `pl_imperative` – Pokrój cebulę: the imperative – ty-form from the present stem (czytaj, pisz, rób, gotuj, krój,
  dodaj, wymieszaj), wy-form -cie, my-form -my (gotujmy); irregular weź, jedz, daj, bądź; recipes also use the
  infinitive ("Pokroić cebulę") and the "proszę + infinitive" form; recipe instructions are usually perfective
  (dodaj, pokrój) – learned as words here, explained in u16 and u26.
- `pl_genitive_plural` – Kilo pomidorów, sześć jajek: the genitive plural – after quantities and 5+: masculine -ów
  (pomidorów, ziemniaków), soft masculine -i / -y (talerzy, nauczycieli), feminine and neuter zero ending,
  often with -e- inserted (jajko → jajek, marchewka → marchewek, bułka → bułek, łyżka → łyżek), soft feminine -i
  (kości); dużo, mało, kilka, ile + genitive plural; mass nouns in genitive singular (trochę mąki, litr mleka).

**u13 · pharmacy · body and health, at the doctor** – es W77 S36 D10 R10, 4 sections
- `pl_boli_mnie` – Boli mnie głowa: saying what hurts – boleć (boli / bolą) + accusative of the person (Boli mnie
  głowa, Bolą mnie plecy, Co pana boli?); mieć gorączkę / katar / kaszel; czuć się + adverb (czuję się źle);
  Co ci dolega? / Co panu dolega?
- `pl_musiec_trzeba` – Must: musieć, trzeba, można, nie wolno – musieć + infinitive (muszę, musisz…); impersonal
  trzeba, można, nie można, nie wolno + infinitive; "nie musisz" (you don't have to) vs "nie wolno" (you mustn't).

**u14 · station · holidays and travel plans** – es W71 S36 D9 R10, 4 sections
- `pl_future_bede` – Będę zwiedzać: the future with będę – być in the future (będę, będziesz, będzie, będziemy,
  będziecie, będą); będę + imperfective infinitive or + -ł form (będę zwiedzać = będę zwiedzał / zwiedzała), both
  correct; jutro, za tydzień, w przyszłym roku; mieć zamiar / planować + infinitive.
- `pl_where_to` – Do Włoch, nad morze, w góry: where to and where – dokąd? vs gdzie?: do + genitive (do Gdańska,
  do Włoch) ↔ w + locative (w Gdańsku, we Włoszech); na + accusative (na Mazury, na plażę, na wakacje) ↔ na +
  locative; nad + accusative (nad morze, nad jezioro) ↔ nad + instrumental (nad morzem); w góry ↔ w górach.

**u15 · post · my town, directions, services** – es W62 S36 D9 R10, 4 sections
- `pl_comparatives` – Bliżej, taniej, lepszy: comparing – adjective comparatives -szy / -ejszy (tańszy, ładniejszy,
  cichszy), bardziej + long adjectives; irregular lepszy, gorszy, większy, mniejszy; adverbs -ej (szybciej, bliżej,
  dalej, lepiej, gorzej); niż + nominative or od + genitive (tańszy niż / od…).
- `pl_prosze_infinitive` – Proszę skręcić w prawo: polite instructions – proszę + infinitive for formal directions
  and office instructions (Proszę iść prosto, Proszę wypełnić formularz); w lewo / w prawo (direction) vs na lewo /
  po lewej stronie (position); Jak dojść do + genitive?; przez + accusative (przez most, przez ulicę).

**u16 · home · last weekend, telling what happened** – es W52 S36 D9 R11, 4 sections
- `pl_past_tense_sg` – Byłem, byłam: the past tense (singular) – infinitive stem + ł + gender + person ending:
  byłem / byłam, byłeś / byłaś, był / była / było; -eć verbs with e → a (miałem, miał, chciała);
  irregular jeść → jadłem / jadłam, iść → szedłem / szłam, móc → mogłem, wziąć → wziąłem / wzięłam; no pronoun
  needed.
- `pl_aspect_intro` – Robiłam or zrobiłam?: aspect in the past – imperfective = activity, process, repetition
  (Wczoraj czytałam); perfective = one finished result (Przeczytałam książkę); pairs by prefix (robić / zrobić,
  pisać / napisać), by suffix (kupować / kupić, otwierać / otworzyć), by a different word (brać / wziąć, mówić /
  powiedzieć, oglądać / obejrzeć); "Co robiłeś?" vs "Co zrobiłeś?".

**u17 · school · jobs and work** – es W72 S36 D9 R10, 4 sections
- `pl_instrumental_sg` – Jestem lekarzem: the instrumental – być + noun in the instrumental for jobs, nationality,
  roles (Jestem nauczycielką, On jest dobrym kucharzem) but "To jest lekarz" stays nominative; endings m / n -em,
  f -ą, adjectives -ym / -ą; z + instrumental (pracuję z kolegą); pracować jako + nominative; interesować się +
  instrumental.
- `pl_past_tense_pl` – Byliśmy, pracowały: the past in the plural – virile -li (byli, pracowali, mieli, jedli,
  szli) for groups with at least one man vs non-virile -ły (były, pracowały, miały); person endings -śmy / -ście
  (byliśmy, pracowałyście); kiedyś, dawniej + imperfective for "used to" (Kiedyś pracowaliśmy w soboty).

**u18 · park · weather and seasons, nature** – es W61 S36 D9 R10, 4 sections
- `pl_superlatives` – Najwyższa góra: superlatives – naj- + comparative (najwyższy, najzimniejszy, najładniejszy,
  najlepszy, najgorszy), adverbs (najczęściej, najlepiej); w + locative / z + genitive (najwyższa góra w Polsce,
  najcieplejszy ze wszystkich miesięcy).
- `pl_months_dates` – W maju, pierwszego maja: months and dates – the twelve months, w + locative (w styczniu,
  w lipcu, w grudniu); dates = ordinal + month in the genitive (pierwszego maja, trzeciego listopada); Którego dziś
  jest?; seasons: wiosną, latem, jesienią, zimą (instrumental) or na wiosnę, w lecie, w zimie; w 2025 roku as a
  pattern.

**u19 · park · sport and hobbies** – es W68 S36 D9 R11, 4 sections
- `pl_chodzic_jezdzic` – Chodzę or idę?: habitual and one-way motion – iść / chodzić, jechać / jeździć, biec /
  biegać, płynąć / pływać, lecieć / latać: now or one direction vs regularly, in general, there and back
  (Idę na basen vs Chodzę na basen co tydzień); jeździć na rowerze / na nartach (na + locative).
- `pl_time_expressions` – Od dwóch lat, raz w tygodniu: how long and how often – od + genitive (od dwóch lat, od
  poniedziałku) with the present for what still goes on (Gram w tenisa od pięciu lat – no perfect tense);
  przez + accusative (przez godzinę), co + accusative (co tydzień, co miesiąc, co sobotę) but the fixed "co roku"; raz / dwa razy w tygodniu; … temu (dwa lata temu); jak długo? od kiedy?

**u20 · hotel · plans, invitations, the future** – es W70 S37 D9 R10, 4 sections
- `pl_perfective_future` – Zadzwonię jutro: the future of perfective verbs – the present forms of a perfective verb
  mean the future (zrobię, kupię, zadzwonię, przyjdę, pójdę); one finished result (Zadzwonię jutro) vs process or
  repetition with będę (Będę dzwonić codziennie); perfectives never mean "now".
- `pl_dative_sg` – Kupię mamie kwiaty: the dative – komu?; giving and helping: dać / dawać, kupić, pożyczyć,
  pomagać, dziękować + dative; endings m -owi (a few short ones in -u: bratu, panu, ojcu, psu, kotu), f -e / -i / -y like the locative (mamie,
  Kasi), n -u; pronouns mi / mnie, ci / tobie, mu / jemu, jej, nam, wam, im; Masz ochotę na + accusative? as an
  invitation chunk.

### B1 (u21–u30)

**u21 · home · life experiences and memories** – es W114 S40 D12 R11, 5 sections
- `pl_motion_prefixes` – Przyjechać, wyjechać, przeprowadzić się: prefixes of movement – przy- (arrive), wy- (go
  out / leave), w- / wej- (go in), z- / zej- (go down, get off), prze- (cross, move through; przeprowadzić się =
  move house), do- (reach), od- (go away), po- (set off), ob- (go round); pairs przychodzić / przyjść, wyjeżdżać /
  wyjechać; with prepositions: wyjść z, wejść do, dojść do, zejść z.
- `pl_swoj_siebie` – Swój and siebie: one's own and oneself – swój when the owner is the subject (Odwiedził swoją
  babcię = his own; jego babcię = someone else's); never swój in the subject; siebie / sobie / sobą, the long forms
  of się; "ze sobą", "o sobie", "dla siebie".

**u22 · cafe · feelings and relationships** – es W121 S40 D12 R11, 5 sections
- `pl_zeby_wishes` – Chcę, żebyś przyszedł: żeby after wishes – chcieć, woleć, prosić, marzyć + żeby + past form
  with person endings fused (żebym, żebyś, żeby, żebyśmy, żebyście: Chcę, żebyś został); same subject → infinitive
  (Chcę zostać); this is where Spanish uses the subjunctive.
- `pl_feelings_government` – Cieszę się z…, boję się…: feelings and their cases – cieszyć się z + genitive / na +
  accusative (future), martwić się o + accusative, bać się + genitive, tęsknić za + instrumental, złościć się na +
  accusative, zakochać się w + locative, wstydzić się + genitive, przepraszać za + accusative; reciprocal "się" /
  "ze sobą" (kłócą się, rozmawiają ze sobą).

**u23 · school · studies and learning** – es W125 S40 D12 R11, 5 sections
- `pl_virile_plural` – Studenci, Polacy, nauczyciele: plural for men – virile nominative plural with consonant
  changes (student → studenci, Polak → Polacy, kolega → koledzy, profesor → profesorowie, nauczyciel →
  nauczyciele), adjectives -i with changes (dobrzy, mili, nowi, polscy); ci vs te, oni vs one; virile accusative =
  genitive (Znam tych studentów).
- `pl_powinien` – Powinieneś więcej czytać: advice – powinien / powinna / powinno / powinni / powinny + person
  endings (powinienem, powinnaś, powinniśmy) + infinitive; radzić komuś + infinitive; warto, lepiej + infinitive;
  "Na twoim miejscu…" with the present for now.

**u24 · post · working life, a job interview** – es W115 S40 D13 R12, 5 sections
- `pl_conditional` – Chciałbym, mógłbyś: the conditional – past form + by + person ending (zrobiłbym, zrobiłabyś,
  zrobiłby, zrobilibyśmy, zrobiłyby); "by" can move to the front with its endings (Co byś zrobił? Chętnie bym
  pracował); uses: wishes, hypotheses, polite answers in an interview (Chciałabym rozwijać się…).
- `pl_plural_dat_instr` – Z klientami, pracownikom: dative and instrumental plural – instrumental -ami (z klientami,
  z kolegami) and -mi (ludźmi, dziećmi, przyjaciółmi, pieniędzmi); dative -om (klientom, pracownikom); adjectives
  -ymi / -imi and -ym / -im; pronouns nimi, im, nam, wam.

**u25 · museum · media, news, the internet** – es W130 S40 D12 R11, 5 sections
- `pl_reported_speech` – Mówi, że…, pyta, czy…: reported speech – że for statements, czy for yes/no questions,
  the question word for wh-questions, żeby for requests; no backshift: "Powiedział, że jest zmęczony" = he said he
  was tired; reporting verbs twierdzić, dodać, zapytać, odpowiedzieć, poinformować, napisać.
- `pl_impersonal_sie` – Mówi się, pisze się: impersonal się – 3rd person singular + się for "people / one / you"
  (Tak się nie mówi, Jak się to pisze?, Kiedyś czytało się gazety); with objects in the accusative or nominative
  colloquially; vs reflexive się; ludzie mówią, można + infinitive.

**u26 · park · environment and the city** – es W125 S40 D12 R10, 5 sections
- `pl_locative_plural` – W miastach, na ulicach: the locative plural – -ach for every gender (w miastach, w lasach,
  na ulicach, o problemach), adjectives -ych / -ich; prepositions with the locative: w, na, o, przy, po (po mieście,
  przy drodze); a summary table of all plural cases.
- `pl_imperative_aspect` – Wyrzuć! / Nie wyrzucaj!: aspect in commands – positive one-off commands are perfective
  (wyłącz światło, zamknij okno), negative commands imperfective (nie wyłączaj, nie wyrzucaj, nie marnuj);
  negative perfective = a warning (Nie zgub biletu!); my-form appeals (segregujmy śmieci); "proszę nie" +
  infinitive on signs.

**u27 · market · traditions, festivals, culture** – es W133 S40 D12 R11, 5 sections
- `pl_ktory_relative` – Dzień, w którym…: który in relative clauses – który / która / które / którzy / które take
  gender and number from the noun and case from their own clause (święto, które…, dom, w którym…, ludzie, którym…,
  potrawa, bez której…); always a comma; English who / which / that are all który.
- `pl_genitive_verbs` – Życzę ci zdrowia: verbs that take the genitive – życzyć + dative + genitive (Wesołych Świąt!,
  Wszystkiego najlepszego!), szukać, potrzebować, słuchać, uczyć się, używać, dotyczyć, spróbować; partitive
  genitive "some" (napij się kompotu, spróbuj pierogów, daj mi chleba).

**u28 · station · travel problems and complaints** – es W125 S40 D12 R10, 5 sections
- `pl_passive` – Bagaż został zgubiony: the passive – zostać + passive participle for an event (Pociąg został
  odwołany, Walizka została uszkodzona), być + participle for a state (Okno było otwarte); participles -ny / -ony /
  -ty agreeing like adjectives (zgubiony, zniszczona, zamknięte); agent with przez + accusative.
- `pl_niech` – Niech pan poczeka: niech – niech + 3rd person (present or perfective future): polite orders to pan /
  pani (Niech pan siada, Niech się pani nie martwi), wishes and permissions about a
  third person (Niech ktoś to naprawi, Niech zadzwonią jutro); niech będzie (all right then).

**u29 · pharmacy · health and lifestyle** – es W123 S40 D13 R10, 5 sections
- `pl_jesli_conditions` – Jeśli będziesz spać więcej…: real conditions – jeśli / jeżeli / gdy + future in both
  clauses (Jeśli rzucisz palenie, poczujesz się lepiej), unlike English "if you stop"; "to" opening the main
  clause; present for general truths (Jeśli ktoś mało śpi, jest zmęczony); colloquial "jak".
- `pl_zaczac_przestac` – Zacząć biegać, przestać palić: start, stop, keep on – zaczynać / zacząć, przestawać /
  przestać, kończyć / skończyć + **imperfective** infinitive only; nadal, wciąż, dalej (still, keep on); już nie,
  jeszcze nie.

**u30 · museum · stories, films and books** – es W121 S40 D12 R10, 5 sections
- `pl_aspect_narration` – Kiedy czytałam, zadzwonił telefon: aspect in a story – imperfective for the background
  and for "was doing" (przez godzinę czytałam), perfective for the events that move the story; a chain of
  perfectives = a sequence; podczas gdy, kiedy, gdy with each aspect.
- `pl_narrative_connectors` – Najpierw, potem, zanim, w końcu: linking a story – najpierw, potem, następnie, nagle,
  zanim + perfective (zanim wyszedł), po + locative (po obiedzie), w końcu, wreszcie, ostatecznie, dlatego, więc,
  a potem.

### B2 (u31–u40)

**u31 · cafe · opinions and debate** – es W150 S48 D13 R10, 5 sections
- `pl_opinion_ze_zeby` – Myślę, że… / Nie sądzę, żeby…: stating and doubting – że after positive opinion verbs
  (myślę, uważam, sądzę, wydaje mi się); żeby + past form after negated opinion and doubt (Nie sądzę, żeby to była
  prawda; Wątpię, żeby przyszedł) vs that-clause of fact; mieć rację, zgadzać się z + instrumental.
- `pl_correlatives` – Chodzi o to, że…: to, że; o tym, że – the pronoun "to" in the case the verb or preposition
  needs, then że / żeby: Cieszę się z tego, że…; Zgadzam się z tym, że…; Chodzi o to, żeby…; Problem polega na
  tym, że…; Zależy mi na tym, żeby…; Wynika z tego, że….

**u32 · school · society and change** – es W157 S48 D13 R11, 5 sections
- `pl_gdyby_present` – Gdybym miał więcej czasu…: unreal conditions – gdyby + past form with person endings
  (gdybym, gdybyś, gdybyśmy) and the conditional in the main clause (to bym…, zmieniłbym); jeśli (real) vs gdyby
  (unreal); "gdyby nie" + nominative (Gdyby nie internet…).
- `pl_verbal_nouns` – Starzenie się społeczeństwa: nouns from verbs – -nie / -cie nouns from almost every verb
  (czytanie, picie, starzenie się, zmienianie / zmienienie keep the aspect), the object turns genitive (zmiana
  prawa, budowanie mostu); common derived nouns -acja, -ość, -stwo; neuter, used in headlines and debate.

**u33 · museum · science and technology** – es W150 S48 D12 R10, 5 sections
- `pl_participles_adjectival` – Rosnący, odkryty: participles as adjectives – active -ący from imperfectives
  (rosnący, pracujący, latający), passive -ny / -ony / -ty (odkryty, wynaleziony, zaprojektowany) before or after
  the noun (lek odkryty w XX wieku); virile plural changes (zaproszeni, przebadani).
- `pl_impersonal_no_to` – Odkryto nowy gatunek: -no / -to forms – impersonal past forms (zrobiono, odkryto,
  zbudowano, stwierdzono, wykazano) with an accusative object and no agent; only for the past; typical of science
  news and reports; compared with zostać-passive and się-forms.

**u34 · shop · money, economy, consumption** – es W151 S48 D12 R10, 5 sections
- `pl_numeral_declension` – Ponad dwóch milionów: numbers in every case – dwóch / dwu, trzech, czterech, pięciu,
  stu, tysiąca / tysięcy, miliona / milionów after prepositions (z pięcioma, o trzech, około dwustu); 5+ as subject
  with a neuter singular verb (Pięć sklepów zamknięto, Dziesięć osób przyszło); procent (pięć procent), półtora /
  półtorej, decimals (dwa i pół, trzy przecinek pięć).
- `pl_coraz_im_tym` – Coraz drożej; im więcej, tym…: change and proportion – coraz + comparative (coraz droższy,
  coraz więcej), im + comparative…, tym + comparative; o + accusative for the size of a change (wzrosnąć o 5
  procent, droższy o złotówkę) vs do + genitive (spaść do…); znacznie, dużo, nieco + comparative.

**u35 · post · law, rules, rights** – es W149 S48 D12 R11, 5 sections
- `pl_obligation_formal` – Należy, wolno, zabrania się: rules and regulations – należy / nie należy + infinitive,
  wolno / nie wolno, zabrania się + genitive (zabrania się palenia), obowiązuje, mieć + infinitive = be supposed to
  (Masz być o ósmej), mieć prawo do + genitive, mieć obowiązek + infinitive.
- `pl_influence_verbs` – Kazać, pozwolić, zabronić: making others do things – verb + dative + infinitive (kazać,
  pozwolić, zabronić, polecić komuś coś zrobić), verb + accusative + do + genitive (zmusić, namówić, zachęcić kogoś
  do czegoś), prosić / żądać, żeby…; aspect of the infinitive after them.

**u36 · museum · arts and literature** – es W152 S49 D12 R11, 5 sections
- `pl_adverbial_participle_present` – Czytając, słuchając: -ąc forms – from imperfective verbs (czytając, patrząc,
  będąc, mając): an action at the same time as the main verb, with the **same subject** (Słuchając muzyki, maluje;
  wrong: "Wchodząc do muzeum, padał deszcz"); comma rules; spoken equivalents with kiedy / gdy.
- `pl_jakby` – Jakby, jak gdyby: as if – jakby / jak gdyby / niby + past form or present (Wygląda, jakby był
  smutny; Mówił, jak gdyby nic się nie stało); "jakby" as a softener (jakby smutny = sort of sad); comparison
  with Spanish como si.

**u37 · museum · history and memory** – es W148 S48 D12 R12, 5 sections
- `pl_gdyby_past` – Gdyby nie wojna…: unreal past – the same conditional forms for the past, time shown by words
  (Gdybym wtedy wiedział, nie pojechałbym); the literary pluperfect conditional (byłby zrobił, gdyby był wiedział)
  to recognise only; powinien był, mógł był, trzeba było + infinitive (should have).
- `pl_adverbial_participle_past` – Wróciwszy do kraju: -wszy forms – from perfective verbs (zrobiwszy, wróciwszy,
  przyszedłszy, zobaczywszy): an earlier action of the same subject, written and historical style; in speech
  replaced by po + noun (po powrocie) or kiedy + perfective.

**u38 · hotel · work: meetings, emails, negotiation** – es W155 S48 D12 R10, 5 sections
- `pl_formal_correspondence` – Szanowna Pani…: letters and e-mails – openings Szanowny Panie / Szanowna Pani /
  Szanowni Państwo + comma, text on the next line; courtesy capitals Pan, Pani, Państwo, Pana, Pani; formulas
  uprzejmie proszę o + accusative, w nawiązaniu do + genitive, w załączniku przesyłam, z góry dziękuję; closings
  Z poważaniem, Z wyrazami szacunku, Pozdrawiam (semi-formal).
- `pl_polite_requests` – Czy mógłby Pan…?: polite requests – the conditional for politeness (Czy mógłby pan…,
  Czy byłaby pani tak uprzejma i…, Byłbym wdzięczny, gdyby…, Czy byłoby możliwe…); softeners może, ewentualnie,
  w miarę możliwości; declining politely (Niestety, nie będziemy w stanie…).

**u39 · station · global issues, climate, migration** – es W153 S48 D12 R10, 5 sections
- `pl_concessive` – Chociaż, mimo że, mimo + genitive: although – chociaż / choć, mimo że / pomimo że + clause,
  mimo / pomimo + genitive (mimo kryzysu), nawet jeśli, choćby (even if), a jednak, natomiast (contrast).
- `pl_time_clauses` – Dopóki nie, odkąd, gdy tylko: time clauses – dopóki (nie) (Dopóki nie zmienimy prawa…),
  aż + perfective (Czekaj, aż wrócę), odkąd, gdy tylko / jak tylko, po tym, jak; przed + instrumental and po +
  locative with verbal nouns (przed wyjazdem, po przyjeździe); aspect in each.

**u40 · pharmacy · mind and wellbeing** – es W143 S48 D12 R11, 5 sections
- `pl_become` – Stać się, zostać, robić się: becoming – stawać się / stać się + adjective (stał się nerwowy) or +
  instrumental noun (stała się sławną pisarką), zostać + instrumental for roles (zostać ojcem), robić się / zrobić się impersonal (Robi się
  ciemno, Zrobiło się późno), zmieniać się w + accusative.
- `pl_dative_impersonal` – Jest mi smutno, nie chce mi się: feelings with the dative – dative + adverb (jest mi
  smutno, było mi przykro, żal mi), chce mi się / nie chce mi się + infinitive, udało mi się, wydaje mi się, śni mi
  się, zrobiło mi się słabo; past in the neuter (było mi, udało się).

### C1 (u41–u50)

**u41 · cafe · idioms and figurative speech** – es W166 S58 D12 R10, 6 sections
- `pl_diminutives` – Kawka, chwileczka, piesek: diminutives – suffixes -ek, -ik, -ka, -ko, -eczka, -uś, -unio with
  consonant changes (kot → kotek, ręka → rączka, chwila → chwileczka); double diminutives; uses: affection,
  politeness in shops (kawka, rachunek → rachuneczek), irony; augmentatives -isko (psisko, chłopisko).
- `pl_similes` – Zdrowy jak ryba: comparisons – fixed similes with jak + nominative (głodny jak wilk, uparty jak
  osioł, zdrowy jak ryba, biały jak ściana, cicho jak mysz), literary niczym + instrumental (niczym burza), tak …
  jak, taki sam jak, równie … jak.

**u42 · hotel · register: formal and casual, politeness** – es W172 S65 D11 R11, 6 sections
- `pl_address_forms` – Pan, pani, państwo: choosing how to address – the full system: pan / pani / państwo + 3rd
  person, pan / pani + first name (pani Ewo), titles and functions in the vocative (panie doktorze, pani
  profesor, panie dyrektorze), proszę państwa; going over to ty ("Może przejdziemy na ty?"); who offers it.
- `pl_colloquial_register` – No, weź, spoko: casual Polish – colloquial words and moves (no = yes / well, weź +
  imperative, spoko, ej, nie? as a tag, fajny, kasa), dropped "czy" in questions, "se" for sobie (substandard);
  formal ↔ casual pairs (otrzymać / dostać, udać się / iść, posiadać / mieć, spożywać / jeść).

**u43 · school · academic language, arguing a point** – es W197 S79 D12 R10, 6 sections
- `pl_formal_connectors` – Natomiast, zatem, ponadto: formal linking – natomiast (placed after the first
  element), zatem, tym samym, ponadto, co więcej, jednakże, wszakże (literary), w związku z tym, ze względu na /
  z uwagi na + accusative, wobec + genitive, gdyż (formal "bo").
- `pl_nominal_style` – Dokonać analizy: nominal style – verb + noun collocations of formal writing (dokonać +
  genitive, przeprowadzić badanie, ulec zmianie, podjąć decyzję, wywrzeć wpływ, poddać analizie), genitive chains
  (analiza wyników badań), when a plain verb reads better.

**u44 · post · politics and public life** – es W169 S63 D12 R11, 6 sections
- `pl_virile_numerals` – Dwaj posłowie, pięciu ministrów: numbers with men – dwaj / trzej / czterej + nominative +
  plural verb vs dwóch / trzech + genitive + neuter singular verb (Dwóch posłów głosowało przeciw), pięciu, wielu,
  kilku ministrów; obaj / obie / oboje; collective numerals dwoje, troje (dwoje dzieci).
- `pl_participle_phrases` – Uchwalona wczoraj ustawa: long participle phrases – extended participial attributes
  before the noun (przyjęta przez Sejm ustawa, protestujący przed budynkiem rolnicy) vs the same idea in a który
  clause; no commas inside; typical of news and official texts.

**u45 · cafe · humour, irony, wordplay** – es W164 S55 D12 R10, 6 sections
- `pl_particles` – Przecież, chyba, -że: particles that colour speech – przecież, chyba, jednak, właśnie, nawet,
  aż, dopiero, -że / -ż (chodźże, cóż, któż), ależ, no, to (No to co?), niby and akurat for irony (Akurat!), też mi.
- `pl_exclamations` – Ale z ciebie…!, co za…!: exclamations – ale + adjective / adverb / noun (Ale zimno!), co za +
  nominative (Co za dzień!), jaki / jaka + adjective (Jaki ty jesteś mądry! – ironic), ale z ciebie + nominative
  (Ale z ciebie żartowniś!), a to dopiero, też coś!; tak …, że….

**u46 · museum · philosophy and values** – es W165 S56 D12 R11, 6 sections
- `pl_indefinite_pronouns` – Ktoś, ktokolwiek, byle kto: some-, any-, whatever – -ś (ktoś, coś, gdzieś, kiedyś),
  -kolwiek (ktokolwiek, cokolwiek, gdziekolwiek, jakikolwiek), byle (byle co, byle jak), lada (lada chwila), nie
  wiadomo kto; "whatever happens": cokolwiek się stanie, co by się nie stało, kto by nie przyszedł.
- `pl_relative_co_kto` – To, co ważne; ten, kto…: relatives with co and kto – co / kto after to, ten, wszystko,
  każdy, nic (to, co mówisz; wszystko, czego chcę; ten, kto pyta; ci, którzy…) with their own case; czyj; jaki
  vs który; colloquial "co" for "który" (ten pan, co…) marked as spoken.

**u47 · museum · journalism and persuasion** – es W166 S56 D13 R11, 6 sections
- `pl_reportive` – Minister miał przyjąć łapówkę: reporting claims – reportive mieć + infinitive ("allegedly"),
  podobno, rzekomo, ponoć, jakoby + past form (Twierdzi, jakoby…), według + genitive, zdaniem + genitive, jak
  podaje…, jak się dowiedzieliśmy; keeping distance from a claim.
- `pl_word_order_focus` – To właśnie burmistrz…: word order and emphasis – known information first, new and
  important last; fronting for contrast; "to" + właśnie as a cleft (To właśnie on podjął decyzję); enclitics (się,
  mi, go, by) in second position; headline style without verbs.

**u48 · hotel · business and negotiation** – es W171 S56 D12 R11, 6 sections
- `pl_conditions_formal` – W razie, pod warunkiem, że: conditions in contracts – w razie + genitive (w razie
  opóźnienia), w przypadku + genitive, pod warunkiem, że…, o ile, chyba że, w przeciwnym razie, jeżeli…, to…,
  jeśliby (formal).
- `pl_mixed_conditionals` – Gdybyśmy wtedy podpisali, bylibyśmy teraz…: mixed time – gdyby + past event with
  present consequence and the reverse, time words carry the time (wtedy, teraz, dziś); gdyby nie to, że…;
  szkoda, że… / żałuję, że… (+ indicative).

**u49 · pharmacy · psychology and human behaviour** – es W173 S56 D12 R10, 6 sections
- `pl_aspect_nuance` – Kto otwierał okno?: aspect beyond the basics – imperfective for the bare fact (Czytałeś tę
  książkę?), an undone result (Ktoś otwierał okno = opened and closed it), iteratives bywać, miewać, czytywać,
  perfective present for ability and generalisations (Nie dogodzisz wszystkim), imperfective in polite offers
  (Nie napije się pan kawy?).
- `pl_prefix_sie_nuance` – Wyspać się, najeść się, rozpłakać się: prefix + się – na-…się (have one's fill: najeść
  się, nagadać się), wy-…się (do fully: wyspać się, wypłakać się), roz-…się (begin strongly: rozpłakać się,
  rozchorować się), za-…się (get absorbed: zamyślić się, zapatrzyć się), po- (a little while: posiedzieć,
  pospacerować).

**u50 · market · the language itself: dialects, slang, history** – es W175 S55 D12 R11, 6 sections
- `pl_regional_variants` – Na pole czy na dwór?: regional Polish – regional words (Kraków "wyjść na pole", Warsaw
  "na dwór"; ziemniaki / kartofle / pyry; borówki / jagody), regional pronunciation (voicing across words in Kraków
  and Poznań), the Tatra highland dialect, Silesian and Kashubian (a recognised regional language); youth slang.
- `pl_norm_vs_usage` – Wziąć, nie wziąść: norm and common mistakes – frequent errors and the norm: wziąść → wziąć,
  poszłem → poszedłem, "tą książkę" → tę książkę (in writing), włanczać → włączać, w każdym bądź razie → w każdym
  razie, ubrać płaszcz → włożyć płaszcz; feminine job titles (ministra, psycholożka vs pani minister); where to
  check (a dictionary of correct Polish).

---

## 3. Pitfalls to explain in grammar notes (for English and Russian speakers)

- **Seven cases everywhere.** English speakers: endings, not word order, show who does what ("Kasię kocha Tomek" =
  Tomek loves Kasia). Russian speakers: the case system is close, but the endings and some uses differ – trust the
  Polish table, not the Russian ending.
- **Instrumental after być.** "Jestem studentem", "Ona jest lekarką": a noun after "być" takes the instrumental even
  in the present (Russian «Я студент» – nominative). But "To jest student" – nominative after "to".
- **Genitive after negation is compulsory.** "Mam czas" → "Nie mam czasu"; "Lubię kawę" → "Nie lubię kawy";
  "Widzę go" → "Nie widzę go" (same form), "Widzę ją" → "Nie widzę jej". In Russian it is often optional.
- **Virile gender.** In the plural Polish splits "men (or mixed groups)" from everything else: oni byli / one były,
  ci studenci / te studentki, dwaj panowie / dwie panie. No equivalent in English or Russian.
- **Formal "you" is pan / pani + 3rd person**, not "wy" (Russian «вы» ≠ Polish "wy" for one person). English
  speakers tend to say "ty" to everyone; in shops and offices that sounds rude.
- **Numbers and nouns.** 1 kot, 2–4 koty (nominative plural, Russian uses genitive singular «два кота»), 5+ kotów
  (genitive plural); the last digit decides: 22 złote, 25 złotych, but 12–14 złotych; 5+ as a subject takes a
  neuter singular verb: "Pięć osób przyszło".
- **Aspect.** Russian speakers know it, but Polish has two forms of the imperfective future (będę robić / będę
  robił) and uses the imperfective for "have you ever" questions. English speakers: the perfective present is the
  future (zrobię = I will do), never "now".
- **Past tense with person endings.** byłem, byłaś, byliśmy – the ending already says "I / you / we", so no pronoun
  ("Byłem w domu", not "Ja byłem…" unless contrastive). Russian «я был» needs the pronoun; Polish doesn't.
- **The mobile "by".** The conditional particle carries person endings and can move: zrobiłbym = bym zrobił; gdybyś,
  żebyśmy. Russian «бы» never changes.
- **"Mieć" for having and age.** "Mam brata" (Russian «у меня есть брат»), "Mam dwadzieścia lat" (English "I am
  twenty").
- **Fixed stress on the second-to-last syllable** (ZA-raz, u-ni-wer-SY-tet), with exceptions to learn: muzeum
  (mu-ZE-um), byliśmy (BY-liś-my), zrobiłbym (zro-BIŁ-bym), fizyka (FI-zy-ka). Russian speakers carry over free
  Russian stress; English speakers reduce unstressed vowels – Polish vowels are always full.
- **Spelling and sounds.** ó = u, rz = ż, ch = h (same sound, different spelling); ł sounds like English "w";
  sz / cz (hard) vs ś / ć (soft) vs s / c; ą / ę are nasal, final ę is nearly plain "e" (idę ≈ "ide").
- **Russian–Polish false friends**: sklep (shop, not «склеп»), dywan (carpet, not «диван» – that is kanapa), uroda
  (beauty, not «урод»), zapominać vs zapamiętać, pytać (ask, not «пытать»), jutro (tomorrow, not «утро» = rano),
  zawód (profession, not «завод»), dworzec (station, not «дворец»), list (letter, not «лист»), magazyn (warehouse),
  wesele (wedding), pokój (room), czerstwy (stale bread), zakaz (ban).
- **do / na / w and nad.** "do" + genitive for buildings, towns and countries (do sklepu, do Polski), "na" for
  events, open places and some institutions (na koncert, na pocztę, na dworzec, na uniwersytet, na Węgry), "nad" for
  water (nad morze), "w" for mountains (w góry). Each has a matching "where" form.
- **"Proszę" does many jobs**: please, here you are, pardon?, come in, and you're welcome (along with "nie ma za
  co"). English speakers overuse "please"-less requests; Russian speakers forget "proszę" when handing things over.

---

## 4. Checklist for chapter writers

1. Read the Spanish chapter uN.json fully. Count its words, sentences, dialog lines, reading lines, dialog and
   reading questions, and sections.
2. **Sizes**: words and sentences within ±10% of the Spanish counts (the numbers in part 2); dialog lines and
   reading lines exactly the same number as in Spanish; the same number of dialog and reading questions; exactly
   two grammar topics, with the ids and titles from part 2 (title in en and natural ru), each with 3+ examples and
   6+ drills (match the Spanish topic's counts if higher).
3. **Sections**: the same keys, order and subjects as `sections.json` (u N s1…). Every word in exactly one section;
   every grammar topic attached to one section.
4. **Words** follow the Spanish list concept by concept; drop Spanish articles and pure Spanish grammar words and
   use the slots for Polish needs (aspect partners, prepositions, particles). No word repeated from an earlier
   chapter; ids by the rules in 1.5, unique across the whole course (check against earlier pl files that exist).
5. `w`, `g`, `r: ""`, `k: ""`, `tok: []`, `pic` only for keys in tools/pics.py when the word is that thing.
6. **Sentences** use only this and earlier chapters' words and grammar (see 1.10), at most one new word; length
   by level (A1 3–9 words, A2 5–10, B1 6–14, B2 8–18, C1 8–22); natural, everyday; `alt` for the other gender, pan
   ↔ pani, word-order variants and the other aspect where both are right.
7. **Address**: ty with friends and family, pan / pani in service scenes; the pet speaks in the masculine.
8. **Translations**: 1–3 natural variants; Russian native, aspect matching the Polish verb, en dash «–», never
   «—»; no word-for-word calques ("Mam dwadzieścia lat" → «Мне двадцать лет»).
9. **Grammar notes**: 2–5 short plain sentences per language; mention the relevant pitfall from part 3; table rows
   of 2–3 cells with Polish forms; drills have exactly one `___`, 3–4 distinct options (other case forms, the other
   aspect, the other gender), the answer among them, a one-line "why".
10. **Culture**: Polish names, towns and food from 1.8; no brand names, no real famous living people.
11. Punctuation: „…” quotes, commas before że / który / żeby / bo, "…" as one character, no ¿ ¡.
12. Run `python tools/check_course.py pl --unit uN` and fix every error before you finish.
