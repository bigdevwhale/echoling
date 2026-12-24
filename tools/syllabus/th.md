# Thai course (th): teaching plan

Course code `th`, Standard Central Thai (the Bangkok standard of TV, schools and offices).
`course.json`: `"tts": "th-TH"`, `"spaces": false`, `"bases": ["en", "ru"]`.
Every chapter writer reads this plan, `docs/COURSE_FORMAT.md` and the Spanish chapter with the same number
(`app/src/main/assets/course/es/uN.json`). The Spanish chapter gives the **shape and size** (sections, how many words,
sentences, dialog and reading lines, questions) and the **situations**; this plan gives the **Thai decisions**.
Do not translate the Spanish chapter: write a Thai chapter on the same theme and sections, with Thai grammar from part 2.

---

## 1. Conventions

### 1.1 Script and spelling
- `w`, `s`, dialog and reading lines, examples and drills are in Thai script only. Never put romanization or Latin letters
  in `s` (exception: Arabic digits, see 1.7).
- Spelling follows the Royal Institute dictionary (พจนานุกรมฉบับราชบัณฑิตยสถาน), also for loanwords:
  กาแฟ, คอมพิวเตอร์, อินเทอร์เน็ต, อีเมล, แท็กซี่, ช็อกโกแลต, เค้ก, โทรศัพท์มือถือ.
- Spoken everyday forms are used in dialogs and in A1–B1 sentences where Thais really write them that way:
  เท่าไหร่ (not เท่าไร), ยังไง (not อย่างไร), เหรอ (for question หรือ), ไหม (always spelled ไหม, never มั้ย).
  Formal forms (อย่างไร, เท่าไร, หรือ) appear in readings from B1, in formal register (u24, u28, u35, u38, u42–u48) and
  in their own grammar topics. Never use chat spellings (555, คับ, ค่า, มั้ย, เค้า, ป่าว) in `s`; u42 and u50 may mention
  them in notes and as words in their own slang sections (they are real words then, give them `r`).
- Mai yamok ๆ is written **attached, without spaces**: ช้าๆ, เด็กๆ, ดีๆ. It stays in the same tile as its word.
- กรุงเทพฯ keeps ฯ (one tile, `r` "grung-thêep"). Abbreviations keep their dots: พ.ศ., ส.ส., กทม.
- Spaces inside `s` follow normal Thai writing: a space where English would put a full stop or a clause comma,
  before and after Arabic numerals (ราคา 50 บาท), and before a quoted part. No space inside a clause.

### 1.2 Romanization in `r` (required for every word, sentence, dialog line, reading line and example)
A Paiboon-like system with tone marks, adapted so that English and Russian readers do not misread aspiration:
aspirated consonants are written **kh, th, ph**; the unaspirated ones ก ต ป are **g, dt, bp**.

| Thai | r | Thai | r | Thai | r |
|---|---|---|---|---|---|
| ก | g | ข ค ฆ | kh | ง | ng |
| จ | j | ฉ ช ฌ | ch | ซ ศ ษ ส | s |
| ด ฎ | d | ต ฏ | dt | ถ ท ธ ฐ ฑ ฒ | th |
| บ | b | ป | bp | ผ พ ภ | ph |
| ฝ ฟ | f | ม | m | น ณ | n |
| ย ญ | y | ร | r | ล ฬ | l |
| ว | w | ห ฮ | h | อ (initial) | – (vowel starts) |

- Finals: -k (ก ข ค), -t (ด ต ท จ ช ส ศ ษ ...), -p (บ ป พ ฟ), -m, -n (น ณ ญ ร ล), -ng, -i (ย), -o (ว after a/aa/e/ɛɛ/ia: ขาว khǎao, เร็ว reo,
  แก้ว gɛ̂ɛo, เขียว khǐao), -u (ว after i: หิว hǐu).
- Vowels: a/aa, i/ii, u/uu, e/ee, o/oo, **ɛ/ɛɛ** (แ), **ɔ/ɔɔ** (-อ, เ-าะ), **ə/əə** (เ-อ), **ʉ/ʉʉ** (-ึ -ื), ia, ʉa, ua,
  ai (ไ ใ), ao (เ-า), am (-ำ), aai, aao, ɔɔi, əəi, uai, ui, oi, iao. Long vowels are written double.
- Tones: mid = no mark (maa), low = grave (màa), falling = circumflex (mâa), high = acute (máa), rising = caron (mǎa).
  The mark goes on the first vowel letter of the syllable: khâao, rʉ̂ang, mʉ̌an.
- `r` gives the **real pronunciation** of standard speech: hidden vowels written (สบาย sà-baai, ขนม khà-nǒm,
  ประเทศ bprà-thêet), irregular readings honoured (ทราบ sâap, จริง jing, ศรี sǐi, สร้าง sâang, น้ำ náam), ร always r, clusters kept (khráp, bplaa).
  One fixed exception: question ไหม is romanized **mái** (as everyone says it).
- Syllables of one tile are joined by "-"; **one space between tiles**, so the words of `r` match `tok` one to one
  (punctuation stays with its word). Capitalize the first letter of a sentence and of names when it is a plain Latin letter
  (Sà-wàt-dii, Bpai, Nók); ɛ ɔ ə ʉ stay small. Add English-style punctuation in `r` where Thai has a space between
  sentences or clauses: "." "," "?" "!".
- Digits are romanized as said: "50 บาท" → "hâa-sìp bàat".

Examples:
- สวัสดีครับ → tok ["สวัสดี", "ครับ"], r "Sà-wàt-dii khráp."
- ขอบคุณค่ะ → ["ขอบคุณ", "ค่ะ"], "Khɔ̀ɔp-khun khâ."
- คุณจะไปไหนคะ? → ["คุณ", "จะ", "ไป", "ไหน", "คะ?"], "Khun jà bpai nǎi khá?"
- ผมไม่ชอบกาแฟครับ → ["ผม", "ไม่", "ชอบ", "กาแฟ", "ครับ"], "Phǒm mâi chɔ̂ɔp gaa-fɛɛ khráp."
- ขอน้ำเปล่าหนึ่งขวดค่ะ → ["ขอ", "น้ำเปล่า", "หนึ่ง", "ขวด", "ค่ะ"], "Khɔ̌ɔ náam-bplàao nʉ̀ng khùat khâ."
- เขาเคยไปเชียงใหม่ไหม? → ["เขา", "เคย", "ไป", "เชียงใหม่", "ไหม?"], "Khǎo khəəi bpai Chiang-mài mái?"

### 1.3 Tiles (`tok`)
- Required on every sentence, dialog line and reading line; `"".join(tok)` must equal `s` with its spaces removed.
- A tile is one word as the course teaches it: a word listed in `words` (or a name, a number) is **one tile**, even if it is a
  compound (โรงแรม, น้ำเปล่า, ขอบคุณ, ไม่เป็นไร if listed as one phrase). Grammar words are their own tiles: ไม่, จะ, แล้ว,
  ได้, ไหม, ครับ, ค่ะ, คะ, นะ, ที่, ว่า, ให้, classifiers, นี้/นั้น, กว่า, ที่สุด.
- Punctuation (? ! “ ” …) sticks to the neighbouring tile ("คะ?", "“ไป"). A number with its digits is one tile ("50").
- Keep tiles the same across the course: if u3 lists น้ำเปล่า as one word, never cut it into น้ำ + เปล่า later.
- Aim for 3–9 tiles at A1 (like the word counts in COURSE_FORMAT), growing with the level.

### 1.4 What goes into `w`
- Thai has no inflection: the **dictionary form is the bare word**. Verbs bare (กิน, ไป, เรียน), adjectives bare – they are
  stative verbs (ใหญ่, อร่อย), nouns bare **without classifier or number** (กล้วย, not กล้วยหนึ่งลูก).
- No articles, no gender pairs, no polite particle attached (never "สวัสดีครับ" as a word; สวัสดี and ครับ are separate words).
- A verb that is always used with its object or complement is listed with it: อาบน้ำ, ตื่นนอน, ขึ้นรถ, จ่ายเงิน, เข้าใจ.
- Set phrases are one word when they are learned whole: ไม่เป็นไร, ยินดีที่ได้รู้จัก, เป็นยังไงบ้าง, ขอให้โชคดี; at B2–C1
  idioms and four-word expressions (น้ำขึ้นให้รีบตัก, ใจเย็นๆ) are words too.
- Classifiers are words (ตัว, ใบ, ลูก, คัน, เล่ม, อัน ...). Their `t`: en "classifier for clothes, animals, tables",
  ru "счётное слово: одежда, животные, столы".
- Particles are words: `t` describes the use. ครับ: en ["polite ending (man speaking)"], ru ["вежливая частица (говорит мужчина)"].
- Kin terms: พี่ en ["older brother / sister", "(polite address to someone a bit older)"], ru ["старший брат, старшая сестра"].

### 1.5 `g`
Thai has no grammatical gender. `g` marks **speaker gender** only:
- `"m"` – said only by men: ผม, ครับ, กระผม, ขอรับ.
- `"f"` – said only by women: ค่ะ, คะ, ดิฉัน, ขา (as in คะ/ขา answers), นะคะ if listed.
- `""` – everything else (all nouns, verbs, ฉัน, คุณ, เรา, จ้ะ, นะ). Never use "n" or "pl".

### 1.6 Word ids
`[a-z0-9_]`, ASCII, derived **mechanically from `r`** so two writers who list the same word make the same id
(a duplicate then shows up in the check instead of slipping through):
1. Take `r`, drop the tone marks, lowercase.
2. Map ɛ/ɛɛ→ae, ɔ/ɔɔ→aw, ə/əə→oe, ʉ/ʉʉ→ue, ʉa→uea (a doubled special letter maps once: khɔ̀ɔp → khawp);
   keep doubled ordinary vowels (aa, ii, uu, ee, oo).
3. Remove the hyphens inside a word; join separate words of a phrase with "_".
4. **One-syllable words always get "_" + one English gloss word** (the main meaning): many Thai words differ only by tone.
   Particles take the gloss "particle", "question" or the use; classifiers take "cl".
5. If the id is still taken (same sound, other word, in your chapter or an earlier one), add a gloss to the longer id too.
6. No articles exist, so nothing to drop or keep. Names and towns are not words (only list a town if a section asks for it).

Eight examples:
| w | r | id |
|---|---|---|
| สวัสดี | sà-wàt-dii | `sawatdii` |
| ขอบคุณ | khɔ̀ɔp-khun | `khawpkhun` |
| ไม่เป็นไร | mâi bpen rai | `mai_bpen_rai` |
| ข้าว | khâao | `khaao_rice` |
| ข่าว | khàao | `khaao_news` |
| ครับ | khráp | `khrap_particle` |
| คะ | khá | `kha_question` (ค่ะ → `kha_particle`) |
| เสื้อ | sʉ̂a | `suea_shirt` |
| ตัว (classifier) | dtua | `dtua_cl` |
| เรือนจำ | rʉan-jam | `rueanjam` |

### 1.7 Numbers in sentences
- u4 (the numbers chapter): numbers are written in **words** (สาม, สิบห้า, ยี่สิบ) so they are learned.
- From u5 on: prices, years, phone numbers, distances, percentages in **Arabic digits** with spaces around them
  (ราคา 120 บาท). Small counts with a classifier and clock times stay in words (สองคน, บ่ายสามโมง).
- Thai digits (๑๒๓) only as a fact in notes (u37, u50), never in `s`.
- Years: Thais count in the Buddhist Era (พ.ศ. = CE + 543). Until u37 avoid exact years; from u37 use พ.ศ. years.

### 1.8 Form of address and register
- **Default: polite everyday Thai.** Strangers, staff, customers, teachers, doctors, older people: คุณ (+ name), the speaker's
  ผม/ฉัน, and ครับ/ค่ะ/คะ at the end of most lines (not necessarily every clause).
- Waiters and vendors are called พี่ (older) or น้อง (younger): น้องครับ เช็กบิลด้วย. Shop staff call customers พี่, คุณ or ลูกค้า.
- Friends, family, classmates: casual. Particles dropped or replaced by นะ, จ้ะ, สิ, เหรอ; nicknames and kin terms as pronouns
  (พี่ไปก่อนนะ "I'll go first", น้องกินอะไร "what will you eat"); เรา as a friendly "I", เธอ to a friend (A2+).
- เขา = he/she/they (third person, no gender). ท่าน for respected elders and officials from B2.
- Formal written register (ดิฉัน, กระผม, ท่าน, ขอ..., เรียน..., จึง) appears in u24, u28, u35, u38 and is taught fully in u42.
- กู/มึง, แก and other rude or very intimate forms: only named in u42/u50 notes, never in sentences.
- **Speaker gender in sentences:** a first-person sentence is spoken by a man (ผม … ครับ) or a woman (ฉัน … ค่ะ/คะ).
  Mix them about evenly in each chapter and put the other gender's version into `alt`
  (s "ผมหิวแล้วครับ", alt ["ฉันหิวแล้วค่ะ"]). The Russian translation follows the speaker: ผม → «я пришёл», ฉัน → «я пришла».
- **Dialogs:** the `pet` is a little animal of no fixed sex. Its lines **drop the first-person pronoun** (Thai does this
  naturally) and end with **ค่ะ / คะ** when it speaks politely (the device voice is usually female). If a pronoun is unavoidable
  it says ฉัน. Locals are named people with their own gender and use their own particles.
- **Translations:** คุณ + particles → ru «вы», en "you"; casual lines → ru «ты». Particles are not translated
  (maybe a softer tone: นะ → «ладно?», «ну», "OK?"). Kin-term pronouns are translated as normal pronouns.

### 1.9 Punctuation and quotes
- No full stop and no comma in Thai `s`: a space separates sentences and clauses.
- Questions end with **"?"** (as in modern informal writing and learner texts), also after ไหม, หรือเปล่า, คะ.
- "!" only in exclamations and greetings, sparingly. "…" allowed in dialogs and readings.
- Quotes in Thai: “…” (curly double). In `t`: English "…", Russian «…».
- Russian text: the en dash «–» only, never «—».

### 1.10 Names (nicknames are what Thais use every day; full first names for formal settings, with คุณ/นาย/นาง from u42)
Female (20): นก nók · พลอย phlɔɔi · ฝน fǒn · แก้ว gɛ̂ɛo · น้ำ náam · ส้ม sôm · ฟ้า fáa · แพร phrɛɛ · ดาว daao · มด mót ·
มะลิ má-lí · สมศรี sǒm-sǐi · มาลี maa-lii · วันดี wan-dii · สุดา sù-daa · ปราณี bpraa-nii · อรุณี à-rú-nii ·
จันทร์เพ็ญ jan-phen · นิภา ní-phaa · ศิริพร sì-rì-phɔɔn

Male (20): ต้น dtôn · เอก èek · ชัย chai · เก่ง gèng · โต้ง dtôong · หนุ่ม nùm · ภูมิ phuum · ต่อ dtɔ̀ɔ · อ๊อด ɔ́ɔt · ชาติ châat ·
สมชาย sǒm-chaai · สมศักดิ์ sǒm-sàk · ประเสริฐ bprà-sə̀ət · วิชัย wí-chai · สุริยา sù-rí-yaa · อนันต์ à-nan · ธนา thá-naa ·
กิตติ gìt-dtì · ณัฐ nát · สมบัติ sǒm-bàt

Use the short nicknames for friends and family at A1–B1; the long names for officials, colleagues and readings.
Do not reuse one name for two different people in the same chapter. Foreign visitors (for Russian/English learners' scenes)
may be called แอนนา, อีวาน, ทอม, เคท – sparingly.

### 1.11 Towns and places (20)
กรุงเทพฯ grung-thêep · เชียงใหม่ chiang-mài · เชียงราย chiang-raai · ภูเก็ต phuu-gèt · ขอนแก่น khɔ̌ɔn-gɛ̀n ·
อุดรธานี ù-dɔɔn-thaa-nii · โคราช khoo-râat · อยุธยา à-yút-thá-yaa · สุโขทัย sù-khǒo-thai · หัวหิน hǔa-hǐn ·
พัทยา phát-thá-yaa · หาดใหญ่ hàat-yài · กระบี่ grà-bìi · กาญจนบุรี gaan-jà-ná-bù-rii · ลำปาง lam-bpaang · น่าน nâan ·
อุบล ù-bon · เกาะสมุย gɔ̀-sà-mǔi · แม่ฮ่องสอน mɛ̂ɛ-hɔ̂ng-sɔ̌ɔn · แม่น้ำเจ้าพระยา mɛ̂ɛ-náam-jâo-phrá-yaa
Generic local scenes: ตลาดน้ำ (floating market), ตลาดนัด (weekend market), วัด (temple), ซอย (side lane), รถไฟฟ้า (skytrain),
รถตุ๊กตุ๊ก, รถสองแถว, เรือด่วน, ร้านก๋วยเตี๋ยว, 7 o'clock food stalls. **No brand names**: no chain shops, apps, banks,
transit company names (say ร้านสะดวกซื้อ, แอปเรียกรถ, รถไฟฟ้า), no real celebrities, politicians, monks or royals.
The monarchy is never joked about, criticised or used in examples; u37 and u50 treat royal vocabulary only as language,
with no real person named. Religion (Buddhism, temples, monks) is shown respectfully.

### 1.12 What Spanish has that Thai does not – and what Thai adds instead
| Spanish reference item | In the Thai chapter |
|---|---|
| articles el/la/un, gender agreement | none. "un café" = กาแฟหนึ่งแก้ว / กาแฟแก้วหนึ่ง; replace article words in a section with classifiers or particles of that section |
| plural -s | none: number + classifier, ๆ for "various", หลาย, พวก (พวกเขา), บรรดา (formal) |
| verb conjugation, person endings | none: the bare verb; the subject is often dropped |
| ser / estar | เป็น (identity, job, illness), คือ (definition, "that is"), อยู่ (location, state of continuing), **no verb with adjectives** (เขาสูง) |
| tener | มี (have / there is) |
| tenses: present, perfect, preterite, imperfect, future | time words + aspect markers: จะ, กำลัง…อยู่, แล้ว, เคย, ได้ + verb, ยัง, มา…แล้ว |
| subjunctive (wishes, emotions, purpose) | ให้ / อยากให้ / ขอให้ / เพื่อให้ / ถ้า / หวังว่า + plain clause |
| conditional, si-clauses | ถ้า…ก็…, หาก, ถ้า…คง…แล้ว (unreal) – the context, not the verb, shows reality |
| reflexive verbs | plain verb (ตื่น, แต่งตัว), ตัวเอง, กันและกัน |
| object pronouns, se | same pronouns after the verb, usually dropped |
| adjective agreement, position | adjective after the noun, no agreement; noun + adjective + classifier + นี้ |
| por / para | เพื่อ, สำหรับ, ให้, โดย, ทาง, ด้วย |
| imperative forms | bare verb + softeners (หน่อย, นะ, สิ, เถอะ); prohibition อย่า, ห้าม |
| usted / tú, voseo | pronoun and particle registers, kin terms, royal and monastic vocabulary |
| Thai additions | tones (in notes when they matter), polite particles, classifiers, serial verbs, directional verbs, ๆ reduplication, elaborate couplets (คำซ้อน), ความ/การ nominalisation, น่า- adjectives, ใจ compounds, Pali-Sanskrit word building, Buddhist Era dates |

### 1.13 Grammar topic shape (same JSON as COURSE_FORMAT)
- `title.en` exactly as in part 2; `title.ru` its natural Russian version.
- `note`: 2–5 plain sentences (B2+ may use 6) per base. Mention the romanization of the key words in brackets the first time
  (จะ jà). Explain tone only where it changes meaning (ค่ะ/คะ, ใกล้/ไกล).
- `table`: rows of 2–3 cells: Thai – romanization – short meaning, e.g. ["จะ", "jà", "will"].
- `examples` (3–5) with `s`, `r`, `t`. `drills` (6–8): Thai `s` with one `___` replacing exactly one tile; `opts` 3–4 Thai tiles;
  `why` short, may include romanization.
- Put each grammar id into the `grammar` list of the one section it fits best (as the Spanish chapter does).

---

## 2. Grammar plan (u1–u50)

Two topics per chapter. Each id is unique in the course; never re-teach an earlier topic, but use it freely.
Line format: id – English title – what exactly it covers.

### A1 (u1–u10)

**u1 · greetings, names, polite words – cafe**
- `th_polite_particles` – Polite particles khráp, khâ, khá – ครับ for men in all sentences; ค่ะ for women in statements, คะ in questions and when calling someone; the speaker's "I": ผม (men), ฉัน (women); คุณ "you"; pronouns are often dropped.
- `th_name_pen_nationality` – My name is…, I am… – ชื่อ + name (ผมชื่อต้น), คุณชื่ออะไร; เป็น + noun (ฉันเป็นนักเรียน); คน + country = nationality (คนไทย, คนรัสเซีย); มาจาก; ไม่ใช่ to deny a noun.

**u2 · people and family, "this is…" – home**
- `th_this_is_possession` – This is…, whose? – นี่/นั่น/โน่น + คือ / เป็น (นี่คือแม่ของฉัน), ใคร/อะไร stay in place (นี่คือใคร); ของ for possession, often dropped (แม่ฉัน, บ้านเรา).
- `th_adjectives_as_verbs` – Adjectives need no "to be" – เขาสูง, บ้านใหญ่: adjectives are verbs; ไม่ before them (ไม่แก่); มาก "very" after; noun + adjective order (แมวสีดำ, บ้านเล็ก).

**u3 · food and drink, ordering – bakery**
- `th_yes_no_questions` – Questions with ไหม and ใช่ไหม – statement + ไหม (กินไหม), + ใช่ไหม to check; answering by repeating the verb (กิน / ไม่กิน), ใช่ / ไม่ใช่ only for nouns.
- `th_ordering_khor_ao` – Ordering: ขอ, เอา, อยาก – ขอ + thing (+ หน่อย) polite asking, เอา "I'll take", อยาก + verb "want to"; ด้วย "as well" (กาแฟด้วย), ไม่ใส่… "without…".

**u4 · numbers 1–20, prices, buying – market**
- `th_numbers_basic` – Numbers 0–100 and prices – ศูนย์ to สิบ, สิบเอ็ด (not สิบหนึ่ง), ยี่สิบ (not สองสิบ), tens and ones; ร้อย and พัน for prices; บาท, เท่าไหร่, ราคา.
- `th_classifiers_basic` – Counting with classifiers – noun + number + classifier (มะม่วงสามลูก, ไข่สิบฟอง); the core set ลูก, อัน, ใบ, ตัว, คน, ชิ้น, กิโล; กี่ + classifier "how many"; หนึ่ง after the classifier means "a/one" (กล้วยหวีหนึ่ง).

**u5 · in town, where is…, places – post**
- `th_yuu_location` – Where is it? อยู่ – อยู่ + ที่ไหน / ที่ + place; position words after อยู่: ใกล้, ไกล, ข้างๆ, ตรงข้าม, หน้า, หลัง, ระหว่าง…กับ…; tone pair ใกล้ (near) / ไกล (far).
- `th_mii_existence` – There is / I have: มี – มี for "there is" and "have"; มี…ไหม, ไม่มี; มี + noun + ที่ + place (มีร้านกาแฟที่ซอยนี้); contrast อยู่ (where a known thing is) and มี (whether one exists).

**u6 · travel and transport, tickets – station**
- `th_go_come_vehicles` – Going and coming: ไป, มา, vehicles – ไป + place with no preposition (ไปเชียงใหม่); serial verbs นั่ง/ขึ้น + vehicle + ไป (นั่งรถไฟไป); ขึ้น / ลง (get on / off); ไป…ยังไง, กับใคร; ด้วย + vehicle in formal style.
- `th_ja_future` – Will: จะ – จะ before the verb for plans and future (พรุ่งนี้จะไป); จะ…กี่โมง; ไม่จะ is wrong: จะไม่; time words often replace จะ.

**u7 · days, time, daily routine – school**
- `th_telling_time` – Telling the time the Thai way – the spoken six-hour clock: ตี 1–5, …โมงเช้า, เที่ยง, บ่าย…โมง, …โมงเย็น, …ทุ่ม, เที่ยงคืน; ครึ่ง, นาที; กี่โมง; the 24-hour นาฬิกา only for timetables.
- `th_days_frequency` – Days and how often – วัน + day name (วันจันทร์), ทุกวัน, ทุกเช้า, บางวัน, บางที, ไม่ค่อย (not often), ไม่เคย, ตลอด; time phrases at the start or end of the sentence, never between verb and object.

**u8 · likes, hobbies, free time – park**
- `th_chop_likes` – Liking: ชอบ, รัก, เกลียด – ชอบ + noun or verb (ชอบว่ายน้ำ), ชอบ…มาก, ไม่ค่อยชอบ, ชอบ…ที่สุด (preview only); เล่น for games, sports, instruments (เล่นกีตาร์) vs ดู, ฟัง, อ่าน.
- `th_why_because` – Why? Because… – ทำไม (start or end), เพราะ / เพราะว่า; ก็เลย "so"; answering ทำไม with เพราะ.

**u9 · clothes, colours, weather – shop**
- `th_colours_sii` – Colours with สี – noun + สี + colour (เสื้อสีแดง); สีอะไร; light / dark: สีฟ้าอ่อน, สีเขียวเข้ม; ใส่ for clothes, shoes, glasses (one verb for all).
- `th_weather_verbs` – Talking about the weather – อากาศ + adjective (อากาศร้อน), ฝนตก, แดดออก, ลมแรง, หิมะตก as subject + verb; จัง / มากๆ intensifiers; วันนี้ร้อนไหม.

**u10 · at the hotel, requests, help – hotel**
- `th_dai_can` – Can: ได้ after the verb – verb + ได้ for ability and permission (พูดไทยได้, จอดรถได้ไหม), ไม่ได้, ได้ไหม as a polite request; ได้ alone "OK".
- `th_requests_chuai_noi` – Polite requests: ช่วย…หน่อย – ช่วย + verb + หน่อย / ให้หน่อย (benefactive ให้: เปิดให้หน่อย), กรุณา (signs, formal), ขอ…ได้ไหม, นะ as a softener.

### A2 (u11–u20)

**u11 · shopping and clothes – shop**
- `th_classifier_demonstrative` – This one, that one: noun + classifier + นี้ – เสื้อตัวนี้, รองเท้าคู่นั้น; classifier + adjective "the … one" (ตัวสีแดง, ใบใหญ่); ตัว, คู่, ชุด, ใบ, ชิ้น, เส้น; อันไหน / ตัวไหน "which".
- `th_too_enough` – Too big, just right – adjective + เกินไป / ไป (ใหญ่ไป), พอดี, ไม่…พอ, …กว่านี้ไหม (preview of กว่า in this fixed phrase); ลอง + verb + ดู "try".

**u12 · cooking and recipes – market**
- `th_instructions_sequence` – Recipe steps – bare verb as instruction; ก่อน, แล้ว(ก็), จากนั้น, เสร็จแล้ว, จน + result (ผัดจนสุก); ใส่…ลงไป; ประมาณ for quantities.
- `th_tong_must` – Must and needn't: ต้อง, ไม่ต้อง – ต้อง + verb; ไม่ต้อง "don't need to" (not "mustn't"); ต้อง…ไหม; ต้อง…ก่อน.

**u13 · body and health, at the doctor – pharmacy**
- `th_symptoms` – Saying what hurts – ปวด + body part (dull/inner pain: ปวดหัว), เจ็บ + part (sharp/sore: เจ็บคอ); เป็น + illness (เป็นหวัด, เป็นไข้), มีไข้; รู้สึก + adjective; ตรงไหน.
- `th_khuan_advice` – Should: ควร, ไม่ควร, …ดีกว่า – ควร + verb, ไม่ควร; verb + ดีกว่า "better do"; ลอง…ดูนะ; ก็ได้ "you could".

**u14 · holidays and travel plans – station**
- `th_khoei_experience` – Ever / never: เคย – เคย + verb (เคยไปภูเก็ต), ไม่เคย, เคย…ไหม / เคย…หรือเปล่า, ยังไม่เคย; answering เคย / ไม่เคย.
- `th_wai_in_advance` – Doing in advance: ไว้ – verb + ไว้ for preparing and keeping (จองไว้, เตรียมไว้, เก็บไว้, ฝากไว้); ไว้ก่อน; contrast with plain verb.

**u15 · my town, directions, services – post**
- `th_directional_verbs` – Directions and direction verbs – ตรงไป, เลี้ยวซ้าย/ขวา, ข้าม; verb + ไป/มา/ขึ้น/ลง/เข้า/ออก (เดินเข้าไป, ขับกลับมา); อีก…เมตร, ห่าง…จาก.
- `th_comparatives` – Comparing: กว่า, เท่า, เหมือน – adjective + กว่า (ใกล้กว่า), …กว่า…มาก, เท่ากัน / เท่ากับ, เหมือน / ไม่เหมือน, ต่างกัน.

**u16 · last weekend, telling what happened – home**
- `th_laew_completion` – Done and changed: แล้ว – verb (+ object) + แล้ว for finished actions and new states (กินแล้ว, หิวแล้ว); …หรือยัง? → แล้ว / ยัง; ยังไม่ได้ + verb "not yet".
- `th_past_time_words` – Talking about the past without tenses – time words as the past marker (เมื่อวาน, เมื่อคืน, …ที่แล้ว, เมื่อ…ก่อน); ได้ + verb for "managed to / did" (ได้ไปทะเล), ไม่ได้ + verb "didn't".

**u17 · jobs and work – school**
- `th_kamlang_progressive` – In progress: กำลัง…อยู่ – กำลัง + verb, verb + อยู่, both together; กำลังจะ "about to"; ตอนนี้ / ทำอะไรอยู่.
- `th_agent_prefixes` – Jobs: นัก-, ช่าง-, พนักงาน- – word building for people: นักเรียน, นักร้อง, ช่างตัดผม, พนักงานขาย, คนขับรถ, หมอ; ทำงานเป็น + job vs ทำงานที่ + place; แต่ก่อน…ตอนนี้… for changes in work.

**u18 · weather and seasons, nature – park**
- `th_superlative` – The most: ที่สุด – adjective + ที่สุด (ร้อนที่สุด), …ที่สุดใน + place/group; the three seasons หน้าร้อน, หน้าฝน, หน้าหนาว.
- `th_reduplication` – Doubling words with ๆ – plural/variety (เด็กๆ, เพื่อนๆ), softening or intensity of adjectives (ร้อนๆ, ช้าๆ), adverbs (เร็วๆ); written attached, no new meaning to every word.

**u19 · sport and hobbies – park**
- `th_duration_maa_laew` – How long: มา…แล้ว, ตั้งแต่ – verb + มา + duration + แล้ว (เล่นมาสามปีแล้ว), ตั้งแต่ + time, นานเท่าไหร่, กี่ปีแล้ว; …ไม่นาน.
- `th_frequency_la` – Times and "per": ครั้ง, ละ – กี่ครั้ง, สองครั้ง, อาทิตย์ละสามครั้ง (ละ = per), บ่อย, บ่อยแค่ไหน; ชนะ / แพ้ with scores.

**u20 · plans, invitations, the future – hotel**
- `th_invitations_particles` – Let's: กัน, เถอะ, สิ – verb + กัน "together", …กันเถอะ / …กันไหม, ไปด้วยกัน; สิ to urge (มาสิ), accepting (ได้เลย, ไปสิ) and refusing softly (ขอโทษนะ…ไม่ว่าง, ไว้คราวหน้านะ); เหรอ for surprise.
- `th_time_clauses` – When, before, after – ตอนที่, เมื่อ, ก่อน(ที่)จะ, หลังจาก(ที่), จนกว่า + clause; future time words (อาทิตย์หน้า, อีกสองวัน).

### B1 (u21–u30)

**u21 · life experiences and memories – home**
- `th_thi_relative` – Relative clauses with ที่ – noun + ที่ + clause (บ้านที่ฉันเคยอยู่, คนที่ใส่เสื้อแดง); no change in word order; ที่ dropped only with adjectives.
- `th_yang_still_no_longer` – Still, not yet, no longer – ยัง…อยู่ (still), ยังไม่…เลย, ไม่…แล้ว (no longer), ยังจำได้ / จำไม่ได้แล้ว; contrast เคย…แต่ตอนนี้….

**u22 · feelings and relationships – cafe**
- `th_jai_compounds` – Feelings with ใจ – ใจ + word and word + ใจ: ดีใจ, เสียใจ, น้อยใจ, เข้าใจ, ใจดี, ใจร้อน, ใจเย็น; ใจ placement changes meaning (ใจดี kind ≠ ดีใจ glad).
- `th_attitude_particles` – Particles of attitude – นะ (soft, asking agreement), สิ (urging), หรอก (softened denial: ไม่หรอก), ล่ะ (and what about…, shifting), เลย (absolutely / so), จริงเหรอ; what each adds and how Russian/English say it.

**u23 · studies and learning – school**
- `th_hai_causative` – Make, let, ask someone: ให้ and ทำให้ – person + ให้ + person + verb (ครูให้เราอ่าน), อยากให้ "want someone to", บอกให้; ทำให้ + person + state (ทำให้ฉันเครียด, ทำให้เข้าใจง่าย).
- `th_naa_prefix` – Worth doing: น่า- – น่า + verb forms adjectives (น่าสนใจ, น่าเบื่อ, น่ากิน, น่ารัก, น่าเรียน); น่าจะ "probably / should be"; ไม่น่า….

**u24 · working life, a job interview – post**
- `th_conditional_tha` – If…then: ถ้า…ก็… – ถ้า + clause + ก็ / จะ + result; ถ้า…ไม่… "unless"; ถ้าอย่างนั้น "in that case"; polite interview answers with ถ้าเป็นไปได้.
- `th_pen_dai_wai` – Can: เป็น, ได้, ไหว – verb + เป็น "know how (learned skill)": ขับรถเป็น; ได้ "able/allowed"; ไหว "can manage (strength, endurance)": เดินไหวไหม; their negatives.

**u25 · media, news, the internet – museum**
- `th_reported_speech` – Saying what others said: ว่า – บอกว่า, เขียนว่า, ข่าวว่า, ได้ยินมาว่า; reported questions ถามว่า…ไหม / …หรือเปล่า, ไม่รู้ว่า…; no tense shift in Thai.
- `th_passive_thuuk` – The unlucky passive: ถูก, โดน – ถูก / โดน + (agent) + verb for unpleasant events (ถูกขโมย, โดนแฮก, ถูกหลอก); neutral actions stay active in Thai; โดน is spoken.

**u26 · environment and the city – park**
- `th_prohibition` – Don't, not allowed: อย่า, ห้าม – อย่า + verb (+ นะ) to a person; ห้าม + verb on signs and rules (ห้ามทิ้งขยะ); กรุณาอย่า…; ห้ามไม่ให้ + person + verb.
- `th_ying_ying` – The more…, the more: ยิ่ง…ยิ่ง… – ยิ่ง + verb/adj + ยิ่ง + verb/adj (ยิ่งรถเยอะ ยิ่งร้อน); ยิ่งกว่า "even more than"; มากขึ้นเรื่อยๆ.

**u27 · traditions, festivals, culture – market**
- `th_wishes_khor_hai` – Wishes and blessings: ขอให้ – ขอให้ + clause (ขอให้มีความสุข, ขอให้โชคดี); อวยพร, หวังว่า; festival greetings สวัสดีปีใหม่, สุขสันต์วันเกิด.
- `th_khwaam_kaan` – Making nouns: ความ- and การ- – ความ + adjective/feeling verb (ความสุข, ความรัก), การ + action verb (การเดินทาง, การทำบุญ); which takes which.

**u28 · travel problems and complaints – station**
- `th_resultative_potential` – Can't find it, can't open it – verb + result (ทำหาย, ทำแตก, หาเจอ, ปิดสนิท); potential forms verb + ไม่ + result / ไม่ได้ / ไม่ออก (หาไม่เจอ, เปิดไม่ออก, นอนไม่หลับ).
- `th_polite_indirect` – Complaining politely – รบกวน…หน่อย, ขอโทษนะครับ แต่…, ไม่ทราบว่า… (polite "I wonder"), ทราบ instead of รู้, ช่วย…ให้หน่อยได้ไหม; staying calm with ใจเย็นๆ.

**u29 · health and lifestyle – pharmacy**
- `th_change_khuen_long` – Getting better, getting less: ขึ้น / ลง – adjective + ขึ้น for more/up (ดีขึ้น, อ้วนขึ้น), + ลง for less/down (ผอมลง, น้อยลง); เรื่อยๆ "gradually"; หายดี.
- `th_phase_verbs` – Start, stop, quit, keep on – เริ่ม, หยุด, เลิก (quit a habit), พยายาม, verb + ต่อ / ต่อไป "keep doing"; ลด, งด.

**u30 · stories, films and books – museum**
- `th_narrative_connectors` – Telling a story – ตอนแรก, ต่อมา, หลังจากนั้น, ทันใดนั้น, ในที่สุด, สุดท้าย; ก็เลย, แต่แล้ว.
- `th_aspect_pai_maa` – ไป and มา as aspect – verb + ไป for change away / loss (ลืมไป, หายไป, ตายไป), verb + มา for change toward now (โตมา, ได้ยินมา); …ไปแล้ว.

### B2 (u31–u40)

**u31 · opinions and debate – cafe**
- `th_opinion_hedging` – Giving and softening opinions – ผมว่า / ฉันคิดว่า, ในความคิดของ…, เห็นด้วย / ไม่เห็นด้วยกับ…, ก็จริง แต่…; hedges คงจะ, อาจจะ, มั้ง, ไม่แน่ใจว่า….
- `th_concessive` – Although, even though – ถึง(แม้)…ก็…, แม้ว่า…แต่…, ทั้งๆ ที่ (despite the fact), ถึงยังไงก็.

**u32 · society and change – school**
- `th_formal_relatives` – Formal relatives: ซึ่ง, อัน, ผู้ – ซึ่ง (written "which", also non-restrictive), ผู้ที่ / ผู้ (people), อัน in fixed formal phrases (อันดับ…, อันตราย no); ที่ vs ซึ่ง.
- `th_contrast_comparison` – Whereas, compared with – ในขณะที่, เมื่อเทียบกับ, ต่างจาก, แตกต่างกัน, ส่วน… (as for…); generation comparisons.

**u33 · science and technology – museum**
- `th_formal_passive` – The neutral formal passive – ได้รับ + noun, ได้รับการ + verb (ได้รับการพัฒนา), ถูก + verb in news without bad sense, โดย for the agent.
- `th_purpose_phuea` – In order to: เพื่อ, สำหรับ – เพื่อ / เพื่อที่จะ + verb, เพื่อให้ + clause, สำหรับ + noun "for", ไว้สำหรับ.

**u34 · money, economy, consumption – shop**
- `th_large_numbers` – Big numbers, percentages, fractions – หมื่น (10,000), แสน (100,000), ล้าน, reading 25,000 as สองหมื่นห้าพัน; จุด (decimal), เปอร์เซ็นต์ / ร้อยละ, ครึ่ง, หนึ่งในสาม; ประมาณ, เกือบ, กว่า (เกินกว่า).
- `th_focus_only` – Only, even, just – แค่ / เพียง…เท่านั้น, แม้แต่, ตั้ง (as many as: ตั้งพันบาท), อีก (more), ทั้ง…และ….

**u35 · law, rules, rights – post**
- `th_formal_modality` – Obligation, permission, rights – จะต้อง, จำเป็นต้อง, มีหน้าที่, มีสิทธิ์, อนุญาตให้, ไม่อนุญาตให้, พึง (written); ห้ามมิให้ in legal text.
- `th_formal_conditions` – Formal conditions – หาก, ในกรณีที่, เว้นแต่, ยกเว้น, มิฉะนั้น / ไม่อย่างนั้น, ตราบใดที่.

**u36 · arts and literature – museum**
- `th_kham_sorn` – Paired words (คำซ้อน) – two near-synonyms joined for a general or elegant meaning: บ้านเรือน, เสื้อผ้า, ข้าวปลา, เงินทอง, งดงาม, สวยงาม; how pairs differ from their parts.
- `th_as_if` – As if – ราวกับ(ว่า), เหมือนกับว่า, ดูเหมือน, ทำเป็น "pretend"; in descriptions of art and characters.

**u37 · history and memory – museum**
- `th_counterfactual` – If it had been… – ถ้า…ก็คงจะ…ไปแล้ว, ถ้าไม่…คงไม่…, น่าจะ…ตั้งแต่แรก, เกือบจะ; context shows the past and unreality.
- `th_historical_dates` – Eras and dates – พ.ศ. (CE + 543) and ค.ศ., สมัย / ยุค + name (สมัยอยุธยา, สมัยสุโขทัย), ศตวรรษที่…, ในอดีต, ราวๆ; Thai digits ๑–๙ seen in old documents.

**u38 · work: meetings, emails, negotiation – hotel**
- `th_formal_email` – Formal emails and letters – เรียน + name/title, ตามที่…, ขอแจ้งให้ทราบว่า, จึง, ดังนั้น, ขอแสดงความนับถือ; ทาง… for an organisation (ทางบริษัท); ดิฉัน / กระผม.
- `th_reported_requests` – Asking someone to: ขอให้, บอกให้, สั่งให้ – reported requests and orders with ให้: หัวหน้าขอให้ส่งรายงาน; เสนอให้, แนะนำให้, เตือนให้.

**u39 · global issues, climate, migration – station**
- `th_cause_effect` – Cause and effect in writing – เนื่องจาก, เพราะฉะนั้น, ส่งผลให้, ทำให้เกิด, จึง, ด้วยเหตุนี้.
- `th_yaang_adverbs` – Describing trends: อย่าง + adjective – อย่างรวดเร็ว, อย่างต่อเนื่อง, อย่างมาก; เพิ่มขึ้น / ลดลง + amount; adverbs from adjectives in spoken (เร็วๆ) vs written (อย่างรวดเร็ว) style.

**u40 · mind and wellbeing – pharmacy**
- `th_evidential` – Seems, looks like, must be – ดูเหมือน(ว่า), ท่าทาง(จะ), คง(จะ), อาจ(จะ), น่าจะ, แน่ๆ; ranking certainty.
- `th_reflexive_reciprocal` – Oneself, each other – ตัวเอง, ด้วยตัวเอง, กันและกัน, ซึ่งกันและกัน, ต่างคนต่าง…; โทษตัวเอง, ดูแลตัวเอง.

### C1 (u41–u50)

**u41 · idioms and figurative speech – cafe**
- `th_rhyming_idioms` – Four-word and rhyming expressions – สำนวน built on rhyme and rhythm (น้ำขึ้นให้รีบตัก, ไก่เห็นตีนงู งูเห็นนมไก่, ขิงก็รา ข่าก็แรง); how to use them in a sentence, not alone.
- `th_literary_simile` – Literary comparison – ดั่ง, ดุจ, ประหนึ่ง, เปรียบเสมือน, ราวกับ in writing vs เหมือน in speech; metaphors with ใจ and body parts (หน้าบาง, ปากหวาน).

**u42 · register: formal and casual, politeness – hotel**
- `th_pronoun_register` – The ladder of pronouns – กระผม/ดิฉัน, ผม/ฉัน, เรา, หนู (younger speakers), names and kin terms as "I/you"; คุณ, ท่าน, เธอ, แก; titles นาย, นาง, นางสาว; what กู/มึง signal (named, not used).
- `th_particle_register` – Particles across registers – ครับผม, ค่ะ, นะคะ, จ้ะ/จ๊ะ, ฮะ, ขา, ขอรับ (old/very formal); service formulas (ยินดีต้อนรับ, เชิญค่ะ, รอสักครู่นะคะ); dropping particles with friends.

**u43 · academic language, arguing a point – school**
- `th_academic_connectors` – Academic connectors – อย่างไรก็ตาม, นอกจากนี้, ในทางกลับกัน, กล่าวคือ, ทั้งนี้, ดังกล่าว, โดยเฉพาะอย่างยิ่ง.
- `th_nominal_style` – Nominal style – การ/ความ heavy writing (การศึกษาครั้งนี้มีวัตถุประสงค์เพื่อ…), ทำการ, ได้มีการ, ในการ + verb; turning spoken sentences into written ones.

**u44 · politics and public life – post**
- `th_pali_sanskrit_words` – Word building from Pali and Sanskrit – common elements: -ศาสตร์ (field of study), -กรรม (action), -ภาพ (state), -การ (affair), รัฐ-, สภา, ผู้-; reading long formal compounds (รัฐบาล, รัฐธรรมนูญ, ประชาธิปไตย).
- `th_titles_public` – Titles and public address – ท่าน, นายก-, รัฐมนตรีว่าการ…, ฯพณฯ (written only), ผู้ว่าฯ, abbreviations ส.ส., ครม., ฯลฯ; how to name an office without a real person.

**u45 · humour, irony, wordplay – cafe**
- `th_kham_phuan` – Spoonerisms (คำผวน) – swapping vowels and finals between syllables (e.g. ตกใจ → ใจตก is wordplay; ทำ examples harmless); why Thais love them; listen for tone changes.
- `th_tone_puns` – Puns on tone and length – near-homophones (ไม่ / ไม้ / ไหม / ใหม่, ม้า / หมา / มา, ข้าว / ขาว / ข่าว), joke structures, irony with เนอะ, ซะงั้น, เก่งจังเลยนะ (said ironically).

**u46 · philosophy and values – museum**
- `th_rhetorical_questions` – Rhetorical questions – จะ…ได้ยังไง / อย่างไร, ใครจะไปรู้, ใช่ว่า…เสมอไป, ไม่ใช่ว่า…แต่…, มิใช่หรือ.
- `th_formal_negation` – Formal negation – มิ, มิได้, หาใช่…ไม่, ไม่…แต่อย่างใด, ไม่…เลยแม้แต่น้อย; Buddhist-flavoured abstract words (บุญ, กรรม, ปล่อยวาง) used neutrally.

**u47 · journalism and persuasion – museum**
- `th_attribution` – Who says so: reporting verbs – ระบุว่า, เผยว่า, อ้างว่า, ยืนยันว่า, ปฏิเสธว่า, ว่ากันว่า, ตามรายงานของ…; distance and stance.
- `th_headline_style` – Headline style – no particles, no subject, verb-first, dropped การ, abbreviations, nicknames for institutions; turning a headline into a full sentence.

**u48 · business and negotiation – hotel**
- `th_negotiation_conditions` – Conditions in negotiation – ก็ต่อเมื่อ (only if), โดยมีเงื่อนไขว่า, ตราบใดที่, ถ้า…ก็…ได้, ขอเสนอว่า, ยินดีจะ….
- `th_kreng_jai_softening` – Softening and saying no the Thai way – เกรงใจ, indirect refusals (ขอคิดดูก่อนนะคะ, คงจะยากหน่อย), อาจจะ…ได้ไหม, ไม่ทราบว่าจะสะดวก…, ต้องขออภัยด้วย.

**u49 · psychology and human behaviour – pharmacy**
- `th_causative_permissive` – Letting, forcing, pushing – ปล่อยให้, ยอมให้, บังคับให้, กระตุ้นให้, ชักชวนให้, ห้ามไม่ให้, ไม่ยอม…; who does what in each.
- `th_completive_sia` – Completive เสีย / ซะ – verb + เสีย / ซะ for "get it done / it ended up" (ลืมเสียแล้ว, กินซะ), its pressure in commands, ไปซะ vs ไปเถอะ; tone and politeness.

**u50 · the language itself: dialects, slang, its history – market**
- `th_regional_dialects` – Regional Thai – Isan (บ่, เด้อ, แซ่บ), Northern (เจ้า, ก่อ, ม่วน), Southern (หรอย, ไม่ใช่ = แหละ?) – a few marker words per region, recognised not produced; Central as standard.
- `th_special_registers` – Royal and monastic vocabulary – ราชาศัพท์ prefixes ทรง-, พระ-, verbs เสวย, บรรทม, เสด็จ; monks' words อาตมา, ฉัน (eat), จำวัด, บิณฑบาต; how the system works, no real person named.

---

## 3. Pitfalls for English and Russian speakers (explain them in notes where they arise)

- **Tones change the word**: ใกล้ glâi "near" vs ไกล glai "far"; ไม่ / ไม้ / ไหม / ใหม่; ขาว / ข่าว / ข้าว / เข้า / เขา. The written tone mark
  is not the tone (ไม้เอก on a low-class consonant gives falling). Give `r` and mention tones when a drill depends on them.
- **ค่ะ vs คะ**: falling ค่ะ in statements and answers, high คะ in questions and when calling someone; men say ครับ for both.
- **Speaker gender is grammar**: ผม/ครับ are for men, ฉัน/ค่ะ for women; a woman saying ผม sounds wrong.
- **No verb "to be" before adjectives**: "เขาเป็นสูง" is wrong – เขาสูง. เป็น is for identity, jobs and illnesses, คือ for definitions.
- **Word order of modifiers**: adjective, possessor and demonstrative come **after** the noun: บ้านใหญ่หลังนั้นของเขา;
  Russians and English speakers put them first.
- **No plural and no articles**: เพื่อน is friend or friends; to count you need a classifier – never "สามเสื้อ", always เสื้อสามตัว.
- **Answering yes/no**: Thai repeats the verb (ไป / ไม่ไป); ใช่ only confirms a noun or a whole statement. Negative questions
  are answered about the statement: ไม่ไปเหรอ? – ไม่ไป ("No, I'm not going" = "yes, not going").
- **ไม่ต้อง ≠ "must not"**: ไม่ต้อง means "no need"; "must not" is ห้าม / อย่า.
- **No tense**: time words carry the time; don't add แล้ว or จะ to every sentence, and แล้ว is "already / now (changed)",
  not a past tense (หิวแล้ว = "I'm hungry now").
- **Three "can"s**: ได้ (able/allowed), เป็น (know how), ไหว (have the strength); "ว่ายน้ำได้" and "ว่ายน้ำเป็น" are not the same.
- **ให้ is many things**: give, let, make someone, for (benefactive), so that; ทำให้ is cause. Translate by sense.
- **Questions keep the statement order**: คุณจะไปไหน "you will go where"; no inversion, no "do".
- **Pronoun dropping and kin terms**: Thai omits "I/you" and uses พี่, น้อง, names instead; English and Russian translations need
  real pronouns.
- **Aspiration**: ป bp / พ ph, ต dt / ท th, ก g / ค kh are different consonants; "pai" can be ไป (go) or ภัย (danger) for a Thai ear.
- **Politeness is in particles, not in the verb**: a perfectly worded sentence without ครับ/ค่ะ to a stranger sounds curt;
  Russian «вы» and English "please" do not cover it.

---

## 4. Checklist for chapter writers

1. Read `docs/COURSE_FORMAT.md`, this plan, `es/uN.json` and the `uN` entry of `sections.json`.
2. Same keys as the Spanish chapter: `id`, `level`, `place`, `title`, `words`, `grammar`, `sentences`, `dialog`, `reading`, `sections`.
   Same section keys in the same order (from `sections.json`). Your own Thai titles for chapter, dialog and reading.
3. **Sizes** (Spanish counts below): words and sentences within ±10%; dialog lines and reading lines **exactly** the same number;
   the same number of dialog and reading questions; 2 grammar topics with the ids and titles of part 2 (3+ examples, 6+ drills).
4. **Every word in exactly one section**, every grammar id in exactly one section; words fit the section's "about".
5. **Ids unique across the whole course**: built by rule 1.6; never list a word an earlier chapter could plausibly own
   (basic A1 words: pronouns, numbers, colours, days, family, food basics). If the section's "about" names it, it is yours.
6. Every word has `w` (bare form, Thai script), `r` (tones marked), `g` per 1.5, `t.en` and `t.ru` (1–3 each, first = main), `k` "".
7. Every sentence, dialog line, reading line: `tok` (joined = `s` without spaces, tiles = taught words), `r` (one word per tile).
   Every example has `r`. Reading lines have `"who": "text"`; dialog lines `pet` or `local`.
8. Sentences use only this and earlier chapters' words plus at most one new word; follow the level's length
   (A1 3–9 tiles, A2 5–10, B1 6–14, B2 8–18, C1 8–22).
9. First-person sentences: s for one gender, `alt` with the other (ผม…ครับ ↔ ฉัน…ค่ะ); Russian translation matches the gender.
10. Pet lines: no pronoun, polite ending ค่ะ/คะ. Locals: named people from 1.10, their own particles.
11. Russian: natural, «–» not «—», «…» quotes, «вы» for คุณ + particles, «ты» for casual talk.
12. No brands, no real famous people, nothing about the royal family beyond u37/u50 language facts.
13. Run `python tools/check_course.py th --unit uN` (or the whole course) and fix every error.

Spanish sizes (words / sentences / dialog lines, questions / reading lines, questions / sections):

| u | w | s | dlg | read | sec | u | w | s | dlg | read | sec |
|---|---|---|---|---|---|---|---|---|---|---|---|
| 1 | 64 | 30 | 9,2 | 10,2 | 4 | 26 | 125 | 40 | 12,3 | 10,2 | 5 |
| 2 | 70 | 30 | 8,2 | 9,2 | 4 | 27 | 133 | 40 | 12,3 | 11,2 | 5 |
| 3 | 71 | 30 | 8,2 | 9,2 | 4 | 28 | 125 | 40 | 12,3 | 10,2 | 5 |
| 4 | 69 | 30 | 9,2 | 9,2 | 4 | 29 | 123 | 40 | 13,3 | 10,2 | 5 |
| 5 | 78 | 30 | 8,2 | 10,2 | 4 | 30 | 121 | 40 | 12,3 | 10,2 | 5 |
| 6 | 74 | 30 | 9,2 | 9,2 | 4 | 31 | 150 | 48 | 13,2 | 10,2 | 5 |
| 7 | 65 | 30 | 8,2 | 9,2 | 4 | 32 | 157 | 48 | 13,2 | 11,2 | 5 |
| 8 | 78 | 30 | 8,2 | 9,2 | 4 | 33 | 150 | 48 | 12,2 | 10,2 | 5 |
| 9 | 84 | 30 | 8,2 | 10,2 | 4 | 34 | 151 | 48 | 12,3 | 10,2 | 5 |
| 10 | 67 | 30 | 9,2 | 10,2 | 4 | 35 | 149 | 48 | 12,3 | 11,2 | 5 |
| 11 | 53 | 36 | 10,2 | 10,2 | 4 | 36 | 152 | 49 | 12,2 | 11,2 | 5 |
| 12 | 65 | 36 | 9,2 | 11,3 | 4 | 37 | 148 | 48 | 12,3 | 12,2 | 5 |
| 13 | 77 | 36 | 10,3 | 10,2 | 4 | 38 | 155 | 48 | 12,3 | 10,2 | 5 |
| 14 | 71 | 36 | 9,2 | 10,3 | 4 | 39 | 153 | 48 | 12,3 | 10,2 | 5 |
| 15 | 62 | 36 | 9,3 | 10,3 | 4 | 40 | 143 | 48 | 12,2 | 11,2 | 5 |
| 16 | 52 | 36 | 9,3 | 11,3 | 4 | 41 | 166 | 58 | 12,3 | 10,2 | 6 |
| 17 | 72 | 36 | 9,3 | 10,2 | 4 | 42 | 172 | 65 | 11,2 | 11,2 | 6 |
| 18 | 61 | 36 | 9,3 | 10,2 | 4 | 43 | 197 | 79 | 12,3 | 10,3 | 6 |
| 19 | 68 | 36 | 9,3 | 11,3 | 4 | 44 | 169 | 63 | 12,2 | 11,2 | 6 |
| 20 | 70 | 37 | 9,3 | 10,3 | 4 | 45 | 164 | 55 | 12,3 | 10,2 | 6 |
| 21 | 114 | 40 | 12,3 | 11,3 | 5 | 46 | 165 | 56 | 12,2 | 11,2 | 6 |
| 22 | 121 | 40 | 12,3 | 11,3 | 5 | 47 | 166 | 56 | 13,3 | 11,2 | 6 |
| 23 | 125 | 40 | 12,3 | 11,3 | 5 | 48 | 171 | 56 | 12,2 | 11,2 | 6 |
| 24 | 115 | 40 | 13,3 | 12,3 | 5 | 49 | 173 | 56 | 12,3 | 10,2 | 6 |
| 25 | 130 | 40 | 12,3 | 11,3 | 5 | 50 | 175 | 55 | 12,3 | 11,2 | 6 |

Always re-count from the Spanish file itself; it wins over this table if they differ.
