# Arabic (ar) – teaching plan for the Echoling course

Course: Modern Standard Arabic (fuṣḥā, الفصحى), the variety taught to adult beginners everywhere.
Bases: English (`en`) and Russian (`ru`). Course head: `app/src/main/assets/course/ar/course.json`
(`"lang": "ar"`, `"tts": "ar-SA"`, `"spaces": true`). One file per chapter: `ar/u1.json` … `ar/u50.json`.

Every chapter writer reads three things: this plan, `docs/COURSE_FORMAT.md`, and the matching Spanish chapter
`app/src/main/assets/course/es/uN.json`. The Spanish chapter gives the **shape** (sections, sizes, the kind of
scenes, the meaning of the vocabulary); this plan gives the **Arabic choices**. When the two disagree, this plan wins.
Dialects are **not** taught and not used anywhere except chapter u50.

---

## 1. Conventions

### 1.1 Script and spelling

- Arabic script only in `w`, `s`, examples, drills, tables. No Latin letters, no Persian/Urdu letters (ی ک ے), no tatweel (ـ).
- Write hamza on its proper seat: أَنَا، إِلَى، سُؤَال، مَسَاء، قِرَاءَة، بِئْر. Never a bare ا where أ/إ belongs (أحمد, not احمد).
- Keep ى (alif maqṣūra) and ي apart (إِلَى، مُسْتَشْفَى vs فِي), and ة apart from ه (مَدْرَسَة vs وَجْهُهُ).
- Hamzat al-waṣl is written as plain ا (no ٱ). Lām-alif (لا، لأ) as the font joins it.
- Spelling of foreign/modern words: standard MSA forms – إِنْتَرْنِت، كُمْبْيُوتَر is not used (say حَاسُوب).

**Vowel marks (tashkīl) – one rule for the whole course:**

| Where | A1–A2 (u1–u20) | B1–C1 (u21–u50) |
|---|---|---|
| `w` (word list) | full tashkīl, citation form (see 1.3) | full tashkīl, citation form |
| `s` of sentences, dialog and reading lines | full tashkīl **including case endings** inside the sentence; the last word before `. ؟ !` is in pause (no final short vowel, no tanwīn ـٌ ـٍ) | **no** short vowels; keep only tanwīn fatḥa on ـًا (as normal print does) and add a mark only where a real ambiguity remains (passive كُتِبَ، أُعْلِنَ) |
| grammar `table`, `examples`, `drills` | full tashkīl | vowel at least the forms being taught; full tashkīl where it helps |

- "Full tashkīl" = every letter that carries a vowel gets it, shadda always, sukūn may be omitted. Sun letter after the article
  takes shadda: الشَّمْس، النُّور. Moon letter: القَمَر (lām unmarked).
- Tanwīn fatḥa is always written with its alif (كِتَابًا، شُكْرًا) except after ة / ـاء (مَدِينَةً، مَسَاءً).
- In pause, accusative tanwīn stays in writing (ـًا) and in `r` as `-an` (see 1.2).
- The app never requires short vowels in typed answers, so a vowel error does not block a learner – but it is still an
  error in the content; check case endings in A1–A2 lines carefully.

### 1.2 Romanization (`r`) – required on every word, sentence, dialog line and reading line

A simple scholarly system (close to DIN/ALA-LC), the same everywhere:

| Arabic | r | Arabic | r | Arabic | r |
|---|---|---|---|---|---|
| ء | ʾ (U+02BE) | ز | z | ق | q |
| ب | b | س | s | ك | k |
| ت | t | ش | sh | ل | l |
| ث | th | ص | ṣ | م | m |
| ج | j | ض | ḍ | ن | n |
| ح | ḥ | ط | ṭ | ه | h |
| خ | kh | ظ | ẓ | و | w / ū |
| د | d | ع | ʿ (U+02BF) | ي | y / ī |
| ذ | dh | غ | gh | ة | a (pause), at (before a vowel/in iḍāfa) |
| ر | r | ف | f | ى | ā |

- Short vowels a i u; long ā ī ū; diphthongs ay, aw. Shadda doubles the letter: مُعَلِّم muʿallim, حَمَّام ḥammām.
- Word-initial hamza is not written: أَنَا anā, اِسْمِي ismī, أُمّ umm. Inside/end: سُؤَال suʾāl, مَاء māʾ.
- Article: `al-` with a hyphen; sun letters assimilate: الشَّمْس ash-shams, الرَّجُل ar-rajul, النُّور an-nūr.
  After a vowel the `a` of the article drops: فِي البَيْتِ fī l-bayti, إِلَى السُّوقِ ilā s-sūqi.
  Only the article elides; other waṣl words keep their vowel after a hyphen (وَاسْتَمَعَ → wa-istamaʿa).
- Clitics take a hyphen: wa-, fa-, bi-, li-, ka-, sa-, la-: wa-anā, bi-l-qiṭāri, li-l-bayti (لِلْبَيْتِ), sa-adhhabu.
  Pronoun suffixes attach without hyphen: kitābuhu, ummī, baytunā.
- **Sentences, dialog and reading lines:** `r` follows careful MSA reading – case endings and tanwīn inside the sentence,
  pause at `. ? ! ,`: the last word loses its final short vowel and ـٌ ـٍ (but `-an` is kept: Shukran.).
  This holds at **all** levels, also B1–C1 where `s` is unvowelled.
- **Words (`w`/`r`)**: citation form, no case endings at all (see 1.3): ṣabāḥ al-khayr, maktab al-barīd.
- Capital letter only at the start of a sentence and on names: Laylā, ʿAmmān, Al-Qāhira (sentence start).
- Punctuation in `r` uses Latin marks: ، → `,`  ؟ → `?`  ؛ → `;` ; quotes «…» stay «…».
- Examples
  - مَرْحَبًا، أَنَا لَيْلَى. → `Marḥaban, anā Laylā.`
  - هَلْ أَنْتَ مِنْ عَمَّانَ؟ → `Hal anta min ʿAmmān?` (diptote, pause)
  - أُرِيدُ قَهْوَةً مِنْ فَضْلِكَ. → `Urīdu qahwatan min faḍlika.`
  - ذَهَبْنَا إِلَى السُّوقِ أَمْس. → `Dhahabnā ilā s-sūqi ams.` (the last word is in pause, so its final kasra is written neither in `s` nor in `r`)
  - B1: اشتريت كتابًا جديدًا من المكتبة. → `Ishtaraytu kitāban jadīdan mina l-maktaba.`
  - B2: يرى بعض الخبراء أن المشكلة أعمق مما نظن. → `Yarā baʿḍu l-khubarāʾi anna l-mushkilata aʿmaqu mimmā naẓunn.`

### 1.3 What goes into `w`

- **Nouns**: singular, **indefinite, without the article**, citation (pausal) form: كِتَاب، مَدْرَسَة، قَهْوَة.
  Exception: words that are definite by nature keep al-: البَحْر المُتَوَسِّط, place names القَاهِرَة, الإِنْتَرْنِت.
- **Broken plurals** are not put after the singular. When a plural is needed often in the chapter (or the chapter teaches it),
  add it as its own word with `"g": "pl"`: كُتُب (kutub), بُيُوت (buyūt). Sound plurals (-ūn/-īn, -āt) are never separate words.
  Plural-only or dual-only items (الوَالِدَان "parents") are entered as they are, `g: "pl"`.
- **Person nouns with a gender pair** (professions, roles, nationalities used as nouns): masculine, Arabic comma, feminine,
  exactly like Spanish "el médico, la médica": `"w": "مُعَلِّم، مُعَلِّمَة"`, `"r": "muʿallim, muʿallima"`, `"g": "m"`.
  Pairs that are different words (أَخ / أُخْت، أَب / أُمّ) are two entries.
- **Adjectives**: masculine singular only: كَبِير، جَمِيل، مِصْرِيّ. Colour/defect adjectives (u9) give masc. and fem.:
  `أَحْمَر، حَمْرَاء` (r `aḥmar, ḥamrāʾ`), `g: ""`.
- **Verbs**: the Arabic dictionary form is the **past (perfect) 3rd person masc. singular**; because the present vowel of
  Form I is unpredictable, `w` always gives **past, present** (3 m. sg.) with their final vowels:
  `"w": "كَتَبَ، يَكْتُبُ"`, `"r": "kataba, yaktubu"`, `t.en`: `["to write"]`, `t.ru`: `["писать"]`.
  Derived forms the same: `تَعَلَّمَ، يَتَعَلَّمُ` (taʿallama, yataʿallamu). Prepositions that the verb needs go in brackets
  at B1+: `حَصَلَ، يَحْصُلُ (عَلَى)`.
- **Verbal nouns (maṣdar)** are separate nouns when the chapter needs them: قِرَاءَة "reading".
- **Fixed phrases and chunks**: as said, citation form: صَبَاح الخَيْر، مَعَ السَّلَامَة، كَيْفَ حَالُكَ؟ (the suffix -ka/-ki
  is not a case ending and is always written). Address-sensitive phrases are given in the masculine (the learner/pet form):
  مِنْ فَضْلِكَ (min faḍlika), شُكْرًا لَكَ; the feminine goes into the grammar note and sentence `alt`.
- Fixed adverbs with tanwīn keep it: شُكْرًا، أَهْلًا، جِدًّا، أَيْضًا، عَفْوًا، دَائِمًا.
- At B2–C1 idioms and set phrases are words (w = the whole phrase): طَوِيل البَال، ضَرَبَ عُصْفُورَيْنِ بِحَجَر.
- Never more than one word for one Arabic headword in the whole course.

### 1.4 `g` values

- `"m"` – masculine noun (also gender-pair entries, collective nouns like تُفَّاح، سَمَك).
- `"f"` – feminine noun: ending in ة, in ـاء/ـى of feminine patterns, and the hidden feminines:
  شَمْس، أَرْض، يَد، عَيْن، أُذُن، رِجْل، نَار، حَرْب، دَار، أُمّ، بِنْت، أُخْت، رِيح، نَفْس، كَأْس.
- `"pl"` – plural or dual entries (كُتُب، الوَالِدَان).
- `""` – verbs, adjectives, adverbs, particles, pronouns, numbers, phrases. (Words in ة that denote men, e.g. خَلِيفَة, stay "m".)

### 1.5 Word ids

Made from the word's `r`, ASCII only, `[a-z0-9_]`:
long vowels → plain (ā→a, ī→i, ū→u); ḥ→h, ṣ→s, ḍ→d, ṭ→t, ẓ→z; **ʿ → 3** and **ʾ → 2** (the usual Arabic chat
spelling – this keeps مَعَ "maʿa" and مَاء "māʾ" apart); spaces, hyphens and commas → `_`; for verbs and gender pairs
use only the first form; the article is written as `r` writes it (`al_`, `ash_` …). No case endings exist in word `r`.

| w | r | id |
|---|---|---|
| مَرْحَبًا | marḥaban | `marhaban` |
| كِتَاب | kitāb | `kitab` |
| مُعَلِّم، مُعَلِّمَة | muʿallim, muʿallima | `mu3allim` |
| كَتَبَ، يَكْتُبُ | kataba, yaktubu | `kataba` |
| مَاء | māʾ | `maa2` |
| مَعَ | maʿa | `ma3a` |
| مَكْتَب البَرِيد | maktab al-barīd | `maktab_al_barid` |
| السَّلَامُ عَلَيْكُمْ | as-salāmu ʿalaykum | `as_salamu_3alaykum` |
| اِسْتَعْمَلَ، يَسْتَعْمِلُ | istaʿmala, yastaʿmilu | `ista3mala` |
| بُيُوت | buyūt | `buyut` |

If two different words still give the same id (e.g. عَلَم "flag" / عَالَم "world" → `3alam`), the later chapter adds
`_` + one English gloss word: `3alam_world`. Run `python tools/check_course.py ar --unit uN` – it reports duplicates
against the chapters already written. Grammar ids are given in section 2; use them exactly.

### 1.6 Form of address

- Arabic has no tú/usted pronoun split. أَنْتَ (m.) / أَنْتِ (f.) is used with everyone; politeness comes from words:
  مِنْ فَضْلِكَ، لَوْ سَمَحْتَ، حَضْرَتُكَ، يَا أُسْتَاذ، يَا سَيِّدِي، يَا سَيِّدَتِي، تَفَضَّلْ.
- **The pet is grammatically masculine** (as in the Spanish course: "estoy nervioso"): it says أَنَا مُتْعَب and is
  addressed أَنْتَ. Locals are addressed according to their gender.
- **Sentences addressed to "you" in general** use the masculine singular in `s`; put the feminine version in `alt`
  (أَنْتِ، تَكْتُبِينَ، مِنْ فَضْلِكِ). Same for "I am a student/tired": `s` masculine, feminine in `alt`.
- Service scenes (hotel, shop, doctor, office, from A1) add the polite words above and titles (أُسْتَاذ، أُسْتَاذَة، سَيِّد، سَيِّدَة،
  دُكْتُور as a title). Friends and family use the bare pronoun and first name.
  Plural of respect (أَنْتُمْ to one person) is only presented in u42.
- `t` translations: en "you"; ru «ты» between friends/family/the pet, «вы» in service and formal scenes – choose by the scene,
  as the Spanish chapter does.

### 1.7 Punctuation and quotes

- Arabic comma ، (U+060C), semicolon ؛ (U+061B), question mark ؟ (U+061F); full stop `.` and `!` as usual.
- Quotes «…» (the Arabic print standard), also in reading lines: قَالَتْ هِنْدُ: «أَنَا جَاهِزَة».
- Ellipsis `…`. No Latin `?` or `,` inside Arabic `s`.
- Numbers in `s` are written **as words** (they are taught that way and TTS reads them right). Only reading texts at B1+
  may use Arabic-Indic digits for years and large figures (عَام ١٩٩٠); `r` then uses Western digits.
- Money: the generic **دِينَار** (dīnār, pl. دَنَانِير) everywhere; small change قِرْش. No euros/dollars except in u34 if needed.

### 1.8 Names and places

Female (20): فَاطِمَة Fāṭima · مَرْيَم Maryam · لَيْلَى Laylā · نُور Nūr · سَارَة Sāra · هِنْد Hind · سَلْمَى Salmā ·
زَيْنَب Zaynab · أَمَل Amal · رِيم Rīm · هُدَى Hudā · رَنَا Ranā · يَاسْمِين Yāsmīn · لُبْنَى Lubnā · سَمِيرَة Samīra ·
حَنَان Ḥanān · جَمِيلَة Jamīla · مُنَى Munā · نَادِيَة Nādiya · دِيمَا Dīmā

Male (20): أَحْمَد Aḥmad · مُحَمَّد Muḥammad · عَلِيّ ʿAlī · عُمَر ʿUmar · خَالِد Khālid · يُوسُف Yūsuf · كَرِيم Karīm ·
حَسَن Ḥasan · سَمِير Samīr · طَارِق Ṭāriq · زِيَاد Ziyād · فَارِس Fāris · مَاجِد Mājid · هَادِي Hādī · سَامِي Sāmī ·
رَامِي Rāmī · وَلِيد Walīd · بَاسِم Bāsim · نَبِيل Nabīl · حَمْزَة Ḥamza

Grammar notes: names like أَحْمَد، عُمَر، زَيْنَب، فَاطِمَة are diptotes (no tanwīn) – in A1–A2 vowelling write them without tanwīn.
Surnames when needed: عَبْد الله، الخَطِيب، النَّجَّار، الحَدَّاد، السَّيِّد، المَصْرِيّ.

Towns and places (20): القَاهِرَة al-Qāhira · الإِسْكَنْدَرِيَّة al-Iskandariyya · الأُقْصُر al-Uqṣur · عَمَّان ʿAmmān ·
العَقَبَة al-ʿAqaba · بَيْرُوت Bayrūt · دِمَشْق Dimashq · حَلَب Ḥalab · بَغْدَاد Baghdād · الرِّيَاض ar-Riyāḍ ·
جُدَّة Judda · الدَّوْحَة ad-Dawḥa · مَسْقَط Masqaṭ · دُبَيّ Dubayy · تُونِس Tūnis · الرِّبَاط ar-Ribāṭ · فَاس Fās ·
مَرَّاكُش Marrākush · الدَّار البَيْضَاء ad-Dār al-Bayḍāʾ · الجَزَائِر al-Jazāʾir.
Nature: النِّيل an-Nīl, البَحْر الأَحْمَر, البَحْر المُتَوَسِّط, جِبَال الأَطْلَس, الصَّحْرَاء.
Spread scenes over the whole Arab world; no politics around places; no real people.

### 1.9 Fixed vocabulary choices (so 750 writers agree)

MSA, pan-Arab words; never a regional word in u1–u49:
hello مَرْحَبًا · peace greeting السَّلَامُ عَلَيْكُمْ / وَعَلَيْكُمُ السَّلَام · goodbye مَعَ السَّلَامَة · good morning صَبَاح الخَيْر /
صَبَاح النُّور · good evening مَسَاء الخَيْر · please مِنْ فَضْلِكَ · thank you شُكْرًا · you're welcome / excuse me عَفْوًا ·
sorry آسِف · yes نَعَمْ · no لَا · OK حَسَنًا · car سَيَّارَة · bus حَافِلَة · train قِطَار · plane طَائِرَة · taxi سَيَّارَة أُجْرَة ·
phone هَاتِف (mobile هَاتِف مَحْمُول) · computer حَاسُوب · internet الإِنْتَرْنِت · e-mail بَرِيد إِلِكْتُرُونِيّ · TV تِلْفَاز ·
fridge ثَلَّاجَة · tomato طَمَاطِم · potato بَطَاطَا · flat شَقَّة · room غُرْفَة · bathroom حَمَّام · ticket تَذْكِرَة ·
station مَحَطَّة · airport مَطَار · hospital مُسْتَشْفَى · pharmacy صَيْدَلِيَّة · doctor طَبِيب، طَبِيبَة · shop مَتْجَر ·
market سُوق (f) · restaurant مَطْعَم · café مَقْهًى · coffee قَهْوَة · tea شَاي · bread خُبْز · water مَاء · milk حَلِيب ·
juice عَصِير · money نُقُود · week أُسْبُوع · weekend عُطْلَة نِهَايَة الأُسْبُوع · how are you كَيْفَ حَالُكَ؟.

Cultural adaptation: Spanish items with no Arab equivalent are replaced by a local item of the same function and level
(wine, beer, ham, chorizo → عَصِير، شَاي بِالنَّعْنَاع، فُول، حُمُّص، فَلَافِل، كَعْك، مَنَاقِيش، كُنَافَة، تَمْر). No alcohol or pork in scenes.
Festivals (u27): رَمَضَان، عِيد الفِطْر، عِيد الأَضْحَى، المَوْلِد are shown as family and food customs, neutrally, without
religious teaching; secular events (weddings, graduation, national day, New Year) as well.

### 1.10 Spanish features Arabic lacks – and what to put instead

The Spanish chapter shows meaning and scenes, never Arabic grammar. Replace like this:

- **Articles (el/la/un/una)**: Arabic has only ال; indefinite = no article (tanwīn). Spanish word entries like `un`, `unas`, `el`
  are dropped; replace them by Arabic function words the chapter needs (وَ، فَ، هَلْ، أَيْضًا، فَقَطْ…).
- **ser / estar / hay**: no "to be" in the present: أَنَا طَالِب "I am a student", البَيْتُ كَبِيرٌ. Past/future: كَانَ / سَيَكُونُ.
  Negation: لَيْسَ. "There is": هُنَاكَ / يُوجَدُ. The ser/estar contrast does not exist – never invent one.
- **Gender**: two genders (no neuter). Arabic adds gender in the 2nd person and in verbs (تَكْتُبُ / تَكْتُبِينَ) and in
  numbers 3–10 (reverse agreement).
- **tú / usted**: see 1.6 (no pronoun split; polite words and titles instead).
- **Object pronouns, possessives**: suffixes (كِتَابُهُ، رَأَيْتُهَا). **Reflexive verbs**: verb forms V, VII, VIII or نَفْس.
- **gustar**: أُحِبُّ (active) or يُعْجِبُنِي (like gustar: the thing is the subject).
- **Tenses**: Arabic has two aspects – past (māḍī) and present (muḍāriʿ) – plus سَـ/سَوْفَ, قَدْ, and compounds with كَانَ.
  pretérito perfecto ↔ قَدْ + past; indefinido ↔ past; imperfecto ↔ كَانَ + present; pluscuamperfecto ↔ كَانَ قَدْ + past;
  estar + gerundio ↔ simple present or active participle.
- **Subjunctive**: the Arabic manṣūb (subjunctive mood) is triggered by particles (أَنْ، لَنْ، لِ، كَيْ، حَتَّى), not by
  feelings or doubt; jussive (majzūm) after لَمْ، لَا of prohibition, لِ of command, conditional إِنْ. Spanish wishes/emotions
  + subjunctive → أَنْ + subjunctive or أَنَّ + noun.
- **Conditional (would)**: لَوْ … لَـ, كَانَ سَـ, polite أَوَدُّ / هَلْ يُمْكِنُ.
- **por / para, leísmo, voseo, se**: no equivalent; use the Arabic topic given in section 2.

**Arabic-specific things the course must teach** (all placed in section 2): nominal sentence; ال and sun/moon letters;
iḍāfa; case endings and pause; dual; sound and broken plurals; non-human plurals with feminine singular agreement; possessive
and object suffixes; the root-and-pattern system and verb forms I–X; moods (indicative, subjunctive, jussive); weak verbs
(hollow, defective, assimilated, doubled); kāna and her sisters; inna and her sisters; numbers with reverse agreement and
tamyīz; ḥāl, tamyīz, absolute object, object of purpose; diptotes; vocative; exception; the passive by internal vowels;
verb–subject agreement (verb before a plural subject stays singular); register of fuṣḥā vs dialects (u50 only).

**Function words – who introduces them** (do not add them again later): وَ، لَا، هَلْ، مِنْ، أَيْنَ، لَكِنْ u1 · هٰذَا، هٰذِهِ، عِنْدَ u2 ·
أُرِيدُ (as part of أَرَادَ، يُرِيدُ) u3 · كَمْ u4 · هُنَاكَ، فِي، عَلَى، أَمَامَ، خَلْفَ، بَيْنَ u5 · إِلَى، بِـ u6 · مَتَى u7 · لِأَنَّ u8 ·
لَيْسَ u9 · يُمْكِنُ u10 · ذٰلِكَ، تِلْكَ، هٰؤُلَاءِ u11 · يَجِبُ، أَنْ u12 · كَانَ u13 · قَدْ u14 · لَمْ، مَا (negation) u16 ·
مُنْذُ u19 · سَوْفَ، لَنْ u20 · عِنْدَمَا، لَمَّا u21 · مَا زَالَ u24 · إِنَّ، أَنَّ u25 · الَّذِي، الَّتِي u27 · إِذَا، إِنْ u29 ·
لَعَلَّ، لَيْتَ، كَأَنَّ (as words) u31/u36/u37 · لَوْ u33 · كَيْ، لِكَيْ u35 · رَغْمَ u39 · إِلَّا u44 · رُبَّمَا u45 · مَهْمَا u46 · إِنَّمَا u47.

### 1.11 Sentences, dialogs, readings

- Before u6: verbs only as chunks (اِسْمِي، أُرِيدُ، أُحِبُّ، تَفَضَّلْ) – the dictionary form may be listed as the word.
  Before u13 no past tense; u13 only كَانَ; regular past from u14.
- Prefer the natural MSA order: verb–subject in narration (ذَهَبَتْ لَيْلَى إِلَى السُّوقِ), subject–verb in description and
  conversation. When both are natural, put the other order in `alt`.
- `alt` also takes: feminine "you/I" variants (1.6), the sentence without the optional pronoun (أَنَا), synonyms already taught.
- Dialogs: `who` is `pet` or `local`; the pet speaks fuṣḥā like everyone. Reading lines: `who: "text"`, `r` filled.
- Keep sentences inside the level length (A1 3–9 words, A2 5–10, B1 6–14, B2 8–18, C1 8–22), natural for spoken MSA
  (as in a good textbook, news or polite conversation), never stiff word-for-word Spanish.
- Translations: natural en and ru, 1–3 variants; Russian native, en dash «–» only, «ты/вы» by the scene.

---

## 2. Grammar plan (u1–u50)

Format: **uN – theme (place)**, then each topic: `id` – English title [section key] – what it covers.
Put the topic object in the chapter's `grammar` list in the order shown and its id in the given section's `"grammar"` list.
Notes 2–5 short sentences per base; quote Arabic forms with romanization in brackets: كِتَاب (kitāb). Tables: 2–3 cells
(e.g. pronoun · form · romanization). 3+ examples, 6+ drills; drills should differ in letters where possible
(-ūna/-īna, -ān/-ayn, ـًا), not only in short vowels.

### A1 (u1–u10)

**u1 – greetings, names, polite words (cafe)**
- `ar_pronouns_nominal_sentence` – I am Laylā: pronouns and sentences without "to be" [u1s3] – أَنَا، أَنْتَ، أَنْتِ، هُوَ، هِيَ; the nominal sentence (أَنَا لَيْلَى، هُوَ طَالِب); yes/no questions with هَلْ; اِسْمِي.
- `ar_nisba_where_from` – Where are you from? min and nisba adjectives [u1s4] – مِنْ أَيْنَ أَنْتَ؟ أَنَا مِنْ…; nationality -ī / -iyya (مِصْرِيّ، مِصْرِيَّة); the feminine ة.

**u2 – people and family, "this is…" (home)**
- `ar_this_is_hadha` – This is my brother: hādhā and hādhihi [u2s1] – هٰذَا before masculine, هٰذِهِ before feminine; هٰذَا أَخِي; masculine and feminine nouns (ة and hidden feminines like أُمّ).
- `ar_possessive_suffixes_inda` – My, your, his – and "I have": suffixes and ʿinda [u2s4] – singular suffixes -ī, -ka, -ki, -hu, -hā (plural ones in the table); ة → ت before a suffix (غُرْفَتِي); عِنْدِي أَخ "I have a brother".

**u3 – food and drink, ordering (bakery)**
- `ar_definite_article` – The bread: al- and sun letters [u3s2] – ال; sun vs moon letters (الشَّاي / القَهْوَة); noun + adjective agree in definiteness (الخُبْزُ الطَّازَجُ "the fresh bread" vs الخُبْزُ طَازَجٌ "the bread is fresh").
- `ar_plurals_sound_broken` – Plates and cups: sound and broken plurals [u3s3] – -ūn/-īn (people), -āt, and broken plurals learnt with the word (كُوب → أَكْوَاب، طَبَق → أَطْبَاق).

**u4 – numbers 1–20, prices, buying (market)**
- `ar_numbers_1_20` – Numbers 1–20 [u4s2] – counting forms وَاحِد … عِشْرُون; Arabic-Indic digits ١–٢٠ (read only); price chunks with كَمْ: كَمْ سِعْرُ…؟ بِخَمْسَةِ دَنَانِيرَ (rules of agreement come in u18).
- `ar_dual` – Two apples: the dual [u4s4] – -āni / -ayni (تُفَّاحَتَانِ، كِيسَيْنِ); "one" and "two" follow the noun (كِيسٌ وَاحِدٌ); dual drops ن before another noun later.

**u5 – in town, where is…, places (post)**
- `ar_idafa` – The post office: iḍāfa (noun + noun) [u5s1] – مَكْتَبُ البَرِيدِ، مَحَطَّةُ القِطَارِ; first noun has no ال and no tanwīn; ة pronounced -at; definiteness comes from the last noun.
- `ar_prepositions_location` – In, on, next to: where things are [u5s2] – فِي، عَلَى، أَمَامَ، خَلْفَ، بِجَانِبِ، بَيْنَ، قُرْبَ، بَعِيد عَنْ; genitive -i after them; هُنَاكَ "there is"; أَيْنَ…؟

**u6 – travel and transport, tickets (station)**
- `ar_going_by_transport` – I go by train: ilā, min and bi- [u6s1] – ذَهَبَ، يَذْهَبُ إِلَى; مِنْ … إِلَى; بِالقِطَارِ، بِالحَافِلَةِ; سَيْرًا عَلَى الأَقْدَامِ "on foot".
- `ar_present_singular` – I travel, you travel: the present tense (singular) [u6s3] – prefixes أَ / تَ / تَ…ينَ / يَ / تَ on Form I verbs (أُسَافِرُ as a chunk is fine); vowel of the stem learnt with the verb; negation with لَا.

**u7 – days, time, daily routine (school)**
- `ar_telling_time` – What time is it? [u7s2] – السَّاعَةُ الثَّالِثَةُ (feminine ordinals 1–12), وَالنِّصْفُ، وَالرُّبْعُ، إِلَّا رُبْعًا، صَبَاحًا / مَسَاءً; فِي السَّاعَةِ…
- `ar_present_plural` – We study, they study: the present tense (plural) [u7s3] – نَـ، تَـ…ونَ، يَـ…ونَ; feminine plural -na in the table only; plural subject after the verb → verb stays singular (preview).

**u8 – likes, hobbies, free time (park)**
- `ar_future_sa` – I will play: sa- + present [u8s1] – سَأَلْعَبُ، سَنَذْهَبُ غَدًا; time words غَدًا، بَعْدَ قَلِيلٍ.
- `ar_uhibbu_yujibuni` – I like: uḥibbu and yuʿjibunī [u8s4] – أُحِبُّ + noun or maṣdar (أُحِبُّ القِرَاءَةَ); يُعْجِبُنِي / تُعْجِبُنِي (the thing is the subject, like Spanish gustar); لَا أُحِبُّ؛ لِمَاذَا؟ لِأَنَّ…

**u9 – clothes, colours, weather (shop)**
- `ar_colour_adjectives` – A red dress: colour adjectives [u9s1] – pattern أَفْعَل / فَعْلَاء / فُعْل (أَحْمَر، حَمْرَاء، حُمْر); nisba colours (بُنِّيّ، رَمَادِيّ، بُرْتُقَالِيّ); colours agree in gender.
- `ar_laysa` – It isn't cold: laysa [u9s3] – لَيْسَ، لَيْسَتْ، لَسْتُ، لَسْتَ، لَسْتِ; predicate in the accusative (لَيْسَ الجَوُّ بَارِدًا); weather as nominal sentences (الجَوُّ حَارٌّ).

**u10 – at the hotel, requests, help (hotel)**
- `ar_imperative_form_i` – Open the window: the imperative [u10s3] – from the present: تَفْتَحُ → اِفْتَحْ، تَجْلِسُ → اِجْلِسْ; feminine -ī (اِفْتَحِي); common irregulars خُذْ، ضَعْ، كُلْ; softened with مِنْ فَضْلِكَ.
- `ar_yumkin_requests` – Can I…? Could you…?: yumkinu + an [u10s4] – هَلْ يُمْكِنُنِي أَنْ…؟ هَلْ يُمْكِنُكَ أَنْ…؟ لَوْ سَمَحْتَ; after أَنْ the verb ends in -a (full rule in u12).

### A2 (u11–u20)

**u11 – shopping and clothes (shop)**
- `ar_non_human_plural` – These trousers are long: non-human plurals [u11s2] – plurals of things/animals take feminine singular adjectives, pronouns and verbs (المَلَابِسُ جَمِيلَةٌ، الأَحْذِيَةُ غَالِيَةٌ).
- `ar_demonstratives_full` – This, that, these: all demonstratives [u11s3] – هٰذَا، هٰذِهِ، هٰؤُلَاءِ، ذٰلِكَ، تِلْكَ، أُولٰئِكَ; هٰذَا قَمِيصٌ "this is a shirt" vs هٰذَا القَمِيصُ "this shirt".

**u12 – cooking and recipes (market)**
- `ar_imperative_all_persons` – Cut, mix, add: the imperative for everyone [u12s3] – m./f./pl. (قَطِّعْ، قَطِّعِي، قَطِّعُوا); hamzat al-waṣl (اُطْبُخْ، اِغْسِلْ); Form II and IV imperatives (أَضِفْ).
- `ar_an_subjunctive_yajib` – You must: yajibu an + the subjunctive [u12s4] – يَجِبُ أَنْ، لَا بُدَّ أَنْ، مِنَ الأَفْضَلِ أَنْ; subjunctive: -u → -a, -īna/-ūna lose ن (أَنْ تَطْبُخِي، أَنْ يَطْبُخُوا).

**u13 – body and health, at the doctor (pharmacy)**
- `ar_object_suffixes` – It hurts me: object suffixes on verbs [u13s2] – يُؤْلِمُنِي رَأْسِي; -nī, -ka, -ki, -hu, -hā, -nā, -kum, -hum on verbs (يَفْحَصُهُ الطَّبِيبُ).
- `ar_kana_past` – I was ill: kāna [u13s3] – كُنْتُ، كُنْتَ، كُنْتِ، كَانَ، كَانَتْ، كُنَّا، كَانُوا; predicate in the accusative (كُنْتُ مَرِيضًا أَمْسِ); سَيَكُونُ for the future.

**u14 – holidays and travel plans (station)**
- `ar_qad_already` – I have already booked: qad + past [u14s2] – قَدْ / لَقَدْ for done-and-relevant (قَدْ حَجَزْتُ التَّذَاكِرَ); هَلْ … بَعْدُ؟; "never" = لَمْ … أَبَدًا comes in u16.
- `ar_past_singular` – I visited, you swam: the past tense (singular) [u14s4] – sound Form I past: -tu, -ta, -ti, -a, -at (زُرْتُ as a chunk); stem vowel a/i/u (كَتَبَ، شَرِبَ، كَبُرَ).

**u15 – my town, directions, services (post)**
- `ar_ordinals` – The second street: ordinal numbers [u15s2] – الأَوَّل/الأُولَى … العَاشِر/العَاشِرَة; they follow the noun and agree (الشَّارِعُ الثَّانِي، الإِشَارَةُ الثَّالِثَةُ).
- `ar_comparative` – Bigger, quieter: afʿal min [u15s4] – أَكْبَرُ مِنْ، أَهْدَأُ مِنْ; no gender change; أَكْثَرُ / أَقَلُّ + noun for long adjectives (أَكْثَرُ ازْدِحَامًا).

**u16 – last weekend, telling what happened (home)**
- `ar_past_plural` – We cleaned, they went out: the past tense (plural) [u16s1] – -nā, -tum, -ū (+ silent alif: خَرَجُوا), -na in the table; the verb before a plural subject stays singular (خَرَجَ الأَوْلَادُ).
- `ar_past_negation_lam` – I didn't go: mā + past and lam + jussive [u16s3] – مَا ذَهَبْتُ = لَمْ أَذْهَبْ; jussive = present without -u, without ن in -īna/-ūna; لَمْ … بَعْدُ "not yet", لَمْ … أَبَدًا "never".

**u17 – jobs and work (school)**
- `ar_active_participle` – Worker, writer, on my way: the fāʿil pattern [u17s1] – Form I participle فَاعِل as a noun (كَاتِب، عَامِل، سَائِق) and as a state (أَنَا ذَاهِبٌ إِلَى العَمَلِ "I'm on my way to work"); derived forms with مُـ (مُدَرِّس، مُوَظَّف).
- `ar_kana_habitual` – I used to work at night: kāna + present [u17s4] – كُنْتُ أَعْمَلُ لَيْلًا (habit or ongoing past); contrast with the simple past; كَانَ يَعْمَلُ وَالْآنَ…

**u18 – weather and seasons, nature (park)**
- `ar_numbers_3_10_counted` – Three months, four seasons: counting things [u18s1] – 3–10 + genitive plural with reverse gender (ثَلَاثَةُ أَشْهُرٍ، أَرْبَعُ سَاعَاتٍ); 1–2 follow the noun; 11+ comes in u34.
- `ar_superlative` – The coldest month: the superlative [u18s4] – أَفْعَل + indefinite noun (أَبْرَدُ شَهْرٍ), الأَفْعَل (الأَكْبَرُ / الكُبْرَى), أَكْثَرُ … + tamyīz preview.

**u19 – sport and hobbies (park)**
- `ar_forms_ii_v` – Train and practise: verb forms II and V [u19s1] – فَعَّلَ / يُفَعِّلُ (دَرَّبَ "to coach"), تَفَعَّلَ / يَتَفَعَّلُ (تَدَرَّبَ "to train"); II = doing to someone, V = to oneself; present prefix vowel u- in II.
- `ar_mundhu_duration` – Since when, for how long: mundhu [u19s3] – مُنْذُ + time (مُنْذُ سَنَتَيْنِ، مُنْذُ الصَّبَاحِ); مُنْذُ مَتَى؟ لِمُدَّةِ…; frequency مَرَّةً فِي الأُسْبُوعِ.

**u20 – plans, invitations, the future (hotel)**
- `ar_sawfa_lan` – I will, I won't: sawfa and lan [u20s1] – سَوْفَ vs سَـ; negative future لَنْ + subjunctive (لَنْ أُسَافِرَ); time words for plans.
- `ar_invitations` – Would you like to come?: inviting, accepting, refusing [u20s2] – هَلْ تُحِبُّ أَنْ…؟ مَا رَأْيُكَ فِي…؟ بِكُلِّ سُرُورٍ، يَا لَيْتَ وَلَكِنْ…، أَعْتَذِرُ.

### B1 (u21–u30)

**u21 – life experiences and memories (home)**
- `ar_indama_lamma` – When I was a child: ʿindamā and lammā [u21s1] – عِنْدَمَا + any tense, لَمَّا + past (narration); عِنْدَمَا كُنْتُ صَغِيرًا…; حِينَ.
- `ar_pluperfect_kana_qad` – I had already left: kāna qad + past [u21s4] – كُنْتُ قَدْ غَادَرْتُ; ordering events in a story; قَبْلَ ذٰلِكَ، فِيمَا بَعْدُ.

**u22 – feelings and relationships (cafe)**
- `ar_form_vi_reciprocal` – We understand each other: form VI [u22s2] – تَفَاعَلَ / يَتَفَاعَلُ (تَفَاهَمَ، تَعَارَفَ، تَشَاجَرَ، تَصَالَحَ); "each other" = بَعْضُهُمْ بَعْضًا.
- `ar_dual_verbs_pronouns` – The two of them: dual pronouns and verbs [u22s3] – هُمَا، أَنْتُمَا؛ past -ā / -atā (تَزَوَّجَا)، present -āni (يَلْتَقِيَانِ); dual possessive -humā.

**u23 – studies and learning (school)**
- `ar_verb_forms_system` – One root, many verbs: forms I–X [u23s3] – root + pattern; forms II, III, IV, V, VI, VII, VIII, X with meanings (عَلِمَ، عَلَّمَ، تَعَلَّمَ، اِسْتَعْلَمَ); how to read a dictionary entry.
- `ar_masdar` – Learning is fun: the verbal noun (maṣdar) [u23s5] – maṣdar patterns of forms II–X (تَعْلِيم، مُرَاجَعَة، اِسْتِخْدَام); maṣdar instead of أَنْ + verb (مِنَ المُهِمِّ المُرَاجَعَةُ = أَنْ تُرَاجِعَ).

**u24 – working life, a job interview (post)**
- `ar_verbs_with_prepositions` – Apply for, get, look for: verbs and their prepositions [u24s1] – تَقَدَّمَ إِلَى/لِـ، حَصَلَ عَلَى، بَحَثَ عَنْ، اِشْتَرَكَ فِي، اِعْتَمَدَ عَلَى; learn the preposition with the verb; the preposition takes the suffix (أَبْحَثُ عَنْهُ).
- `ar_ma_zala_lam_yaud` – Still and no longer: mā zāla and lam yaʿud [u24s3] – مَا زِلْتُ أَعْمَلُ / لَا يَزَالُ; لَمْ يَعُدْ + present "no longer"; with adjectives (مَا زَالَ مُدِيرًا).

**u25 – media, news, the internet (museum)**
- `ar_reported_inna_anna` – He said that…: qāla inna and anna [u25s1] – قَالَ إِنَّ but ذَكَرَ / أَعْلَنَ / عَرَفَ أَنَّ; the noun after them is accusative or a suffix (إِنَّهُ، أَنَّهَا); أَنْ + verb vs أَنَّ + noun.
- `ar_passive_intro` – It is used, it was published: the passive (form I) [u25s3] – internal vowels: كُتِبَ / يُكْتَبُ، نُشِرَ، يُقَالُ; no agent; يُمْكِنُ + passive.

**u26 – environment and the city (park)**
- `ar_negative_imperative` – Don't throw it away: lā + jussive [u26s4] – لَا تَرْمِ، لَا تُسْرِفُوا، لَا تَتْرُكِي; jussive of hollow and defective verbs (لَا تَقُلْ، لَا تَرْمِ).
- `ar_lam_al_amr_lets` – Let's recycle: li- + jussive and hayyā [u26s5] – لِنُعِدْ تَدْوِيرَ…، فَلْنَبْدَأْ; هَيَّا بِنَا; لِيَفْعَلْ كُلُّ وَاحِدٍ…

**u27 – traditions, festivals, culture (market)**
- `ar_hollow_verbs` – Fast, visit, return: hollow verbs [u27s1] – صَامَ/يَصُومُ، زَارَ/يَزُورُ، عَادَ/يَعُودُ، نَامَ/يَنَامُ، بَاعَ/يَبِيعُ; long vowel shortens before consonant endings (زُرْتُ، صُمْنَا) and in the jussive.
- `ar_relative_pronouns` – The sweets that we make: alladhī, allatī [u27s2] – الَّذِي، الَّتِي، الَّذِينَ، اللَّوَاتِي/اللَّاتِي، dual اللَّذَانِ؛ no relative after an indefinite noun (عَادَةٌ نُحِبُّهَا); the returning pronoun.

**u28 – travel problems and complaints (station)**
- `ar_assimilated_doubled_verbs` – Arrive, find, return: assimilated and doubled verbs [u28s1] – وَصَلَ/يَصِلُ، وَجَدَ/يَجِدُ (و drops in the present); رَدَّ/يَرُدُّ، ضَلَّ (shadda opens before consonant endings: رَدَدْتُ).
- `ar_passive_participle` – Lost, broken, cancelled: the passive participle [u28s2] – مَفْعُول (مَفْقُود، مَكْسُور، مَحْجُوز)؛ derived forms مُفَعَّل / مُفْعَل (مُلْغًى، مُؤَجَّل).

**u29 – health and lifestyle (pharmacy)**
- `ar_defective_verbs` – Walk, run, forget: defective verbs [u29s1] – مَشَى/يَمْشِي، جَرَى/يَجْرِي، نَسِيَ/يَنْسَى، دَعَا/يَدْعُو، بَقِيَ; past and present tables; jussive (لَمْ يَمْشِ).
- `ar_conditionals_idha_in` – If you rest: idhā and in [u29s5] – إِذَا + past (real, likely), إِنْ + jussive/past; answer with فَـ when it is not a plain verb (إِذَا تَعِبْتَ فَارْتَحْ).

**u30 – stories, films and books (museum)**
- `ar_narrative_connectors` – Then, so, until: linking a story [u30s3] – فَـ vs ثُمَّ vs وَ; بَعْدَ أَنْ + past، قَبْلَ أَنْ + subjunctive، حَتَّى، فَجْأَةً، وَفِي النِّهَايَةِ.
- `ar_hal_clause` – She came in smiling: the ḥāl [u30s4] – accusative participle/adjective (دَخَلَتْ مُبْتَسِمَةً) and the wa- clause (خَرَجَ وَهُوَ غَاضِبٌ); describing characters in action.

### B2 (u31–u40)

**u31 – opinions and debate (cafe)**
- `ar_opinion_verbs_two_objects` – I think, I consider: opinion verbs [u31s1] – أَعْتَقِدُ / أَرَى / أَظُنُّ أَنَّ…; verbs with two accusatives (ظَنَّ، حَسِبَ، اِعْتَبَرَ، وَجَدَ: أَعْتَبِرُهُ حَلًّا مُنَاسِبًا).
- `ar_inna_sisters` – Indeed, but, perhaps: inna and her sisters [u31s4] – إِنَّ، أَنَّ، لٰكِنَّ، لَعَلَّ (+ accusative subject, nominative predicate); لٰكِنْ vs لٰكِنَّ; ka-anna and layta come later.

**u32 – society and change (school)**
- `ar_tamyiz` – More educated, fewer jobs: tamyīz [u32s2] – أَكْثَرُ / أَقَلُّ + accusative noun (أَكْثَرُ تَعْلِيمًا، أَقَلُّ دَخْلًا); tamyīz after quantities (كِيلُو لَحْمًا) and with كَمْ.
- `ar_kana_sisters_change` – It became: kāna's sisters [u32s3] – أَصْبَحَ، صَارَ، ظَلَّ، أَمْسَى، بَاتَ + accusative predicate; review of لَيْسَ and مَا زَالَ inside the group.

**u33 – science and technology (museum)**
- `ar_passive_derived_forms` – It was invented: the passive of all forms [u33s3] – اُخْتُرِعَ، يُسْتَخْدَمُ، طُوِّرَ؛ تَمَّ + maṣdar (تَمَّ اكْتِشَافُ…); agent with مِنْ قِبَلِ / عَلَى يَدِ (in formal writing).
- `ar_law_hypothetical` – If we had a time machine: law … la- [u33s5] – لَوْ + past, answer with لَـ (لَوْ كَانَ عِنْدَنَا… لَسَافَرْنَا); negative لَوْ لَمْ…، لَمَا…; لَوْلَا + noun.

**u34 – money, economy, consumption (shop)**
- `ar_future_perfect` – I will have paid: sa-yakūnu qad [u34s2] – سَأَكُونُ قَدْ سَدَّدْتُ القَرْضَ; with deadlines بِحُلُولِ، قَبْلَ نِهَايَةِ.
- `ar_numbers_large_tamyiz` – 25 dinars, a thousand, a million: numbers and counted nouns [u34s5] – 11–99 + accusative singular (خَمْسَةٌ وَعِشْرُونَ دِينَارًا)، 100/1000/مِلْيُون + genitive singular, percent (فِي المِئَةِ), ordinals 11+.

**u35 – law, rules, rights (post)**
- `ar_permission_obligation_verbs` – Allow, forbid, force: verbs of permission and demand [u35s1] – سَمَحَ لِـ… بِـ، مَنَعَ… مِنْ، أَجْبَرَ عَلَى، طَالَبَ بِـ، يُحْظَرُ؛ with maṣdar or أَنْ.
- `ar_purpose_li_kay_hatta` – So that, unless: purpose and condition clauses [u35s5] – لِـ، كَيْ، لِكَيْ، حَتَّى + subjunctive، لِئَلَّا; إِلَّا إِذَا، شَرْطَ أَنْ، مَا دَامَ.

**u36 – arts and literature (museum)**
- `ar_ka_anna_as_if` – As if: ka-anna and ka-mā law [u36s4] – كَأَنَّ + accusative (كَأَنَّ اللَّوْحَةَ حَيَّةٌ)، كَمَا لَوْ + past; كَأَنَّمَا.
- `ar_exclamation_ma_afala` – How beautiful!: mā afʿala [u36s5] – مَا أَجْمَلَ اللَّوْحَةَ! (accusative noun), مَا أَجْمَلَهَا!؛ أَفْعِلْ بِهِ (recognise); يَا لَهُ مِنْ…!

**u37 – history and memory (museum)**
- `ar_diptotes` – Empires, mosques, Baghdad: nouns without tanwīn [u37s1] – diptotes: patterns مَفَاعِل/مَفَاعِيل، فُعَلَاء، أَفْعِلَاء، أَفْعَل، most foreign/feminine names; -u / -a (no -i, no tanwīn) unless definite.
- `ar_layta_wishes` – If only: layta and regret [u37s5] – لَيْتَ / يَا لَيْتَ + accusative (لَيْتَنِي عِشْتُ…)، لَوْ أَنَّ…، كَانَ مِنَ المُمْكِنِ أَنْ؛ counterfactual past with لَوْ … لَمَا (built on u33).

**u38 – work: meetings, emails, negotiation (hotel)**
- `ar_reported_requests` – She asked me to: reporting requests and orders [u38s1] – طَلَبَ مِنْهُ أَنْ، أَمَرَ بِـ، نَصَحَهُ بِأَنْ، اِقْتَرَحَ أَنْ؛ person and tense shifts.
- `ar_formal_requests` – We would be grateful if…: formal written requests [u38s2] – أَرْجُو أَنْ، يُسْعِدُنِي أَنْ، نَوَدُّ أَنْ، سَأَكُونُ مُمْتَنًّا لَوْ؛ e-mail formulas (تَحِيَّةً طَيِّبَةً، وَتَفَضَّلُوا بِقَبُولِ…).

**u39 – global issues, climate, migration (station)**
- `ar_concessive` – Although, even if: raghma and wa-law [u39s4] – رَغْمَ / عَلَى الرَّغْمِ مِنْ + noun، رَغْمَ أَنَّ، مَعَ أَنَّ، وَلَوْ، وَإِنْ؛ إِلَّا أَنَّ "however".
- `ar_time_clauses` – Before it's too late: time clauses [u39s5] – قَبْلَ أَنْ + subjunctive، بَعْدَ أَنْ + past، رَيْثَمَا، رِيثَ، مَا إِنْ … حَتَّى، كُلَّمَا.

**u40 – mind and wellbeing (pharmacy)**
- `ar_mafool_mutlaq` – Breathe deeply: the absolute object [u40s3] – verb + its own maṣdar in the accusative (تَنَفَّسْ تَنَفُّسًا عَمِيقًا، نَامَ نَوْمًا هَادِئًا)؛ كَثِيرًا، جِدًّا as its short form.
- `ar_verbs_of_beginning` – Started to, began to: verbs of beginning [u40s4] – أَخَذَ، بَدَأَ، شَرَعَ، رَاحَ، صَارَ + present (أَخَذْتُ أَشْعُرُ بِالرَّاحَةِ)؛ تَوَقَّفَ عَنْ + maṣdar.

### C1 (u41–u50)

**u41 – idioms and figurative speech (cafe)**
- `ar_adjectival_idafa` – Long-tempered, light-blooded: adjective + noun idioms [u41s1] – improper iḍāfa (طَوِيلُ البَالِ، خَفِيفُ الظِّلِّ، قَصِيرُ النَّظَرِ); agreement of the adjective with the person.
- `ar_tashbih_similes` – As brave as a lion: similes [u41s4] – كَـ، مِثْلَ، كَأَنَّ، يُشْبِهُ؛ تَشْبِيه parts; fixed similes (كَالأَسَدِ، أَسْرَعُ مِنَ البَرْقِ).

**u42 – register: formal and casual, politeness (hotel)**
- `ar_vocative_ya` – Dear sir: the vocative [u42s1] – يَا + name/indefinite (يَا أَحْمَدُ، يَا سَيِّدِي)، يَا أَيُّهَا / يَا أَيَّتُهَا + definite؛ أَعِزَّائِي in letters.
- `ar_honorific_address` – Your Excellency, Professor: forms of respect [u42s5] – حَضْرَتُكَ، سِيَادَتُكَ، سَعَادَتُكُمْ؛ plural of respect أَنْتُمْ؛ titles (الأُسْتَاذ، الدُّكْتُور، المُهَنْدِس)؛ casual vs formal fuṣḥā word choice (no dialect).

**u43 – academic language, arguing a point (school)**
- `ar_formal_connectors` – Moreover, therefore, whereas: formal connectors [u43s3] – أَمَّا … فَـ، إِذْ، حَيْثُ، بِنَاءً عَلَى ذٰلِكَ، وَعَلَيْهِ، فَضْلًا عَنْ، فِي حِينِ، بَيْدَ أَنَّ.
- `ar_nominal_style` – The carrying out of research: nominal style [u43s5] – chains of maṣdar + iḍāfa (إِجْرَاءُ البَحْثِ)، قَامَ بِـ + maṣdar، تَمَّ + maṣdar، verbal → nominal rewriting.

**u44 – politics and public life (post)**
- `ar_exception_illa` – All except, nothing but: exception [u44s2] – إِلَّا (accusative after a full sentence; free case after a negative), غَيْر / سِوَى + genitive، مَا … إِلَّا "only".
- `ar_mafool_li_ajlih` – They went out in protest: the object of reason [u44s6] – accusative maṣdar of reason (خَرَجُوا احْتِجَاجًا، تَقْدِيرًا لِـ)؛ alternatives لِـ + maṣdar، مِنْ أَجْلِ.

**u45 – humour, irony, wordplay (cafe)**
- `ar_conjecture_rubbama` – Maybe he meant…: guessing and hedging [u45s3] – رُبَّمَا، قَدْ + present "may", لَعَلَّهُ، يَبْدُو أَنَّ، لَا بُدَّ أَنَّهُ (guessing about the past: لَا بُدَّ أَنَّهُ قَصَدَ…).
- `ar_emphasis_la_qad_nun` – I swear I will!: emphasis [u45s5] – لَقَدْ، إِنَّ … لَـ (إِنَّهُ لَذَكِيٌّ)، energetic -anna (لَأَفْعَلَنَّ) recognised in jokes and set phrases; أَجَلْ، بَلَى.

**u46 – philosophy and values (museum)**
- `ar_relative_man_ma` – Whoever, what: man and mā as relatives [u46s3] – مَنْ يَعْمَلْ…، مَا تَقُولُهُ؛ مِمَّا، عَمَّا؛ مَا vs الَّذِي.
- `ar_indefinite_conditionals_mahma` – Whatever happens: mahmā, kullamā, ayy [u46s6] – مَهْمَا + jussive/past، أَيًّا كَانَ، حَيْثُمَا، أَيْنَمَا، كُلَّمَا … (اِزْدَادَ)…

**u47 – journalism and persuasion (museum)**
- `ar_unconfirmed_reporting` – Sources say…: reporting without confirming [u47s2] – أَفَادَتْ، أَشَارَتْ، نَقَلَتْ عَنْ؛ وَفْقًا لِـ، حَسَبَ؛ يُقَالُ إِنَّ، مِنَ المُرَجَّحِ أَنْ؛ passive of reporting verbs.
- `ar_restriction_fronting` – It was the mayor who…: emphasis by order [u47s6] – إِنَّمَا؛ fronting the object or the circumstance (تَقْدِيم: بِالحَقَائِقِ نُقْنِعُ)؛ هُوَ الَّذِي / هِيَ الَّتِي.

**u48 – business and negotiation (hotel)**
- `ar_nima_bisa` – An excellent deal: praise and blame [u48s1] – نِعْمَ / بِئْسَ (نِعْمَ الشَّرِيكُ)، حَبَّذَا / لَا حَبَّذَا؛ use in formal speech.
- `ar_conditional_fa_answer` – Should a delay occur, then…: conditions in contracts [u48s5] – فِي حَالِ / فِي حَالَةِ + maṣdar، مَا لَمْ، answer with فَـ (فَإِنَّ الشَّرِكَةَ…، فَلَنْ…، فَقَدْ…)، إِنْ … وَإِلَّا.

**u49 – psychology and human behaviour (pharmacy)**
- `ar_kada_asa` – He almost cried: kāda and ʿasā [u49s2] – كَادَ / يَكَادُ + present، لَمْ يَكَدْ، أَوْشَكَ عَلَى، عَسَى أَنْ.
- `ar_form_meanings` – Pretend, consider, seek: what the forms add [u49s5] – VI pretending (تَجَاهَلَ، تَظَاهَرَ، تَمَارَضَ)، X considering/seeking (اِسْتَحْسَنَ، اِسْتَصْعَبَ)، VII/VIII reflexive-passive (اِنْسَحَبَ، اِنْفَعَلَ).

**u50 – the language itself: dialects, slang, history (market)**
- `ar_dialects_overview` – Fuṣḥā and the dialects [u50s2] – diglossia; Egyptian, Levantine, Gulf, Maghrebi: b-/ʿam present, ḥa-/raḥ future, negation mā…sh, ق as ʾ/g, ث as t/s; the same sentence in fuṣḥā and two dialects (dialect forms only in this chapter, in `s` of examples and some dialog lines marked by the speaker).
- `ar_hamza_spelling` – Where does hamza sit?: writing norms [u50s5] – seat rules (أ إ ؤ ئ ء) by the strongest vowel; hamzat al-waṣl vs qaṭʿ; ة vs ه، ى vs ي (common errors); hamzated verbs (أَكَلَ، سَأَلَ، قَرَأَ).

---

## 3. Pitfalls to explain in grammar notes (English and Russian speakers)

- **No "to be" in the present**: both groups add a verb that isn't there; Russian speakers are lucky (Я студент = أَنَا طَالِب),
  English speakers must drop "is". Past and future do need كَانَ / سَيَكُونُ.
- **Definiteness is marked everywhere**: the adjective repeats ال (البَيْتُ الكَبِيرُ). Without it, it becomes a sentence
  ("the house is big"). Russians have no articles at all; English speakers forget the second "the".
- **Iḍāfa**: the first noun never takes ال or tanwīn (*الكِتَابُ الطَّالِبِ is wrong). Russians: it works like the genitive
  «книга студента»; English: like "the student's book".
- **Non-human plurals agree as feminine singular**: السَّيَّارَاتُ سَرِيعَةٌ، الكُتُبُ الَّتِي قَرَأْتُهَا. Both groups expect plural.
- **Verb before a plural subject stays singular**: ذَهَبَ الطُّلَّابُ, but الطُّلَّابُ ذَهَبُوا.
- **Gender of "you" and of verbs**: تَكْتُبُ (you m. / she) vs تَكْتُبِينَ (you f.); أَنْتَ/أَنْتِ – neither English nor Russian marks this.
  Note that تَـ means both "you (m.)" and "she".
- **Numbers 3–10 take the "wrong" gender** (ثَلَاثَةُ كُتُبٍ، ثَلَاثُ سَيَّارَاتٍ) and the counted noun changes case/number
  with the number (3–10 genitive plural, 11–99 accusative singular, 100+ genitive singular) – Russians will compare with
  «два стола / пять столов» (useful analogy: the noun form depends on the number).
- **Two past-like meanings**: Arabic past ≠ English perfect tenses; "have done" = قَدْ + past, "used to / was doing" = كَانَ + present.
  Russian aspect (сделал/делал) maps quite well: past ≈ perfective, كَانَ يَفْعَلُ ≈ imperfective past.
- **Roots, not words**: a dictionary is ordered by root (مَكْتَب under ك ت ب). Explain the root early (u3–u6) and the forms at u19/u23.
- **Broken plurals must be memorised** – no rule gives كِتَاب → كُتُب; learn the plural with the singular.
- **Sounds**: ع، ح، ق، and emphatics ص ض ط ظ have no equivalent; Russian х ≈ خ, but ح is softer. English speakers confuse
  ه/ح, Russians ع/ء. Give a hint, never a long phonetics lecture.
- **Short vowels are not written in normal texts** from B1; reading needs knowledge of patterns. Case endings are pronounced in
  careful MSA but usually dropped in pause – the course's `r` shows this.
- **Reading right to left**, letters change shape by position; numbers inside the text are still written left to right.
- **أَنْ vs أَنَّ vs إِنَّ**: أَنْ + verb (subjunctive), أَنَّ + noun after verbs of knowing/thinking, إِنَّ after قَالَ.
- **لَا / لَمْ / لَنْ / مَا / لَيْسَ**: five negations by tense and sentence type – a frequent source of errors; recap whenever a new one appears.

---

## 4. Checklist for chapter writers

1. Read `docs/COURSE_FORMAT.md`, this plan, and `es/uN.json` (structure, sections, sizes, scenes).
2. Unit head: same `id`, `level`, `place` as the Spanish chapter; `title` en/ru your own (natural, short).
3. **Sizes**: number of words and of sentences within ±10% of the Spanish chapter; dialog lines and reading lines **exactly**
   the same count; same number of dialog/reading questions; 2 grammar topics (the ids above), each 3+ examples, 6+ drills.
4. **Sections**: same keys as the Spanish chapter (`uNs1`…); every word id in exactly one section's `words`; the section topic
   is the one in `sections.json`; grammar ids in the section given in section 2 above.
5. **Words**: follow the meaning of the Spanish list (adapted culturally, 1.9); drop article/ser-type entries and add the Arabic
   function words listed for your chapter (1.10); `w` fully vowelled citation form; verbs "past، present"; gender pairs "m، f";
   `g` per 1.4; `r` per 1.2; id per 1.5; `pic` only from `tools/pics.py`.
6. **Never re-teach** a word or grammar point from an earlier chapter; use earlier words freely. Use only grammar taught up to
   your chapter (1.11), at most one new word per sentence.
7. **Script**: tashkīl per 1.1 (A1–A2 full with case endings, B1+ unvowelled); Arabic punctuation ، ؟ ؛ and «»; numbers as words.
8. **r** filled on every word, sentence, dialog line and reading line, with case endings inside and pause at the end.
9. **Address**: pet masculine; generic "you/I" masculine in `s`, feminine in `alt`; polite words in service scenes.
10. **Translations**: en and ru natural, 1–3 variants; Russian with «–», never «—»; no brands, no real people; names and towns from 1.8.
11. **Drills**: exactly one `___`, answer in `opts` (3–4, unique), `why` short in both bases.
12. Save as UTF-8, pretty-printed, `ensure_ascii=False`; run `python tools/check_course.py ar --unit uN` and fix every error.
