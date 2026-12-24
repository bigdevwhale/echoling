# Indonesian (id) – teaching plan

Course: `app/src/main/assets/course/id/`, `course.json` = `{"lang": "id", "tts": "id-ID", "spaces": true, "bases": ["en", "ru"]}`.
Target: Standard Bahasa Indonesia (bahasa baku) as spoken and written in Indonesia today, with the everyday spoken
(Jakarta-flavoured, nationwide) forms taught next to the formal ones wherever they differ.
Each chapter writer reads only this plan, `docs/COURSE_FORMAT.md` and the matching Spanish chapter `es/uN.json`.
The Spanish chapter gives the **size, the sections, the scenes and the vocabulary fields**; this plan gives the
**Indonesian conventions and the grammar**. Never copy Spanish grammar topics (ser/estar, articles, gender, subjunctive…).

---

## 1. Conventions

### 1.1 Script and spelling
- Latin script, spelling by **EYD V** (Ejaan yang Disempurnakan, 5th edition, 2022) and KBBI. Use the standard spelling even
  for words people often misspell: *praktik* (not praktek), *apotek* (not apotik), *jadwal* (not jadual), *nasihat*, *risiko*,
  *sekadar*, *silakan* (not silahkan), *izin* (not ijin), *karier*, *kualitas*, *Senin*, *Jumat*, *Februari*, *November*.
- **"r" is always ""** (Latin script). **"k" is always ""**. **"tok" is always []**. No diacritics anywhere.
- Prefix **di-** is joined to the verb (*dibaca, ditulis*); the preposition **di** is written apart (*di rumah, di mana*).
  Same for **ke** (*ke pasar, ke mana*) and ke- prefix (*kedua, kehujanan*).
- Clitics are joined: *-nya, -ku, -mu, ku-, kau-, -lah, -kah, -tah*: *bukunya, rumahku, kaubaca, pergilah, apakah*.
- **pun**: apart after ordinary words (*saya pun, apa pun, siapa pun, di mana pun, kapan pun*), joined in the fixed
  conjunctions *adapun, andaipun, ataupun, bagaimanapun, biarpun, kalaupun, kendatipun, maupun, meskipun, sekalipun,
  sungguhpun, walaupun*.
- Reduplication with a hyphen: *anak-anak, kupu-kupu, sayur-mayur, bolak-balik, berhari-hari, mobil-mobilan*.
- Capitals: days and months (*Senin, Januari*), names of peoples and languages after *bahasa/orang/suku* (*bahasa Indonesia,
  orang Rusia, suku Jawa* – the words *bahasa, orang, suku* stay lowercase). **Anda** always capitalized.
  Kinship words used as address or reference to the listener are capitalized (*Kapan Bapak datang? Terima kasih, Bu.*),
  but lowercase as ordinary nouns (*bapak saya guru*, *ibu Ana*). In "w" these words are lowercase (`bapak`, `ibu`).
- Numbers: thousands with a dot, decimals with a comma: *Rp25.000*, *1,5 kilo*, *3,7 juta*. Currency *Rp* without space.
  Time with a dot: *pukul 07.30*, *jam 19.00*. Dates: *17 Agustus 2026*, *tanggal 5 Mei*. In A1–A2 sentences write
  small numbers and times in words when the exercise is about saying them (*jam setengah delapan*).
- Abbreviations in sentences only the very common ones, spelled as in EYD: *dll.*, *dsb.*, *Jl.* (jalan) – prefer full words.

### 1.2 What goes into the fields
- **"w"**: the word as written, lowercase unless it is always capitalized (*Anda, Indonesia, Senin, Lebaran*). No articles
  (Indonesian has none), no classifier, no *se-*: `kopi`, not `sebuah kopi`. Phrases are allowed as one word:
  `selamat pagi`, `terima kasih`, `apa kabar`, `rumah sakit`, B2–C1 idioms `kambing hitam`.
- **Verbs – the "dictionary form" of this course = the form used in an ordinary neutral statement**, not the bare root
  that KBBI lists:
  - verbs that normally take a prefix go in with it: `membaca`, `menulis`, `bekerja`, `berjalan`, `belajar`, `mengirim`,
    `membeli`, `memasak`, `berbicara`, `menunggu`;
  - base verbs that are used bare stay bare: `makan`, `minum`, `tidur`, `pergi`, `datang`, `pulang`, `masuk`, `keluar`,
    `naik`, `turun`, `duduk`, `mandi`, `tinggal`, `tahu`, `ingat`, `lupa`, `suka`, `mau`, `bisa`, `punya`, `ada`, `ikut`, `tiba`.
  - every derived form is its own word with its own id: `membaca` (to read), `bacaan` (reading text), `pembaca` (reader),
    `terbaca` (legible) are four entries, in the chapters where they are needed. The bare root is listed only if it is
    itself used as a word (`kerja` "work, job", `baca` is NOT listed; colloquial bare verbs live in sentences and "alt").
- **Gender pairs**: Indonesian nouns have no gender. Translate Spanish pairs (*el vecino, la vecina*) as one neutral word
  (`tetangga`). Only the few loan pairs that really exist are written as a pair, male form first:
  `mahasiswa, mahasiswi` (id `mahasiswa_mahasiswi`), `siswa, siswi`, `putra, putri`, `pemuda, pemudi`, `saudara, saudari`,
  `wartawan, wartawati`, `karyawan, karyawati`, `pramugara, pramugari`. Where only one is common, list one
  (`olahragawan` is fine alone; `guru`, `dokter`, `penyanyi` are neutral).
  Natural sex is added only when needed: `adik laki-laki` (younger brother), `kakak perempuan` (older sister).
- **"g" is always ""** – Indonesian has no grammatical gender, number agreement or noun class that needs marking.
- **"t"**: like the Spanish files: first = main meaning, 1–4 variants, verbs as "to read" / «читать». Mark register in
  brackets: `nggak` → en ["no, not (colloquial)"], ru ["не, нет (разг.)"]; `Anda` → ["you (polite)"], ["вы"].
  For *dia* give "he, she" / «он, она»; for *kita* "we (you and I)" / «мы (включая тебя)», *kami* "we (not you)" / «мы (без вас)».
- **"pic"**: only keys from `tools/pics.py`, only when the word IS that thing (`kopi` → coffee, `nasi` → rice, `bus` → bus).

### 1.3 Word ids
- `[a-z0-9_]`, ASCII, lowercase, made from "w": spaces and hyphens → `_`, commas dropped, no prefix for articles (there are none).
- Homographs: the most common meaning gets the plain id, the other meaning adds an English gloss:
  `bisa` (can) / `bisa_venom`, `apel` (apple) / `apel_rollcall`, `genting` (critical) / `genting_rooftile`, `tahu` (to know) / `tahu_tofu`,
  `buku` (book) / `buku_knuckle`, `kali` (times) / `kali_river`, `sekali` (very, u4) / `sekali_once`, `kerja` (work) is one word, not a homograph.
- Eight examples:
  `selamat_pagi` (selamat pagi) · `terima_kasih` (terima kasih) · `membaca` (membaca) · `anak_anak` (anak-anak) ·
  `rumah_sakit` (rumah sakit) · `mahasiswa_mahasiswi` (mahasiswa, mahasiswi) · `nggak` (nggak) · `anda` (Anda).
- Ids are unique across the whole course. A word that an earlier chapter already lists is **used, not re-listed**.
  See the anchor table (1.10) for who owns the most-shared words. Before finishing, grep the existing `id/u*.json` files
  for your ids; on a clash the lower-numbered chapter keeps the word and you replace yours with another useful word.

### 1.4 Form of address (very important for consistency)
Indonesian avoids "you" pronouns in polite speech and uses address terms instead.
- **"I"**: `saya` by default (narration, polite talk, the pet, all A1–A2 sentences). `aku` between friends, family,
  in diaries and casual messages. `gue` (Jakarta slang) only in u42 and u50.
- **"you" to a stranger, a staff member, anyone older** (default in shops, cafés, hotels, offices):
  `Bapak / Pak` (man), `Ibu / Bu` (woman), `Mas` (young man), `Mbak` (young woman), `Kak` (young adult, neutral, modern cities).
  *Bapak mau minum apa? Mbak, berapa harganya?* With a name: *Pak Budi, Bu Sari, Mbak Rina, Mas Dimas*.
- **`Anda`**: polite neutral "you" for written texts, signs, announcements, forms, ads, quizzes, interviews and when the
  person cannot be addressed by a title. In real speech it sounds distant – do not let locals use it in casual dialogs.
- **`kamu`**: friends, peers, partners, children, people clearly younger. **`kalian`**: you (plural) informal;
  polite plural is `Bapak-Bapak, Ibu-Ibu` / `Bapak dan Ibu` / `Anda sekalian`.
- Switch to **aku/kamu** when the scene is between friends, siblings, classmates, a couple, or a parent speaking to a child.
  The pet ("pet" lines) speaks to locals politely (saya + Pak/Bu/Mas/Mbak) unless the Spanish dialog is clearly a scene
  between friends (then aku/kamu, and from A2 a few colloquial forms).
- Talking about a respected third person: `beliau` (B1+), otherwise `dia`.
- Translations: Bapak/Ibu/Anda/Mas/Mbak as "you" → en "you", ru «вы»; kamu → «ты»; kalian → «вы».
  When the English/Russian prompt says "you" and context allows more than one form, put the other natural forms into "alt"
  (*Anda dari mana?* alt *Bapak dari mana?*, *Kamu dari mana?*).

### 1.5 Formal and everyday spoken forms
- Sentences ("s") use **standard spoken Indonesian** (baku but natural): *tidak, sudah, saja, bagaimana, tetapi, sekali*.
  Their common spoken variants go into **"alt"** so that typed colloquial answers are accepted
  (*Saya tidak tahu.* alt *Saya nggak tahu.*; *Saya bekerja di bank.* alt *Saya kerja di bank.*).
- Dialogs between friends and young people use spoken forms in "s" once the form has been taught as a word:
  `nggak` (tidak, u3), `udah` (sudah, u7), `aja` (saja, u3), `gimana` (bagaimana, u1), `banget` (sekali, u4), `tapi` (tetapi, u1),
  `pengen` (ingin, u3), `kayak` (seperti, u9), `bikin` (membuat, u12), `cuma` (hanya, u11), `gini / gitu` (begini / begitu, u15),
  `ntar` (nanti, u20), `kasih` (beri, u10), `sama` (dengan / kepada, u2), `emang` (memang, u22), and the particles
  `ya, kan, dong, sih, deh, kok, lho, yuk` (owners in 1.10; full grammar in u45).
- The colloquial verb system (nasal *nulis, ngopi, nyari*, suffix *-in*) is taught only in u42; Jakarta *gue/lo* only in u42/u50.
  Before u42, colloquial verbs appear only as plain roots (*Saya kerja*, *Mau makan?*), which is normal speech everywhere.
- Formal written forms (*adalah, merupakan, ialah, telah, mengapa, apabila*, *Dengan hormat*) appear in readings, signs,
  news, letters, and from B1 on in formal scenes.

### 1.6 Punctuation and quotes
- Same marks as English: `. , ? ! : ;`, no inverted marks, no space before `?` or `!`.
- Quotes inside Indonesian text (readings, reported speech): typographic double quotes `“…”`, inner `‘…’`;
  comma or full stop inside the closing quote: *Dia berkata, “Saya capek.”*
- Ellipsis `...` as three dots (as in the Spanish files). Dash in Indonesian text: avoid; use a comma or a colon.
- In "t": English uses `"…"`, Russian uses `«…»` and the en dash `–`, never `—`.
- Particles and tags take a comma: *Ayo, kita pergi! Kamu capek, ya? Sudah, kan?*

### 1.7 Names and places
Use given names alone (many Indonesians have one name), or with *Pak/Bu/Mas/Mbak/Kak*. Mix regions.
- **Female (20)**: Siti, Dewi, Putri, Rina, Ayu, Sari, Wulan, Indah, Fitri, Lestari, Nadia, Ratna, Dian, Intan, Rahma,
  Yuni, Kartika, Lina, Nur, Tari.
- **Male (20)**: Budi, Agus, Andi, Rudi, Dedi, Hendra, Rizki, Fajar, Bayu, Arif, Eko, Wahyu, Dimas, Rizal, Yusuf,
  Hasan, Asep, Wayan, Made, Teguh.
- Older people: *Pak Hadi, Bu Sri, Pak Darto, Bu Ningsih, Opa Tan, Oma Lies*; family words *Nenek, Kakek, Om, Tante*.
- **Towns and places (20)**: Jakarta, Bandung, Yogyakarta (spoken *Jogja*), Surabaya, Semarang, Solo, Malang, Bogor,
  Medan, Padang, Palembang, Makassar, Manado, Denpasar, Pontianak, Balikpapan, Mataram, Ambon, Kupang, Bukittinggi;
  regions and nature: Bali, Lombok, Sumatra, Kalimantan, Sulawesi, Papua, Danau Toba, Gunung Bromo, Pulau Komodo.
- Foreigners in scenes (the learner's world): *Anna dari Rusia, Tom dari Inggris* – simple names only.
- No brand names: say *air mineral* (not a bottled-water brand), *mi instan*, *ojek online* / *ojol*, *minimarket*,
  *aplikasi*, *media sosial*, *toko daring/online*, *kartu SIM*. No real famous living people.

### 1.8 Local life instead of Spanish life
Translate the **scene**, not the Spanish props. Café → *kafe* / *warung kopi*; bakery → *toko roti*; tapas/paella/tortilla →
*nasi goreng, mi goreng, sate, gado-gado, bakso, soto, rendang, tempe, tahu, sambal, kerupuk, es teh manis, kopi tubruk*;
market → *pasar* with bargaining (*Boleh kurang?*); transport → *angkot, ojek, bus, kereta, KRL, becak, kapal, pesawat*;
festivals → *Lebaran (Idulfitri), mudik, Natal, Imlek, Nyepi, 17 Agustus (Hari Kemerdekaan), halalbihalal*; social life →
*arisan, gotong royong, kos (boarding room), RT/RW*. Default food and drink are halal and alcohol-free; pork or alcohol only when
the Spanish chapter's topic needs it (e.g. a Bali restaurant scene) and never as the default. Religion: neutral and respectful.
Prices realistic: coffee Rp10.000–25.000, nasi goreng Rp15.000–30.000, train ticket Rp5.000–500.000, room Rp300.000+/night.

### 1.9 What Spanish has and Indonesian does not – and what to add instead
| Spanish item | In the Indonesian course |
|---|---|
| articles el/la/un/unos, del/al | none; Spanish article words in the word list are replaced by Indonesian-specific words (classifiers, particles, address terms). "the" ≈ *-nya* / *itu* (taught in u2, u11) |
| gender, adjective agreement | none; adjectives follow the noun and never change (u4) |
| ser / estar, hay | no copula: *Saya Ana. Dia di rumah.*; *adalah* only formal/linking long phrases; *ada* = there is / to be (somewhere) / have (u1, u5) |
| conjugation, tenses | verbs never change for person or tense; time from time words and aspect markers *sudah, belum, sedang, masih, akan, pernah, baru, telah* (u6, u7, u14, u16, u21) |
| subjunctive, moods | particles and conjunctions: *semoga, supaya/agar, seandainya, seolah-olah, meskipun, kalau* (u22–u49) |
| reflexive / object pronouns | object = same pronoun after the verb (*Dia mencintai saya*), *-nya* = him/her/it; *diri sendiri* (u22) |
| passive with ser / se | the **di- passive and the object-focus passive** are central and far more frequent than in English or Russian (u24, u25, u33) |
| tú / usted / vosotros | aku/saya, kamu/Anda/Bapak/Ibu, kalian (u1, u42) |
| plurals in -s | mostly unmarked; reduplication only when plurality matters; never after numbers or *banyak, beberapa, semua, para* (u3) |
| **add**: verb affixes | meN-, ber-, di-, ter-, ke-an, -kan, -i, per-, peN-, peN-an, per-an, se-, ke- (spread over A1–C1, see the plan) |
| **add**: classifiers | *orang, buah, ekor, lembar, pasang, potong, batang, biji, helai* + *se-* (u11) |
| **add**: aspect markers | *sudah/belum/sedang/masih/akan/pernah/baru/sempat/telah* |
| **add**: discourse particles | *ya, kan, dong, sih, deh, kok, lho, lah, pun, kah, toh* (owners in 1.10, system in u45) |
| **add**: politeness/register | address terms, *saya/aku*, *Anda* vs titles, *beliau*, *mohon / silakan / tolong / minta*, colloquial vs baku (u1, u10, u38, u42) |
| **add**: inclusive/exclusive "we" | *kita / kami* (u1) |

### 1.10 Anchor words (who lists them; others only use them)
Spoken variants live in the same chapter as their standard form.
- u1: halo, selamat pagi / siang / sore / malam, selamat datang, sampai jumpa, dadah, terima kasih, sama-sama, maaf, permisi,
  tolong, silakan, ya, iya, tidak, bukan, saya, aku, kamu, Anda, dia, kami, kita, kalian, mereka, bapak, pak, ibu, bu, mas, mbak,
  kak, nama, siapa, apa, apa kabar, gimana, baik, dari, mana, orang, bahasa, dan, atau, tetapi, tapi, juga, sangat.
- u2: ini, itu, punya, keluarga, ayah, anak, kakak, adik, sama (with, colloquial), -ku/-mu/-nya only in grammar (not word entries).
- u3: mau, ingin, pengen, minta, saja, aja, nggak, lagi (more/again), lapar, haus.
- u4: satu…dua puluh, belas, puluh, ribu, berapa, harga, murah, mahal, rupiah, sekali (very), banget, terlalu.
- u5: ada, di, ke, sini, situ, sana, dekat, jauh, depan, belakang, sebelah, samping, kiri, kanan, lurus.
- u6: akan, naik, turun, berangkat, tiba, sampai, pergi, datang. u7: hari ini, besok, kemarin, lusa, jam, pukul, setengah,
  lewat, kurang, sudah, udah, belum, sedang, masih, lagi (colloquial "-ing" use, in grammar only).
- u8: suka, senang, karena, kenapa, mengapa. u9: yang, seperti, kayak, cuaca. u10: bisa, boleh, dapat, apakah, kan, kasih.
- u11: ratus, juta, cuma, hanya, buah, ekor, lembar, pasang, potong. u12: harus, perlu, jangan, bikin. u14: pernah, lama, selama.
- u15: lebih, daripada, pertama, kedua, ketiga (and other ordinals), begini, begitu, gini, gitu. u16: tadi, lalu, kemudian, setelah, sebelum, akhirnya.
- u17: dulu, sekarang. u18: paling. u19: sering, jarang, biasanya, kadang-kadang, setiap, sejak. u20: ayo, yuk, mari, ikut, jadi, nanti, ntar, dong.
- u22: semoga, saling, emang, memang. u26: supaya, agar, biar. u28: kok, sih, padahal, malah. u45: deh, lho, toh.

---

## 2. Grammar plan (u1–u50)

Format: **uN · place · theme** (Spanish size: W words, S sentences, D dialog lines, R reading lines) → topics with id, English
title, what it covers, and the section where it fits best (sN = the section key `uNsN`). Each topic: note 2–5 sentences
(A1) up to 5–7 (C1) per base language, optional table of target forms, 3+ examples, 6–8 drills.

### A1 (u1–u10)
**u1 · cafe · greetings, names, polite words** (es: W64 S30 D9 R10)
- `id_pronouns_address` – Saya, kamu, Anda: who is "you"? – saya/aku, kamu/Anda/Bapak/Ibu, dia (he and she), kami vs kita, kalian, mereka; address terms instead of "you"; pronouns often dropped. (s3)
- `id_no_to_be` – Saya Ana: no verb "to be" – noun/adjective/place right after the subject (*Saya Ana. Saya dari Rusia. Saya baik.*); *bukan* to negate a noun (*Saya bukan Carmen*); *dari mana?* (s4)

**u2 · home · people and family, "this is…"** (es: W70 S30 D8 R9)
- `id_ini_itu` – Ini, itu: this and that – *Ini ibu saya.* "this is…", and after a noun "this/the" (*rumah ini, anak itu*); *Siapa ini? Apa itu?* (s1)
- `id_possession_order` – Rumah saya: possession by word order – owner after the thing (*rumah saya, ayah Ana*); *-ku, -mu, -nya*; *punya* "to have"; noun + noun order (*kamar tidur*). (s4)

**u3 · bakery · food and drink, ordering** (es: W71 S30 D8 R9)
- `id_tidak_negation` – Tidak and bukan – *tidak* (spoken *nggak*) for verbs and adjectives, *bukan* for nouns; *Saya tidak lapar. Ini bukan teh.*; short answers. (s3)
- `id_mau_minta` – Mau, ingin, minta: ordering – *mau* (want/will), *ingin* (wish, more formal; *pengen*), *minta* (ask for: *Saya minta roti satu*), *saja* "just"; noun without plural: *roti* = bread/a bun/buns. (s4)

**u4 · market · numbers 1–20, prices, buying** (es: W69 S30 D9 R9)
- `id_numbers_1_20` – Numbers 1–20 and prices – *satu…sepuluh, sebelas, dua belas…sembilan belas, dua puluh*; *se-* = one; *Berapa harganya?*; prices with *ribu* (*lima belas ribu*, Rp15.000). (s2)
- `id_noun_adjective` – Mangga manis: adjective after the noun – noun + adjective never changes; *sangat* before, *sekali* / *banget* after, *terlalu*; *mahal sekali, sangat murah*. (s3)

**u5 · post · in town, where is…** (es: W78 S30 D8 R10)
- `id_ada_there_is` – Ada: there is, is there? – *Ada bank di sini? Ada. / Tidak ada.*; *ada* for existence and presence; *di mana…?* answers without a verb (*Kantor pos di sebelah bank*). (s1)
- `id_di_ke_dari` – Di, ke, dari + place words – at/to/from; *di depan, di belakang, di sebelah, di dekat, di antara*; *di mana / ke mana / dari mana*; *sini, situ, sana*. (s2)

**u6 · station · travel and transport, tickets** (es: W74 S30 D9 R9)
- `id_verbs_no_tense` – Verbs never change – same form for every person and time; base verbs (*naik, turun, pergi, datang, tiba*); time from words (*sekarang, besok*); *naik bus / naik kereta* "go by". (s2)
- `id_akan_future` – Akan, mau, nanti: the future – *akan* (neutral, written), *mau* (going to, spoken), *nanti, besok*; no future needed when a time word is there. (s4)

**u7 · school · days, time, daily routine** (es: W65 S30 D8 R9)
- `id_telling_time` – Jam berapa? Telling the time – *jam/pukul tujuh*, *setengah delapan* = 7:30, *lewat sepuluh*, *kurang seperempat*; *pagi/siang/sore/malam* after the hour; days *Senin…Minggu*, *pada hari Senin*. (s2)
- `id_aspect_sudah_belum` – Sudah, belum, sedang, masih – done / not yet / in progress / still; *Sudah makan? – Sudah. / Belum.*; spoken *udah*, *lagi* = sedang. (s3)

**u8 · park · likes, hobbies, free time** (es: W78 S30 D8 R9)
- `id_ber_verbs` – Berenang, bermain: ber- verbs – ber- makes intransitive activity verbs (*berenang, bermain, bersepeda, berjalan, berlari*); *bel-* in *belajar*, *be-* before r (*bekerja*); spoken drops ber- (*main bola*). (s1)
- `id_suka_like` – Saya suka…: liking – *suka* + noun/verb, *senang*, *tidak suka*, *sangat suka*, *lebih suka*; *Kenapa? – Karena…*. (s4)

**u9 · shop · clothes, colours, weather** (es: W84 S30 D8 R10)
- `id_yang_which_one` – Yang merah: "the … one" with yang – *baju yang merah* "the red shirt (not another)", *yang ini / yang itu / yang mana?*, *yang besar*; colour words after the noun (*baju merah*). (s2)
- `id_weather_no_subject` – Hujan! Weather without "it" – no dummy subject: *Hujan. Panas sekali. Cuacanya cerah.*; *sedang hujan, akan hujan*; *musim hujan / kemarau*. (s3)

**u10 · hotel · at the hotel, requests, help** (es: W67 S30 D9 R10)
- `id_yes_no_questions` – Apakah…? Yes/no questions and answers – rising tone or *apakah* (formal), tag *ya?* / *kan?*; answer with the key word (*Ada? – Ada. Bisa? – Bisa.*), *ya / tidak / bukan / belum*. (s2)
- `id_bisa_boleh_tolong` – Bisa, boleh, tolong: asking for help – *bisa* (can), *boleh* (may), *tolong* + verb (please do), *minta* + noun, *silakan* (please go ahead), *Boleh saya…?* (s4)

### A2 (u11–u20)
**u11 · shop · shopping and clothes** (es: W53 S36 D10 R10)
- `id_classifiers` – Sebuah, seorang, sepasang: classifiers – *orang, buah, ekor, lembar, pasang, potong, helai* with numbers and *se-*; *dua pasang sepatu, sehelai kaus*; often dropped in speech. (s3)
- `id_numbers_big` – Puluh, ratus, ribu, juta: big numbers – *dua puluh lima, seratus, seribu, lima puluh ribu, satu juta*; reading prices *Rp125.000*; *-nya* = "the price of it" (*Harganya berapa?*). (s4)

**u12 · market · cooking and recipes** (es: W65 S36 D9 R11)
- `id_men_prefix` – Memotong, menggoreng: the meN- prefix – active transitive verbs; nasal rules me-/mem-/men-/meng-/meny-/menge-, initial p t k s drop (*potong → memotong, tumis → menumis, kupas → mengupas, sapu → menyapu*). (s3)
- `id_imperative` – Potong bawangnya! Commands – bare root for transitive verbs (*Potong! Masukkan!*), *-lah* softens, *jangan* = don't, *coba* = try/please; *-nya* = the (known) thing. (s4)

**u13 · pharmacy · body and health, at the doctor** (es: W77 S36 D10 R10)
- `id_body_pain` – Kepala saya sakit: saying what hurts – topic + *sakit* (*Perut saya sakit; Saya sakit gigi*); *Saya kurang enak badan*; *Apa keluhannya?*; *masuk angin, demam, pusing*. (s2)
- `id_harus_perlu` – Harus, perlu, tidak usah – obligation and need: *harus* (must), *perlu* (need), *tidak perlu / tidak usah* (no need), *sebaiknya* in passing; dosage *tiga kali sehari, sebelum makan*. (s3)

**u14 · station · holidays and travel plans** (es: W71 S36 D9 R10)
- `id_pernah` – Pernah: ever and never – *pernah* (have been / did once), *belum pernah* (never yet), *tidak pernah* (never); *Sudah pernah ke Bali?* (s4)
- `id_duration_selama` – Berapa lama? Duration – *berapa lama, selama dua minggu, untuk tiga hari, dua jam*; *dari… sampai…*; *kapan* vs *berapa lama*. (s3)

**u15 · post · my town, directions, services** (es: W62 S36 D9 R10)
- `id_ordinals_ke` – Yang kedua: ordinals – *pertama, kedua, ketiga…*, *jalan kedua di kiri*, *lantai tiga* (floor number, no ke-) vs *lantai ketiga*; *ke-* = "both / all" (*keduanya*). (s2)
- `id_comparatives` – Lebih … daripada: comparing – *lebih besar daripada*, *kurang*, *sama … dengan*, *se- + adj.* (*sebesar*), *tidak se-… *; spoken *dari* for *daripada*. (s4)

**u16 · home · last weekend, telling what happened** (es: W52 S36 D9 R11)
- `id_past_time_words` – Kemarin, tadi, minggu lalu: talking about the past – no past tense: time words *kemarin, tadi, tadi pagi, minggu lalu, dua hari yang lalu*, *sudah*, *baru saja*. (s2)
- `id_sequence_lalu` – Lalu, kemudian, setelah itu – telling events in order: *pertama-tama, lalu, kemudian, setelah itu, sebelum, sesudah, akhirnya*; *setelah makan* (no subject). (s3)

**u17 · school · jobs and work** (es: W72 S36 D9 R10)
- `id_pen_nouns` – Penulis, pelukis, wartawan: job words – peN- agent nouns (*penjual, penulis, pengajar, penyanyi*), pe- (*petani, pelukis*), *-wan/-wati* (*karyawan, wartawati*), *ahli, tukang*. (s1)
- `id_dulu_sekarang` – Dulu dan sekarang – "used to": *dulu* + verb, *sekarang*, *masih*, *sudah tidak … lagi* (no longer), *tidak lagi*, *belum … lagi*. (s4)

**u18 · park · weather and seasons, nature** (es: W61 S36 D9 R10)
- `id_paling_superlative` – Paling tinggi, tertinggi: superlatives – *paling* + adj., *ter-* + adj. (*terbesar, terindah*), *… di Indonesia*, *salah satu … yang paling…*. (s2)
- `id_ke_an_adversative` – Kehujanan, kedinginan – ke-an verbs for things that happen to you: *kehujanan, kepanasan, kedinginan, kemalaman, kesiangan, kebanjiran*. (s4)

**u19 · park · sport and hobbies** (es: W68 S36 D9 R11)
- `id_frequency` – Sering, jarang, biasanya – frequency and habits: *selalu, sering, kadang-kadang, jarang, tidak pernah, biasanya, setiap/tiap hari, seminggu dua kali*. (s3)
- `id_sejak_sudah_lama` – Sejak, sudah … tahun – "for/since": *sejak 2020, sejak kecil, sudah tiga tahun saya bermain*, *baru dua bulan*; *Sudah berapa lama…?* (s3)

**u20 · hotel · plans, invitations, the future** (es: W70 S37 D9 R10)
- `id_invitations` – Ayo! Yuk! Inviting – *ayo / mari / yuk*, *Mau ikut?*, *Bagaimana kalau…?*, accepting (*Boleh! Mau dong*) and refusing politely (*Wah, maaf, saya ada acara. Lain kali, ya*). (s2)
- `id_jadi_ikut` – Jadi or tidak jadi? – *jadi* "going ahead as planned", *tidak jadi* "called off", *ikut* "come along", *belum tentu*, *nanti* (*ntar*); *jadi* also "so". (s3)

### B1 (u21–u30)
**u21 · home · life experiences and memories** (es: W114 S40 D12 R11)
- `id_ketika_waktu` – Waktu saya kecil: when-clauses – *waktu / ketika / saat / sewaktu* + clause, *dulu waktu…*, *sejak kecil*, order of clauses, *-nya* in *waktu itu*. (s1)
- `id_telah_sempat` – Telah, baru, sempat: completed past – *telah* (written = sudah), *sudah … sebelumnya*, *baru saja*, *sempat* (managed to / had the chance), *tidak sempat*. (s5)

**u22 · cafe · feelings and relationships** (es: W121 S40 D12 R11)
- `id_semoga_wishes` – Semoga: wishes and hopes – *semoga, mudah-mudahan, berharap (agar)*; *Semoga cepat sembuh*; emotions + *karena / bahwa* (*Saya senang kamu datang*). (s2)
- `id_saling_ber_an` – Saling, ber-an: each other – *saling* + verb (*saling membantu*), ber-an (*berpelukan, bertengkar, berkenalan, bermaafan*), *diri sendiri* for "oneself". (s4)

**u23 · school · studies and learning** (es: W125 S40 D12 R11)
- `id_kan_suffix` – Menjelaskan: the -kan suffix – causative (*menjelaskan, menyelesaikan, membersihkan*), benefactive (*membelikan, membacakan*), from nouns/adjectives; the base and -kan forms compared. (s3)
- `id_sebaiknya_advice` – Sebaiknya: giving advice – *sebaiknya, lebih baik, seharusnya, jangan lupa, coba deh*, *saran saya…*; softening with *mungkin*. (s5)

**u24 · post · working life, a job interview** (es: W115 S40 D13 R12)
- `id_i_suffix` – Menghadiri, memenuhi: the -i suffix – locative/repeated/target object: *menghadiri, memasuki, mendatangi, menyukai, memenuhi syarat, mengikuti*; -i vs -kan pairs (*menanami / menanamkan*). (s1)
- `id_di_passive` – Dikirim oleh…: the di- passive – di- + root, agent with (*oleh*), focus on the thing; used freely in speech too (*Gajinya dibayar tiap bulan*); only third-person agents. (s4)

**u25 · museum · media, news, the internet** (es: W130 S40 D12 R11)
- `id_reported_speech` – Katanya…: reported speech – *bilang / mengatakan bahwa, kata dia, katanya, menurut berita*; no tense shift; *apakah* for reported yes/no questions (intro). (s1)
- `id_object_focus_passive` – Sudah saya baca: object-focus passive – object first + (aspect) + pronoun + root: *Berita itu sudah saya baca*, *Foto ini kamu ambil?*; required for 1st/2nd person agents. (s3)

**u26 · park · environment and the city** (es: W125 S40 D12 R10)
- `id_jangan_dilarang` – Jangan, dilarang: prohibitions – *jangan* (don't), *dilarang* (it is forbidden – signs), *tidak boleh*, *harap / mohon* (please, signs), *Dilarang merokok*. (s4)
- `id_supaya_agar` – Supaya, agar, untuk: purpose – *supaya / agar* + clause, *untuk* + verb, spoken *biar*; *supaya tidak*. (s5)

**u27 · market · traditions, festivals, culture** (es: W133 S40 D12 R11)
- `id_ke_an_nouns` – Kebudayaan, kebiasaan: ke-an nouns – abstract nouns from roots: *kebudayaan, kebiasaan, kepercayaan, kebersihan, kemerdekaan, kebahagiaan*. (s2)
- `id_yang_relative` – Yang: relative clauses – *orang yang datang*; yang relativizes only the subject – for objects use the passive (*kue yang dibuat Ibu / yang saya buat*); *yang* + -nya for possessor (*teman yang ayahnya dokter*). (s5)

**u28 · station · travel problems and complaints** (es: W125 S40 D12 R10)
- `id_ter_accidental` – Tertinggal, terlambat: ter- for accidents – unintended or sudden events: *tertinggal, tertidur, terjatuh, terbawa, terkunci, tertabrak*; vs di- (*diambil* on purpose). (s2)
- `id_padahal_malah` – Padahal, malah, kok: complaining – contrast with expectation: *padahal* (even though in fact), *malah / justru* (instead, on the contrary), *kok…?* surprise, *sih* in questions. (s4)

**u29 · pharmacy · health and lifestyle** (es: W123 S40 D13 R10)
- `id_kalau_conditions` – Kalau, jika: real conditions – *kalau / jika / apabila* + clause, *asal(kan)*, *kalau tidak*, *kalau begitu*; result often with *pasti, bisa, akan*. (s5)
- `id_mungkin_pasti` – Mungkin, pasti, kayaknya: how sure? – *pasti, tentu, mungkin, barangkali, sepertinya / kayaknya, jangan-jangan, kelihatannya*. (s3)

**u30 · museum · stories, films and books** (es: W121 S40 D12 R10)
- `id_story_connectors` – Tiba-tiba, ternyata: telling a story – *suatu hari, tiba-tiba, ternyata, rupanya, sementara itu, sejak saat itu, pada akhirnya*. (s3)
- `id_indirect_questions_requests` – Dia bertanya apakah…: indirect questions and orders – *bertanya apakah / di mana / kapan*, *menyuruh / meminta … untuk*, *mengajak*; no word-order change. (s4)

### B2 (u31–u40)
**u31 · cafe · opinions and debate** (es: W150 S48 D13 R10)
- `id_opinion_menurut` – Menurut saya: giving opinions – *menurut saya, bagi saya, saya rasa, saya kira, saya yakin bahwa*, *setuju / tidak setuju dengan*, *ada benarnya*, softening. (s1)
- `id_concession_meskipun` – Meskipun, walaupun, namun – concession: *meskipun / walaupun / biarpun* + clause, *tetap(i) saja*, *namun* (sentence-initial, formal), *memang …, tetapi…*. (s4)

**u32 · school · society and change** (es: W157 S48 D13 R11)
- `id_kan_causative_adj` – Menaikkan, memperbaiki: making something change – meN-kan from adjectives and intransitives (*menaikkan, menurunkan, membesarkan, meningkatkan*), *per-* (*memperbaiki, memperluas*), *-kan* vs ter-/ber-. (s2)
- `id_semakin` – Semakin…, semakin…: growing change – *semakin / makin* + adj., *semakin … semakin…*, *makin lama makin…*, *bertambah, berkurang*. (s3)

**u33 · museum · science and technology** (es: W150 S48 D12 R10)
- `id_pen_an_per_an` – Penelitian, perubahan: process nouns – peN-an (from meN- verbs: *penelitian, penemuan, pengembangan, penggunaan*) vs per-an (from ber-/per-: *perubahan, percobaan, perkembangan*). (s1)
- `id_ter_vs_di` – Terbuat dari, dapat dilihat: ter- vs di- passive – ter- as state/result and ability (*terbuat dari, tertulis, tidak terlihat*), di- as action (*dibuat oleh*), *dapat di-*. (s3)

**u34 · shop · money, economy, consumption** (es: W151 S48 D12 R10)
- `id_se_nya_adverbs` – Sebaiknya, setidaknya: se-…-nya adverbs – *setidaknya, sebenarnya, secepatnya, sebaliknya, seharusnya, sepenuhnya, sebisanya*. (s1)
- `id_percent_fractions` – Persen, setengah, ratusan: numbers in economics – *persen, koma, setengah, sepertiga, dua kali lipat*, *ratusan, ribuan, jutaan* (approximate), *miliar, triliun*, *naik 5%*. (s5)

**u35 · post · law, rules, rights** (es: W149 S48 D12 R11)
- `id_legal_modals` – Wajib, berhak, dilarang – legal modality: *wajib, berhak, berkewajiban, diizinkan, dilarang, diperbolehkan, tidak dibenarkan*, *harus* vs *wajib*. (s1)
- `id_formal_prepositions` – Berdasarkan, terhadap – formal prepositions: *berdasarkan, sesuai dengan, terhadap, mengenai, tentang, atas, demi, oleh karena*; *terhadap* vs *kepada*. (s5)

**u36 · museum · arts and literature** (es: W152 S49 D12 R11)
- `id_seandainya_hypothetical` – Seandainya: imagining – *seandainya, andaikan, kalau saja* + present unreal (*Seandainya saya pelukis, saya akan…*); *akan / pasti* in the result. (s4)
- `id_seolah_olah` – Seolah-olah: as if – *seolah-olah, seakan-akan, bagaikan, laksana* (literary), *seperti*; comparison in descriptions of art. (s5)

**u37 · museum · history and memory** (es: W148 S48 D12 R12)
- `id_pada_formal_time` – Pada abad ke-19: time in formal narrative – *pada* + time, *abad ke-, tahun 1945-an, menjelang, semenjak, hingga, selama berabad-abad*, *pada masa…*. (s1)
- `id_counterfactual_past` – Seandainya dulu…: unreal past – *seandainya / kalau saja + sudah / dulu…, pasti / tentu sudah…*; *untung…*, *coba kalau…* (regret). (s5)

**u38 · hotel · work: meetings, emails, negotiation** (es: W155 S48 D12 R10)
- `id_formal_letter` – Dengan hormat: formal emails and letters – *Yth., Dengan hormat, Bapak/Ibu* as "you", *kami* for the company, *bersama ini, terlampir, atas perhatiannya kami ucapkan terima kasih, Hormat kami*. (s2)
- `id_reported_requests` – Meminta agar…: reported requests and suggestions – *meminta / mengusulkan / menyarankan agar*, *menyuruh … untuk*, *melarang … untuk*, passive *diminta untuk*. (s4)

**u39 · station · global issues, climate, migration** (es: W153 S48 D12 R10)
- `id_cause_effect` – Akibatnya, sehingga – cause and effect: *sehingga, akibatnya, oleh karena itu, disebabkan oleh, mengakibatkan, berdampak pada, karena itu*. (s1)
- `id_correlatives` – Baik … maupun – paired connectors: *baik … maupun, tidak hanya … tetapi juga, bukan … melainkan, entah … entah, baik … ataupun*. (s5)

**u40 · pharmacy · mind and wellbeing** (es: W143 S48 D12 R11)
- `id_reduplication_meaning` – Pelan-pelan, diam-diam: what doubling does – variety (*sayur-sayuran*), manner (*pelan-pelan, diam-diam*), intensity/duration (*berhari-hari*), reciprocal (*tolong-menolong*), *-an* (*mobil-mobilan*). (s1)
- `id_menjadi_change` – Menjadi, berubah: becoming – *menjadi / jadi* + noun/adj., *berubah menjadi*, *makin*, *ber-* states (*bertambah tenang*), *merasa* + adj. (s4)

### C1 (u41–u50)
**u41 · cafe · idioms and figurative speech** (es: W166 S58 D12 R10)
- `id_hati_idioms` – Sakit hati, rendah hati: hati expressions – the "liver/heart" idioms: *sakit hati, besar hati, rendah hati, makan hati, hati-hati, setengah hati, panjang tangan, keras kepala*. (s1)
- `id_figurative_compounds` – Kambing hitam, meja hijau – figurative compounds and *peribahasa*: *kambing hitam, buah tangan, tangan kanan, meja hijau, kabar burung*; proverb shape *bagai…*, *sambil menyelam minum air*. (s5)

**u42 · hotel · register: formal and casual, politeness** (es: W172 S65 D11 R11)
- `id_colloquial_verbs` – Nulis, nyariin: colloquial verb forms – nasal N-/nge- without me- (*nulis, nyari, ngomong, ngopi, ngecek*), *-in* for -kan/-i (*bikinin, beliin*), *udah, nggak, kayak*; when they are fine and when not. (s3)
- `id_pronoun_register` – Saya, aku, gue; Anda, kamu, lo: register of pronouns – full scale with *beliau, engkau/kau, situ, gue/lo*; names and titles as pronouns; avoiding pronouns politely. (s5)

**u43 · school · academic language, arguing a point** (es: W197 S79 D12 R10)
- `id_formal_connectors` – Adapun, dengan demikian – academic connectors: *adapun, selain itu, dengan demikian, oleh sebab itu, sebaliknya, maka, di samping itu, dalam hal ini*. (s3)
- `id_nominal_style` – Penggunaan bahasa dalam…: nominal style – noun chains, *hal ini/tersebut*, *merupakan / adalah / ialah*, *dalam rangka*, avoiding *di mana* as a relative. (s5)

**u44 · post · politics and public life** (es: W169 S63 D12 R11)
- `id_nya_nominalizer` – Disahkannya undang-undang: -nya nominalizer – verb/adj + *-nya* as a noun phrase in headlines and formal prose (*Turunnya harga, Mundurnya menteri, terpilihnya*). (s3)
- `id_para_collectives` – Para, kaum, seluruh – group and plural markers: *para* (people), *kaum, segenap, seluruh, segala, setiap, masing-masing*; never with reduplication. (s6)

**u45 · cafe · humour, irony, wordplay** (es: W164 S55 D12 R10)
- `id_exclamations` – Alangkah…! Betapa…! – exclamations: *alangkah / betapa … -nya*, *… sekali!, Wah, Aduh, Masa sih?, Yang benar saja!*; ironic praise (*Pintar banget kamu!*). (s1)
- `id_discourse_particles` – Dong, sih, deh, kok, lho – the spoken particles as a system: *ya, kan, dong, sih, deh, kok, lho, toh, kali*; tone, teasing and irony with them. (s5)

**u46 · museum · philosophy and values** (es: W165 S56 D12 R11)
- `id_abstract_yang` – Yang penting, apa yang…: abstract reference – *yang* + adj. as noun (*yang baik, yang benar*), *apa yang, segala sesuatu, hal, sesuatu, sesuatu yang…*. (s1)
- `id_indefinite_pun` – Apa pun, bagaimanapun – "-ever" forms: *apa pun, siapa pun, di mana pun, kapan pun, bagaimanapun, sekalipun*; spelling with *pun*. (s4)

**u47 · museum · journalism and persuasion** (es: W166 S56 D13 R11)
- `id_hearsay_konon` – Konon, diduga – hearsay and hedging in news: *konon, kabarnya, dikabarkan, diduga, disebut-sebut, ditengarai, menurut sumber*. (s2)
- `id_cleft_lah_yang` – Dialah yang…: focus and clefts – *X-lah yang…*, *Yang … adalah…*, *bukan X yang…, melainkan…*, fronting with *-pun*. (s6)

**u48 · hotel · business and negotiation** (es: W171 S56 D12 R11)
- `id_memper_verbs` – Mempertimbangkan: memper- verbs – *memper-, memper-kan, memper-i*: *mempertimbangkan, memperhatikan, mempertahankan, memperpanjang, memperoleh, mempersiapkan*. (s1)
- `id_formal_conditions` – Apabila…, maka…: formal conditions – *apabila, bilamana, sekiranya, asalkan, dengan syarat, jika … maka*, *kecuali jika*, contract style. (s5)

**u49 · pharmacy · psychology and human behaviour** (es: W173 S56 D12 R10)
- `id_affix_contrast` – Mendengar, mendengarkan, terdengar, kedengaran – one root, many affixes: meaning shifts (*melihat / terlihat / kelihatan*, *berpikir / memikirkan / terpikir*, *merasa / merasakan / terasa*). (s1)
- `id_concession_advanced` – Kendatipun, betapapun – advanced concession: *kendatipun, sekalipun, betapapun, toh, biar bagaimanapun, mau tidak mau*. (s3)

**u50 · market · the language itself: dialects, slang, history** (es: W175 S55 D12 R11)
- `id_regional_varieties` – Gue, lo, mas, mbak: varieties – Jakarta speech, Javanese and Sundanese traces (*mas, mbak, teh, aa, akang*), Malaysian vs Indonesian words, *bahasa gaul* (*mager, baper, bokap*), acronyms (*jaksel, ojol*). (s2)
- `id_loan_spelling` – Praktik, kualitas: standard spelling and loans – EYD rules, baku vs tidak baku (*praktik/praktek, apotek/apotik*), Dutch/Sanskrit/Arabic/English loans, *-isasi, -tas, -si*. (s5)

---

## 3. Pitfalls to explain in grammar notes (EN / RU speakers)
- **No "to be".** EN speakers put *adalah* everywhere; it links two nouns only in formal or long sentences. *Saya lapar*, never *Saya adalah lapar*. RU speakers find zero copula natural – say so.
- **Modifier after the noun.** *rumah besar, buku saya, kopi susu* – the opposite of English; RU speakers mix order too (*saya buku*).
- **di- vs di.** *dibaca* (is read) joined, *di rumah* (at home) apart – the most common spelling mistake.
- **tidak vs bukan vs belum.** *Saya tidak sakit*, *Ini bukan kopi* (*bukan?* is also a tag "isn't it?"); the answer to *Sudah…?* is *Belum* "not yet" – *Tidak* sounds like a refusal.
- **No tense, but aspect.** *sudah* ≠ past tense (it is "already/done"); RU speakers map it onto the perfective, EN speakers onto Present Perfect – both partly wrong. Time words do the work.
- **dia = he or she, kita ≠ kami.** Gender is unmarked (*dia laki-laki* only if needed); *kita* includes the listener, *kami* excludes him – RU and EN have one "we".
- **No plural after numbers.** *dua buku, banyak orang*, never *dua buku-buku*; *buku-buku* only for "various books"; *para* with people.
- **meN- drops p/t/k/s.** *memakai, menulis, mengirim, menyapu* – not *mempakai*; but imperatives and the passive use the root (*Pakai! dipakai*).
- **The passive is normal.** Indonesian uses di- and object-focus passives where EN/RU use an active: *Bukunya sudah saya baca* "I've read the book".
- **"You" is a title.** Overusing *kamu* sounds rude, *Anda* in speech sounds cold; use *Bapak, Ibu, Mas, Mbak* (RU вы ≠ always *Anda*).
- **Setengah delapan = 7:30** – easy for RU (половина восьмого), a trap for EN ("half eight" = 8:30 in British English).
- **-kan vs -i.** *mengirimkan surat* (send the letter) vs *mengirimi teman surat* (send a friend…); *mendekati* vs *mendekatkan*.
- **False friends.** *kamar* = room (not камера), *kantor* = office (cf. контора), *kursi* = chair (not курсы), *bisa* = can, *pantas* = suitable, *kasihan* = poor thing, *mampir* = drop in.
- **Spoken ≠ written.** Learners must understand both: *nggak/udah/aja/banget* in chat and speech, *tidak/sudah/saja/sekali* in writing and formal talk; never mix *gue* with *Anda* in one utterance.
- **ini/itu placement.** *Ini buku* "This is a book" vs *buku ini* "this book" – word order alone decides; RU/EN speakers miss the difference.

---

## 4. Checklist for chapter writers
1. Read `docs/COURSE_FORMAT.md`, this plan, and `es/uN.json`. Write `app/src/main/assets/course/id/uN.json` only.
2. Keep `"id": "uN"`, `"level"`, `"place"` and the `"sections"` keys (`uNs1…`) exactly as in the Spanish chapter;
   the section topics come from `sections.json`. Titles ("title", dialog/reading titles) are new, natural, Indonesian-themed.
3. **Sizes**: words and sentences = the Spanish counts ±10%; dialog lines and reading lines **exactly** the same number as in
   Spanish; same number of questions; grammar = exactly the 2 topics of this plan (ids and order as given), each 3+ examples,
   6–8 drills, optional table.
4. **Every word in exactly one section**; every grammar id in exactly one section (prefer the section named in the plan).
5. **Ids unique across the whole course** (words and grammar): check the anchor table (1.10) and existing `id/u*.json`;
   do not re-list a word an earlier chapter lists – just use it. Spanish words with no Indonesian counterpart (articles, gender
   pairs, *ser/estar*, *vosotros*) are replaced with useful Indonesian words of the same section topic.
6. Fields: `"r": ""`, `"k": ""`, `"g": ""`, `"tok": []`; "pic" only from `tools/pics.py`; verbs in the course dictionary form (1.2).
7. Sentences use only words from this and earlier chapters + taught grammar, at most one new word; lengths per level as in
   COURSE_FORMAT.md. Standard forms in "s", spoken variants and other address forms in "alt".
8. Address: saya + Bapak/Ibu/Mas/Mbak/Kak with strangers; aku/kamu among friends; Anda in written/neutral texts (1.4).
9. Dialog `who` is `pet` / `local`; reading lines `who` = `text`; quotes `“…”` in Indonesian, `«…»` in Russian.
10. Translations: natural English and native Russian, 1–3 variants; *dia* sentences get both "he"/"she" variants where unclear;
    number and tense ambiguity covered by variants. Russian uses «–», never «—». No brand names, no famous living people.
11. Drills: exactly one `___`, answer in opts, 3–4 opts with no duplicates; `why` short (*sudah → done; belum → not yet*).
12. Run `python tools/check_course.py id --unit uN` (with `PYTHONIOENCODING=utf-8`) and fix every error.
