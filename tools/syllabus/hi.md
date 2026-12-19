# Hindi course plan (`hi`)

Plan for the 50 units of the Hindi course in `app/src/main/assets/course/hi/`. Each chapter writer reads this file,
`docs/COURSE_FORMAT.md` and the Spanish chapter with the same number (`es/uN.json`). The Spanish chapter gives the
**shape** (sections, word topics, counts, dialog and reading scenes). This plan gives the **Hindi decisions**: spelling,
romanization, ids, grammar topics, names and places. Where this plan and the Spanish chapter disagree, this plan wins.

Head (already in `hi/course.json`): `"lang": "hi"`, `"tts": "hi-IN"`, `"spaces": true`, `"bases": ["en", "ru"]`.
So `"tok"` is always `[]`, `"k"` is always `""`, and `"r"` is **required** on every word, sentence, dialog line and reading line.

---

## 1. Conventions

### 1.1 Script and spelling
- Standard modern Hindi (खड़ी बोली) in Devanagari, as in textbooks and quality newspapers. Never Latin script or Urdu script in `"s"`/`"w"`.
- **Nasals.** Anusvara (ं) for a nasal consonant before another consonant: हिंदी, संबंध, ठंडा, अंदर, पंद्रह (not हिन्दी, सम्बन्ध).
  Chandrabindu (ँ) for a nasal vowel when nothing is written above the line: हाँ, माँ, यहाँ, कहाँ, आँख, हूँ, पाँच.
  Bindu (ं) for a nasal vowel when a vowel sign already sits above the line: में, हैं, नहीं, मैं, कहीं, गईं.
- **Nukta.** Always write ज़ and फ़ where the sound is z / f: ज़रूर, ज़्यादा, रोज़, कमीज़, फ़ोन, सफ़ेद, साफ़, कॉफ़ी.
  Do **not** use क़ ख़ ग़ (write कीमत, खुश, खबर, गलत, खयाल, बाकी). ड़ and ढ़ are native letters, always written: लड़का, पढ़ना.
- **Verb endings with y/v:** write the vowel forms: गए, गई, गईं, लिए, दिए, किए, पिए, जाए, जाएँ, जाएगा, आइए, दीजिए
  (not गये, गयी, लिये, जायेगा, आइये).
- **English loans** as Hindi writes them: स्टेशन, टिकट, बस, ट्रेन, होटल, कमरा (native), डॉक्टर, कॉलेज, ऑफ़िस, कॉफ़ी
  (ॉ for English "o" in doctor/coffee/office). Everyday loans are fine at every level; they are how Hindi is spoken.
- **Vocabulary layer.** A1–B1: everyday Hindustani (मदद, कोशिश, शुरू, ज़रूरी, सवाल, जवाब, दोस्त). From B2 add the formal
  Sanskritic words of writing and news (सहायता, प्रयास, आरंभ, आवश्यक, प्रश्न, उत्तर, मित्र) as new words; u42 teaches the contrast.
- Digits: number words are taught in u4 and u11; in those chapters write numbers as words. Elsewhere prices, times, years,
  dates and percentages may use ordinary digits: 50 रुपये, 5 बजे, 1947 में. Never use Devanagari digits (५).
- Money: रुपया / रुपये (and पैसा). Write "50 रुपये", never "₹50" or "Rs".

### 1.2 Romanization for `"r"`
A learner-friendly scheme with macrons and dots, written **as Hindi is pronounced** (schwa deletion applied).

| Devanagari | r | | Devanagari | r | | Devanagari | r |
|---|---|---|---|---|---|---|---|
| अ आ | a ā | | क ख ग घ | k kh g gh | | त थ द ध न | t th d dh n |
| इ ई | i ī | | च छ ज झ | ch chh j jh | | प फ ब भ म | p ph b bh m |
| उ ऊ | u ū | | ट ठ ड ढ ण | ṭ ṭh ḍ ḍh ṇ | | य र ल व | y r l v |
| ए ऐ | e ai | | ड़ ढ़ | ṛ ṛh | | श ष स ह | sh sh s h |
| ओ औ | o au | | ज़ फ़ | z f | | ऋ (कृपया) | ri |
| ॉ | o | | क्ष ज्ञ | ksh gy | | ः (rare) | as spoken |

- **Nasal vowel** (ँ, or ं over a vowel): `ṁ` after the vowel: हाँ hāṁ, मैं maiṁ, नहीं nahīṁ, हैं haiṁ, में meṁ, हूँ hūṁ.
- **Anusvara before a consonant** = the nasal you hear: `m` before p/ph/b/bh/m, otherwise `n`: हिंदी hindī, ठंडा ṭhanḍā, संबंध sambandh, पंद्रह pandrah.
- **Schwa deletion:** drop the silent inherent a: कमरा kamrā, समझना samajhnā, लड़की laṛkī, सबसे sabse, अपना apnā, बोलना bolnā, नमक namak.
- **Words:** lowercase except names: नमस्ते namaste, लड़का laṛkā, पानी pānī, खाना khānā, जाना jānā, के पास ke pās, मुंबई Mumbaī.
- **Sentences:** the same words, space for space with `"s"`; capital first letter and names; `।` becomes `.`; other punctuation as in `"s"`.
  - मेरा नाम प्रिया है। → `Merā nām Priyā hai.`
  - क्या आप चाय पिएँगे? → `Kyā āp chāy pieṁge?`
  - मैंने कल दो किलो आम खरीदे। → `Maiṁne kal do kilo ām kharīde.`
  - हमें स्टेशन जाना है, ज़रा जल्दी कीजिए! → `Hameṁ sṭeshan jānā hai, zarā jaldī kījie!`

### 1.3 What goes into `"w"`
- Hindi has **no articles**: nouns are bare, in the direct singular: `किताब`, `लड़का`, `घर`. (Spanish "el café" → `कॉफ़ी`.)
- Person nouns with two genders are **two entries**, as in the Spanish course: `लड़का` / `लड़की`, `भाई` / `बहन`,
  `अध्यापक` / `अध्यापिका`, `पड़ोसी` / `पड़ोसन`, `धोबी` / `धोबिन`. Common-gender nouns (`दोस्त`, `डॉक्टर`, `मेहमान`) are one entry.
- Adjectives: the **masculine direct singular** only: `अच्छा`, `महँगा`, `बड़ा` (Spanish "encantado, encantada" becomes one entry).
  Invariable adjectives as they are: `सुंदर`, `लाल`, `साफ़`.
- Verbs: the **infinitive in -ना** is the dictionary form: `जाना`, `खाना`, `देखना`, `सकना`. Noun + verb units are one entry:
  `इंतज़ार करना` (to wait), `पसंद करना`, `याद आना`, `शुरू होना`. Compound verbs are not entries (कर लेना is grammar).
- Pronouns in the direct form (`मैं`, `वह`); possessives in the masculine (`मेरा`, `आपका`).
- Postpositions as entries only where listed in §2 (`में`, `पर`, `से`, `का`, `को`, `तक`, `ने`, `के पास` …), in their base form.
- Set phrases are one entry: `कोई बात नहीं`, `आप कैसे हैं?`, `बहुत-बहुत धन्यवाद`, `मुझे … चाहिए` is NOT a word (`चाहिए` is).
- Idioms at B2–C1: the whole phrase in its dictionary form, verb in -ना: `नाक कटना`, `कान खाना`, `हाथ बँटाना`.

### 1.4 `"g"`
- `"m"` or `"f"` for **every noun**, including loans (`बस` f, `ट्रेन` f, `होटल` m, `कार` f, `फ़ोन` m, `चाय` f, `पानी` m, `दही` m, `सड़क` f).
  Plural-only nouns get their gender too (`लोग` m). Hindi has no neuter: never `"n"`; do not use `"pl"`.
- Common-gender person nouns (`दोस्त`, `डॉक्टर`) take `"m"` (the grammatical default); the note may say a woman friend is दोस्त + feminine agreement.
- `""` for everything else (verbs, adjectives, pronouns, postpositions, phrases, names).

### 1.5 Word ids
- ASCII `[a-z0-9_]`, made from `"r"`: **ā → aa**; every other mark dropped (ī→i, ū→u, ṭ→t, ḍ→d, ṇ→n, ṛ→r, ṁ→n); spaces and hyphens → `_`; `?` `…` dropped.
- No articles exist, so nothing to include. Verbs keep `-na`.
- Examples: नमस्ते `namaste` · धन्यवाद `dhanyavaad` · लड़की `larki` · पानी `paani` · मैं `main` · के पास `ke_paas` ·
  इंतज़ार करना `intazaar_karna` · आप कैसे हैं? `aap_kaise_hain` · सड़क `sarak` (ड़ = ṛ → r) · डॉक्टर `doktar` · ठंडा `thanda` ·
  बहुत-बहुत धन्यवाद `bahut_bahut_dhanyavaad`.
- **Homographs** (fixed, use exactly these): `khaana` = खाना to eat (u3), `khaana_food` = खाना food/meal (u3);
  `sona` = सोना to sleep (u7), `sona_gold` (B1+); `aam` = आम mango (u4), `aam_common` = आम ordinary (B1+);
  `phal` = फल fruit (u4), `phal_result` (B2+); `uttar` = उत्तर answer (B2 formal), `uttar_north` (u15);
  `par` = पर on/at (u5), `par_but` = पर but (C1 style); `kal` = कल yesterday **and** tomorrow, one entry (u13);
  `aana` = आना to come (u6) – the skill sense (मुझे … आता है) is grammar, not a new entry; `lagna` = लगना (u8, all senses).
- Any other clash: the later meaning appends a one-word English gloss (`_gold`, `_result`). Ids must also not collide with
  ids of earlier chapters that you cannot see: if a word is clearly basic (pronoun, number, colour, family, top 300 verbs)
  and the Spanish chapter introduces it only because Spanish needed it there, check the fixed list in §2 before adding it.

### 1.6 Form of address
- Default **आप** for strangers, shop staff, hotel staff, doctors, officials, elders, and all reading texts that address the reader.
  The verb with आप is plural (आप हैं, आप जाते हैं, आइए).
- **तुम** between friends, classmates, colleagues of the same age, siblings, partners, and to children. Use it in dialogs where the
  Spanish has friends using tú.
- **तू** appears in grammar tables from u1, but in sentences and dialogs only from u42 (where it is taught as intimate or rude).
- Respect for a third person: plural verb with a singular person (माँ आ रही हैं, शर्मा जी कहते हैं) – introduce in u2, use always for parents, teachers, elders.
- The **pet** in dialogs uses masculine first-person forms throughout the course (मैं जाता हूँ, मैं थका हूँ). The local's gender
  follows the name or role; make it visible early in the dialog and keep agreement consistent. Pet ↔ local follows the rules above
  (shop/hotel/doctor: आप; a friend: तुम).
- **Ambiguous gender in sentences.** A first- or second-person sentence whose English gives no gender must list the other-gender
  form in `"alt"`: `"s": "मैं थक गया हूँ।"`, `"alt": ["मैं थक गई हूँ।"]`. Do the same for तुम/आप variants where the English "you" is
  ambiguous and the sentence is short (A1–A2). Russian translations must match the gender chosen in `"s"` (я устал / я устала).

### 1.7 Punctuation and quotes
- Full stop is the danda **।** (no space before it). `?` `!` `,` `;` `:` as in English. No space before `?` and `!`.
- Quotes inside Hindi sentences and reading texts: curly double quotes “…”; a quote within a quote ‘…’.
  In `"r"` use the same quotes. In `t.en` "…", in `t.ru` «…».
- Ellipsis `…` (one character). Hyphen in reduplications and echo words: धीरे-धीरे, कभी-कभी, चाय-वाय.
- Russian text: en dash « – » only, never «—».

### 1.8 Names and places
Use only these first names (Russian transliteration in brackets for `t.ru`). Surnames, when needed: शर्मा, वर्मा, गुप्ता, सिंह, जोशी, मेहता
(ru: Шарма, Верма, Гупта, Сингх, Джоши, Мехта). With respect: नाम + जी (शर्मा जी, सुनीता जी).

| Female | r | ru | | Male | r | ru |
|---|---|---|---|---|---|---|
| प्रिया | Priyā | Прия | | राहुल | Rāhul | Рахул |
| अंजलि | Anjali | Анджали | | अमित | Amit | Амит |
| नेहा | Nehā | Неха | | रोहन | Rohan | Рохан |
| पूजा | Pūjā | Пуджа | | विक्रम | Vikram | Викрам |
| सुनीता | Sunītā | Сунита | | अर्जुन | Arjun | Арджун |
| कविता | Kavitā | Кавита | | सुरेश | Suresh | Суреш |
| मीरा | Mīrā | Мира | | रमेश | Ramesh | Рамеш |
| आशा | Āshā | Аша | | राजेश | Rājesh | Раджеш |
| रेखा | Rekhā | Рекха | | अनिल | Anil | Анил |
| निशा | Nishā | Ниша | | सुनील | Sunīl | Сунил |
| रितु | Ritu | Риту | | विजय | Vijay | Виджай |
| शालिनी | Shālinī | Шалини | | मनोज | Manoj | Манодж |
| गीता | Gītā | Гита | | दीपक | Dīpak | Дипак |
| अनीता | Anītā | Анита | | रवि | Ravi | Рави |
| दीपा | Dīpā | Дипа | | अजय | Ajay | Аджай |
| सरिता | Saritā | Сарита | | संजय | Sanjay | Санджай |
| कोमल | Komal | Комал | | मोहन | Mohan | Мохан |
| पल्लवी | Pallavī | Паллави | | किशोर | Kishor | Кишор |
| उषा | Ushā | Уша | | अरुण | Aruṇ | Арун |
| सीमा | Sīmā | Сима | | नितिन | Nitin | Нитин |

Towns and places (all `g` as used: towns m in agreement, rivers f):
दिल्ली Dillī (Дели) · मुंबई Mumbaī (Мумбаи) · जयपुर Jaipur (Джайпур) · लखनऊ Lakhnaū (Лакхнау) · वाराणसी Vārāṇasī (Варанаси) ·
आगरा Āgrā (Агра) · भोपाल Bhopāl (Бхопал) · पटना Paṭnā (Патна) · कानपुर Kānpur (Канпур) · इंदौर Indaur (Индаур) ·
शिमला Shimlā (Шимла) · देहरादून Dehrādūn (Дехрадун) · चंडीगढ़ Chanḍīgaṛh (Чандигарх) · उदयपुर Udaypur (Удайпур) ·
जोधपुर Jodhpur (Джодхпур) · कोलकाता Kolkātā (Калькутта) · हरिद्वार Haridvār (Харидвар) · ऋषिकेश Rishikesh (Ришикеш) ·
नैनीताल Nainītāl (Найнитал) · गंगा Gangā (Ганг, f).
Country/language words: भारत, हिंदी, अंग्रेज़ी, रूस, रूसी, इंग्लैंड, अमेरिका. Use चाय, समोसा, रोटी, दाल, सब्ज़ी, लस्सी, ढाबा,
मिठाई की दुकान, सब्ज़ी मंडी, ऑटो, रिक्शा, लोकल ट्रेन for local colour. Festivals: दिवाली, होली, रक्षाबंधन, ईद, लोहड़ी, छठ.
No brands (no named trains, airlines, apps, films, stars); no real living public figures; politicians and celebrities are invented
and unnamed ("एक मंत्री", "एक मशहूर लेखिका").

### 1.9 Spanish features Hindi lacks, and what replaces them
Translate the **content** of the Spanish chapter (section topics, scenes, word concepts), never its grammar.
- **Articles** (el/la, un/una): none. Drop the Spanish "un", "el" entries; use the slot for a Hindi word from the same section.
  एक can mean "a" but is used far less than English "a".
- **ser / estar**: both are होना. Location, identity, state: वह डॉक्टर है, वह घर पर है, वह थकी है. Where Spanish teaches the contrast,
  Hindi teaches the topic in §2 for that chapter instead. रहना = live/stay, बनना = become.
- **Gender**: Hindi has m/f only, and it shows in **verbs** (मैं जाता/जाती हूँ), adjectives, possessives and postpositions का/की/के.
- **Verb conjugation by person**: Hindi verbs show gender + number + person through participle + auxiliary; pronouns are not dropped.
- **Subjunctive**: Hindi has a simple subjunctive (जाऊँ, जाए) used for suggestions, wishes, purpose, possibility (u20, u22, u31, u35).
  Spanish imperfect subjunctive and conditional map to the Hindi **counterfactual** -ता (होता, जाता) (u33, u37).
- **Preterite / imperfect**: perfective past (गया, किया) vs habitual past (जाता था) vs continuous past (जा रहा था).
- **Perfect tenses**: present perfect (गया है) and past perfect (गया था) exist and are used much as in Spanish.
- **Reflexive verbs** (levantarse): usually an intransitive Hindi verb (उठना, बैठना, नहाना) or अपने आप / खुद. No reflexive pronoun entry.
- **gustar / doler**: close match with the Hindi dative subject (मुझे पसंद है, मेरे सिर में दर्द है).
- **tú / usted / vosotros**: तू / तुम / आप; plural "you" is आप लोग / तुम लोग.
- **por / para**: से, के लिए, के द्वारा, की वजह से – by meaning.
- **voseo, leísmo, Spanish regional topics**: replaced by the Hindi topics of u42 and u50.
- **Hindi-specific grammar to add** (all placed in §2): direct vs **oblique case** and postpositions; the **ergative ने**;
  **dative subjects** (मुझे); possession with के पास; **compound (vector) verbs**; **causatives**; conjunctive participle **-कर**;
  correlatives (जो…वह, जब…तब); **honorific plural**; particles ही, भी, तो; **presumptive** (होगा); echo words; Sanskritic vs Perso-Arabic registers.

### 1.10 Russian grammar terms (use these in `note.ru` and `title.ru` so the course is consistent)
прямой падеж (direct case) · косвенный падеж (oblique) · послелог (postposition) · настоящее обычное время (habitual present) ·
настоящее длительное (continuous) · прошедшее совершённое (perfective past) · конструкция с ने (ergative) · «дательный подлежащий»:
мне нравится (dative subject) · деепричастие на -कर (conjunctive participle) · составные глаголы (compound verbs) ·
понудительные глаголы (causatives) · сослагательное наклонение (subjunctive) · предположительная форма (presumptive) ·
нереальное условие (counterfactual) · вежливое множественное (honorific plural) · эхо-слова (echo words) · соотносительные
конструкции (correlatives). English terms: the ones in brackets.

---

## 2. Grammar plan (u1–u50)

Format: **uN · level · theme · place** – then each grammar topic: `id` – English title – what exactly it covers.
"Fixed words" are function words that must be entries **in this chapter and nowhere else** (other chapters may use them freely).
Put each grammar id into the `"grammar"` list of the section where it fits best (as Spanish does).

### A1 (u1–u10) – 1–2 topics, A1 sentences 3–9 words

**u1 · A1 · greetings, names, polite words · cafe**
- `hi_hona_present` – I am, you are: pronouns and होना – मैं हूँ, तू है, तुम हो, आप हैं, यह/वह है, हम/ये/वे हैं; pronouns are kept; negative नहीं before the verb.
- `hi_kya_questions` – Questions: क्या and question words – क्या at the start turns a statement into a yes/no question; कौन, क्या, कहाँ (से), कैसे stay where the answer goes; जी हाँ / जी नहीं.
- Fixed words: नमस्ते, धन्यवाद, शुक्रिया, जी, हाँ, नहीं, मैं, तुम, आप, यह, वह, हम, ये, वे, होना, क्या, कौन, कहाँ, से, कैसा, ठीक, और, लेकिन, या, नाम, मेरा, बहुत, अच्छा.

**u2 · A1 · people and family, "this is…" · home**
- `hi_noun_gender` – Masculine and feminine nouns – every noun is m or f; -आ mostly m (लड़का), -ई mostly f (लड़की) with exceptions (पानी m, आदमी m); learn gender with each noun; respect plural for parents and elders: मेरी माँ डॉक्टर हैं.
- `hi_possessives` – My, your, his: मेरा, मेरी, मेरे – possessives agree with the thing owned, not the owner: मेरा भाई, मेरी बहन, मेरे माता-पिता; आपका, तुम्हारा, उसका, हमारा, उनका; X का/की/के (राहुल की बहन); यह मेरी माँ है.
- Fixed words: तुम्हारा, आपका, उसका, हमारा, उनका, का, भी, घर, परिवार.

**u3 · A1 · food and drink, ordering · bakery**
- `hi_plural_direct` – Plurals – m -आ → -ए (केला → केले), other m unchanged (सेब), f -ई/-इ → -इयाँ (रोटी → रोटियाँ), other f → -एँ (चीज़ → चीज़ें); verb and adjective follow.
- `hi_mujhe_chahiye` – I'd like: मुझे … चाहिए – need/want with मुझे, आपको, तुम्हें, हमें as fixed chunks; चाहिए never changes; ordering with … दीजिए as a polite chunk.
- Fixed words: एक, मुझे, चाहिए, दीजिए (id `dijiye`, phrase "please give"), के लिए, कुछ, खाना (eat), खाना (food, `khaana_food`), पीना.

**u4 · A1 · numbers 1–20, prices, buying · market**
- `hi_numbers_1_20` – Numbers 1–20 and कितना? – एक … बीस; कितना/कितनी/कितने agree with the noun; "X रुपये किलो", "X रुपये का/की"; आधा.
- `hi_adjective_agreement` – Adjectives agree: महँगा, महँगी, महँगे – -आ adjectives change for gender, number and (later) case; others (सुंदर, लाल, ताज़ा in speech) do not; predicative too: आम महँगे हैं.
- Fixed words: दो … बीस (all), कितना, रुपया, पैसा, किलो, सस्ता, महँगा, आधा, आम (mango), फल (fruit).

**u5 · A1 · in town, where is…, places · post**
- `hi_location_mein_par` – Where is it? में, पर, यहाँ, वहाँ – X कहाँ है?; में "in", पर "on, at"; existence without a special verb: यहाँ एक डाकघर है; पास/दूर.
- `hi_oblique_case` – The oblique case before postpositions – m -आ nouns → -ए (कमरा → कमरे में), plural oblique -ओं (दुकानों में); other nouns unchanged in the singular; compound postpositions के पास, के सामने, के पीछे, के बगल में, के बीच में.
- Fixed words: में, पर, यहाँ, वहाँ, पास, दूर, के पास, के सामने, के पीछे, के बगल में, के बीच में, बायाँ, दायाँ, सीधा.

**u6 · A1 · travel and transport, tickets · station**
- `hi_present_habitual` – I go, she goes: the habitual present – stem + ता/ती/ते + हूँ/है/हो/हैं; gender shows even with मैं and तुम; जाना, आना, चलना, रुकना.
- `hi_se_tak` – From, to, by: से and तक – दिल्ली से आगरा तक; ट्रेन से "by train"; a destination after जाना/आना needs no postposition (मैं जयपुर जाता हूँ).
- Fixed words: तक, जाना, आना, चलना, टिकट, ट्रेन, बस.

**u7 · A1 · days, time, daily routine · school**
- `hi_telling_time` – What time is it? बजे, साढ़े, सवा, पौने – कितने बजे हैं? एक बजा है, दो बजे हैं; डेढ़, ढाई; सुबह/दोपहर/शाम/रात के 7 बजे; days with को (सोमवार को).
- `hi_frequency_negative` – Every day, never: frequency and the negative habitual – हमेशा, अक्सर, कभी-कभी, रोज़, हर दिन, कभी नहीं; in the negative the auxiliary usually drops: मैं चाय नहीं पीता.
- Fixed words: बजे, साढ़े, सवा, पौने, डेढ़, ढाई, को, हमेशा, अक्सर, कभी, कभी-कभी, रोज़, हर, सोना (to sleep), उठना, किताब, पढ़ना.

**u8 · A1 · likes, hobbies, free time · park**
- `hi_dative_likes` – I like: मुझे … पसंद है, अच्छा लगता है – the liker takes मुझे/आपको/तुम्हें/उसे; लगना agrees with the liked thing (मुझे आम अच्छे लगते हैं); infinitive as object: मुझे पढ़ना पसंद है.
- `hi_present_continuous` – Right now: रहा है – stem + रहा/रही/रहे + auxiliary; अभी; contrast with the habitual.
- Fixed words: पसंद, लगना, क्यों, क्योंकि, अभी, खेलना.

**u9 · A1 · clothes, colours, weather · shop**
- `hi_ke_paas_have` – I have: मेरे पास … है – things one has: मेरे पास छाता है / नहीं है; relatives and body parts with the possessive: मेरी दो बहनें हैं; no verb "to have".
- `hi_weather` – It's raining, I'm cold – बारिश हो रही है, धूप है, ठंड है; feelings of the body with मुझे … लगना: मुझे ठंड लग रही है; मौसम कैसा है?
- Fixed words: मौसम, बारिश, धूप, ठंड, गर्मी, रंग, पहनना.

**u10 · A1 · at the hotel, requests, help · hotel**
- `hi_imperative` – Please do: imperatives – तुम-forms (बैठो, करो, दो, लो), polite आप-forms in -इए (बैठिए, आइए), irregular दीजिए, लीजिए, कीजिए, पीजिए; softeners कृपया, ज़रा; तू-form only in the table.
- `hi_sakna` – Can I…? सकना – stem + सकना conjugated: मैं जा सकता हूँ; क्या मैं … सकता हूँ? क्या आप … सकते हैं?; never with -ना (not *जाना सकता).
- Fixed words: सकना, कृपया, ज़रा, देना, लेना, करना, के ऊपर, के नीचे, के अंदर, मदद.

### A2 (u11–u20) – 2 topics, sentences 5–10 words

**u11 · A2 · shopping and clothes · shop**
- `hi_numbers_21_100` – Numbers 21–100 and big sums – 21–99 are separate words (learn the tens and a few by heart); सौ, हज़ार, लाख, करोड़ and Indian grouping (1,00,000); prices: पाँच सौ रुपये.
- `hi_demonstratives_vala` – This one, that one: इस/उस and वाला – oblique demonstratives before postpositions (इस कमीज़ का दाम, उन जूतों में); वाला/वाली/वाले "the … one": नीली वाली, यह वाला.
- Fixed words: तीस, चालीस, पचास, साठ, सत्तर, अस्सी, नब्बे, सौ, हज़ार, लाख, करोड़, वाला, दाम.

**u12 · A2 · cooking and recipes · market**
- `hi_conjunctive_kar` – Cut and fry: -कर – stem + कर (करना → करके) links actions of one subject: प्याज़ काटकर तलिए; also "by doing".
- `hi_obligation` – Have to: जाना है, जाना पड़ता है – dative + infinitive + है (need, plan), + पड़ना (outside pressure); the infinitive agrees with a feminine object: मुझे रोटी बनानी है.
- Fixed words: पड़ना, पहले, फिर, बाद में, बनाना.

**u13 · A2 · body and health, at the doctor · pharmacy**
- `hi_dative_ailments` – My head hurts: मेरे सिर में दर्द है – body part + में दर्द है; मुझे बुखार/खाँसी/ज़ुकाम है; चोट लगना; क्या हुआ?
- `hi_past_hona` – Was, were: था, थी, थे, थीं – past of होना for all persons; कल मैं बीमार था; negative नहीं था; question क्या आप घर पर थे?
- Fixed words: कल (yesterday/tomorrow), दर्द, बीमार, दवा.

**u14 · A2 · holidays and travel plans · station**
- `hi_future` – I will go: the future tense – stem + ऊँगा/एगा/एँगे/ओगे with gender (-गा/-गी/-गे); irregular दूँगा, लूँगा, होगा; time words अगले हफ़्ते, परसों.
- `hi_purpose_ke_liye` – In order to: -ने के लिए – oblique infinitive + के लिए (टिकट खरीदने के लिए); after motion verbs just the oblique infinitive: घूमने जाना, खाने आना.
- Fixed words: छुट्टी, घूमना, परसों, अगला.

**u15 · A2 · my town, directions, services · post**
- `hi_comparison` – Bigger, the biggest: से and सबसे – X Y से बड़ा है; ज़्यादा/कम + adjective; और भी; सबसे + adjective for the superlative; जितना … उतना for "as … as".
- `hi_ordinals` – First, second: ordinals – पहला, दूसरा, तीसरा, चौथा, छठा, then -वाँ (पाँचवाँ); they agree like adjectives: दूसरी गली में दाएँ मुड़िए.
- Fixed words: पहला, दूसरा, तीसरा, चौथा, ज़्यादा, कम, सबसे, मुड़ना, उत्तर (north, `uttar_north`), दक्षिण, पूरब, पश्चिम.

**u16 · A2 · last weekend, telling what happened · home**
- `hi_perfective_intransitive` – I went, she came: past of intransitive verbs – stem + आ/ई/ए/ईं agreeing with the subject; irregular गया, हुआ; मैं घर पर रहा.
- `hi_ne_construction` – I ate: ने with transitive verbs – मैंने, तुमने, उसने, उन्होंने; the verb agrees with the object (मैंने चाय पी, मैंने आम खाए); irregular किया, दिया, लिया, पिया; no ने with लाना, बोलना.
- Fixed words: ने, पिछला, हफ़्ता.

**u17 · A2 · jobs and work · school**
- `hi_past_continuous` – I was working: रहा था – stem + रहा/रही/रहे + था/थी/थे; interrupted actions with जब (as a chunk).
- `hi_past_habitual` – I used to: करता था – stem + ता/ती/ते + था; पहले मैं बैंक में काम करता था; contrast with the perfective (एक बार गया).
- Fixed words: काम, नौकरी.

**u18 · A2 · weather and seasons, nature · park**
- `hi_reflexive_apna` – One's own: अपना – अपना replaces मेरा/उसका when the owner is the subject (वह अपने घर गया vs उसके घर); खुद, अपने आप.
- `hi_indefinites` – Someone, something: कोई, कुछ – कोई (someone/any), कुछ (some, something), oblique किसी; कहीं, कभी; कोई नहीं, कुछ नहीं, कहीं नहीं.
- Fixed words: अपना, खुद, कोई, कहीं (किसी is a form of कोई, not an entry).

**u19 · A2 · sport and hobbies · park**
- `hi_duration_se` – For two years: से with the present – मैं दो साल से योग कर रहा हूँ; कब से?; "ago": दो साल पहले; पिछले साल से.
- `hi_aana_skill` – I can swim: मुझे तैरना आता है – आना for learnt skills, सकना for ability/possibility, पाना for managing (मैं नहीं जा पाया).
- Fixed words: पाना, तैरना, जीतना, हारना.

**u20 · A2 · plans, invitations, the future · hotel**
- `hi_subjunctive` – Shall we? The subjunctive – forms मैं जाऊँ, वह जाए, हम/आप/वे जाएँ, तुम जाओ; suggestions चलें?, permission क्या मैं आऊँ?, शायद + subjunctive.
- `hi_ko_indirect_object` – To someone: को, मुझे, उसे – recipients of give/tell/invite (राहुल को निमंत्रण दिया); short forms मुझे, तुम्हें, उसे, उन्हें, हमें; को with definite or human objects (बच्चे को बुलाओ).
- Fixed words: शायद, बुलाना, निमंत्रण, तोहफ़ा.

### B1 (u21–u30) – 2 topics, sentences 6–14 words

**u21 · B1 · life experiences and memories · home**
- `hi_present_perfect` – I have seen: the present perfect – perfective + है/हैं (मैंने देखा है, वह आया है); experience with कभी … है?; कभी नहीं.
- `hi_past_perfect` – I had gone: the past perfect – perfective + था (मैं गया था); a finished past or "back then"; with ने the same object agreement.
- Fixed words: याद, याद आना, याद रखना, बचपन.

**u22 · B1 · feelings and relationships · cafe**
- `hi_subjunctive_wishes` – I want you to come: wishes + कि – चाहना कि + subjunctive (मैं चाहती हूँ कि तुम आओ); उम्मीद है कि; डर है कि; कहीं … न.
- `hi_feelings_dative` – I got angry: feelings with मुझे – मुझे गुस्सा आया, डर लगता है, दुख हुआ, खुशी है; से डरना, पर गुस्सा होना, की चिंता होना.
- Fixed words: कि, चाहना, उम्मीद, गुस्सा, डर.

**u23 · B1 · studies and learning · school**
- `hi_advice_chahiye` – You should: infinitive + चाहिए – आपको … करना चाहिए; the infinitive agrees with a feminine object (हिंदी पढ़नी चाहिए); नहीं … चाहिए.
- `hi_particles_hi_bhi_to` – Only, even, as for: ही, भी, तो – their place right after the stressed word; fused forms यही, वही, अभी, सभी, तभी; तो for contrast and "well, then".
- Fixed words: ही, तो, सवाल, जवाब.

**u24 · B1 · working life, a job interview · post**
- `hi_compound_verbs_basic` – Done: compound verbs with जाना, लेना, देना – stem + vector shows completion: हो गया, कर लिया (for oneself), कर दिया (for others); not usually in negatives.
- `hi_vala_agent_imminent` – -ने वाला: the one who, about to – oblique infinitive + वाला: काम करने वाले लोग, सिखाने वाली; imminence: ट्रेन छूटने वाली है.
- Fixed words: इंटरव्यू, तनख्वाह, अनुभव.

**u25 · B1 · media, news, the internet · museum**
- `hi_reported_speech` – She said that…: कि and the original tense – उसने कहा कि वह आएगा (tense as spoken); questions: पूछा कि क्या …; से पूछना/कहना.
- `hi_passive_jaana` – It is said: the passive with जाना – perfective participle + जाना (कहा जाता है, बनाया गया); in news and notices; agent rarely stated.
- Fixed words: खबर, समाचार, कहना, पूछना.

**u26 · B1 · environment and the city · park**
- `hi_negative_imperative` – Don't: मत and न – मत फेंको (direct), कृपया … न करें (polite), signs: … करना मना है.
- `hi_time_clauses` – When, before, after, until – जब … तब/तो; -ने से पहले; -ने के बाद; जब तक … नहीं "until".
- Fixed words: जब, तब, मत, जब तक, मना.

**u27 · B1 · traditions, festivals, culture · market**
- `hi_relative_jo` – The one who, the place where: correlatives – जो … वह, जिस/जिन (oblique), जिसने/जिन्होंने; जहाँ … वहाँ; relative clause usually first.
- `hi_frequentative` – We always used to: -आ करना – perfective stem + करना for regular customs (हम दिवाली पर मिला करते थे); vs plain habitual.
- Fixed words: जो, जहाँ, त्योहार, रिवाज़.

**u28 · B1 · travel problems and complaints · station**
- `hi_causative` – Get it fixed: causative verbs – -आना/-वाना: बनाना/बनवाना, ठीक करवाना, सिलवाना; "by someone" with से.
- `hi_transitive_pairs` – It broke / he broke it – pairs टूटना/तोड़ना, खुलना/खोलना, छूटना/छोड़ना, बिगड़ना/बिगाड़ना; accidents told intransitively (ट्रेन छूट गई).
- Fixed words: शिकायत, टूटना, तोड़ना.

**u29 · B1 · health and lifestyle · pharmacy**
- `hi_conditional_real` – If you rest…: अगर … तो – अगर + subjunctive/future/perfective, तो + future (अगर आप आराम करेंगे तो ठीक हो जाएँगे); तो can't be dropped in speech easily.
- `hi_presumptive` – He must be tired: the presumptive – होगा/होगी/होंगे with adjectives, places, participles: वह थका होगा, घर पर होगी, सो रहा होगा.
- Fixed words: अगर, सेहत, आदत.

**u30 · B1 · stories, films and books · museum**
- `hi_lagna_begin` – Started to: -ने लगना – oblique infinitive + लगना (वह रोने लगी); vs शुरू करना.
- `hi_continuative_rahna` – Kept on: -ता रहना – वह रात भर पढ़ता रहा; बोलते रहो; vs continuous रहा है.
- Fixed words: कहानी, उपन्यास, लेखक, लेखिका.

### B2 (u31–u40) – 2 topics, sentences 8–18 words

**u31 · B2 · opinions and debate · cafe**
- `hi_opinion_ki` – I think that: opinion frames – मुझे लगता है कि, मेरे खयाल से, मेरी राय में, मैं मानता हूँ कि, मैं सहमत/असहमत हूँ.
- `hi_possibility_subjunctive` – It may be that: हो सकता है कि + subjunctive – also ज़रूरी है कि, संभव है कि, अच्छा हो कि + subjunctive.
- Fixed words: राय, सहमत, तर्क.

**u32 · B2 · society and change · school**
- `hi_gradual_jaana` – Growing more and more: -ता जाना – बढ़ता जा रहा है, बदलते जा रहे हैं; gradual change.
- `hi_jaise_jaise` – The more…, the more: जैसे-जैसे … वैसे-वैसे; जितना … उतना ही.
- Fixed words: समाज, बदलाव, पीढ़ी.

**u33 · B2 · science and technology · museum**
- `hi_passive_formal` – Was invented by: formal passive – के द्वारा / से for the agent; impersonal passive in reports (परीक्षण किया गया).
- `hi_counterfactual` – If I had…: unreal conditions with -ता – अगर मेरे पास समय होता तो मैं …; one form for unreal present and past.
- Fixed words: विज्ञान, शोध, के द्वारा.

**u34 · B2 · money, economy, consumption · shop**
- `hi_instead_besides` – Instead of, besides, without – के बजाय, के अलावा, के बिना, -ने के बजाय, -े बिना (बिना पूछे).
- `hi_rates_distributive` – Per, each, percent – प्रति, हर, X रुपये महीना, प्रतिशत, दुगुना/तिगुना, -भर (महीने भर).
- Fixed words: प्रतिशत, प्रति, के बजाय, के अलावा, के बिना.

**u35 · B2 · law, rules, rights · post**
- `hi_permission_dena` – Let, allow, forbid – oblique infinitive + देना (मुझे जाने दो), की अनुमति/इजाज़त, मना करना, -ना मना है.
- `hi_purpose_taki` – So that: ताकि + subjunctive – ताकि सबको न्याय मिले; जिससे; उद्देश्य से.
- Fixed words: ताकि, कानून, अधिकार, अनुमति.

**u36 · B2 · arts and literature · museum**
- `hi_participles_hua` – A smiling face, a painted wall: -ता हुआ, -आ हुआ – adjectival participles agreeing with the noun; adverbial use (मुस्कुराते हुए).
- `hi_mano_as_if` – As if: मानो, जैसे … हो – मानो वह सपना देख रहा हो; ऐसे … जैसे.
- Fixed words: मानो, कला, कविता (poem – note कविता is also a name; that is fine).

**u37 · B2 · history and memory · museum**
- `hi_counterfactual_perfect` – If he had known: counterfactual past – अगर उसे पता होता तो वह आ गया होता; perfect participle + होता.
- `hi_should_have` – Should have: -ना चाहिए था – हमें पहले सोचना चाहिए था; नहीं होना चाहिए था.
- Fixed words: इतिहास, सदी, आज़ादी.

**u38 · B2 · work: meetings, emails, negotiation · hotel**
- `hi_reported_requests` – She asked me to: reporting requests – उसने मुझसे कहा कि मैं … करूँ; … करने को कहा; से अनुरोध करना.
- `hi_formal_polite` – Would you kindly: formal requests – -इएगा (बताइएगा), क्या आप … देंगे?, निवेदन है कि, कृपया … करें; letter formulas महोदय/महोदया, सादर.
- Fixed words: बैठक, अनुरोध, निवेदन.

**u39 · B2 · global issues, climate, migration · station**
- `hi_concessive` – Even if, although – चाहे … (फिर भी), भले ही, हालाँकि, के बावजूद, फिर भी.
- `hi_te_hi_te_hue` – As soon as, while – -ते ही (पहुँचते ही), -ते हुए, -ते समय, -ते-ते (चलते-चलते).
- Fixed words: चाहे, भले ही, हालाँकि, फिर भी, के बावजूद.

**u40 · B2 · mind and wellbeing · pharmacy**
- `hi_passive_inability` – I just can't: मुझसे … नहीं जाता – the passive of (in)ability: मुझसे और नहीं खाया जाता, उससे सोया नहीं गया.
- `hi_vectors_sudden` – Burst out: पड़ना, उठना, बैठना as vectors – रो पड़ा, चौंक उठी, गलती कर बैठा; sudden or involuntary actions.
- Fixed words: मन, तनाव.

### C1 (u41–u50) – 2 topics, sentences 8–22 words

**u41 · C1 · idioms and figurative speech · cafe**
- `hi_muhavare` – Idioms that inflect – मुहावरे keep their nouns but conjugate the verb: नाक कटना, कान खाना, हाथ बँटाना, आँखें चुराना; लोकोक्ति (proverbs) are fixed.
- `hi_echo_reduplication` – चाय-वाय, धीरे-धीरे: echo words and reduplication – व- echo for "and such", distributive/intensive doubling (घर-घर, गरम-गरम, कभी-कभार).
- Fixed words: मुहावरा, कहावत.

**u42 · C1 · register: formal and casual, politeness · hotel**
- `hi_address_levels` – तू, तुम, आप and honorifics – who uses which; आप लोग; honorific plural for one person; -जी, श्रीमान, श्रीमती; तू for intimacy or rudeness.
- `hi_lexical_registers` – Three layers of words – everyday Hindustani vs Sanskritic vs Perso-Arabic: मदद / सहायता / इमदाद, कोशिश / प्रयास, शुरू / आरंभ; which fits where.
- Fixed words: तू, श्रीमान, श्रीमती, सहायता, प्रयास, आरंभ.

**u43 · C1 · academic language, arguing a point · school**
- `hi_formal_connectors` – Formal connectors – अतः, अर्थात्, तथापि, परंतु, किंतु, एवं, तथा, इसके विपरीत, दूसरी ओर.
- `hi_nominal_style` – Noun style – infinitive and abstract nouns as subjects (इसका होना, के कारण, होने के नाते, इस तथ्य के बावजूद कि).
- Fixed words: अतः, अर्थात्, तथापि, परंतु, किंतु, एवं, तथा.

**u44 · C1 · politics and public life · post**
- `hi_formal_postpositions` – Formal postpositions – के तहत, के अनुसार, के प्रति, के विरुद्ध, के माध्यम से, के पक्ष में, की ओर से.
- `hi_formal_participle_clauses` – Once elected: formal clauses – -ने पर, के उपरांत, किए जाने के बाद, होते हुए भी, passive infinitive.
- Fixed words: के तहत, के अनुसार, के प्रति, के विरुद्ध, दल (party – id `dal`; दाल lentils is `daal`).

**u45 · C1 · humour, irony, wordplay · cafe**
- `hi_exclamations` – What a…!: exclamations – क्या बात है!, कितना … है!, कैसा …!, ऐसा भी कोई करता है!, अरे, वाह, हाय.
- `hi_presumptive_past` – What could he have meant?: guessing about the past – कहा होगा, गया होगा, क्या सोचा होगा!
- Fixed words: मज़ाक, व्यंग्य, वाह.

**u46 · C1 · philosophy and values · museum**
- `hi_indefinite_relatives` – Whatever happens: जो भी, जो कुछ – कुछ भी हो, जहाँ कहीं, कोई भी, जब कभी; जो हो सो हो.
- `hi_tatsam_word_building` – Abstract nouns: Sanskrit word-building – -ता, -त्व, -पन (Hindi), prefixes अ-, निर्-, सु-, दुर्-, सह-: मानवता, अस्तित्व, निर्दोष.
- Fixed words: जीवन, सत्य, अस्तित्व.

**u47 · C1 · journalism and persuasion · museum**
- `hi_reporting_distance` – Reportedly – बताया जाता है कि, माना जा रहा है, कथित तौर पर, सूत्रों के अनुसार, खबर है कि.
- `hi_emphasis_cleft` – It was X who: focus – ही + correlative (मंत्री ही थे जिन्होंने…), word order for focus, तो in topic contrast.
- Fixed words: कथित, सूत्र, पत्रकार.

**u48 · C1 · business and negotiation · hotel**
- `hi_conditions_alternatives` – Otherwise, provided that – वरना, नहीं तो, बशर्ते कि, -ने पर, तभी … जब, अगर … न … तो.
- `hi_future_in_past` – Was going to: -ना था, -ने वाला था – plans and things that nearly happened: सौदा कल होना था; करते-करते रह गया.
- Fixed words: वरना, बशर्ते, सौदा.

**u49 · C1 · psychology and human behaviour · pharmacy**
- `hi_aspect_nuance` – Choosing aspect – करता है / कर रहा है / किया / करता था / करता रहा / करता होगा: how aspect colours meaning; habitual presumptive.
- `hi_vector_nuance` – What the second verb adds – डालना (कह डाला), रखना (सँभाल रखा), निकलना (चल निकला), चुकना (कर चुका), बैठना vs जाना.
- Fixed words: व्यवहार, स्वभाव.

**u50 · C1 · the language itself: dialects, slang, its history · market**
- `hi_spoken_regional` – Spoken and regional Hindi – हम for मैं, अपन, dropped है, Mumbai and eastern features, Hinglish code-mixing (मैं बहुत busy हूँ written as मैं बहुत बिज़ी हूँ).
- `hi_spelling_norms` – Spelling and its variants – anusvara vs half nasal (हिंदी/हिन्दी), nukta, गए/गये, schwa deletion, Hindi and Urdu as one spoken language with two scripts.
- Fixed words: बोली, लिपि, उर्दू.

**Topic check:** 100 topics, each id once. Do not create other grammar ids; do not teach a later topic as a grammar note
(using it in a sentence as a chunk is fine only after it is taught, except the chunks named above: मुझे, दीजिए, जब).

---

## 3. Pitfalls to explain in notes

- **Gender in the present tense.** मैं जाता हूँ (man) / मैं जाती हूँ (woman). Russian speakers know gender only from the past
  (я пошёл/пошла); English speakers have none. Say it in u6 and repeat in every tense note.
- **Postposition after the noun + oblique case.** कमरे में, not *कमरा में. Russian: like a case ending after a preposition;
  English: "in" comes after and changes the noun.
- **The ergative ने.** In the past of transitive verbs the subject takes ने and the verb agrees with the **object**:
  लड़के ने रोटी खाई. For Russians: like «мной была съедена» in structure; for English speakers: "by me the bread was eaten".
- **Dative subject.** मुझे पसंद है = «мне нравится» (easy for Russians, odd for English speakers); also मुझे ठंड लग रही है, मुझे जाना है.
- **No verb "to have".** मेरे पास किताब है = «у меня есть книга»; English speakers must drop "have".
- **The present copula is obligatory.** Russian drops «есть» (Я студент); Hindi never drops है/हूँ in the affirmative: मैं छात्र हूँ.
  But in the negative habitual it is often dropped: मैं नहीं जाता.
- **Word order SOV, verb last;** question words stay in place (आप कहाँ रहते हैं?); क्या opens yes/no questions.
- **Possessives agree with the thing owned,** not the owner: a woman says मेरा भाई; a man says मेरी बहन. And अपना when
  the owner is the subject (Russian «свой»; English has no equivalent).
- **Three "you"s.** आप takes plural verbs even for one person; mixing आप with तुम-forms (आप जाओ) sounds wrong.
- **Aspirated and retroflex consonants change meaning:** कल/खल, ताल/थाल/टाल, दाल/डाल. English and Russian speakers hear them as one sound.
- **Vowel length and nasal vowels:** है (is) vs हैं (are), दिन/दीन, कि/की. Russian has no long vowels; English speakers drop nasality.
- **Written vs spoken (schwa deletion):** कमरा is "kamrā", not "kamarā"; the romanization shows the spoken form.
- **No articles:** English speakers overuse एक; Russian speakers are fine but should know एक can mean "a certain".
- **Compound verbs ≈ Russian perfective prefixes:** खा लिया ~ «съел», खाया ~ «ел/поел». The second verb loses its own meaning.
- **चाहिए and infinitive agreement:** मुझे किताब चाहिए (no change), but मुझे चिट्ठी लिखनी है – the infinitive agrees with a feminine object.

---

## 4. Checklist for chapter writers

1. Open `es/uN.json`. Keep the **same** `id`, `level`, `place`, the same section `key`s in the same order, the same number of
   dialog lines, reading lines and questions (dialog `who`: pet/local; reading `who`: text). Write your own `title` (en+ru).
2. Sizes: words and sentences within **±10%** of the Spanish counts; grammar = the **2 topics in §2** (exactly these ids and the
   English titles; Russian titles your own), each with 3+ examples, 6+ drills (3–4 opts, one `___`, `why` en+ru), table where useful.
3. Every word is listed in **exactly one** section (`sections[i].words`), every grammar id in one section; follow the section
   topics of `sections.json` for this chapter.
4. Ids: §1.5 rules; unique across the whole course; the fixed words of §2 only in their chapter; homograph ids as fixed.
   Do not re-add a word an earlier chapter clearly owns (basic pronouns, numbers, family, colours, fixed words).
5. Every word, sentence, dialog line and reading line has `"r"` per §1.2 matching `"s"` word for word; `"tok": []`, `"k": ""`.
6. `"g"` m/f on every noun; `""` otherwise. `"pic"` only if the Hindi word is that thing (reuse the Spanish key).
7. Spelling per §1.1 (ज़/फ़ yes, क़/ख़/ग़ no, anusvara, गए/दीजिए), danda `।`, “quotes”.
8. Sentences use only words from this and earlier chapters + grammar taught so far (at most one new word); lengths by level.
9. Gender-ambiguous first/second-person sentences carry the other-gender form in `"alt"`; ru translation matches gender.
10. Address: आप by default, तुम among friends; pet = masculine forms. Names and towns from §1.8 only; Indian setting; no brands, no real people.
11. Translations natural; 1–3 variants for sentences; Russian native, en dash «–» only.
12. Run `python tools/check_course.py hi --unit uN` and fix every error.
