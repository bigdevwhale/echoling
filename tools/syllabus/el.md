# Greek course plan – `el`

Modern Greek (standard Athenian usage), monotonic spelling. `course.json`: `"lang": "el"`, `"tts": "el-GR"`, `"spaces": true`,
`"bases": ["en", "ru"]`. Every chapter writer reads only this plan, `docs/COURSE_FORMAT.md` and the matching Spanish chapter
`app/src/main/assets/course/es/uN.json`. The Spanish chapter gives the **shape** (keys, section keys, how many words, sentences,
dialog and reading lines, questions) and the **topics of the vocabulary**; this plan gives the Greek conventions and the
**grammar**, which replaces the Spanish grammar completely. Never translate Spanish grammar topics.

Work method for a chapter: go through the Spanish words section by section, give the natural Greek equivalent of each (dropping
the ones Greek does not need, see 1.10 and 1.11, and filling the gap with another word of the same section topic), then write
new Greek sentences, dialog and reading on the same situations, with Greek names, places and food (1.8, 1.9).

## 1. Conventions

### 1.1 Script and spelling
- Greek alphabet, **monotonic** system: one accent mark (tonos ´) and the diaeresis (¨). No breathings, no grave, no polytonic.
- Every word of two or more syllables carries a tonos on the stressed vowel, also on capitals at the start of a word
  (`Άννα`, `Έλληνας`, `Όχι`). All-capital words drop the tonos – do not write words in all capitals.
- Monosyllables have no tonos (`και`, `να`, `θα`, `μου`, `γεια`, `μια`, `πιο`, `δυο`), except the ones that need it to be
  told apart: `ή` (or) vs article `η`; interrogative `πού`, `πώς` vs `που` (that, which), `πως` (that).
- Diaeresis where a vowel pair is two sounds and the first is not stressed: `κοροϊδεύω`, `Ευρωπαϊκός`, `προϊόν`. No diaeresis
  when the tonos already splits the pair: `τσάι`, `κορόιδο`, `ρολόι`.
- Clitic after a word stressed on the third syllable from the end gets a second tonos: `το τηλέφωνό μου`, `ο άνθρωπός σου`,
  `το αυτοκίνητό της`. Not with two-syllable stress shift: `το σπίτι μου`, `η μητέρα μου`.
- Final sigma `ς` at the end of a word, `σ` elsewhere. Never type Latin look-alikes (Latin `o`, `a`, `v`, `x`, `i`, `p` inside
  Greek words) – this is the most common silent error; see the check in section 4.
- Final -ν: always write `τον`, `δεν`, `μην`, `έναν` (before vowels and consonants; `δε`/`μη` forms are also correct, give them
  in `alt` only if natural). For `την`, `στην`, `αυτήν`, `καμιάν` apply the rule: keep -ν before a vowel and before
  `κ π τ ξ ψ μπ ντ γκ τσ τζ`; drop it before other consonants: `την Άννα`, `στην Πάτρα`, `στην Κρήτη`, but `τη Μαρία`,
  `στη Θεσσαλονίκη`, `στη Λάρισα`.
- Capitals: days, months, festivals, nationality **nouns** and proper names are capitalised (`η Δευτέρα`, `ο Μάιος`,
  `το Πάσχα`, `ο Έλληνας`); nationality **adjectives** and language names are not (`ελληνικός`, `τα ελληνικά`, `τα αγγλικά`).
- Numbers: digits as in the Spanish line (words where Spanish writes words). Decimal comma, thousands point: `2,50 ευρώ`,
  `1.500 ευρώ`; the currency follows the number. Time `8:30`; dates `15 Αυγούστου`, `στις 3 Μαΐου`.
- Standard, neutral spelling of variants: `μια` (a/one f), `μία` only when meaning "one" contrastively (u4); `δυο` → write `δύο`;
  `κανένας`; `τίποτα`; `θέλω να`, `τρώω`, `ακούω`, `λέω`.

### 1.2 Romanization ("r") – required on every word, sentence, dialog line and reading line
A simple phonetic romanization, the same for everybody. It shows how the word sounds and where the stress is.
- **Stress**: put an acute on the romanized vowel that carries the Greek tonos: `á é í ó ú`; vowel pairs: `ού → oú`,
  `αί → é`, `εί/οί/υί → í`, `αύ → áv/áf`, `εύ → év/éf`. No accent on monosyllables unless Greek has one (`ή → í`, `πού → poú`,
  `πώς → pós`).
- **Vowels**: `α a`, `ε e`, `ο ω o`, `ι η υ i`; pairs `αι e`, `ει οι υι i`, `ου ou`. With diaeresis or tonos splitting them:
  `αϊ/άι ai`, `οϊ/όι oi`, `εϊ ei`.
- `αυ ευ ηυ` → `av ev iv` before a vowel and before `β γ δ ζ λ μ ν ρ`; `af ef if` before `θ κ ξ π σ τ φ χ ψ` and at word end.
- **Consonants**: `β v`, `γ g` (but `y` before an e/i sound: `γε γαι γι γη γυ γει γοι` → `ye yi`; `γι`/`γει` + vowel → `y` +
  vowel), `δ d`, `ζ z`, `θ th`, `κ k`, `λ l`, `μ m`, `ν n`, `ξ ks`, `π p`, `ρ r`, `σ ς s`, `τ t`, `φ f`, `χ h`, `ψ ps`.
- **Clusters**: `μπ ντ γκ` → `b d g` at the start of a word, `mb nd ng` inside a word; `γγ ng`, `γχ nh`, `γξ nks`, `τσ ts`,
  `τζ tz`. Double consonants stay double (`λλ ll`, `σσ ss`, `ννnn`, `μμ mm`, `ρρ rr`, `ττ tt`, `κκ kk`).
- No other sound changes are shown (`κόσμος → kósmos`, not kózmos). Other `ι` + vowel stays `i` (`πιάτο → piáto`, `ποιος → pios`).
- Capitals and punctuation as in the Greek line, but the Greek question mark `;` becomes `?` and the raised dot `·` becomes `;`.
  Keep `«»`, apostrophes (`σ' αγαπώ → s' agapó`), dashes and ellipses.

| Greek | r | Greek | r |
|---|---|---|---|
| καλημέρα | kaliméra | ευχαριστώ | efharistó |
| γεια σας | ya sas | γιαγιά | yayá |
| γυναίκα | yinéka | παιδιά | pediá |
| θάλασσα | thálassa | δέκα | déka |
| όχι | óhi | ξέρω | kséro |
| ψωμί | psomí | μπίρα | bíra |
| λάμπα | lámba | ντομάτα | domáta |
| πέντε | pénde | γκαρσόνι | garsóni |
| Αγγλία | Anglía | τσάι | tsái |
| αύριο | ávrio | αυτοκίνητο | aftokínito |
| Ναύπλιο | Náfplio | κοροϊδεύω | koroidévo |

Sentences: `Γεια σας! Πώς σας λένε;` → `Ya sas! Pós sas léne?` · `Με λένε Νίκο.` → `Me léne Níko.` ·
`Θα ήθελα έναν ελληνικό καφέ, παρακαλώ.` → `Tha íthela énan ellinikó kafé, parakaló.` ·
`Η Ελένη μένει στη Θεσσαλονίκη.` → `I Eléni méni sti Thessaloníki.`

### 1.3 What goes into "w"
- **Nouns**: definite article + nominative singular: `ο σταθμός`, `η θάλασσα`, `το σπίτι`. Plural-only or plural-meaning
  nouns with the plural article: `οι γονείς`, `τα ρέστα`, `τα ελληνικά` (the language). Countries and towns with article:
  `η Ελλάδα`, `η Αθήνα`.
- **Gender pairs** (people, jobs, nationalities): masculine first, comma, feminine: `ο φίλος, η φίλη`, `ο δάσκαλος, η δασκάλα`,
  `ο φοιτητής, η φοιτήτρια`, `ο Έλληνας, η Ελληνίδα`. Common-gender nouns: `ο γιατρός, η γιατρός`, `ο δικηγόρος, η δικηγόρος`.
- **Adjectives**: all three nominative singular forms in full: `καλός, καλή, καλό`, `ωραίος, ωραία, ωραίο`,
  `γλυκός, γλυκιά, γλυκό`, `ειλικρινής, ειλικρινής, ειλικρινές`, `πολύς, πολλή, πολύ`. Invariable ones once: `μπλε`, `ροζ`.
  Never `καλός, -ή, -ό` (the tools would read `-ή` as the word `ή`).
- **Verbs – dictionary form = 1st person singular present indicative active** (this is how Greek dictionaries list them):
  `γράφω`, `πηγαίνω`, `τρώω`, `λέω`. Contracted verbs of the first group in **-άω** (the spoken form): `μιλάω`, `αγαπάω`,
  `ρωτάω`, `ξυπνάω`, `περνάω`; verbs of the second group in **-ώ**: `μπορώ`, `οδηγώ`, `ζω`, `τηλεφωνώ`, `προσπαθώ`.
  Middle/deponent verbs in their own 1sg: `έρχομαι`, `κάθομαι`, `θυμάμαι`, `φοβάμαι`, `ασχολούμαι`. Impersonal verbs in the
  3rd person singular: `πρέπει`, `βρέχει`, `χιονίζει`, `πρόκειται`, `αξίζει` (when meaning "it is worth"). Translations of verbs
  are infinitives as in the Spanish course: `"to write"`, `«писать»`.
- **Pronouns, clitics, particles**: one entry each, plural forms of three-gender pronouns as one entry: `αυτοί, αυτές, αυτά`.
- **Phrases** (greetings, set expressions, idioms at B2–C1): the whole phrase as used: `γεια σας`, `τι κάνεις;`,
  `μου αρέσει`, `τα κατάφερα`, `κάνω τα στραβά μάτια`.
- No separate entries for bare articles; the article is taught together with the nouns.
- Optional `"f"`: inflected forms used in this chapter's lines that do not begin like the dictionary form (irregular aorists,
  stress-shifted stems): `"f": ["πήγα", "πάω"]` for `πηγαίνω`, `"f": ["είδα", "δω"]` for `βλέπω`. Leave it out when not needed.

### 1.4 "g" values
`"m"`, `"f"`, `"n"` for every noun (including names of countries, towns, languages in the singular), `"pl"` for nouns entered
in the plural (`οι γονείς`, `τα ελληνικά`). Gender pairs and common-gender nouns: `"m"` (the first form). Everything else
(verbs, adjectives, adverbs, pronouns, phrases): `""`. `"r"` is never empty; `"k"` is always `""`; `"tok"` is always `[]`.

### 1.5 Word ids
Id = the romanization of the **first form** of "w" (before the first comma), **article included**, accents removed, lowercase,
spaces and apostrophes → `_`, other punctuation dropped; ASCII `[a-z0-9_]` only.

| w | id | w | id |
|---|---|---|---|
| ο σταθμός | o_stathmos | η θάλασσα | i_thalassa |
| το σπίτι | to_spiti | οι γονείς | i_gonis |
| ο φίλος, η φίλη | o_filos | καλός, καλή, καλό | kalos |
| ευχαριστώ | efharisto | γεια σας | ya_sas |
| μου αρέσει | mou_aresi | τι κάνεις; | ti_kanis |

Homographs that differ only by accent or meaning get fixed ids: `πού` → `pou`, `που` → `pou_rel`; `πώς` → `pos`,
`πως` → `pos_oti`; `ή` → `i_or`; `για` (for) → `ya`; `με` (with) → `me`, `με` (me, clitic) → never a separate word (it lives in
`με λένε`). Any other clash inside a chapter: add `_2` to the second. Never re-add a word owned by another chapter (1.11).
Grammar ids are exactly those of section 2; do not invent others.

### 1.6 Address: follow the Spanish line
- `tú` → **εσύ** (singular verb, `γεια σου`, `σου`). `usted` → **εσείς** (2nd person **plural** verb, `γεια σας`, `σας`).
  `vosotros` and `ustedes` → **εσείς**.
- Greek defaults: εσύ with friends, family, children, classmates, colleagues of the same age, pets; εσείς with strangers,
  older people, shop and hotel staff, the doctor, officials, in emails and anything written formally. Waiters and kiosk staff
  often say εσύ to young customers – allowed in casual café scenes only.
- With polite εσείς to one person the verb is plural but adjectives/participles stay singular and agree with the person:
  `Είστε έτοιμος, κύριε Νίκο;` `Είστε κουρασμένη, κυρία Ελένη;`
- Forms of address: `κύριε` + first name or surname in the vocative (`κύριε Γιώργο`, `κύριε Παπαδόπουλε`), `κυρία` + name
  (`κυρία Μαρία`), never "κύριε" alone in a greeting to a known person when the name is known.
- Switching εσύ ↔ εσείς is taught explicitly in u1 (εσείς), u10 (requests) and u42 (register).

### 1.7 Punctuation and quotes
- Greek question mark is `;` – type the ordinary semicolon U+003B (U+037E is turned into it anyway). Never `?` in Greek text.
- `!` as in English; no inverted marks. The raised dot `·` (U+00B7) only at B2–C1 and rarely; never at A1–A2.
- Quotes `«…»`, nested `“…”`; reported speech in readings: `Η μητέρα του λέει: «Έλα, Νίκο!»`.
- Commas like English, **not like Russian**: no comma before `ότι`, `πως`, `να`, `αν` (whether) or a defining `που`;
  comma before a non-defining `που`/`ο οποίος`, before `αλλά`, after a fronted subordinate clause.
- Vocative is separated by commas: `Γεια σου, Μαρία!` `Έλα, Κώστα.`
- Dash `–` with spaces (never `—`). Ellipsis `…`. Apostrophe elision (`σ' αγαπώ`, `θα 'ρθω`, `το 'χω`) only in fixed phrases
  and in casual speech from B2, mainly u42, u45, u50.
- Russian translations: en dash «–», quotes «», natural native Russian. English: straight or curly quotes as in the Spanish file.

### 1.8 Names and places
Female names (nominative = vocative = accusative):
Μαρία María · Ελένη Eléni · Κατερίνα Katerína · Σοφία Sofía · Άννα Ánna · Δήμητρα Dímitra · Χριστίνα Hristína ·
Ειρήνη Iríni · Γεωργία Yeoryía · Αγγελική Angelikí · Δέσποινα Déspina · Νίκη Níki · Φωτεινή Fotiní · Βασιλική Vasilikí ·
Ζωή Zoí · Μαρίνα Marína · Στέλλα Stélla · Αλεξάνδρα Aleksándra · Παναγιώτα Panayóta · Ευγενία Evyenía.

Male names (nominative / vocative = accusative):
Γιώργος/Γιώργο Yórgos · Νίκος/Νίκο Níkos · Κώστας/Κώστα Kóstas · Γιάννης/Γιάννη Yánnis · Δημήτρης/Δημήτρη Dimítris ·
Παναγιώτης/Παναγιώτη Panayótis · Βασίλης/Βασίλη Vasílis · Χρήστος/Χρήστο Hrístos · Θανάσης/Θανάση Thanásis ·
Μιχάλης/Μιχάλη Mihális · Σπύρος/Σπύρο Spíros · Αντώνης/Αντώνη Andónis · Στέλιος/Στέλιο Stélios · Πέτρος/Πέτρο Pétros ·
Άρης/Άρη Áris · Λευτέρης/Λευτέρη Leftéris · Μανώλης/Μανώλη Manólis · Τάσος/Τάσο Tásos · Παύλος/Παύλο Pávlos ·
Στάθης/Στάθη Státhis.

Surnames (from B1 on, for formal scenes): Παπαδόπουλος / Παπαδοπούλου (f), Παπαδάκης / Παπαδάκη (f), and the invariable
Γεωργίου, Νικολάου, Οικονόμου, Ιωάννου, Αλεξίου, Δημητρίου.

Names always take the article in sentences (`Ο Νίκος είναι εδώ.`, `Είδα τη Μαρία.`), but not in direct address
(`Γεια σου, Νίκο!`) or after `με λένε` (`Με λένε Νίκο.`).

Recurring Spanish characters keep one Greek counterpart everywhere: Ana → Άννα, Elena → Ελένη, Marta → Μαρία,
Lucía → Σοφία, Carmen → Κατερίνα, Laura → Δέσποινα, Clara → Χριστίνα, Sara → Ζωή, Rosa → Ειρήνη, Nuria → Νίκη,
Pablo → Νίκος, Javier → Γιάννης, Diego → Γιώργος, Luis → Κώστας, Tomás → Θανάσης, Leo → Άρης, Bruno → Στέλιος;
foreign visitors Tom, Max → `ο Τομ`, `ο Μαξ` (indeclinable). Other Spanish names: pick from the lists above.

Places (w / "in, to" / r):
η Ελλάδα – στην Ελλάδα – i Elláda · η Αθήνα – στην Αθήνα – i Athína · η Θεσσαλονίκη – στη Θεσσαλονίκη – i Thessaloníki ·
ο Πειραιάς – στον Πειραιά – o Pireás · η Πάτρα – στην Πάτρα – i Pátra · το Ηράκλειο – στο Ηράκλειο – to Iráklio ·
η Λάρισα – στη Λάρισα – i Lárisa · ο Βόλος – στον Βόλο – o Vólos · τα Ιωάννινα – στα Ιωάννινα – ta Ioánnina ·
τα Χανιά – στα Χανιά – ta Haniá · η Καλαμάτα – στην Καλαμάτα – i Kalamáta · το Ναύπλιο – στο Ναύπλιο – to Náfplio ·
η Ρόδος – στη Ρόδο – i Ródos · η Κέρκυρα – στην Κέρκυρα – i Kérkira · η Νάξος – στη Νάξο – i Náksos ·
η Καβάλα – στην Καβάλα – i Kavála · η Κρήτη – στην Κρήτη – i Kríti · το Πήλιο – στο Πήλιο – to Pílio ·
οι Δελφοί – στους Δελφούς – i Delfí · η Πλάκα (old quarter of Athens) – στην Πλάκα – i Pláka · η Κύπρος – στην Κύπρο – i Kípros.
Mapping: Madrid → Αθήνα, Barcelona/Sevilla → Θεσσαλονίκη, Valencia → Πάτρα, Bilbao → Βόλος, other Spanish towns → any of the
above; España → Ελλάδα; Latin America / the Spanish-speaking world → Κύπρος and the Greek diaspora. `η Ρόδος`, `η Νάξος`,
`η Κύπρος` are feminine although they end in -ος (point this out once, u5).
Spread names: u1–u10 mostly the first seven of each list, u11–u20 the next seven, u21–u50 all, 3–5 names per chapter.

### 1.9 Localising content
Food: `ο ελληνικός καφές`, `ο φρέντο`, `το κουλούρι`, `η τυρόπιτα`, `η σπανακόπιτα`, `η μπουγάτσα`, `η φέτα`, `οι ελιές`,
`η χωριάτικη (σαλάτα)`, `ο μουσακάς`, `το σουβλάκι`, `το τζατζίκι`, `τα γεμιστά`, `η φασολάδα`, `οι λουκουμάδες`, `οι μεζέδες`,
`το ούζο`, `το τσίπουρο`. Places: `η λαϊκή` (weekly street market, u4), `το περίπτερο` (kiosk), `η ταβέρνα`, `το καφενείο`,
`το λιμάνι`, `το πλοίο` (island travel, u6/u14), `το ΚΕΠ` is an acronym – avoid; say `η δημόσια υπηρεσία`.
Feasts and customs (u20, u27): `το Πάσχα` (the main feast: `τα κόκκινα αυγά`, `η Ανάσταση`, `Χριστός Ανέστη`), `τα Χριστούγεννα`,
`η Πρωτοχρονιά`, `η βασιλόπιτα`, `τα κάλαντα`, `η γιορτή` (name day – a Greek must), `οι Απόκριες`, `η Καθαρά Δευτέρα`,
`ο Δεκαπενταύγουστος`, `το πανηγύρι`, `η 25η Μαρτίου`, `η 28η Οκτωβρίου`. Wishes: `Χρόνια πολλά!`, `Καλό μήνα!`,
`Καλή όρεξη!`, `Στην υγειά μας!`, `Περαστικά!`, `Καλή επιτυχία!`, `Καλό ταξίδι!` (give them where the Spanish chapter has wishes).
No brands, chains, apps, car makes, newspapers, TV channels, parties or real politicians; no famous living people. Historical
figures of antiquity may be mentioned in u37, u46, u50 only (Σωκράτης, Όμηρος), never as speakers.

### 1.10 Spanish things Greek does not have – and what to do
| Spanish reference has | In Greek chapters |
|---|---|
| ser / estar | one verb `είμαι`; no distinction to teach. Spanish words `estar`, `estar bien` → reuse `είμαι` (u1). |
| hay | `υπάρχει / υπάρχουν` (u5); `έχει` (colloquial "there is") only from B1. |
| infinitive (quiero comer) | Greek has none: `θέλω να φάω` – both verbs agree with the person (u10). |
| ir a + inf, futuro | `θα` + verb (u14 simple, u20 continuous). |
| pretérito indefinido / imperfecto | αόριστος / παρατατικός (u16, u17, u18) – a close match; use the Spanish notes as an idea only. |
| perfecto (he comido) | παρακείμενος `έχω φάει` is narrower; "I've just eaten" is `μόλις έφαγα` (aorist) (u21). |
| subjuntivo | no separate mood in endings: `να`/`ας`/`θα` + perfective or imperfective form; Spanish subjunctive topics become να-clauses, aspect and conditionals. |
| gerundio (estoy comiendo) | present tense for "now" (`τρώω τώρα`); the -οντας form only for "by/while doing" (u23). |
| reflexive se | middle voice -ομαι (`πλένομαι`, `ντύνομαι`) or `τον εαυτό μου` (u40). |
| tú / usted / vosotros / ustedes | εσύ / εσείς / εσείς / εσείς (1.6). |
| se lo, le, lo | clitics `μου/σου/του…` + `το/τον/την…`, indirect first: `σου το δίνω` (u13, u28). |
| gustar | `μου αρέσει / αρέσουν` – the same structure (u8). |
| voseo, leísmo (u50) | not applicable; use Greek topics of u50. |
| two genders | three: masculine, feminine, **neuter** (u2). |
| no cases | four cases: nominative, accusative, genitive, vocative – the heart of Greek grammar (u1 → u15 → B2). |

What Greek adds and the plan teaches: cases with article and noun endings, vocative; the **aspect pair** (imperfective /
perfective stem) in every form except the present; the augment and stress shift in the past; two verb groups and the
middle voice; clitic pronouns before the verb and after imperatives; `να` instead of the infinitive; final -ν; learned
(katharevousa) forms and set phrases at B2–C1; diminutives; spelling of the many /i/ and /e/ letters.

### 1.11 Core words and who owns them
These words are taught **only** in the chapter shown. If the Spanish chapter has an equivalent elsewhere, do not add it there –
use it freely in sentences after its chapter, and pick another theme word to keep the count. Ids in brackets.
- **u1**: `γεια σου` (ya_sou), `γεια σας` (ya_sas), `καλημέρα`, `καλησπέρα`, `καληνύχτα`, `αντίο`, `τα λέμε`, `παρακαλώ`,
  `ευχαριστώ`, `συγγνώμη`, `ναι`, `όχι`, `και`, `ή` (i_or), `αλλά`, `δεν`, `εγώ`, `εσύ`, `εσείς`, `εμείς`, `είμαι`, `μου`,
  `με λένε`, `λέγομαι`, `πώς` (pos), `τι κάνεις;`, `καλά`, `πολύ`, `από`, `από πού` (apo_pou), `ο κύριος`, `η κυρία`,
  `χαίρω πολύ`, `ο καφές`, `το τσάι`.
- **u2**: `αυτός, αυτή, αυτό` (aftos), `αυτοί, αυτές, αυτά` (afti), `σου`, `του`, `της`, `μας`, `σας`, `τους`, `έχω`,
  `ένας, μια, ένα` (enas – "a, an; one"), `ποιος, ποια, ποιο` (pios), `τι` (ti), `το σπίτι`.
- **u3**: `θέλω`, `θα ήθελα`, `τρώω`, `πίνω`, `με` (me – with), `χωρίς`, `για` (ya – for), `λίγο`, `ακόμα`, `το νερό`, `το ψωμί`.
- **u4**: numbers `μηδέν` … `είκοσι` (without ένας), `πόσο` (poso), `πόσο κάνει;`, `πόσα, πόσες` → one entry `πόσοι, πόσες, πόσα`
  (posi), `το ευρώ`, `το λεπτό` (cent / minute), `φτηνός`, `ακριβός`, `κάτι άλλο`.
- **u5**: `πού` (pou), `εδώ`, `εκεί`, `σε` (se), `υπάρχει`, `κοντά`, `μακριά`, `δίπλα`, `απέναντι`, `μπροστά`, `πίσω`,
  `δεξιά`, `αριστερά`, `ευθεία`, `ξέρω`.
- **u6**: `πηγαίνω`, `πάω`, `έρχομαι`, `φεύγω`, `φτάνω`, `περιμένω`, `το εισιτήριο`, `μέχρι`.
- **u7**: `μιλάω`, `μπορώ`, `ξυπνάω`, `σηκώνομαι`, `κοιμάμαι`, `δουλεύω`, `πάντα`, `συνήθως`, `συχνά`, `μερικές φορές`,
  `ποτέ` (pote – never), `πότε` (→ id `pote_when`), `κάθε`, `η ώρα`, `τι ώρα;` (ti_ora).
- **u8**: `μου αρέσει` (mou_aresi), `αγαπάω`, `γιατί` (yati – why/because), `επειδή`, `παίζω`, `διαβάζω`, `ακούω`, `βλέπω`.
- **u9**: `φοράω`, `ο καιρός`, `κάνει κρύο`, `κάνει ζέστη`, `βρέχει`, `χιονίζει`.
- **u10**: `να` (na), `μπορείτε να…;` is a sentence, not a word; `το δωμάτιο`, `το κλειδί`.
- **u11**: `εκείνος, εκείνη, εκείνο` (ekinos), `τόσο`, `πολύς, πολλή, πολύ` (polis).
- **u12**: `πρέπει`, `βάζω`, `κόβω`. **u14**: `θα` (tha), `κάτι`, `τίποτα`, `κάποιος, κάποια, κάποιο`, `κανένας, καμία, κανένα`,
  `όλος, όλη, όλο`. **u15**: `πιο`, `καλύτερος, καλύτερη, καλύτερο`, `χειρότερος…`. **u16**: `χθες`, `προχθές`, `πέρσι`.
  **u18**: `όταν`, `ενώ`. **u19**: `εδώ και`, `πριν`, `μετά`. **u20**: `ας`, `αύριο`. **u22**: `που` (pou_rel).
  **u23**: `ότι` (oti), `πως` (pos_oti). **u26**: `αν` (an), `μην` (min). **u27**: `ο οποίος, η οποία, το οποίο` (o_opios).

### 1.12 Grammar notes, examples, drills
- Title `{"en", "ru"}` in the Spanish style: `"To be: είμαι"` / `"Глагол είμαι – «быть»"`. Note: 2–5 short plain sentences
  (A1–A2), up to 6–8 at B2–C1; Greek forms in Greek script; at u1–u3 a romanization may follow in parentheses.
- `table`: rows of 2–3 cells with Greek forms (person + form, or case + article + noun). 3+ examples, 6–8 drills;
  each drill has exactly one `___`, 3–4 options of the same kind (forms of one verb, articles of one case, etc.).
- Drill sentences use the chapter's and earlier vocabulary only. `why` is one short line: `εσείς → είστε`, `τον + -ο: τον Νίκο`.
- Answers are checked without the tonos, so do not put accent-only variants into `alt`; do put real variants:
  `μιλάμε/μιλούμε`, `ακούνε/ακούν`, `θέλω/θα ήθελα` where both are natural, word-order variants, `δε/δεν` when natural.

## 2. Grammar plan (u1–u50)

Format: **uN · level · theme – place** (Spanish sizes: words · sentences · dialog lines · reading lines), then the topics:
`id` – English title – what it covers. Ids and order are final. Put each grammar id into the section where it fits best.

### A1 (u1–u10)
**u1 · A1 · greetings, names, polite words – cafe** (64 · 30 · 9 · 10)
- `el_eimai_present` – To be: είμαι – είμαι, είσαι, είναι, είμαστε, είστε, είναι; the pronoun is usually dropped; polite εσείς είστε to one person; negation `δεν` before the verb; questions keep word order and end in `;`.
- `el_me_lene` – My name is…: με λένε – `Με λένε Νίκο / Μαρία` (male names lose -ς after it), `Πώς σε λένε; / Πώς σας λένε;`, `Λέγομαι Νίκος`, `Είμαι ο Νίκος` (with the article).

**u2 · A1 · family, "this is…" – home** (70 · 30 · 8 · 9)
- `el_gender_articles` – Three genders: ο, η, το – the definite article in the nominative and the typical endings (m -ος -ας -ης, f -α -η, n -ο -ι -μα); `ένας, μια, ένα`; `Αυτός είναι ο αδερφός μου`.
- `el_echo_possessives` – To have: έχω, and my, your: μου, σου – present of έχω; possessive clitics after the noun with the article: `η μητέρα μου`, `ο σκύλος της`, `τα παιδιά τους`.

**u3 · A1 · food and drink, ordering – bakery** (71 · 30 · 8 · 9)
- `el_plural_nominative` – Plurals: οι, τα – nominative plural of the article and main noun types: -ος → -οι, -ας/-ης → -ες, -α/-η → -ες, -ο → -α, -ι → -ια, -μα → -ματα.
- `el_thelo_accusative` – I want…: θέλω + accusative singular – θέλω/θέλεις…; the object takes `τον/την/το`, masculine nouns lose -ς (`τον καφέ`, `έναν καφέ`), feminine and neuter look the same; polite `θα ήθελα`.

**u4 · A1 · numbers 1–20, prices, buying – market** (69 · 30 · 9 · 9)
- `el_numbers_agreement` – Numbers 1–20 – the numbers; `ένας/μία/ένα`, `τρεις/τρία`, `τέσσερις/τέσσερα` agree with the noun, the rest never change; `Πόσο κάνει; Κάνει δύο ευρώ. Πόσο κάνουν;`, `ένα κιλό ντομάτες`.
- `el_adjective_agreement` – Adjectives agree – -ος/-η/-ο and -ος/-α/-ο in nominative and accusative, singular and plural; adjective between article and noun: `το φρέσκο ψωμί`, `οι ώριμες ντομάτες`.

**u5 · A1 · in town, where is…, places – post** (78 · 30 · 8 · 10)
- `el_se_contractions` – In, at, to: σε + article – `στο, στον, στη(ν), στα, στους, στις` with the accusative; final -ν; `δίπλα στο`, `κοντά στη`, `απέναντι από`, `μπροστά από`, `πίσω από`; `Πού είναι…;`.
- `el_yparchei` – There is: υπάρχει / υπάρχουν – `Υπάρχει φαρμακείο εδώ κοντά;` (indefinite, no article) vs `Πού είναι το φαρμακείο;` (known thing); `Δεν υπάρχει…`.

**u6 · A1 · travel and transport, tickets – station** (74 · 30 · 9 · 9)
- `el_present_group_a` – Present tense of -ω verbs – endings -ω -εις -ει -ουμε -ετε -ουν(ε) on `γράφω, μένω, φεύγω, φτάνω, περιμένω`; irregular short `πάω, λέω, τρώω, ακούω` (πας, λες, τρως).
- `el_transport_me_apo` – By bus, from… to… – `με το λεωφορείο / με το τρένο / με τα πόδια`, `από… μέχρι / ως…`, `για` (destination of tickets: `ένα εισιτήριο για την Πάτρα`); `έρχομαι` as a fixed verb.

**u7 · A1 · days, time, daily routine – school** (65 · 30 · 8 · 9)
- `el_present_group_b` – Verbs in -άω and -ώ – `μιλάω: μιλάς, μιλάει, μιλάμε, μιλάτε, μιλάνε` and `μπορώ: μπορείς, μπορεί, μπορούμε, μπορείτε, μπορούν`; which common verbs belong to each.
- `el_telling_time` – What time is it? – `Τι ώρα είναι; Είναι δύο και μισή / τρεις παρά τέταρτο / μία και δέκα`; `στις οκτώ`, `στη μία`; days with the accusative `τη Δευτέρα, το Σάββατο`; `το πρωί, το βράδυ, κάθε μέρα`.

**u8 · A1 · likes, hobbies, free time – park** (78 · 30 · 8 · 9)
- `el_mou_aresei` – I like: μου αρέσει – the liker in the clitic (`μου, σου, του, της, μας, σας, τους`), the liked thing is the subject: `μου αρέσει το ποδόσφαιρο`, `μου αρέσουν οι ταινίες`; with a verb `μου αρέσει να διαβάζω`; `Γιατί; – Επειδή…`.
- `el_middle_present` – Verbs in -ομαι – present of `έρχομαι, κάθομαι, σηκώνομαι, βαριέμαι, κοιμάμαι, θυμάμαι`: -ομαι -εσαι -εται -όμαστε -εστε -ονται and -άμαι -άσαι -άται -όμαστε -άστε -ούνται.

**u9 · A1 · clothes, colours, weather – shop** (84 · 30 · 8 · 10)
- `el_colours` – Colours – declined colours `άσπρος, μαύρος, κόκκινος, πράσινος, κίτρινος, γαλάζιος` vs invariable `μπλε, γκρι, ροζ, καφέ, μωβ, πορτοκαλί`; `τι χρώμα;`, `ένα κόκκινο φόρεμα, τα μπλε παπούτσια`.
- `el_weather_impersonal` – The weather – `κάνει κρύο / ζέστη / καλό καιρό`, `βρέχει, χιονίζει, φυσάει, έχει ήλιο / συννεφιά`; `κρυώνω, ζεσταίνομαι` (I'm cold / hot).

**u10 · A1 · at the hotel, requests, help – hotel** (67 · 30 · 9 · 10)
- `el_na_subjunctive` – Can I…? I want to…: να + verb – no infinitive in Greek: `θέλω να, μπορώ να` + a verb in the same person; the short (perfective) forms of 12 everyday verbs as vocabulary: `να πάω, να δω, να φάω, να πιω, να κλείσω, να πληρώσω, να έρθω, να μείνω, να ρωτήσω, να αφήσω, να πάρω, να κάνω`; `Μπορείτε να…;`.
- `el_accusative_prepositions` – For two nights, with breakfast: prepositions + accusative – `για, με, χωρίς, από, σε` + accusative singular and plural (`τους, τις, τα`; -ους, -ες, -α): `για δύο νύχτες`, `με μπάνιο`, `χωρίς πρωινό`, `για τους φίλους μου`.

### A2 (u11–u20)
**u11 · A2 · shopping and clothes – shop** (53 · 36 · 10 · 10)
- `el_demonstratives` – This one, that one: αυτός, εκείνος – demonstrative + article + noun (`αυτό το φόρεμα`, `εκείνη η τσάντα`), all cases in sg/pl; `αυτό εδώ / εκείνο εκεί`; `ποιο από τα δύο;`.
- `el_object_pronouns` – I'll take it: το, τον, την – weak object pronouns `με, σε, τον, την, το, μας, σας, τους, τις, τα` before the verb: `Το παίρνω. Τα δοκιμάζω. Δεν τον ξέρω.`; with να: `Μπορώ να το δοκιμάσω;`.

**u12 · A2 · cooking and recipes – market** (65 · 36 · 9 · 11)
- `el_imperative` – Cut, mix, add: the imperative – perfective imperative sg/pl `κόψε/κόψτε, βάλε/βάλτε, ανακάτεψε/ανακατέψτε, πάρε/πάρτε, φέρε/φέρτε`; imperfective for ongoing action `ανακάτευε`; plural is also the polite form; clitic after it: `βάλ' το, κόψτε τα`.
- `el_prepei_na` – You have to: πρέπει να – impersonal `πρέπει να` + verb in any person; `δεν πρέπει να`; `χρειάζεται να`, `χρειάζομαι` + noun; quantities `λίγο αλάτι, μερικές ντομάτες, ένα κουτάλι ζάχαρη`.

**u13 · A2 · body and health, the doctor – pharmacy** (77 · 36 · 10 · 10)
- `el_me_ponaei` – It hurts: με πονάει – `πονάει το κεφάλι μου / με πονάει ο λαιμός μου / πονάνε τα πόδια μου`, `έχω πυρετό / βήχα / πονοκέφαλο`, `κρυολόγησα` (fixed), `Τι έχετε; Πού πονάτε;`.
- `el_indirect_pronouns` – Give me…: μου, σου, του as indirect objects – weak genitive pronouns for "to me, to you" before the verb: `Μου δίνετε μια ασπιρίνη; Θα του γράψω` (θα as fixed), after the imperative `δώστε μου`; strong forms `σε μένα, σε σένα` for emphasis.

**u14 · A2 · holidays and travel plans – station** (71 · 36 · 9 · 10)
- `el_simple_future` – We'll go: θα + perfective – `θα πάω, θα μείνουμε, θα κλείσω, θα πάρω, θα δούμε`; the perfective stem (-σ-, -ψ-, -ξ-) of regular verbs and the common irregulars; negation `δεν θα`.
- `el_indefinite_negative` – Something, nothing, nobody – `κάτι, τίποτα, κάποιος, κανένας/καμία/κανένα, κάπου, πουθενά, όλοι/όλα`; double negation `Δεν ξέχασα τίποτα. Δεν ήρθε κανείς.`.

**u15 · A2 · my town, directions, services – post** (62 · 36 · 9 · 10)
- `el_genitive` – Of: the genitive case – article `του, της, του, των` and noun endings sg/pl of the main types: `το κέντρο της πόλης`, `η στάση του λεωφορείου`, `η οδός Ερμού`, `τα γραφεία του δήμου`; stress shift (`του δρόμου`, `των ανθρώπων`).
- `el_comparison` – Quieter than, the best – `πιο ήσυχος από / παρά`, synthetic `μεγαλύτερος, μικρότερος, καλύτερος, χειρότερος`; superlative with the article `ο πιο ήσυχος δρόμος`, `η καλύτερη γειτονιά`; `τόσο… όσο`.

**u16 · A2 · last weekend, telling what happened – home** (52 · 36 · 9 · 11)
- `el_aorist_regular` – Simple past (αόριστος): regular verbs – perfective stem + -α -ες -ε -αμε -ατε -αν; stress on the third syllable from the end, augment έ- in two-syllable forms (`έγραψα, έπαιξα, μαγείρεψα, καθάρισα`); -άω/-ώ verbs in -ησα/-ασα (`μίλησα, ξέχασα`).
- `el_aorist_irregular` – Simple past: irregular verbs – `ήμουν/ήμουνα` and `είχα`; `πήγα, ήρθα, είδα, είπα, έφαγα, ήπια, βγήκα, μπήκα, βρήκα, πήρα, έδωσα, έμεινα`; time words `χθες, το Σάββατο, πριν από δύο μέρες`.

**u17 · A2 · jobs and work – school** (72 · 36 · 9 · 10)
- `el_imperfect` – Used to, was doing: the imperfect (παρατατικός) – imperfective stem + -α…: `έγραφα, δούλευα, μιλούσα, μπορούσα`; habits in the past and background (`Τότε δούλευα σε τράπεζα`); `πριν / παλιά / τότε`.
- `el_job_nouns_gender` – Doctor, teacher: job nouns and gender – pairs `ο δάσκαλος/η δασκάλα, ο φοιτητής/η φοιτήτρια, ο υπάλληλος/η υπάλληλος, ο σερβιτόρος/η σερβιτόρα`, common gender `ο/η γιατρός, ο/η δικηγόρος`; `δουλεύω ως / σαν`; `τι δουλειά κάνεις;`.

**u18 · A2 · weather and seasons, nature – park** (61 · 36 · 9 · 10)
- `el_aorist_vs_imperfect` – One event or background? – aorist for completed events, imperfect for scene, weather, repeated actions: `Έβρεχε όταν φτάσαμε. Ενώ περπατούσαμε, είδαμε ένα ελάφι.`; `όταν`, `ενώ`, `ξαφνικά`.
- `el_dates_ordinals` – Months, seasons, dates – months (m, `τον Ιούλιο`), seasons (`την άνοιξη`, `το καλοκαίρι`), dates `στις 15 Αυγούστου` (genitive month), ordinals `πρώτος–δέκατος` agree like adjectives (`η πρώτη μέρα`).

**u19 · A2 · sport and hobbies – park** (68 · 36 · 9 · 11)
- `el_middle_past` – I got tired, I trained: past of -ομαι verbs – aorist in -ηκα (`κουράστηκα, γυμνάστηκα, χάρηκα, σηκώθηκα, κοιμήθηκα`, `ήρθα`, `κάθισα`) and imperfect in -όμουν (`ερχόμουν, θυμόμουν`); `θα κουραστώ` as future.
- `el_time_duration` – For two years, since May, ago – `εδώ και δύο χρόνια` + present (`Παίζω τένις εδώ και δύο χρόνια`), `από τον Μάιο`, `για δύο ώρες` + aorist, `πριν από ένα μήνα`, `κάθε πότε; πόση ώρα;`.

**u20 · A2 · plans, invitations, the future – hotel** (70 · 37 · 9 · 10)
- `el_continuous_future` – I'll be waiting: θα + present form – θα + imperfective for ongoing or repeated future (`θα σε περιμένω`, `θα δουλεύω κάθε Σάββατο`) vs θα + perfective for one event (`θα σε πάρω τηλέφωνο`).
- `el_as_invitations` – Let's…: ας, πάμε, θέλεις να; – `ας πάμε / ας φάμε`, `πάμε για καφέ;`, `θέλεις να έρθεις;`, `γιατί δεν…;`; accepting and refusing: `Ευχαρίστως! Δυστυχώς δεν μπορώ, γιατί…`.

### B1 (u21–u30)
**u21 · B1 · life experiences and memories – home** (114 · 40 · 12 · 11)
- `el_present_perfect` – Have you ever…? (παρακείμενος) – `έχω` + the -ει form (`έχω πάει, έχω δει, έχεις φάει ποτέ…;`); `ποτέ, ήδη, ακόμα δεν, μέχρι τώρα`; where Greek prefers the aorist (`μόλις έφαγα`, past time words).
- `el_pluperfect` – I had already… (υπερσυντέλικος) – `είχα` + the -ει form: `Όταν φτάσαμε, είχαν ήδη φύγει`; order of past events with `πριν, αφού, ήδη`.

**u22 · B1 · feelings and relationships – cafe** (121 · 40 · 12 · 11)
- `el_relative_pou` – The friend that…: που – the invariable relative `που` for people and things in all genders (`ο φίλος που σου είπα`), with a clitic for non-subject roles (`η κοπέλα που της μίλησα`); `που` vs `πού`.
- `el_feelings_clauses` – I'm glad that, I'm afraid that – `χαίρομαι που, λυπάμαι που, στενοχωριέμαι που` (fact), `ελπίζω να, μακάρι να, εύχομαι να` (wish), `φοβάμαι ότι / μήπως / μη(ν)`.

**u23 · B1 · studies and learning – school** (125 · 40 · 12 · 11)
- `el_oti_vs_na` – ότι or να? – `ότι/πως` after saying, thinking, knowing (fact); `να` after wanting, advising, trying, beginning (`σου προτείνω να, προσπαθώ να, μαθαίνω να`); `είναι σημαντικό / καλύτερα να`.
- `el_gerund_ontas` – By studying: the -οντας form – active participle in -οντας/-ώντας (invariable): `Μαθαίνεις διαβάζοντας`, `Ακούγοντας μουσική, διάβαζα`; same subject as the main verb.

**u24 · B1 · working life, a job interview – post** (115 · 40 · 13 · 12)
- `el_conditional_polite` – Would: θα + imperfect – `θα ήθελα, θα μπορούσα, θα έπρεπε, θα προτιμούσα`; politeness, wishes and advice (`Θα έπρεπε να στείλεις το βιογραφικό σου`).
- `el_passive_present` – Wanted: present passive in -ομαι/-εται – `Ζητείται σερβιτόρος`, `απαιτείται εμπειρία`, `προσφέρεται μισθός`, `η θέση πληρώνεται καλά`; agent `από` + accusative.

**u25 · B1 · media, news, the internet – museum** (130 · 40 · 12 · 11)
- `el_reported_speech` – She said that…: reported speech – `είπε ότι`, `ρώτησε αν / πού / πότε`, `μου είπε να` (command); tenses usually stay as spoken; changes of person and time words (`εκείνη τη μέρα, την επόμενη`).
- `el_passive_aorist` – It was announced: passive aorist and future – -θηκα/-τηκα/-στηκα: `ανακοινώθηκε, δημοσιεύτηκε, συνελήφθη` (learned, recognise only), `θα μεταδοθεί`; news style.

**u26 · B1 · environment and the city – park** (125 · 40 · 12 · 10)
- `el_negative_imperative` – Don't: μην + verb – `μην πετάς / μην πετάξεις / μην πετάτε σκουπίδια`; aspect in prohibitions; `δεν` vs `μην` (also `να μην`); notices: `Απαγορεύεται…`.
- `el_temporal_future` – When it's over, if it rains: όταν/αν + perfective – the perfective form (not θα) after `όταν, αν, μόλις, πριν (να), μέχρι να, αφού` about the future: `Όταν τελειώσει το πάρκο, θα…`, `Αν βρέξει, θα μείνουμε μέσα`.

**u27 · B1 · traditions, festivals, culture – market** (133 · 40 · 12 · 11)
- `el_relative_o_opoios` – Which, in which: ο οποίος – `ο οποίος, η οποία, το οποίο` in all cases, after prepositions (`το χωριό στο οποίο`, `η γιαγιά με την οποία`); `όπου`, `ό,τι`, `όποιος`; register vs `που`.
- `el_participle_menos` – Dyed eggs: the -μένος participle – passive perfect participle as an adjective: `βαμμένα αυγά, στολισμένο δέντρο, ψημένο αρνί, κλειστός/κλεισμένος`; `είναι + -μένος` for a state.

**u28 · B1 · travel problems and complaints – station** (125 · 40 · 12 · 10)
- `el_genitive_prepositions` – Because of, instead of – `λόγω` + gen, `εξαιτίας` + gen, `αντί για`, `μετά από`, `κατά τη διάρκεια` + gen, `παρά τα…`, `σχετικά με`; `η καθυστέρηση της πτήσης`.
- `el_double_clitics` – Send it to me: two clitics – order indirect + direct: `μου το είπε`, `θα σας τα στείλουμε`; after imperatives and gerunds: `δώσ' μου το / δώστε μου το`, `στείλτε μας τα`.

**u29 · B1 · health and lifestyle – pharmacy** (123 · 40 · 13 · 10)
- `el_conditional_real` – If you sleep more… – real conditions: `αν` + present → present (general truth), `αν` + perfective → θα / imperative (`Αν κόψεις το κάπνισμα, θα νιώσεις καλύτερα`); `εάν`; `αλλιώς`.
- `el_probability_tha` – He must be tired: θα of probability – `θα είναι κουρασμένος`, `θα κοιμήθηκε νωρίς`, `θα έχει φύγει`; `μάλλον, ίσως, μπορεί να, πρέπει να` (= must be).

**u30 · B1 · stories, films and books – museum** (121 · 40 · 12 · 10)
- `el_narrative_connectors` – Then, in the end: telling a story – `στην αρχή, πρώτα, ύστερα, έπειτα, μόλις, αφού, καθώς, ώσπου, τελικά, στο τέλος`; mixing aorist, imperfect and pluperfect in one story.
- `el_adjectives_irregular` – Honest, deep: adjectives in -ής and -ύς – `ειλικρινής, -ές` (`ο ειλικρινής ήρωας, τα ειλικρινή λόγια`), `βαθύς, βαθιά, βαθύ`, `πολύς, πολλή, πολύ`, `-ής, -ιά, -ί` colour adjectives (`σταχτής, πορτοκαλής`).

### B2 (u31–u40)
**u31 · B2 · opinions and debate – cafe** (150 · 48 · 13 · 10)
- `el_opinion_mood` – I (don't) think that… – `νομίζω / πιστεύω ότι` vs `δεν νομίζω ότι / δεν πιστεύω να`, `αμφιβάλλω αν / αν και`, `είναι πιθανό / απίθανο να`, `μου φαίνεται ότι`; softening with `μήπως`.
- `el_concessive` – Although, even if – `αν και, παρόλο που, μολονότι, ακόμα κι αν, έστω κι αν, ωστόσο, όμως, πάντως`; position and punctuation; `Έχεις δίκιο, αλλά…`.

**u32 · B2 · society and change – school** (157 · 48 · 13 · 11)
- `el_passive_all_tenses` – Has been changed: passive in all tenses – `έχει αλλάξει` (intransitive) vs `έχει αλλαχτεί` (passive); passive perfect `έχει θεσπιστεί`, imperfect `χτιζόταν`, continuous future `θα συζητείται`; agent `από`.
- `el_abstract_nouns_learned` – Change, growth: nouns in -ση, -ξη, -ψη, -μα, -ος – `η εξέλιξη / της εξέλιξης (εξελίξεως)`, `η άποψη`, `το ζήτημα / του ζητήματος`, `το μέγεθος / του μεγέθους`, `το γεγονός / του γεγονότος`.

**u33 · B2 · science and technology – museum** (150 · 48 · 12 · 10)
- `el_conditional_unreal` – If we had…, we would… – present unreal: `αν` + imperfect, `θα` + imperfect: `Αν είχαμε περισσότερα δεδομένα, θα ξέραμε…`; vs real conditions; `αν δεν υπήρχε…`.
- `el_word_formation` – Tele-, auto-, -logy: building words – prefixes `τηλε-, αυτο-, αντι-, υπερ-, πολυ-, μικρο-, προ-, επανα-` and suffixes `-λογία, -λόγος, -ικός, -ποίηση`: `η τεχνητή νοημοσύνη, ο ερευνητής, η αυτοματοποίηση`.

**u34 · B2 · money, economy, consumption – shop** (151 · 48 · 12 · 10)
- `el_future_perfect` – I will have paid: θα έχω + -ει – `Μέχρι το τέλος του μήνα θα έχω ξοδέψει…`; also probability about the past (`θα έχει πληρώσει ήδη`).
- `el_big_numbers` – Thousands, percentages – `εκατό/εκατόν, διακόσια…, χίλια / δύο χιλιάδες, ένα εκατομμύριο, ένα δισεκατομμύριο` with gender agreement (`τριακόσιες χιλιάδες ευρώ`), `τοις εκατό`, decimals `3,5`, `μισό, ενάμισης, το ένα τρίτο`.

**u35 · B2 · law, rules, rights – post** (149 · 48 · 12 · 11)
- `el_modal_impersonal` – It is forbidden to… – `επιτρέπεται / απαγορεύεται / προβλέπεται / δικαιούται / οφείλει / υποχρεούται να`; `έχω το δικαίωμα να`, `είναι υποχρεωτικό να`; personal vs impersonal forms.
- `el_conditional_conjunctions` – Provided that, unless – `εφόσον, εκτός αν / εκτός εάν, με την προϋπόθεση ότι / να, σε περίπτωση που, για να, χωρίς να, ώστε να`.

**u36 · B2 · arts and literature – museum** (152 · 49 · 12 · 11)
- `el_san_na` – As if: σαν να, λες και – `Ζωγραφίζει σαν να ονειρεύεται`, `Μιλούσε λες και ήταν ηθοποιός`; tense after them; `σαν` + noun in comparisons.
- `el_clitic_doubling` – That book I've read: clitic doubling and emphasis – fronted object + clitic: `Το βιβλίο αυτό το διάβασα δύο φορές`, `Τη Μαρία τη γνωρίζω`; doubling of indirect objects `Του το έδωσα του Γιάννη`; word order for focus.

**u37 · B2 · history and memory – museum** (148 · 48 · 12 · 12)
- `el_unreal_past` – If it had…, it would have… – `αν είχε + -ει, θα είχε + -ει` (`Αν είχαν φτάσει νωρίτερα, θα είχαν κερδίσει`), and the spoken past unreal with imperfects (`αν το ήξερα, θα ερχόμουν`).
- `el_centuries_eras` – In the 5th century BC – ordinals up to 100 (`ο εικοστός αιώνας, τον 19ο αιώνα`), `π.Χ. / μ.Χ.`, decades `τη δεκαετία του '60`, `στις αρχές / στα μέσα / στα τέλη` + gen.

**u38 · B2 · work: meetings, emails, negotiation – hotel** (155 · 48 · 12 · 10)
- `el_reported_requests` – He asked us to…: reported requests – `ζήτησε να, πρότεινε να, μας είπε να, μας παρακάλεσε να, συμφώνησαν να`; with clitics and perfective vs imperfective (`να στέλνουμε / να στείλουμε`).
- `el_polite_softening` – Could you possibly…? – `θα μπορούσατε να…, θα σας παρακαλούσα να…, μήπως θα μπορούσατε…;, θα ήταν δυνατόν να…;`; email formulas `Σας ευχαριστώ εκ των προτέρων`, `Με εκτίμηση`.

**u39 · B2 · global issues, climate, migration – station** (153 · 48 · 12 · 10)
- `el_cause_result` – Because, so that, as a result – cause `επειδή, γιατί, αφού, καθώς, εφόσον, λόγω του ότι`; result `οπότε, γι' αυτό, επομένως, με αποτέλεσμα να, ώστε (να)`; purpose `για να`.
- `el_quantifiers` – Most, few, each – `οι περισσότεροι, ελάχιστοι, αρκετοί, μερικοί, όλοι, ολόκληρος, κάθε / καθένας, ο καθένας`, `η πλειονότητα / η μειονότητα των…`; agreement with the noun.

**u40 · B2 · mind and wellbeing – pharmacy** (143 · 48 · 12 · 11)
- `el_verbs_of_change` – Become, start, stop – `γίνομαι, καταλήγω να, αρχίζω να, συνεχίζω να, σταματάω να, συνηθίζω να, κόβω` + imperfective after phase verbs (`άρχισα να τρέχω`); `έχω αρχίσει να`.
- `el_reflexive_reciprocal` – Myself, each other – `ο εαυτός μου` in all cases (`φροντίζω τον εαυτό μου`), `μόνος μου`, reciprocal `ο ένας τον άλλον`, middle reciprocal verbs `αγαπιούνται, βλέπονται, μιλιούνται`.

### C1 (u41–u50)
**u41 · C1 · idioms and figurative speech – cafe** (166 · 58 · 12 · 10)
- `el_idiom_clitics` – Τα κατάφερα: idioms with "empty" clitics – fixed feminine/neuter clitics with no antecedent: `τα κατάφερα, τα παράτησα, την πάτησα, τα έκανε θάλασσα, τα βρήκαμε, την έκανε` (slipped away); how to conjugate them.
- `el_similes` – As cold as ice: similes – `σαν` + noun (`κοιμάται σαν πουλάκι`), `σαν να`, `πιο… κι από`, `όσο… τόσο…`, `κάτι σαν…`; fixed comparisons (`ήσυχος σαν αρνάκι`, `γερός σαν ταύρος`).

**u42 · C1 · register: formal and casual, politeness – hotel** (172 · 65 · 11 · 11)
- `el_formal_address` – Dear Sir or Madam: formal register – εσείς and titles (`κύριε / κυρία` + vocative, `Αξιότιμε κύριε…, Αγαπητή κυρία…`), formulas `Παρακαλούμε όπως…, Θα ήθελα να σας ενημερώσω ότι…, Παραμένω στη διάθεσή σας`; when to switch to εσύ.
- `el_colloquial_speech` – Hey, come on: casual speech – particles `ρε, μωρέ, βρε, ε, άντε, έλα, λοιπόν, δηλαδή`; elisions `θα 'ρθω, το 'χω, μ' αρέσει`; short answers and colloquial forms (`ακούνε, τρώνε`, `δεν ξέρω 'γω`).

**u43 · C1 · academic language, arguing a point – school** (197 · 79 · 12 · 10)
- `el_formal_connectors` – Furthermore, consequently – `επιπλέον, επίσης, εξάλλου, επομένως, συνεπώς, κατά συνέπεια, ωστόσο, εντούτοις, αφενός… αφετέρου, όχι μόνο… αλλά και, με άλλα λόγια, εν κατακλείδι`.
- `el_nominal_style` – The fact that…: nominal style – `το ότι, το να, το γεγονός ότι`, verb → noun (`αυξάνονται οι τιμές → η αύξηση των τιμών`), chains of genitives, impersonal `θεωρείται ότι, διαπιστώνεται ότι`.

**u44 · C1 · politics and public life – post** (169 · 63 · 12 · 11)
- `el_learned_participles` – The participants, the measures taken – learned active participles in -ων/-ουσα/-ον and -οντας as nouns (`οι συμμετέχοντες, ο προεδρεύων`), passive -όμενος/-ούμενος (`ο ενδιαφερόμενος, τα προτεινόμενα μέτρα`), -θείς (`οι εκλεγέντες`, recognise only).
- `el_learned_prepositions` – Under the law: learned prepositions and dative relics – `κατά` + gen/acc, `υπέρ, επί, βάσει, δυνάμει, εντός, εκτός, μέσω` + gen; fixed `εν λόγω, εν τω μεταξύ, εν ανάγκη, επί του θέματος, εις βάρος, κατ' αρχήν, εκ μέρους`.

**u45 · C1 · humour, irony, wordplay – cafe** (164 · 55 · 12 · 10)
- `el_diminutives` – Little coffee, big man: diminutives and augmentatives – `-άκι, -ίτσα, -ούλα, -άκης, -ούλης` (affection, irony: `ένα καφεδάκι, μια δουλίτσα`), augmentatives `-αρος, -άρα, -ούκλα` (`ο ψηλέας, η φωνάρα`); gender changes.
- `el_emphatic_exclamations` – What a…!: emphatic and ironic forms – `Τι ωραία! Τι άνθρωπος! Πόσο…!`, `Μια χαρά τα κατάφερες!` (ironic), `Και τι μ' αυτό;`, `Καλά, άσ' το…`, particles `δα, βέβαια, καλά, άραγε`; rhetorical questions.

**u46 · C1 · philosophy and values – museum** (165 · 56 · 12 · 11)
- `el_free_relatives` – Whoever, whatever – `όποιος, ό,τι, όπου, όποτε, όπως, όσος` and `-δήποτε` (`οποιοσδήποτε, οτιδήποτε, οπουδήποτε`); `ό,τι κι αν, όποιος κι αν` + concession; spelling `ό,τι` vs `ότι`.
- `el_abstract_from_adjectives` – The good, justice – `το ωραίο, το δίκαιο, το αληθινό` (neuter adjective as noun), suffixes `-ότητα, -σύνη, -ία, -ισμός` (`η ελευθερία, η δικαιοσύνη, η ταυτότητα, ο ορθολογισμός`).

**u47 · C1 · journalism and persuasion – museum** (166 · 56 · 13 · 11)
- `el_reportative` – Allegedly: distance from a claim – `φέρεται να, φαίνεται να, λέγεται ότι, σύμφωνα με + acc, κατά + acc, όπως αναφέρεται, φημολογείται ότι`; headline style (no article, present for past).
- `el_cleft_focus` – What matters is…: focus constructions – `αυτό που…, εκείνο που…, είναι… που…` (`Ο υπουργός ήταν που το είπε`), `όχι… αλλά…`, `ούτε καν`, topicalisation for persuasion.

**u48 · C1 · business and negotiation – hotel** (171 · 56 · 12 · 11)
- `el_mixed_conditionals` – If we had signed, we would now… – mixed times (`αν είχαμε υπογράψει, τώρα θα…`), `εάν` + subjunctive in proposals, inverted politeness `αν μας επιτρέπετε…`, `στην περίπτωση που, υπό τον όρο ότι`.
- `el_contract_language` – Shall, may: the language of contracts – `υποχρεούται να, δύναται να, οφείλει να, θα πρέπει να`, `να` + 3rd person as an order (`Να καταβληθεί το ποσό…`), passives in -εται, `ο εκμισθωτής / ο μισθωτής`, `δια του παρόντος` (recognise).

**u49 · C1 · psychology and human behaviour – pharmacy** (173 · 56 · 12 · 10)
- `el_aspect_nuance` – να μιλήσεις or να μιλάς? – aspect choice in να, θα, imperative and the past and how meaning changes (one event vs habit, `να του μιλήσεις` vs `να του μιλάς`, `προσπαθούσε` vs `προσπάθησε`); verbs that change meaning by aspect.
- `el_middle_voice_meanings` – One form, four meanings: -ομαι – reflexive (`ντύνομαι`), reciprocal (`χωρίζονται`), passive (`επηρεάζεται από`), emotional deponents (`ντρέπομαι, φοβάμαι, ζηλεύω` vs `ζηλεύομαι`?) – and active/middle pairs with different meaning (`θυμώνω` / `θυμάμαι`, `βρίσκω` / `βρίσκομαι`).

**u50 · C1 · the language itself: dialects, slang, history – market** (175 · 55 · 12 · 11)
- `el_learned_doublets` – Νερό and ύδωρ: learned and everyday doublets – katharevousa and demotic pairs (`ύδωρ/νερό` in compounds `υδραυλικός`, `οίκος/σπίτι` `εκδοτικός οίκος`, `άρτος/ψωμί`, `ιχθύς/ψάρι`), learned genitives `-εως`, `-ούς`; where each is used today.
- `el_spelling_norms` – Why so many ι?: spelling and norms – one sound, many letters (ι η υ ει οι υι; ο ω; ε αι) and the history behind them, monotonic since 1982, tonos and diaeresis, final -ν rule, `ό,τι`, double accent; regional speech (Cretan, Cypriot, northern) recognised, not produced.

## 3. Pitfalls for English and Russian speakers (explain them in the notes where they come up)
- **The article everywhere** (u1, u2): names take it (`ο Νίκος`, `τη Μαρία`), possessives need it (`η μητέρα μου`, not *μητέρα μου*),
  abstract nouns too (`η αγάπη`). Neither English nor Russian does this.
- **No infinitive** (u10): `θέλω να πάω`, `μπορείς να έρθεις;` – both verbs change for the person; *θέλω πάω* and *θέλω να πάει* (for "I") are wrong.
- **Aspect in every form but the present** (u10, u14, u16, u49): Russian speakers have aspect too and can map `να γράψω` ≈ написать,
  `να γράφω` ≈ писать, but Greek has no perfective present: "I'll write" is `θα γράψω`, never present. English speakers must
  learn two stems per verb.
- **The masculine accusative loses -ς** (u3, u10): `τον Νίκο`, `έναν καφέ`, `τον σταθμό`; vocative too: `Νίκο!`, `Κώστα!` –
  learners keep the -ς.
- **Cases live in the article** (u3, u15): Russian speakers expect the ending to carry everything; in Greek the article
  (`ο/τον/του`) often does the work and must never be dropped.
- **Gender does not follow Russian or meaning**: `το κορίτσι`, `το παιδί`, `το αγόρι` are neuter; `η οδός`, `η Ρόδος` feminine
  in -ος; `ο καφές` m, `το νερό` n, `η πόλη` f, `το πρόγραμμα` n.
- **Stress is written and moves** (u1, u15): `ποτέ` (never) vs `πότε` (when), `γέρος` (old man) vs `γερός` (strong);
  `ο άνθρωπος → του ανθρώπου`, `το μάθημα → των μαθημάτων`, `έγραψα → γράψαμε`.
- **One sound, many letters**: /i/ = ι η υ ει οι υι, /o/ = ο ω, /e/ = ε αι; endings carry grammar (`-ει` 3sg verb,
  `-οι` m pl, `-η` f noun, `-ι` n noun). Teach endings, not just sounds.
- **Weak pronouns before the verb** (u11, u13, u28): `Το θέλω`, `Δεν σου το είπα`, but after the imperative and -οντας:
  `Δώσ' το μου`, `βλέποντάς τον`. English and Russian put the object after the verb.
- **Double negation** (u14): `Δεν είδα κανέναν`, `Δεν θέλω τίποτα` – natural for Russian speakers, a trap for English speakers.
  `δεν` with indicative/θα, `μην` with να, imperative and wishes.
- **μου αρέσει works like «мне нравится»** (u8): the thing liked is the subject and the verb agrees with it: `μου αρέσουν οι γάτες`.
  English speakers turn it around.
- **English perfect ≠ Greek perfect** (u19, u21): "I have lived here for five years" = `Μένω εδώ πέντε χρόνια / εδώ και πέντε
  χρόνια` (present); "I've just eaten" = `Μόλις έφαγα` (aorist).
- **Polite εσείς** (u1, u10): plural verb, singular adjective: `Είστε έτοιμη, κυρία Ελένη;` – like Russian «Вы готовы», unlike
  English. Greeks switch to εσύ fast once invited (`Μιλάμε στον ενικό;`).
- **Commas** (u23): no comma before `ότι`, `να`, `πως`, defining `που` – Russian writers add them by habit.
- **ναι = yes, όχι = no**: `ναι` sounds like a "no" to both groups; a lifted chin with `τσου` also means no.

## 4. Checklist for chapter writers
1. Read `docs/COURSE_FORMAT.md`, this plan, then `es/uN.json`. Your file is `app/src/main/assets/course/el/uN.json`: one unit
   object with the same keys as the Spanish one (`id, level, place, title, words, grammar, sentences, dialog, reading,
   sections`), same `id`, `level`, `place`; titles may be adapted to Greece.
2. **Sizes**: words and sentences within ±10% of the Spanish chapter's counts (numbers in section 2); dialog lines and reading
   lines exactly the same number; the same number of dialog and reading questions. Dialog `who`: `pet`/`local`; reading `who`: `text`.
3. **Sections**: the same section keys (`uNs1`…) and the same number as in Spanish, topics as in `sections.json`; every word
   id in exactly one section; each grammar id of this chapter in exactly one section, where it fits best.
4. **Words**: "w" as in 1.3, "g" as in 1.4, "r" as in 1.2 (never empty), ids as in 1.5 – unique in the whole course: never a
   core word owned by another chapter (1.11), never a word that obviously belongs to an earlier chapter's theme; `"k": ""`;
   `"pic"` only when the Spanish counterpart has that key (or another key from `tools/pics.py` that really is the thing).
5. **Grammar**: exactly the two ids of section 2 (no others), notes in en and ru, table, 3+ examples, 6–8 drills, exactly one
   `___` per drill, 3–4 options, answer among them, `why` in both bases.
6. **Sentences, dialog, reading**: Greek written by you for this chapter (not word-for-word from Spanish); only words of this
   and earlier chapters plus at most one new word per line; the chapter's grammar used often; lengths per level
   (A1 3–9 words, A2 5–10, B1 6–14, B2 8–18, C1 8–22); `"tok": []`, `"r"` filled, `"alt"` for real variants (1.12).
7. **Spelling**: monotonic tonos on every polysyllable, final ς, `;` as the question mark, `«»` quotes, final-ν rule,
   names and places from 1.8, address per 1.6, no brands or famous living people.
8. **Translations**: 1–3 natural variants per base; Russian native, en dash «–», never «—»; English plain.
9. **Write and check** with Python (UTF-8, `ensure_ascii=False`, layout like the Spanish file), then run with
   `PYTHONIOENCODING=utf-8`:
   - `python tools/check_course.py el --unit uN`
   - no Latin letters inside Greek words: `python -c "import json,re,sys; d=open(sys.argv[1],encoding='utf-8').read(); print(re.findall(r'\w*[Ͱ-Ͽ][A-Za-z]\w*|\w*[A-Za-z][Ͱ-Ͽ]\w*', d))" app/src/main/assets/course/el/uN.json` must print `[]`.
10. Touch nothing but your own `el/uN.json`; do not run git.
