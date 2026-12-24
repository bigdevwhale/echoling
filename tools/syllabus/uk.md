# Ukrainian course (uk) – teaching plan

Course code `uk`, TTS `uk-UA`, `"spaces": true`, bases `["en", "ru"]`. Files: `app/src/main/assets/course/uk/u1.json` … `u50.json`.
Every chapter writer reads: this plan, `docs/COURSE_FORMAT.md`, and the matching Spanish chapter `es/uN.json`
(for size, section structure, kinds of words and the feel of the scenes). Section keys and topics come from
`app/src/main/assets/course/sections.json` (`uNs1`, `uNs2`, …) and are the same in every language.

Standard modern Ukrainian (literary norm, 2019 orthography). The course teaches Ukrainian as a language in its own right:
never call it a dialect or variant of Russian, never explain a Ukrainian word as "the Russian word, changed". Comparisons
with Russian in `ru` notes are welcome when they help ("в отличие от русского…"), always as between two separate languages.

---

## 1. Conventions

### 1.1 Script and spelling
- Cyrillic, Ukrainian alphabet: а б в г ґ д е є ж з и і ї й к л м н о п р с т у ф х ц ч ш щ ь ю я + apostrophe.
- Never use Russian-only letters (ы, э, ё, ъ) in Ukrainian text. Check і/и, є/е, ї, ґ in every word.
- Apostrophe: always the plain ASCII `'` (м'ясо, сім'я, п'ять, з'їсти, пам'ять). Never ʼ (U+02BC); the app turns ’ into ' but not ʼ.
- 2019 orthography: проєкт, фоє, пір'я, Гельсінкі; feminitives are normal and preferred where a woman is meant:
  лікарка, вчителька, студентка, директорка, водійка, продавчиня, авторка, менеджерка.
- Stress is never marked (no acute accents) in `w`, `s`, `r` or anywhere else.
- Euphony (милозвучність) must be applied in every sentence, consistently:
  - у / в: «в» between vowels or after a vowel before a vowel (Вона в Одесі, Я була в аптеці);
    «у» between consonants, at the start of a sentence, and before в, ф, льв, св, тв, хв (Брат у Львові, У мене є кіт, у вівторок).
  - і / й: «й» between vowels (Олена й Андрій… only when natural), «і» between consonants (брат і сестра). In doubt use «і».
  - з / із / зі: «з» by default (з молоком), «із» between consonants where it helps (брат із сестрою), «зі» before з, с, ш, щ + consonant (зі мною, зі школи, зі сходу).
  - Do not "correct" fixed words (вчитель / учитель are both fine; choose «вчитель», «вчора», «вже» consistently).
- Numbers: write 1–20 in words in A1–A2 sentences; larger numbers, years and prices may be digits from A2 (2024 рік, 150 гривень),
  but `r` must romanize the sentence as written (digits stay digits).
- Currency: гривня (f), short «грн» only in signs/prices in reading texts. Copiyky: копійка.

### 1.2 Romanization "r" (required everywhere)
Use the official Ukrainian national system (Cabinet of Ministers Resolution No. 55, 2010), as on Ukrainian passports and road signs.
`r` is required on every word, sentence, dialog line and reading line.

| Letter | r | | Letter | r | | Letter | r |
|---|---|---|---|---|---|---|---|
| а | a | | й | y at word start, i elsewhere | | ф | f |
| б | b | | к | k | | х | kh |
| в | v | | л | l | | ц | ts |
| г | h | | м | m | | ч | ch |
| ґ | g | | н | n | | ш | sh |
| д | d | | о | o | | щ | shch |
| е | e | | п | p | | ь | (omitted) |
| є | ye at word start, ie elsewhere | | р | r | | ю | yu at word start, iu elsewhere |
| ж | zh | | с | s | | я | ya at word start, ia elsewhere |
| з | z (зг → zgh) | | т | t | | ' (apostrophe) | (omitted) |
| и | y | | у | u | | | |
| і | i | | ї | yi at word start, i elsewhere | | | |

Rules:
- "Word start" = the first letter of every word, also inside a sentence (моя → moia, але я → ale ya, її → yii).
- зг → zgh (згадати → zghadaty), to keep it apart from ж (zh).
- Keep capital letters, punctuation, guillemets, hyphens and digits exactly as in `s`; only letters change.
  Capital digraphs: Щ → Shch, Ж → Zh, Ю → Yu, Є → Ye, Я → Ya, Ї → Yi, Х → Kh, Ц → Ts, Ч → Ch, Ш → Sh.
- No stress marks, no apostrophes in `r`.

Examples:
- привіт → pryvit · дякую → diakuiu · будь ласка → bud laska · м'ясо → miaso · сім'я → simia
- їжа → yizha · країна → kraina · Європа → Yevropa · моє → moie · юшка → yushka · любов → liubov
- щоранку → shchoranku · Харків → Kharkiv · Київ → Kyiv · гарно → harno · ґудзик → gudzyk · згода → zghoda
- Sentence: «Мене звати Олена, а тебе?» → «Mene zvaty Olena, a tebe?»
- Sentence: «Я їду до Львова в п'ятницю.» → «Ya yidu do Lvova v piatnytsiu.»

### 1.3 What goes into "w"
- Nouns: nominative singular, no article, no extra marks: кава, хліб, молоко. `g` = its gender.
- Nouns that exist only or mainly in the plural: the plural form, `g` = "pl": гроші, двері, ножиці, окуляри, штани, ліки, Карпати.
- People with a male and a female noun: both, masculine first, comma-separated, `g` = "": «студент, студентка», «лікар, лікарка»,
  «вчитель, вчителька», «сусід, сусідка», «українець, українка». Do NOT do this for family words that are separate nouns
  (брат, сестра – two words).
- Adjectives, ordinal numbers, participles used as adjectives: masculine nominative singular only: новий, синій, третій, зламаний.
- Pronouns and numerals with gender forms: the forms comma-separated, `g` = "": «мій, моя, моє, мої», «цей, ця, це, ці», «один, одна, одне», «два, дві».
- Verbs: the infinitive in -ти (the dictionary form; never the colloquial -ть): читати, говорити, хотіти; reflexive with -ся: вмиватися.
  - u1–u13 (before aspect is taught): one infinitive, the aspect the chapter needs (usually imperfective; perfective when that is what people say: «купити квиток»).
  - u14–u50: a verb whose two aspects are both common is listed as ONE word, imperfective first: «купувати / купити», `r` «kupuvaty / kupyty».
    A verb that has no useful partner (or is used in one aspect only) is listed alone.
  - Government may be shown in brackets only from B1 on, and only when it differs from Russian or English:
    «дякувати (кому?)», «опікуватися (ким?)», «сумувати (за ким?)». Keep it out of A1–A2.
- Fixed phrases, greetings, set questions: as said, with punctuation inside if it belongs there: «як справи?», «на добраніч», «до побачення».
- At B2–C1 idioms and set phrases as whole words: «бити байдики», «як кіт наплакав».

### 1.4 "g" values
- "m", "f", "n" – gender of a noun (or of the head noun of a noun phrase: «день народження» → "m").
- "pl" – plural-only nouns (гроші, двері, ножиці, Чернівці).
- "" – everything else: verbs, adjectives, adverbs, phrases, gender pairs (студент, студентка), pronouns.
- Indeclinable loanwords still have a gender: кафе n, метро n, таксі n, кіно n, піаніно n, кава f, пальто n, радіо n, кенгуру m.
- Mind nouns whose gender differs from Russian: собака m, біль m, степ m, посуд m, Сибір? (avoid), нежить m, зала f.

### 1.5 Word ids
- `[a-z0-9_]` only, ASCII, made from the `r` of `w` by the system above: lowercase, spaces and hyphens → `_`, punctuation dropped.
- No articles exist, so nothing to include. For gender pairs and form lists take only the first (masculine) form.
  For aspect pairs take only the imperfective. Phrases keep all their words.
- Homographs with different meanings: add a short English tag: `zamok_castle`, `zamok_lock`, `luk_bow`.
- If a later chapter needs a word that a former chapter already owns, it is not listed again (just used).
- Examples:
  - привіт → `pryvit`
  - будь ласка → `bud_laska`
  - сім'я → `simia`
  - їсти → `yisty`
  - «лікар, лікарка» → `likar`
  - «купувати / купити» → `kupuvaty`
  - день народження → `den_narodzhennia`
  - на мою думку → `na_moiu_dumku`
  - по-українськи – do not use (see pitfalls); «українською» → `ukrainskoiu`

### 1.6 Forms of address
- Default between friends, family, children, classmates, young colleagues of the same age, and in all "pet ↔ friend" talk: **ти**.
- Default with strangers, shop and café staff, hotel reception, doctors, officials, teachers, older people: **ви** (plural verb forms:
  «Ви знаєте…?», past plural «Ви були…?», plural adjective «Ви готові?»). In dialogs at the cafe/hotel/station/pharmacy/post the pet uses **ви**
  with the local unless the scene makes them friends.
- Capital «Ви» only in letters, emails and formal written addresses to one person (u38, u42, u48 readings).
- Address people in the **vocative**: «Олено!», «Тарасе, привіт!», «пане Андрію», «пані Ірино», «Шановна пані Олено». From u1 on,
  every direct address to a named person uses the vocative (forms are given in the name table below).
- Patronymics («Іване Петровичу», «Галино Степанівно») only in formal situations and from u42 on (they may appear in u38 emails).
- Switch to ти when the scene says so: «Давай на ти?» (u22 or u42). Never mix ти and ви to the same person in one dialog.

### 1.7 Punctuation and quotes
- Quotes: «…» (inner „…“). Direct speech in readings as in Spanish: «Олена: „Привіт!“» or with a dash, see below.
- Dashes: use the en dash with spaces « – » in Ukrainian text too (the checker rejects «—»). Use it for zero copula with nouns
  where a dash is required: «Мій брат – лікар.», «Київ – столиця України.» (not after pronouns: «Я лікар.», «Це кава.»).
- Commas before every subordinate clause: що, щоб, який, коли, якщо, бо, тому що, хоча, якби (unlike English).
- Vocative is set off by commas: «Привіт, Олено!»
- Ordinary «?», «!», «…». No Spanish ¿¡. Hyphen inside words: будь-ласка – NO (будь ласка is two words); будь-хто, хто-небудь, по-перше, по-моєму YES.

### 1.8 Names and places
Names: use these 40 (no surnames in A1; surnames from A2 when needed). `ru` translations use the "ru form" column.

Female (nominative · vocative · r · ru form):
1. Олена · Олено · Olena · Олена
2. Оксана · Оксано · Oksana · Оксана
3. Ірина · Ірино · Iryna · Ирина
4. Марія · Маріє · Mariia · Мария
5. Ганна · Ганно · Hanna · Ганна
6. Тетяна · Тетяно · Tetiana · Тетяна
7. Катерина · Катерино · Kateryna · Катерина
8. Юлія · Юліє · Yuliia · Юлия
9. Софія · Софіє · Sofiia · София
10. Дарина · Дарино · Daryna · Дарина
11. Соломія · Соломіє · Solomiia · Соломия
12. Христина · Христино · Khrystyna · Христина
13. Леся · Лесю · Lesia · Леся
14. Ярина · Ярино · Yaryna · Ярина
15. Мирослава · Мирославо · Myroslava · Мирослава
16. Галина · Галино · Halyna · Галина
17. Людмила · Людмило · Liudmyla · Людмила
18. Злата · Злато · Zlata · Злата
19. Зоряна · Зоряно · Zoriana · Зоряна
20. Наталка · Наталко · Natalka · Наталка

Male (nominative · vocative · r · ru form):
1. Андрій · Андрію · Andrii · Андрий
2. Тарас · Тарасе · Taras · Тарас
3. Олег · Олеже · Oleh · Олег
4. Богдан · Богдане · Bohdan · Богдан
5. Іван · Іване · Ivan · Иван
6. Петро · Петре · Petro · Петро
7. Остап · Остапе · Ostap · Остап
8. Дмитро · Дмитре · Dmytro · Дмитро
9. Максим · Максиме · Maksym · Максим
10. Юрій · Юрію · Yurii · Юрий
11. Василь · Василю · Vasyl · Василь
12. Олександр · Олександре · Oleksandr · Олександр
13. Роман · Романе · Roman · Роман
14. Назар · Назаре · Nazar · Назар
15. Ярослав · Ярославе · Yaroslav · Ярослав
16. Степан · Степане · Stepan · Степан
17. Михайло · Михайле · Mykhailo · Михайло
18. Орест · Оресте · Orest · Орест
19. Данило · Даниле · Danylo · Данило
20. Захар · Захаре · Zakhar · Захар

Surnames (A2+): Коваленко, Мельник, Бондаренко, Ткачук, Савчук, Марченко, Руденко, Олійник (-енко and -ук do not change for gender).
Polite titles: пан (voc. пане), пані (does not change). Spread names: do not let one chapter reuse the names of the Spanish chapter's
characters; pick 3–6 names per chapter and vary them across chapters (Олена and Тарас may recur as the pet's friends).

Places (nominative · "in" form · r · en · ru):
1. Київ · у Києві · Kyiv · Kyiv · Киев
2. Львів · у Львові · Lviv · Lviv · Львов
3. Одеса · в Одесі · Odesa · Odesa · Одесса
4. Харків · у Харкові · Kharkiv · Kharkiv · Харьков
5. Дніпро · у Дніпрі · Dnipro · Dnipro · Днепр
6. Полтава · у Полтаві · Poltava · Poltava · Полтава
7. Чернігів · у Чернігові · Chernihiv · Chernihiv · Чернигов
8. Вінниця · у Вінниці · Vinnytsia · Vinnytsia · Винница
9. Ужгород · в Ужгороді · Uzhhorod · Uzhhorod · Ужгород
10. Чернівці (pl) · у Чернівцях · Chernivtsi · Chernivtsi · Черновцы
11. Івано-Франківськ · в Івано-Франківську · Ivano-Frankivsk · Ivano-Frankivsk · Ивано-Франковск
12. Тернопіль · у Тернополі · Ternopil · Ternopil · Тернополь
13. Луцьк · у Луцьку · Lutsk · Lutsk · Луцк
14. Рівне (n) · у Рівному · Rivne · Rivne · Ровно
15. Суми (pl) · у Сумах · Sumy · Sumy · Сумы
16. Черкаси (pl) · у Черкасах · Cherkasy · Cherkasy · Черкассы
17. Житомир · у Житомирі · Zhytomyr · Zhytomyr · Житомир
18. Кам'янець-Подільський · у Кам'янці-Подільському · Kamianets-Podilskyi · Kamianets-Podilskyi · Каменец-Подольский
19. Яремче · у Яремчі · Yaremche · Yaremche · Яремче
20. Карпати (pl) · у Карпатах · Karpaty · the Carpathians · Карпаты
Also usable: Дніпро (the river), Чорне море (на Чорному морі), Говерла, село (a generic village). "To" a city: «до + genitive»
(їду до Києва, до Львова, до Одеси) – this is the default in Ukrainian; «в/у/на + accusative» for buildings and places in town.

### 1.9 Realia and content
- Everyday Ukrainian life: гривня, борщ, вареники, голубці, сирники, деруни, вишня, кава у Львові, маршрутка, електричка, потяг,
  вокзал, ринок/базар, вишиванка, Різдво, Великдень, Івана Купала, Щедрий вечір, колядки, писанка, день народження, дача.
- No brand names (no app, shop, rail or bank brands), no real famous people (no politicians, writers, singers, athletes – living or dead),
  no real parties or media outlets. History and politics chapters (u37, u44) stay general and neutral (centuries, a museum, an archive,
  a town council, an election in a made-up town). No war scenes, no front-line detail; migration and displacement may be mentioned
  calmly and humanely in u39 if the Spanish chapter has that theme.
- `pic`: only keys from `tools/pics.py`, only when the word IS that thing.

### 1.10 Translations
- `en`: natural, idiomatic, British or American spelling consistently as in the Spanish chapter. Give 1–3 variants for sentences.
- `ru`: natural native Russian, as a Russian would say it, not a calque of the Ukrainian. En dash «–», never «—», «ё» not required.
  Ukrainian realia keep their usual Russian names (гривна, борщ, вареники, маршрутка, вышиванка); cities as in the table.
  Notes in `ru` explain Ukrainian on its own terms; false friends with Russian are pointed out plainly (see section 3).
- Grammar `note`: 2–5 plain sentences (A1–A2), up to 6–7 at B2–C1, in both bases; Ukrainian examples inside notes are in Ukrainian
  script (no romanization needed inside notes). `table` cells in Ukrainian; `why` one short line in each base.
- `alt`: add the natural variants a learner may type: the other euphony form (у/в) if both are acceptable, word-order variants,
  ти↔ви only if the context allows both, «буду читати» ↔ «читатиму», «у мене є» ↔ «я маю» when both fit.

### 1.11 Things in the Spanish reference that Ukrainian does not have, and what to do instead
- Articles (el/la/un): none. Do not invent «один» as an article. Where the Spanish chapter drills articles, drill gender agreement
  (мій/моя/моє, новий/нова/нове) or case endings instead.
- ser / estar: no copula in the present («Я вдома.», «Кава гаряча.», «Мій брат – лікар.»); бути appears in the past and future
  (був, була, було, були; буду, будеш…) and «є» in "there is / have" (у мене є, тут є…).
- Spanish gender of nouns → Ukrainian has three genders and they drive adjectives, pronouns, past tense verbs (він читав / вона читала).
- Two Spanish pasts and the perfect tenses → one past tense, the meaning carried by **aspect** (робив / зробив).
- Subjunctive → particle **би/б** + past form (conditional) and **щоб** + past form (purpose, wishes, demands).
- gustar → **подобатися** (мені подобається кава) – a direct parallel; also «любити».
- tú / usted → ти / ви, plus the vocative.
- por / para, a, de → cases and prepositions (для + gen, за + acc, на + acc, через + acc, з + gen/instr).
- Gerundio → verbal adverbs (дієприслівники: читаючи, прочитавши) at B2.
- Spanish dialect topics (voseo, leísmo at u50) → Ukrainian regional speech, surzhyk, Russianisms, 2019 spelling choices.
Ukrainian-specific things to teach (spread over the plan): seven cases including the vocative, aspect pairs, verbs of motion
(іти/ходити, їхати/їздити and prefixes), -ся verbs, the question particle чи, double negation, impersonal -но/-то forms,
the synthetic future (читатиму), «свій», euphony у/в, і/й, feminitives, diminutives, particles (же/ж, бо, хіба, невже, таки, мовляв).

### 1.12 Core words: who owns them
To keep ids unique across 50 chapters written in parallel, the most frequent words belong to these chapters; others must not list them,
just use them (after that chapter):
- u1: я, ти, він, вона, воно, ми, ви, вони, це, так, ні, не, і, а, але, або, дуже, добре, погано, як, хто, що, звідки, привіт, дякую,
  будь ласка, вибачте, вибач, мене звати, бути, кава, чай, вода.
- u2: мати (to have), у мене є, «мій, моя, моє, мої», «твій…», його, її, їхній, наш, ваш, сім'я, мама, тато, брат, сестра, будинок, кімната, великий, малий, старий, молодий.
- u3: хотіти, їсти, пити, хліб, молоко, цукор, смачний, «скільки?», платити, ще, теж/також.
- u4: числа 1–20 (each a word), гривня, коштувати, дешевий, дорогий, купувати (alone), продавати.
- u5: де?, тут, там, ліворуч, праворуч, прямо, близько, далеко, знати, шукати.
- u6: іти, їхати, куди?, квиток, потяг, автобус, чекати, рано, пізно.
- u7: дні тижня, година, сьогодні, завтра, вчора, завжди, іноді, ніколи, зазвичай, працювати, спати, вставати.
- u8: любити, подобатися, грати, читати, слухати, дивитися, бо, тому що, чому?
- u9: кольори, одяг, носити, погода, холодно, тепло, жарко.
- u10: можна, треба, могти, дати, допомогти, «скажіть, будь ласка».
If `python tools/check_course.py uk --unit uN` reports "duplicate id" against an earlier chapter, that chapter owns the word: drop it
from yours (use it freely) and add a different word on your section's topic.

---

## 2. Grammar plan (u1–u50)

Every chapter has exactly the two grammar topics below, in this order. Each: 3+ examples, 6–7 drills (as the Spanish chapter),
optional `table`. Attach each topic to the section of `sections.json` where it fits best (the Spanish chapter shows which kind).
Use only grammar from this and earlier chapters in sentences, dialogs and readings (later forms only as fixed chunks).

### A1 (u1–u10)
**u1 · greetings, names, polite words – cafe**
- `uk_zero_copula` – "I'm Olena: no 'to be' in the present". Personal pronouns я/ти/він/вона/воно/ми/ви/вони; «Я Олена.», «Це кава.», «Хто це? – Це Тарас.»; no verb "to be" in the present; questions by intonation.
- `uk_vocative_names` – "Hello, Olena! Calling people by name". Мене звати… / Як тебе (вас) звати?; vocative of names (-а → -о, -я → -є/-ю, hard consonant → -е, -ій → -ію), пане/пані; ти vs ви.

**u2 · people and family, "this is…" – home**
- `uk_gender_possessives` – "He, she, it: gender and my/your". Gender by ending (consonant m, -а/-я f, -о/-е/-я(-ння) n, -ь either); мій/моя/моє/мої, твій, наш, ваш; його/її/їхній do not change.
- `uk_maty_u_mene_ye` – "I have: я маю and у мене є". Мати (маю, маєш, має, маємо, маєте, мають) + accusative of the same form for inanimate m/n; у мене / у тебе / у нього / у неї є + nominative; asking «У тебе є брат?»; age «Мені двадцять років» as a chunk.

**u3 · food and drink, ordering – bakery**
- `uk_present_conj1` – "I want, I know: present tense, first conjugation". Endings -ю/-у, -єш/-еш, -є/-е, -ємо, -єте, -ють/-уть: знати, читати, хотіти (хочу, хочеш), пити (п'ю, п'єш), їсти (їм, їси, їсть, їмо, їсте, їдять) as an irregular.
- `uk_accusative_inanimate` – "Coffee, please: the accusative of things". Хочу каву / воду / хліб / молоко: f -а → -у, -я → -ю; m and n inanimate unchanged; «Мені, будь ласка, каву з молоком».

**u4 · numbers 1–20, prices, buying – market**
- `uk_plural_adjectives` – "Fresh apples: plurals and adjective agreement". Noun plurals -и/-і/-а (помідори, груші, яблука); adjectives -ий/-а/-е/-і and soft -ій/-я/-є/-і (свіжий, синій); agreement in the nominative.
- `uk_numbers_nouns` – "One hryvnia, two hryvni, five hryven". Один/одна/одне, два/дві; 1 + nom sg, 2–4 + nom pl, 5–20 + gen pl as patterns (гривня, гривні, гривень; кілограм, кілограми, кілограмів); «Скільки коштує / коштують…?»

**u5 · in town, where is…, places – post**
- `uk_locative_where` – "Where? In town, at the post office: the locative". Де? у/в, на + locative: у місті, на пошті, в аптеці, у банку, у парку; endings -і / -у / -ї; which places take на (пошта, вокзал, ринок, вулиця); euphony у/в.
- `uk_ye_nemaye_chy` – "Is there a pharmacy? є, немає and чи". Тут є…? / Тут немає + genitive as a chunk (немає аптеки, немає банку); the question particle чи at the start of yes/no questions; так / ні, не.

**u6 · travel and transport, tickets – station**
- `uk_present_conj2` – "I speak, I go: present tense, second conjugation". Endings -ю/-у, -иш/-їш, -ить/-їть, -имо, -ите, -ять/-ать: говорити, робити, ходити (ходжу), сидіти (сиджу), стояти; consonant change in the я-form (ходжу, сиджу, прошу).
- `uk_ity_yikhaty_kudy` – "Going on foot or by train: іти, їхати and куди?". Іти (іду/йду) vs їхати (їду, їдеш); куди? в/у, на + accusative (у центр, на вокзал, на роботу); до + city (до Києва, до Львова) as chunks; transport with the instrumental as chunks (автобусом, потягом).

**u7 · days, time, daily routine – school**
- `uk_reflexive_sia` – "I get up and wash: verbs in -ся". Вставати, прокидатися, вмиватися, одягатися, збиратися; -ся after consonant, -сь after vowel in speech (вмиваюся / вмиваюсь); -ся does not move.
- `uk_time_days` – "At seven on Monday: telling the time and days". Котра година? – Сьома. О котрій? – О сьомій, о пів на восьму, за п'ять восьма (as chunks); у понеділок, у вівторок, в середу…; вранці, вдень, увечері, вночі.

**u8 · likes, hobbies, free time – park**
- `uk_podobatysia` – "I like it: мені подобається". Dative pronouns мені, тобі, йому, їй, нам, вам, їм; подобається (sg) / подобаються (pl) / подобається + infinitive; love: любити + accusative / infinitive; why? – бо / тому що.
- `uk_hraty_u_na` – "Play football, play the guitar: грати у and на". Грати у (в) + accusative for games and sports (у футбол, у шахи); грати на + locative for instruments (на гітарі, на піаніно); займатися спортом as a chunk.

**u9 · clothes, colours, weather – shop**
- `uk_accusative_adjectives` – "I'm buying a red dress: adjectives in the accusative". F adjectives -у / -ю (червону сукню, синю сорочку); m and n inanimate unchanged; plural inanimate unchanged; носити (ношу) and вдягати.
- `uk_weather_impersonal` – "It's cold: weather and impersonal sentences". Холодно, тепло, жарко, сонячно (no subject, no "it"); іде дощ / сніг, дме вітер; мені холодно (dative + adverb); «Яка сьогодні погода?»

**u10 · at the hotel, requests, help – hotel**
- `uk_mozhna_treba` – "May I? I need: можна, треба, могти". Можна + infinitive (Можна ключ?); треба / потрібно + infinitive, мені треба…; могти (можу, можеш, може) and хотіти + infinitive.
- `uk_polite_imperative` – "Tell me, please: polite requests". Imperative ви-forms: дайте, скажіть, покажіть, допоможіть, зачекайте, проходьте; softening with будь ласка, «Чи можна…?», «Чи не могли б ви…» as a fixed chunk.

### A2 (u11–u20)
**u11 · shopping and clothes – shop**
- `uk_demonstratives` – "This shirt or that one: цей and той". Цей/ця/це/ці, той/та/те/ті in the nominative and accusative (цю сукню, ту сорочку); «Це…» (this is) vs «цей» (this one).
- `uk_genitive_singular` – "Without a receipt, for my mum: the genitive singular". Endings: f -и/-і, m -а (people, objects) / -у (materials, places, abstract), n -а; after немає, без, для, з (from), до, біля, у (у мами є…); possession «сукня сестри».

**u12 · cooking and recipes – market**
- `uk_imperative_ty` – "Cut, mix, add: the imperative for ти and ви". Stem + -и / -й / zero: ріж/поріж → поріжте, додай → додайте, змішай, візьми, поклади; recipe style with the ви-form; negative «не додавай».
- `uk_genitive_quantity` – "A kilo of tomatoes, a little salt: the genitive of quantity". Genitive plural (-ів, -ей, zero ending: помідорів, яєць, ложок, картоплі as a mass noun); після багато, мало, трохи, кілька, склянка, ложка, кілограм, пачка; mass nouns in genitive singular.

**u13 · body and health, at the doctor – pharmacy**
- `uk_bolyt` – "My head hurts: у мене болить". У мене болить + nominative (голова, зуб, горло); болять (pl); «Що у вас болить?»; мене нудить, у мене температура / нежить, я застудився/застудилася.
- `uk_dative_case` – "Give the medicine to Mum: the dative". Nouns: f -і (мамі), m -ові/-еві or -у (братові, лікареві/лікарю), n -у; pronouns; with радити, допомагати, давати, телефонувати, треба/можна (Тобі треба відпочити).

**u14 · holidays and travel plans – station**
- `uk_past_tense` – "I was, she went: the past tense". Stem + -в / -ла / -ло / -ли (читав, читала, читало, читали), був/була/було/були, irregular ніс/несла, міг/могла, їв/їла, ішов/ішла; gender agreement with я and ти; «Ти був у Львові? – Ще ні.»
- `uk_future_imperfective` – "I'll be resting: the future of imperfective verbs". Compound буду + infinitive (буду відпочивати) and synthetic -тиму (відпочиватиму, -меш, -ме, -мемо, -мете, -муть); both equally correct.

**u15 · my town, directions, services – post**
- `uk_instrumental_place` – "Behind the bank, next to the post: the instrumental". Instrumental endings: f -ою/-ею/-єю, m and n -ом/-ем/-єм; after за, перед, над, під, між, поруч із, разом з; means of transport (автобусом, метро is indeclinable).
- `uk_comparatives` – "Closer, quieter, better: comparatives". -іший / -ший (тихіший, ближчий, дешевший, кращий, гірший, більший, менший); adverbs (ближче, краще, далі); «ніж» and «за + accusative»; більш / менш + adjective.

**u16 · last weekend, telling what happened – home**
- `uk_aspect_past` – "I was cleaning vs I cleaned up: aspect in the past". Imperfective for process, repetition, the action as such (прибирала весь день); perfective for one completed result (прибрала кімнату); markers весь день, довго, часто vs нарешті, вже, раптом.
- `uk_aspect_pairs` – "Pairs of verbs: how aspect is formed". Prefixes (робити – зробити, писати – написати, читати – прочитати, готувати – приготувати); suffixes (купувати – купити, відпочивати – відпочити); different stems (брати – взяти, говорити – сказати).

**u17 · jobs and work – school**
- `uk_instrumental_predicate` – "Work as a doctor: the instrumental of roles". Працювати / бути (past, future) / стати + instrumental (працює лікаркою, був водієм, хочу стати інженером); present still zero copula with nominative: «Він лікар».
- `uk_used_to` – "I used to work at night: habitual past". Раніше / колись + imperfective past; бувало; раніше… а тепер…; perfective is not used for repeated past.

**u18 · weather and seasons, nature – park**
- `uk_superlatives` – "The highest mountain: superlatives". Най- + comparative (найвищий, найкращий, найтепліший); щонай- / якнай- (якнайшвидше); найбільше / найменше as adverbs; «один із найкращих…».
- `uk_months_dates` – "On the first of May: months and dates". Months (січень, лютий… lowercase), у травні (locative), ordinal + genitive for dates (першого травня, двадцять четвертого серпня), з… до… ; ordinals 1–31.

**u19 · sport and hobbies – park**
- `uk_motion_multidirectional` – "I go swimming every week: ходити vs іти". Pairs іти/ходити, їхати/їздити, бігти/бігати, плисти/плавати, летіти/літати; one-way now vs habits, round trips and ability (ходжу в басейн, люблю плавати; учора ходив у кіно = went and came back).
- `uk_frequency_duration` – "Twice a week for two years: frequency and duration". Щодня, щотижня, раз / двічі на тиждень; три роки (accusative of time), протягом + gen, за + acc (за годину – in an hour), на + acc (на тиждень – for a week); present tense with вже for ongoing actions (займаюся вже три роки).

**u20 · plans, invitations, the future – hotel**
- `uk_perfective_future` – "I'll call you: the future of perfective verbs". Present-tense endings on a perfective verb = future (зателефоную, прийду, куплю); never «буду + perfective»; choosing between прийду and буду приходити.
- `uk_let_us_invitations` – "Let's go! Invitations and replies". Давай(те) + infinitive / perfective future (давай підемо, давайте зустрінемося); 1st person plural imperative ходімо, зробімо; «А може…?», «Як щодо…?», accepting and refusing politely («На жаль, не можу»).

### B1 (u21–u30)
**u21 · life experiences and memories – home**
- `uk_prefixed_motion` – "Moved, came back, left: prefixed verbs of motion". При-, ви-, пере-, від-, за-, у- (в-), по- + іти/їхати and ходити/їздити pairs (приїхати – приїжджати, переїхати – переїжджати, виїхати); прийти/прийшов, піти; повертатися / повернутися.
- `uk_time_clauses` – "When I was little: time clauses". Коли, поки (не), відколи, після того як, перед тим як, як тільки, доки; aspect choice in them; comma rules.

**u22 · feelings and relationships – cafe**
- `uk_svii_sebe` – "Your own and each other: свій, себе, один одного". Свій when the owner is the subject (Він любить свою дружину vs його дружину = someone else's); себе in all cases (про себе, собі); один одного / одна одну; reciprocal -ся (зустрічатися, сваритися, миритися).
- `uk_plural_oblique` – "With friends, to friends, about friends: plural cases". Dative -ам/-ям, instrumental -ами/-ями (-ьми: дітьми, людьми, друзями), locative -ах/-ях; adjectives -им, -ими, -их; irregular люди, діти, друзі.

**u23 · studies and learning – school**
- `uk_varto_slid` – "You should, it's worth it: advice and obligation". Варто, слід, треба, потрібно, необхідно + dative + infinitive (Тобі варто повторювати слова); повинен / повинна / повинні; мусити.
- `uk_shchob_clauses` – "So that you understand: щоб". Щоб + infinitive (same subject: учу, щоб розуміти) and щоб + past form (different subject: хочу, щоб ти зрозумів; важливо, щоб…); this is where English uses "for/to/that" and Spanish the subjunctive.

**u24 · working life, a job interview – post**
- `uk_conditional_by` – "I would like: the conditional with би". Past form + би/б (я хотів би, ми могли б); б after vowels, би after consonants; polite «Чи не могли б ви…?»; hypothetical wishes about work.
- `uk_relative_yakyi` – "The job that I want: relative clauses with який". Який/яка/яке/які in all cases (робота, яку я шукаю; людина, з якою я працюю); що as a relative in speech (той, що…); comma before який.

**u25 · media, news, the internet – museum**
- `uk_reported_speech` – "She said that…: reported speech". Сказав, що… / запитав, чи… / попросив, щоб…; the tense of the original stays (Він сказав, що працює = he said he was working); question words stay (запитала, де я живу).
- `uk_impersonal_no_to` – "It has been announced: impersonal -но / -то forms". Оголошено, написано, зроблено, відкрито, закрито (no subject, object in accusative: Статтю опубліковано); typical of news and notices; past with було.

**u26 · environment and the city – park**
- `uk_imperative_aspect` – "Sort it! Don't throw it away! Aspect in commands". Positive commands usually perfective (вимкни світло, сортуй – also imperfective for general rules); negative commands imperfective (не викидай, не залишай); negative perfective only as a warning (не впади!).
- `uk_negative_pronouns` – "Nobody, nothing, never: double negation". Ніхто, ніщо (нічого), ніде, нікуди, ніколи, ніякий, жоден + не before the verb (Ніхто нічого не сортує); preposition splits them (ні з ким, ні про що); ні… ні…

**u27 · traditions, festivals, culture – market**
- `uk_congratulations` – "Happy birthday! З + instrumental and бажати + genitive". З Різдвом!, З Новим роком!, З днем народження!, вітаю з…; бажаю (тобі) щастя, здоров'я, успіхів (genitive); toasts «Будьмо!», «За…!» (за + accusative).
- `uk_nekhai` – "Let it be: нехай / хай". Нехай / хай + present or perfective future for wishes and 3rd-person commands (Нехай щастить!, Хай буде мир у домі, Нехай він подзвонить); vs давай for "let's".

**u28 · travel problems and complaints – station**
- `uk_passive_participles` – "Cancelled, lost, broken: past passive participles". -ний / -ений / -тий (скасований рейс, загублена валіза, розбитий телефон, зачинені двері) declined like adjectives; short predicate use (рейс скасований / рейс скасовано).
- `uk_cause_prepositions` – "Because of the fog: cause and reason". Через + accusative (через туман), з-за (from behind; only colloquially "because of" – prefer через), завдяки + dative (positive), внаслідок + gen, бо / тому що / оскільки.

**u29 · health and lifestyle – pharmacy**
- `uk_yakshcho_real` – "If you sleep more: real conditions". Якщо + future (perfective or imperfective) in both parts where English uses present (Якщо будеш спати більше, почуватимешся краще); якщо… то…; коли + future.
- `uk_probability_words` – "Probably, it seems: degrees of certainty". Мабуть, напевно, певно, здається, ймовірно, навряд чи, точно, звісно; парентетичні слова set off by commas.

**u30 · stories, films and books – museum**
- `uk_indefinite_pronouns` – "Someone, somewhere, any: indefinite pronouns". -сь (хтось, щось, десь, колись), -небудь / будь- (хто-небудь, будь-хто, будь-що), аби- (абищо – "any old thing"), декілька, дехто; choosing them in stories and questions.
- `uk_narrative_connectors` – "First, then, suddenly: telling a story". Спочатку, потім, після цього, раптом, нарешті, тим часом, згодом, зрештою; perfective chains for events vs imperfective background; the vivid "historic present".

### B2 (u31–u40)
**u31 · opinions and debate – cafe**
- `uk_opinion_phrases` – "In my opinion: giving and challenging opinions". На мою думку, як на мене, по-моєму, я вважаю / гадаю, що…; погоджуватися з + instr, заперечувати; «Я так не думаю», «Не можу з тобою погодитися».
- `uk_concession` – "Although, despite: concession". Хоча / хоч, незважаючи на + acc / на те, що…, попри + acc, проте, однак, зате, все ж таки; comma rules.

**u32 · society and change – school**
- `uk_verbal_adverbs_impf` – "Living in a city…: imperfective verbal adverbs". -учи / -ючи / -ачи / -ячи from the present stem (живучи, працюючи, сидячи, будучи); same subject as the main verb; written and careful speech.
- `uk_verbal_adverbs_pf` – "Having moved to the city…: perfective verbal adverbs". -вши / -ши (переїхавши, закінчивши, прийшовши, вирісши); action completed before the main one; -сь after -ши (повернувшись).

**u33 · science and technology – museum**
- `uk_passive_voice` – "It was invented: passive in Ukrainian". Preferred: -но/-то (Винахід зроблено у 1890-х), active with indefinite subject (Тут перевіряють дані), participle + бути (був створений); the norm avoids -ся passives with an agent («статтю пишеться» is wrong, «стаття пишеться автором» is clumsy).
- `uk_unreal_conditional` – "If machines could think: unreal conditions". Якби + past, (то) + past + би; one form for present and past unreal (Якби я знав = if I knew / if I had known), context decides; якби не… (if it weren't for).

**u34 · money, economy, consumption – shop**
- `uk_numeral_cases` – "With five hundred hryvnias: numerals in all cases". Declining cardinals in phrases (до двохсот гривень, з п'ятьма, понад тисячу, близько трьохсот); collective двоє/троє for people and pluralia tantum (двоє дітей, троє дверей); оба/обидва/обидві.
- `uk_fractions_percent` – "3.5 per cent, one and a half: fractions and percentages". Півтора / півтори + gen sg, третина, чверть, половина; decimals take genitive singular (три цілих п'ять десятих відсотка); відсоток / відсотки / відсотків by number; зріс на 5 % vs до 5 %.

**u35 · law, rules, rights – post**
- `uk_obligation_formal` – "Must, is obliged, is forbidden: rules in formal style". Зобов'язаний, повинен, мусить, має + infinitive (ви маєте заповнити), заборонено / дозволено + infinitive, слід, не дозволяється; formal imperative «Прохання не палити».
- `uk_active_participles` – "The law in force, not «діючий»: avoiding active participles". Ukrainian norm avoids present active participles (-учий, -ючий): use який + verb or a true adjective (чинний закон, працівник, що працює; наступний not «слідуючий», присутній); the few accepted ones (палаючий, квітучий).

**u36 · arts and literature – museum**
- `uk_as_if` – "As if in a dream: ніби, наче, немов". Ніби, наче, неначе, немов, мов, як + clause or noun; наче + past (як наче б) for unreal comparison; комa rules; style of literary description.
- `uk_short_adjectives` – "Full, guilty, ready: short adjective forms". Повен (повна, повне), винен, рад, згоден, певен, ладен, жив as predicates (Я згоден, Він винен); poetic short and uncontracted forms (зелен, ясная, зеленеє) recognised in folk songs and poetry.

**u37 · history and memory – museum**
- `uk_years_centuries` – "In the year 1648, in the 18th century: years and dates". Ordinals in years: у тисяча шістсот сорок восьмому році, з 1917-го по 1921 рік, у XVIII столітті (Roman numerals), на початку / наприкінці століття, до нашої ери; reading years aloud.
- `uk_pluperfect_bulo` – "Had already left: the pluperfect and «було»". Literary давноминулий час (був пішов, прийшла була) for an earlier past, a result undone; «хотів було…» (was about to, but); recognition in historical texts; everyday speech uses вже + past instead.

**u38 · work: meetings, emails, negotiation – hotel**
- `uk_formal_letters` – "Dear Ms Olena: formal letters and emails". Шановний пане Іване / Шановна пані Олено (vocative after Шановний), capital Ви, прошу / просимо + infinitive, надсилаю у вкладенні, з повагою; date and signature formulas.
- `uk_polite_softening` – "Could you possibly…: softening requests". Чи не могли б Ви…, Будьте ласкаві…, Чи можна було б…, Буду вдячний / вдячна, якщо…, Дозвольте…, хотілося б (impersonal -ся + би).

**u39 · global issues, climate, migration – station**
- `uk_quantity_agreement` – "Most people think…: agreement with quantities". Більшість, багато, кілька, частина, п'ятеро + verb: singular neuter in past (прийшло п'ятеро людей), singular after більшість (більшість вважає), plural possible with людей when focus is on each (кілька людей прийшли); числівник + verb.
- `uk_formal_prepositions` – "Due to, regarding, in order to: formal prepositions". У зв'язку з, внаслідок, з огляду на, щодо (not «по відношенню до»), стосовно, з метою, задля, завдяки, всупереч; correct cases after each.

**u40 · mind and wellbeing – pharmacy**
- `uk_becoming_verbs` – "To become calmer: verbs of change and state". Ставати / стати + instr (став спокійнішим), робитися, перетворюватися на + acc, почуватися + adv or instr (почуваюся добре / щасливою), здаватися + instr.
- `uk_dative_sia_impersonal` – "I can't sleep: impersonal verbs with -ся". Dative + 3rd sg neuter -ся: мені не спиться, не хочеться, не сидиться, легко дихається, працювалося; feelings without a subject (мені сумно, мені не по собі).

### C1 (u41–u50)
**u41 · idioms and figurative speech – cafe**
- `uk_diminutives` – "Little sun, dear mother: diminutives". -ик, -ок, -чик, -очк-, -ечк-, -оньк-, -еньк-, -ус(ь), -ц(е) (сонечко, хатинка, матуся, рученька, гарнесенький, малесенький); affection vs irony; why Ukrainian uses them far more than English.
- `uk_fixed_comparisons` – "Hungry as a wolf: fixed comparisons and чим… тим". Як + noun similes (голодний як вовк, як дві краплі води, як з гуся вода); чим більше…, тим краще; comparative idioms (ні риба ні м'ясо).

**u42 · register: formal and casual, politeness – hotel**
- `uk_address_registers` – "Pane Ivane or Vania? Names and address forms". Full name + patronymic in vocative (Іване Петровичу, Галино Степанівно), пане/пані + name, short and affectionate forms (Іванко, Оленко, Тарасику), друже!, «перейти на ти»; when each is right.
- `uk_colloquial_particles` – "Well, after all, really? spoken particles". Ж(е), бо (imperative «Іди ж бо!»), хіба, невже, таки, то, ну, от, ось, аж, -но (ходи-но); how they colour tone in casual speech and messages.

**u43 · academic language, arguing a point – school**
- `uk_academic_connectors` – "Firstly, therefore, in particular: academic connectors". По-перше, по-друге, отже, таким чином, відтак, натомість, водночас, зокрема, зважаючи на це, з одного боку… з другого боку; punctuation of introductory words.
- `uk_nominal_style` – "The carrying out of research: nominal style". Verbal nouns -ння/-ття/-ція (дослідження, вивчення, здійснення); «здійснювати аналіз» vs «аналізувати» and when it is too heavy; genitive chains; avoiding «являтися» (use є, бути).

**u44 · politics and public life – post**
- `uk_verb_government` – "Thank whom, vote for what: verb government". Дякувати + dative (дякую вам), голосувати за + acc, керувати + instr, вплинути на + acc, опікуватися + instr, звертатися до + gen, вибачатися перед + instr, сумувати за + instr, брати участь у + loc (not «приймати участь»).
- `uk_verbal_adverb_phrases` – "Having adopted the law…: verbal adverb phrases in public texts". Дієприслівникові звороти at the start and end of sentences, commas, the rule of the same subject (the error «Проїжджаючи повз, у мене злетів капелюх»), when to use a clause instead.

**u45 · humour, irony, wordplay – cafe**
- `uk_emphatic_exclamations` – "What a joke! Emphatic exclamations". Який(а) ж…!, Ото…!, Оце так!, Ну й…!, От тобі й…!, Що за…!, ще й, аж ніяк; same forms sincere or ironic by tone; ironic «Ну ти й молодець».
- `uk_augmentatives` – "Huge, tiny, nasty: augmentative and pejorative suffixes". -ище/-исько (вовчище, ручище), -юга/-яка (здоровань, ледацюга), -еньк- for irony, -ко in teasing names; humorous diminutive misuse.

**u46 · philosophy and values – museum**
- `uk_abstract_nouns` – "Freedom, kindness, responsibility: abstract nouns". Suffixes -ість (відповідальність, людяність), -ство/-цтво (людство, братерство), -ання/-іння, -ота (доброта), -изм; gender (-ість f); genitive -і.
- `uk_whatever_whoever` – "Whatever happens: generalising clauses". Хто б не…, що б не…, де б не…, хоч би що / хоч би як, будь-який, кожен, всякий (Що б не сталося, ми будемо разом); би + past in a concessive sense.

**u47 · journalism and persuasion – museum**
- `uk_hearsay_particles` – "Allegedly, they say: distancing from a claim". Нібито, начебто, буцімто, мовляв, кажуть, за словами + gen, за даними + gen, як повідомляє…; neutral vs sceptical; how media frame unconfirmed facts.
- `uk_focus_word_order` – "It was the mayor who…: word order and focus". Free order with new information at the end (theme–rheme); focus particles саме, лише / лише тільки, навіть, якраз, же; placing the stressed element first in headlines; comparison with English cleft sentences.

**u48 · business and negotiation – hotel**
- `uk_participle_phrases` – "The contract signed by both parties: participle phrases". Дієприкметниковий зворот after the noun with commas (договір, підписаний сторонами,) vs before it without; passive participles in contracts and offers; past active participles in -лий (змарнілий, почорнілий) as adjectives.
- `uk_modal_bulo_b` – "It would be good to…: modal phrases with було б". Було б добре / доцільно / варто…, не завадило б, слід було б, хотілося б, мали б (should have); hedging and proposing in negotiation.

**u49 · psychology and human behaviour – pharmacy**
- `uk_aspect_nuances` – "Did you open the window? Fine points of aspect". Imperfective for an action whose result is undone (Хтось відчиняв вікно), for general fact (Ти читав цю книжку?), in polite invitations (Сідайте!), after не треба / не варто; perfective for possibility (не відчиню = can't open).
- `uk_aktionsart_prefixes` – "To sleep enough, to eat too much: prefixes of manner". На-…-ся (наїстися, нагулятися), ви-…-ся (виспатися), роз-…-ся (розплакатися), за- (заспівати – start), по- (посидіти – a while), пере- (перепитати, перевтомитися), до-…-ся (догратися); their emotional and psychological meanings.

**u50 · the language itself: dialects, slang, history – market**
- `uk_russianisms_norm` – "Not «приймати участь»: calques and the standard". Typical calques and their standard forms: брати участь, протягом (not «на протязі»), наступний (not «слідуючий»), вибачте (not «вибачаюсь»), українською (not «по-українськи»), о котрій (not «в котрому часу»), бути (not «являтися»); surzhyk as a social phenomenon, described respectfully.
- `uk_regional_variation` – "Fainyi, shcho, shcho: regional speech and spelling choices". Western (файний, кава / горнятко, ґазда, -ме future), central and eastern features; «шо» for «що» in speech; vocative as a living case; 2019 spelling variants (проєкт; ирій / ірій; Гельсінкі); youth slang (крінж, ізі – recognition only).

---

## 3. Pitfalls to explain in grammar notes

For English speakers:
- No articles and no "to be" in the present: «Я студентка», not «Я є студентка». «є» means "there is / exists", not "am/is/are".
- Cases change the end of words: the same noun has up to seven forms (кава, кави, каві, каву, кавою, на каві, каво!). The vocative is
  really used when calling someone: «Олено!», never «Олена!» in careful speech.
- Aspect, not tense, says whether an action was completed: «читав» (was reading / used to read / have read before) vs «прочитав» (finished reading).
  A perfective verb in the present form means future: «прочитаю» = I'll read.
- Double negation is required: «Я нічого не знаю» (lit. I nothing not know); «Ніхто не прийшов».
- "Since / for" with ongoing actions uses the present: «Я живу тут три роки» = I have been living here for three years.
- Reported speech keeps the original tense: «Вона сказала, що втомилася» / «що працює» (she said she was working).
- Свій vs його: «Він взяв свою книжку» (his own) vs «його книжку» (another man's).
- The Ukrainian letters г (h), ґ (g), и (like i in "bit"), і (ee), ї (yi), є (ye), щ (shch); и and і are different sounds and letters.

For Russian speakers:
- False friends: неділя = воскресенье (not неделя; неделя = тиждень), час = время, година = час, луна = эхо, питати = спрашивать,
  родина = семья, рахунок = счёт, лист = письмо (and лист дерева), уважний = внимательный, виставка = выставка (not «вистава» = спектакль),
  магазин is fine but «крамниця» exists, «запам'ятати» ≠ «запомнить»? (= same), «злий» = злой/сердитый, «гарний» = красивый.
- Different genders: собака (m), біль (m), степ (m), посуд (m), насінина; «у мене болить голова» but «болять зуби».
- Different government: «дякую вам» (dative), «сумувати за тобою», «вибачте мені», «звертатися до…», «хворіти на грип»,
  «брати участь», «о котрій годині?», «українською (мовою)» – not «по-українськи».
- Dative of masculine nouns in -ові/-еві (батькові, лікареві) and vocative: Russian speakers tend to skip both.
- Future: two imperfective futures (буду читати = читатиму); the synthetic one has no Russian equivalent.
- Present 3rd person singular of 1st conjugation has no -ть: «він знає, читає», but «говорить», «робить» (2nd conjugation).
- Infinitive in -ти (читати), not -ть; reflexive -ся / -сь after a vowel.
- Active participles in -учий/-ючий are avoided: «чинний закон», «який працює», «наступний», «завідувач» – not «діючий», «слідуючий», «завідуючий».
- Spelling: и ≠ russian и; Ukrainian и is close to Russian ы, і to Russian и; є/ї/апостроф; no ы, э, ё, ъ.
- Do not translate word by word from Russian: «приймати участь», «на протязі», «вибачаюсь», «являтися» are typical non-standard calques.
- Euphony: у/в, і/й, з/із/зі alternate by sound; Russian has no such rule.

---

## 4. Checklist for chapter writers

1. Read `docs/COURSE_FORMAT.md`, this plan, `es/uN.json` and the `uN` entry of `sections.json`.
2. File `app/src/main/assets/course/uk/uN.json`, one unit object with the keys in the Spanish order:
   `id, level, place, title, words, grammar, sentences, dialog, reading, sections`. Level and place as in the Spanish chapter.
3. Sizes (count them with python):
   - words: Spanish count ±10%; sentences: Spanish count ±10%.
   - dialog lines: exactly as many as Spanish; questions: as many as Spanish (2–3).
   - reading lines: exactly as many as Spanish (`"who": "text"`, `t` per base as a string); reading has its own `title`.
   - grammar: exactly the two topics from section 2, ids and order as given; 3+ examples, 6–7 drills each (exactly one `___`, 3–4 unique options, answer among them).
4. `sections`: the same keys as `sections.json` for this chapter (`uNs1`…); every word id in exactly one section, on that section's topic;
   each grammar id in the section where it fits (others `[]`).
5. Ids: `[a-z0-9_]`, from the romanization (section 1.5), unique across the whole course; never list a core word owned by another chapter (1.12).
6. `r` on every word, sentence, dialog line and reading line, by the KMU 2010 system with word-start rules; `tok` is `[]`; `k` is `""`.
7. `w` forms (1.3), `g` values (1.4), feminitive pairs, verbs as infinitives (aspect pairs from u14).
8. Sentences: A1 3–9 words, A2 5–10, B1 6–14, B2 8–18, C1 8–22; only this and earlier chapters' grammar; at most one unlisted new word.
   Euphony у/в, і/й, з/із/зі applied; vocative in every direct address; ти/ви as in 1.6.
9. Translations: natural `en`; native `ru` with «–», never «—»; 1–3 variants in sentences; `alt` for real Ukrainian variants.
10. Names and places from 1.8; no brands, no real famous people; Ukrainian everyday settings.
11. The dialog is the pet (`pet`) and one local (`local`) in a small scene at the chapter's place; the reading is a different little story.
12. Run `python tools/check_course.py uk --unit uN` and fix every error (incl. "duplicate id" and the em-dash warning).
