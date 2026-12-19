# Swedish course plan (`sv`)

The teaching plan for the Swedish course, `app/src/main/assets/course/sv/`. Every chapter writer reads this file,
`docs/COURSE_FORMAT.md` and the Spanish chapter with the same number (`es/uN.json`). The Spanish chapter gives the
size, the sections and the kind of words and scenes; this file says how the Swedish version differs and which grammar
it teaches. Where this file and the Spanish chapter disagree, this file wins.

Head (`course.json`, already written): `"lang": "sv"`, `"tts": "sv-SE"`, `"spaces": true`, `"bases": ["en", "ru"]`.

---

## 1. Conventions

### 1.1 Script and spelling
- Standard Swedish (rikssvenska) as written in Sweden, spelled by the current SAOL (Svenska Akademiens ordlista).
- Latin script with å ä ö (é only in a few loanwords: idé, armé, kafé). Never replace å ä ö in `w` or `s`.
- `"r": ""`, `"k": ""`, `"tok": []` everywhere. Swedish needs no romanization.
- Lowercase: weekdays (måndag), months (maj), languages (svenska), nationalities and their adjectives (svensk, rysk), holidays in running text (jul, midsommar, påsk). Capitals: names, towns, countries (Sverige, Ryssland, England), the first word of a sentence.
- Standard written forms by default: mig, dig, sig, de/dem, någon, något, några, sedan, säga – sa (past), lägga – la (past).
  Use **sa** and **la** (not sade, lade) in dialogs and A1–B2 texts; sade/lade may appear in C1 formal texts (u43, u44, u47).
  Use **ska** (not skall) everywhere except u35 (quoted old law text) and u50 (old forms).
- Spoken forms (nån, nåt, sen, mej, dej, dom, va, ba) only in u42, u45 and u50 where they are the topic, and in the C1 casual
  dialogs when the scene calls for it. They may also go into `alt` of a sentence (a learner who types "sen" for "sedan" is right).
- Compounds are written as one word (ett bankkonto, en busshållplats, en tågbiljett). Splitting them (särskrivning) is a mistake.
- Numbers: decimal comma (2,50), space for thousands (1 500, 10 000). Prices in kronor: "35 kronor", "35 kr", "en krona".
  Scale Spanish euro prices to real Swedish prices (a coffee 35 kr, a cinnamon bun 30 kr, a train ticket 250 kr, a hotel night 1 200 kr).
- Time: in speech with words (klockan halv tre, kvart över åtta); written times "kl. 14.30" (a point, not a colon); timetables may show 14:30.
- Dates: "den 5 maj", "fredagen den 13 juni"; years as digits.

### 1.2 What goes into `w`
| kind | `w` | `g` | id | note |
|---|---|---|---|---|
| noun (common gender) | `en bil` | `c` | `en_bil` | the indefinite article shows the gender |
| noun (neuter) | `ett hus` | `n` | `ett_hus` | |
| mass noun | `ett kaffe`, `en mjölk`, `ett vatten` | `n`/`c` | `ett_kaffe` | the article is a gender label, as in German "die Milch" |
| plural-only noun | `föräldrar`, `pengar`, `glasögon` | `pl` | `foraldrar` | no article |
| proper noun, country | `Sverige`, `Stockholm` | `""` | `sverige` | |
| verb | `prata`, `äta`, `skriva` | `""` | `prata` | infinitive **without att** |
| reflexive verb | `känna sig`, `lägga sig` | `""` | `kanna_sig` | |
| particle verb | `tycka om`, `ställa in`, `hälsa på` | `""` | `tycka_om` | the stressed particle is part of the word |
| s-verb | `hoppas`, `träffas`, `minnas` | `""` | `hoppas` | |
| adjective | `stor`, `röd`, `liten` | `""` | `stor` | base (en-) form only; no "stor, stort, stora" |
| phrase | `god morgon`, `hur mår du?`, `tack så mycket` | `""` | `hur_mar_du` | lowercase unless a name; keep "?" |
| idiom (B2–C1) | `ta tjuren vid hornen` | `""` | `ta_tjuren_vid_hornen` | whole phrase |

- **`g` values for Swedish:** `"c"` = common gender (en-word, *utrum*), `"n"` = neuter (ett-word), `"pl"` = plural-only noun,
  `""` for everything that is not a noun. Swedish has no masculine/feminine for nouns, so `m` and `f` are never used.
- **Dictionary form of a verb** = the infinitive without "att" (prata, läsa, bo, gå, vara, ha). Never the present (pratar) or "att prata".
  `t` for verbs starts with "to": `{"en": ["to talk", "to speak"], "ru": ["разговаривать", "говорить"]}`.
- **Gender pairs.** Most Swedish person nouns serve both sexes: en lärare, en läkare, en granne, en vän, en kollega. Write one form.
  Where Swedish has two separate words, they are two words: en pojkvän / en flickvän, en kung / en drottning, en son / en dotter.
  Nationality nouns: use the adjective as the word ("svensk", "rysk") and the language as its own word ("svenska" with t "Swedish (language)").
  Do not use old feminine forms (lärarinna, sjuksköterska is fine as it is the normal word for nurse).
- Translations of nouns carry no article: `en bil` → "car", «машина».
- Numbers: `ett` (one, counting and neuter), `en` (one, common gender / the article "a"). Ids `en`, `ett` are reserved for these two words (u1/u4).

### 1.3 Word ids
- `[a-z0-9_]`, made from `w` by a fixed rule so that the same Swedish word always gets the same id:
  lowercase; å → a, ä → a, ö → o, é → e; spaces and hyphens → `_`; drop "?", "!", ",", "…", apostrophes.
- **Nouns keep their article** in the id (as the German course does: `die_familie`). Plural-only nouns and names have none.
- If two different words give the same id, the later one gets a part-of-speech suffix: `_v` verb, `_adj`, `_adv`, `_prep`, `_conj`, `_n` noun.
  E.g. `fa` = få (to get), `fa_adj` = få (few); `for` = för (for, too), `for_conj` = för (because).
- Examples: `en_bil` (en bil) · `ett_agg` (ett ägg) · `en_kanelbulle` (en kanelbulle) ·
  `foraldrar` (föräldrar) · `tycka_om` (tycka om) · `kanna_sig` (känna sig) · `hur_mar_du` (hur mår du?) · `goteborg` (Göteborg) ·
  `ha_ont_i` (ha ont i) · `oppna` (öppna) · `ta_tjuren_vid_hornen`.
- Grammar ids start with `sv_` and are exactly the ones in section 2 below.

### 1.4 Form of address
- **du** everywhere: friends, family, shop assistants, waiters, receptionists, doctors, officials, a job interview. Since the
  1970s Swedes say du to almost everyone; polite **ni** to one person sounds distant or old-fashioned.
- **ni** = "you" to more than one person (from u1). Polite singular ni, titles and pronoun-avoidance ("Vad önskas?",
  "Får det vara något mer?") are taught only in u42 and may appear in C1 formal scenes (a very old customer, a formal letter).
- Spanish *usted* lines become *du* lines. The **translations** still follow the situation: a waiter to a guest is «вы» in Russian,
  two friends are «ты». Never translate Swedish du with «ты» just because it is du.
- Where the Spanish chapter teaches tú/usted contrasts (es u1 ser, u15 imperativo usted), the Swedish chapter teaches its own topic from section 2.

### 1.5 Punctuation and quotes
- No ¿ ¡. Questions end in "?", exclamations in "!".
- Quotation marks: Swedish closing-style quotes on both sides: **”Hej!”** (U+201D twice). In reading lines:
  `Mannen: ”Ursäkta, är du Karin?”`. Russian translations keep «…», English "…".
- No comma before "att" and "som"; a comma after a fronted subordinate clause is optional, write it when the clause is long:
  "När jag kom hem, var det mörkt." / "Om du vill kan vi gå." Both are fine; keep one style inside a chapter (write the comma).
- Dash in Swedish text: en dash "–" with spaces. Ellipsis "…" (one character) or "...", as in the Spanish chapter.
- Apostrophe: never in the genitive (Annas bok, Sveriges). Abbreviations with points: kl., t.ex., bl.a., ca.

### 1.6 People and places
Use these names (Russian spelling given, use it in `ru`). Surnames only when needed: Andersson (Андерссон), Johansson (Юханссон),
Karlsson (Карлссон), Nilsson (Нильссон), Eriksson (Эрикссон), Larsson (Ларссон), Lindqvist (Линдквист), Berg (Берг), Holm (Хольм), Ström (Стрём).
Never combine a first name and a surname into a famous real person (no Björn Borg, Astrid Lindgren, Greta …), no royals by name.

| female | ru | female | ru | male | ru | male | ru |
|---|---|---|---|---|---|---|---|
| Anna | Анна | Maja | Майя | Erik | Эрик | Axel | Аксель |
| Maria | Мария | Ebba | Эбба | Lars | Ларс | Viktor | Виктор |
| Karin | Карин | Klara | Клара | Anders | Андерс | Magnus | Магнус |
| Sara | Сара | Lena | Лена | Johan | Юхан | Per | Пер |
| Emma | Эмма | Frida | Фрида | Karl | Карл | Björn | Бьёрн |
| Elsa | Эльса | Ida | Ида | Nils | Нильс | Lukas | Лукас |
| Linnea | Линнея | Sofia | София | Olle | Улле | Hugo | Хуго |
| Ingrid | Ингрид | Johanna | Юханна | Gustav | Густав | Mattias | Маттиас |
| Astrid | Астрид | Kerstin | Черстин | Oskar | Оскар | Fredrik | Фредрик |
| Wilma | Вильма | Agnes | Агнес | Sven | Свен | Emil | Эмиль |

Towns and places: Stockholm (Стокгольм), Göteborg (Гётеборг), Malmö (Мальмё), Uppsala (Уппсала), Lund (Лунд),
Västerås (Вестерос), Örebro (Эребру), Linköping (Линчёпинг), Umeå (Умео), Luleå (Лулео), Kiruna (Кируна), Visby (Висбю),
Karlstad (Карлстад), Jönköping (Йёнчёпинг), Falun (Фалун), Östersund (Эстерсунд), Sundsvall (Сундсвалль), Gävle (Евле),
Helsingborg (Хельсингборг), Ystad (Истад). Regions and parts of town: Gotland (Готланд), Skåne (Сконе), Dalarna (Даларна),
Norrland (Норрланд), Lappland (Лапландия), Gamla stan (Гамла Стан, Старый город), Södermalm (Сёдермальм).
Foreign towns from the Spanish chapter may stay (Madrid, Moscow) when the story needs a trip abroad.

### 1.7 Swedish life instead of Spanish life
Replace Spanish food, festivals and habits with Swedish ones of the same weight: fika, en kanelbulle, en kardemummabulle,
ett knäckebröd, en smörgås, köttbullar, sill, en prinsesstårta, en semla, filmjölk, ost (hyvelost), lingonsylt, kräftor,
falukorv, ärtsoppa med pannkakor (Thursday). Festivals: midsommar, lucia (13 December), jul, julafton, påsk, valborg,
kräftskiva, nationaldagen (6 June), fettisdagen. Nature: skogen, fjällen, skärgården, allemansrätten, a summer house (en sommarstuga),
lagom, the dark winter and light summer. Kronor instead of euros, the personnummer at the doctor's, queue tickets (en kölapp).
No brand names: no chain stores, car makes, furniture stores, streaming services, the state alcohol shop by name
(say "en butik", "affären"). No real famous living people; no real politicians or parties by name (u44: invented parties
"Framtidspartiet" style are fine, or just "ett parti").

### 1.8 What the Spanish reference has and Swedish does not – and what Swedish adds
| Spanish | Swedish |
|---|---|
| el/la, un/una, gender m/f | en/ett (common/neuter), and the definite article is a **suffix**: bilen, huset, bilarna, husen |
| adjective agreement m/f/sg/pl | adjective -t for ett-words, -a for plural and definite: en röd bil, ett rött hus, röda bilar, den röda bilen |
| ser / estar | one verb **vara** (är, var, varit); location of things with **ligga / stå / sitta / finnas**; health with **må** (Hur mår du?) |
| hay | **det finns** |
| conjugation by person | one form for all persons: jag/du/hon/vi/de **talar** |
| tú / usted / vosotros / ustedes | du / du / ni / ni |
| gustar | tycka om, gilla, älska; opinion: tycka / tro / tänka |
| tener que, hay que | måste, behöver, man måste |
| ir a + inf | ska + inf, kommer att + inf |
| subjunctive | none: indicative in att-clauses (Jag hoppas att du kommer), **skulle**, **vore**, a few fossils (leve, må) at C1 |
| pretérito / imperfecto | preteritum vs perfekt (har gjort); habitual "used to" = brukade |
| estar + gerundio | plain present; håller på att + inf; sitter/står/ligger och + verb |
| se (reflexive), se impersonal | sig; **man** and the **s-passive** (det sägs, säljs) |
| por / para | för, för att, genom, på grund av, åt – taught as Swedish needs them |
| double negation (no … nada) | ingen / inte någon (one negation only) |
| leísmo, voseo (u50) | de/dem/dom, spoken forms, old forms |

Swedish-specific topics the chapters add (all in section 2): verb-second word order (V2) and inversion; BIFF – "inte" before the
verb in subordinate clauses; definite suffix and double definiteness (den stora bilen); position verbs (ligga, stå, sitta);
gå vs åka; location vs direction (hemma/hem, där/dit); stressed particle verbs (ställa in, tycka om); s-verbs
(träffas, hoppas, minnas); reflexive possessive sin vs hans; compound nouns; modal particles (ju, väl, nog, visst);
"ska ha + supine" for hearsay; supine without ha in writing. Pronunciation (pitch accent, sj- and tj-sounds, soft k/g, long and
short vowels) is not a grammar topic; mention it in one sentence of a note when it helps (e.g. u1: "kj-sound in 'Kerstin'",
u50: accent 1 and 2, "anden").

---

## 2. Grammar plan (u1–u50)

Every chapter has exactly the two topics below (each: a 2–5 sentence note in en and ru, an optional table, 3+ examples,
6–7 drills). Put each grammar id into the `grammar` list of the section whose words it fits best (usually the section where
the Spanish chapter puts its own topic). Do not teach in a note what a later chapter teaches as its topic; a short mention is fine.

### A1 (u1–u10)
- **u1** · greetings, names, polite words · cafe
  - `sv_pronouns_vara` – "I am, you are: pronouns and vara" – subject pronouns jag, du, han, hon, den, det, vi, ni, de; **är** for every person; Jag heter … / Jag är … for names.
  - `sv_yes_no_questions` – "Questions: the verb comes first" – yes/no questions by putting the verb first (Är du Erik? Heter du Sara?), answers ja/nej (jo after a negative question); question words vad, vem, var, varifrån, hur + verb + subject.
- **u2** · people and family, "this is…" · home
  - `sv_en_ett` – "En or ett: the two genders" – common and neuter gender, the indefinite article, why the article is learnt with the noun; Det här är … / Det är … for introducing (det does not change); no article with professions after är (Hon är lärare).
  - `sv_possessives_genitive` – "My, your, Anna's: possessives" – min/mitt/mina, din/ditt/dina, hans, hennes, vår/vårt/våra, er/ert/era, deras; genitive -s without apostrophe (Annas bror); the noun after a possessive stays without the definite ending.
- **u3** · food and drink, ordering · bakery
  - `sv_present_tense` – "Present tense: one form for everyone" – infinitive vs present: äta → äter, dricka → dricker, ta → tar, köpa → köper; the same form for all persons; Jag vill ha … / Jag tar … for ordering.
  - `sv_negation_inte` – "Not: inte after the verb" – inte straight after the verb in a main clause (Jag dricker inte kaffe), after the modal (Jag vill inte ha socker), "Nej tack"; answering with jo to "Vill du inte …?".
- **u4** · numbers 1–20, prices, buying · market
  - `sv_plural_indefinite` – "Apples and bananas: plural nouns" – the five plural groups: -or (en gurka – gurkor), -ar (en bil – bilar), -er (en banan – bananer), -n (ett äpple – äpplen), no ending (ett ägg – ägg, en lärare – lärare).
  - `sv_numbers_prices` – "Numbers, prices, how much" – 0–20, en/ett as "one", Vad kostar …? Det kostar … kronor (en krona, två kronor), hur mycket (mass) vs hur många (count), ett kilo, ett hekto, styck.
- **u5** · in town, where is…, places · post
  - `sv_det_finns` – "There is: det finns" – Det finns + indefinite noun; Finns det en bank här? vs Var ligger banken? (known thing = definite and "var ligger").
  - `sv_prepositions_place` – "In, on, at: i, på, vid" – i vs på with places (i Stockholm, i parken, på posten, på torget, på en gata), vid, bredvid, framför, bakom, mellan, mitt emot, nära, långt från.
- **u6** · travel and transport, tickets · station
  - `sv_definite_singular` – "The train, the ticket: the definite ending" – -en/-n for en-words, -et/-t for ett-words (bussen, biljetten, tåget, kaffet); used for things already known or unique.
  - `sv_ga_aka` – "Walk or ride: gå, åka, köra" – gå = go on foot (but a train or bus also "går" = leaves/runs), åka = travel in a vehicle (åka tåg, åka buss, ta bussen), köra = drive, flyga, cykla.
- **u7** · days, time, daily routine · school
  - `sv_telling_time` – "What time is it? Klockan är …" – hel, kvart över/i, fem över/i, **halv tre = 2:30**, fem i/över halv; på måndag, på måndagar, i dag, på morgonen, i kväll.
  - `sv_v2_word_order` – "The verb is always second" – V2: the finite verb is the second element; a fronted time word pushes the subject after the verb (I dag jobbar jag); alltid, ofta, ibland, aldrig go after the verb (Jag dricker alltid te).
- **u8** · likes, hobbies, free time · park
  - `sv_tycka_om_gilla` – "I like it: tycka om, gilla, älska" – tycka om / gilla / älska / hata + noun or + att + infinitive (Jag tycker om att simma); the particle "om" is stressed and stays with the verb.
  - `sv_tycka_tro_tanka` – "Think: tycka, tro or tänka?" – tycka = opinion or taste (Jag tycker att filmen är bra), tro = believe, guess, tänka = think about, plan; Varför? – För att … as a short answer.
- **u9** · clothes, colours, weather · shop
  - `sv_adjective_agreement` – "A red coat, a red shirt: adjective endings" – en röd jacka, ett rött linne, röda byxor; the same endings after är (Jackan är röd, Huset är rött, Byxorna är röda); -dt/-tt words (rött, vitt), liten – litet – små.
  - `sv_det_weather` – "It's raining: the empty det" – Swedish needs a subject: det regnar, det snöar, det blåser, det är kallt (neuter form after det är), Hur är vädret?
- **u10** · at the hotel, requests, help · hotel
  - `sv_modal_verbs` – "Can I…? Modal verbs" – kan, vill, måste, ska, får + infinitive without att; Kan jag få …? Får jag …? as polite requests; Kan du hjälpa mig?
  - `sv_position_verbs` – "It lies, it stands: position verbs" – where things are: ligger (lying flat; also towns and buildings), står (upright: a lamp, a bottle, a bed), sitter (fixed on something: a lock on the door), hänger (a picture, a towel); with på, under, i, bredvid.

### A2 (u11–u20)
- **u11** · shopping and clothes · shop
  - `sv_demonstratives` – "This one or that one: den här, den där" – den här / det här / de här, den där … + **definite** noun (den här tröjan, de där skorna); vilken/vilket/vilka (which?).
  - `sv_object_pronouns` – "Me, him, them: object pronouns" – mig, dig, honom, henne, den, det, oss, er, dem (said mej, dej, dom); after the verb (Jag tar den); with prepositions (till mig, med henne).
- **u12** · cooking and recipes · market
  - `sv_imperative` – "Cut the onion! The imperative" – the imperative is the stem: hacka! koka! skär! (skära), stek! (steka), tvätta!; negative with inte after it (Glöm inte saltet!); softened: Var snäll och …
  - `sv_definite_plural` – "The carrots, the eggs: definite plural" – -orna, -arna, -erna, -na, -en: morötterna, potatisarna, tomaterna, äpplena, äggen, by the five plural groups.
- **u13** · body and health, at the doctor · pharmacy
  - `sv_reflexive_verbs` – "Reflexive verbs: känna sig, lägga sig" – mig, dig, sig, oss, er, sig with känna sig, vila sig, lägga sig, skada sig, tvätta sig, sätta sig.
  - `sv_ont_i_body` – "It hurts: ha ont i …" – Jag har ont i huvudet / magen / halsen; body parts take the definite form, not a possessive (Jag bröt armen, Tvätta händerna!).
- **u14** · holidays and travel plans · station
  - `sv_perfect_tense` – "Have you been to Visby? The perfect" – har + supine for experiences and results (Jag har varit i Visby, Har du packat?); någon gång, aldrig, redan, inte än.
  - `sv_supine_forms` – "Been, gone, packed: the supine" – how to make it: group 1 -at (packat), group 2 -t (rest, köpt), group 3 -tt (bott), strong -it (skrivit, tagit, varit); common irregulars gått, gjort, sagt, haft, fått.
- **u15** · my town, directions, services · post
  - `sv_comparatives` – "Bigger, quieter, better: comparing" – -are än (lugnare än), irregular större, bättre, äldre, mindre, fler, mer; mer + long adjectives; lika … som.
  - `sv_location_direction` – "Hem or hemma: place and direction" – adverbs that differ for "where?" and "where to?": var/vart, här/hit, där/dit, hemma/hem, inne/in, ute/ut, uppe/upp, nere/ner.
- **u16** · last weekend, telling what happened · home
  - `sv_past_weak` – "We cleaned, we cooked: the past of regular verbs" – preteritum of groups 1–3: -ade (städade), -de/-te (läste, köpte), -dde (bodde); with i går, i lördags, förra veckan.
  - `sv_past_strong` – "Went, saw, ate: strong and irregular past" – gick, var, såg, åt, drack, skrev, tog, kom, sov, fick, gjorde, sa, hade.
- **u17** · jobs and work · school
  - `sv_progressive` – "I'm working: no -ing in Swedish" – the plain present for "now"; håller på att + infinitive; sitter/står/ligger och + present (Hon sitter och skriver); professions without article (Han jobbar som kock).
  - `sv_brukar_brukade` – "Usually and used to: brukar, brukade" – brukar + infinitive (Jag brukar börja kl. 8), brukade (Förr brukade vi …), förr, nu för tiden.
- **u18** · weather and seasons, nature · park
  - `sv_definite_adjectives` – "The big forest: double definiteness" – den/det/de + adjective-a + definite noun (den stora skogen, det kalla vattnet, de höga fjällen); lilla; after possessive/genitive no suffix (min nya jacka).
  - `sv_superlatives` – "The coldest month: superlatives" – -ast/-st (kallast, varmast, störst, bäst, minst); definite: den kallaste månaden; mest + long adjectives.
- **u19** · sport and hobbies · park
  - `sv_time_expressions` – "For a year, a year ago: time phrases" – i två år (duration), för två år sedan (ago), sedan 2019 / sedan i maj (since), om en vecka (in, future), på två timmar (within), varje vecka.
  - `sv_att_infinitive` – "To swim or att simma: infinitive with att" – no att after modals; att after börja, sluta, försöka, gilla, tycka om, glömma; preposition + att + infinitive (bra på att åka skidor).
- **u20** · plans, invitations, the future · hotel
  - `sv_future` – "Will: ska, kommer att, the present" – ska = plan or promise, kommer att = prediction, present + time word (Vi åker i morgon), tänker = intend.
  - `sv_suggestions` – "Shall we? Inviting and answering" – Ska vi + infinitive?, Vill du följa med?, Vi kan väl …?, Hur skulle det vara med …?; answers Ja, gärna! Det låter bra. Tyvärr kan jag inte.

### B1 (u21–u30)
- **u21** · life experiences and memories · home
  - `sv_pluperfect` – "I had already moved: the pluperfect" – hade + supine for the earlier past (När jag kom hade de redan gått), efter att + pluperfect.
  - `sv_past_vs_perfect` – "Did or have done?" – preteritum with a finished time (i går, 2015, när jag var liten), perfekt with no time or a result now (Jag har bott här i tio år); typical errors of en/ru speakers.
- **u22** · feelings and relationships · cafe
  - `sv_s_verbs` – "Meet, hope, remember: verbs in -s" – reciprocal (träffas, ses, kramas, pussas, höras), deponent (hoppas, minnas, trivas, skämmas, låtsas); forms träffas – träffades – har träffats.
  - `sv_sin_hans` – "His own or his: sin or hans" – sin/sitt/sina refer back to the subject of the same clause (Erik ringde sin syster), hans/hennes/deras to someone else; sin never stands in the subject.
- **u23** · studies and learning · school
  - `sv_subordinate_order` – "…because I don't know: word order in subordinate clauses" – after att, om, eftersom, när, som: subject + inte/aldrig/alltid + verb (BIFF: eftersom jag inte förstår); no inversion inside the clause.
  - `sv_advice_borde` – "You should: giving advice" – borde + infinitive, bör (more formal), du skulle kunna …, det är bäst att …, det är viktigt att … (subordinate order).
- **u24** · working life, a job interview · post
  - `sv_conditional_skulle` – "I would like: skulle + infinitive" – skulle + infinitive for "would" (Jag skulle vilja …, Det skulle vara roligt), polite questions (Skulle du kunna …?).
  - `sv_causal_connectors` – "Because, so, therefore" – eftersom / därför att (subordinate order), för (main-clause order), så (result), därför + inversion (Därför söker jag jobbet).
- **u25** · media, news, the internet · museum
  - `sv_reported_speech` – "She says that…: reported statements and questions" – säger att + subordinate order, frågar om (whether), indirect questions with no inversion (Jag undrar vad det kostar), vem som / vad som.
  - `sv_man_s_passive` – "One says, it is shown: man and the s-passive" – impersonal man (Man säger att …), s-passive in the present (Programmet sänds kl. 20, Tidningen läses av många), det sägs att.
- **u26** · environment and the city · park
  - `sv_temporal_clauses` – "When, before, until: time clauses" – när, innan, efter att, medan, tills, så fort som, sedan; när (each time / future) vs då (that one time in the past).
  - `sv_far_inte_maste_inte` – "Mustn't or needn't?" – får inte = not allowed, måste inte / behöver inte = not necessary; rules for the city (Man får inte slänga skräp).
- **u27** · traditions, festivals, culture · market
  - `sv_relative_som` – "Who, which, where: relative clauses" – som (subject som is never dropped, object som often is), där (place), vars (whose); subordinate order inside (som inte firar jul).
  - `sv_participle_adjectives` – "Pickled, boiled, decorated: past participles as adjectives" – -ad/-at/-ade (målade ägg), -d/-t/-da (inlagd sill, kokt potatis), -en/-et/-na (skriven, skrivet, skrivna).
- **u28** · travel problems and complaints · station
  - `sv_particle_verbs` – "Ställa in, gå sönder: particle verbs" – stressed particles change the meaning (ställa in = cancel, komma fram, gå sönder, lämna in, ringa upp, fylla i); object pronoun before the particle (Ring upp mig / Ring mig).
  - `sv_bli_passive` – "Got delayed: bli and vara + participle" – bli + participle for what happens (Tåget blev försenat, Väskan blev stulen), vara + participle for a state (Kontoret är stängt); agreement.
- **u29** · health and lifestyle · pharmacy
  - `sv_om_conditions` – "If you sleep more: real conditions" – om + present, main clause after it inverted (Om du sover mer, mår du bättre), ifall, annars.
  - `sv_ligga_lagga` – "Lie or lay, sit or set: verb pairs" – intransitive vs transitive: ligga/lägga, sitta/sätta, stå/ställa, vakna/väcka; past forms låg/la, satt/satte, stod/ställde.
- **u30** · stories, films and books · museum
  - `sv_reported_past` – "She said she was tired: tense in reported speech" – backshift after sa/frågade (är → var, har → hade, ska → skulle, kan → kunde), time words (dagen efter, då, där).
  - `sv_narrative_order` – "First, then, suddenly: telling a story" – först, sedan, sen, efter det, plötsligt, till slut, medan, då; inversion after a fronted connector (Plötsligt hörde hon …).

### B2 (u31–u40)
- **u31** · opinions and debate · cafe
  - `sv_opinion_verbs` – "In my view: opinion verbs and negation" – anse, mena, tycka, tro, tvivla på, hålla med; enligt mig; negation stays in the main clause (Jag tror inte att det stämmer).
  - `sv_concessive` – "Although, even if: conceding" – även om, fast, trots att + clause, trots + noun, visserligen … men, ändå (inversion: Ändå tycker jag …).
- **u32** · society and change · school
  - `sv_ju_desto` – "The more, the better: ju … desto, allt fler" – ju + comparative … desto + comparative + inversion (Ju äldre man blir, desto mer …), allt fler / allt större = more and more.
  - `sv_present_participle` – "Growing, ageing: the present participle" – -ande/-ende as adjective (en växande stad, en åldrande befolkning), as a noun (en studerande, de boende), komma springande.
- **u33** · science and technology · museum
  - `sv_passive_tenses` – "Was discovered, has been shown: the passive in all tenses" – s-passive in past, perfect and with modals (upptäcktes, har visats, kan användas), bli-passive, agent with av; when to use s and when bli.
  - `sv_unreal_present` – "If we had more data: unreal conditions" – om + preteritum, skulle + infinitive (Om vi hade mer tid, skulle vi …), vore = were (Om jag vore du …).
- **u34** · money, economy, consumption · shop
  - `sv_ingen_inte_nagon` – "No money, not any money: ingen or inte någon" – ingen/inget/inga in simple main clauses (Jag har inga pengar), inte någon/något/några in compound tenses and subordinate clauses (Jag har inte sparat några pengar).
  - `sv_compound_nouns` – "Bank account, interest rate: compound nouns" – written as one word; linking -s- (bostadsrätt, arbetsgivaravgift) or none (ränteavdrag, bankkort), rarely -e-/-a-; gender and plural from the last part (ett konto → ett bankkonto); särskrivning changes meaning.
- **u35** · law, rules, rights · post
  - `sv_rules_obligation` – "Shall, may, has the right to: rules and rights" – ska (skall in old laws), får, bör, måste, är skyldig att, har rätt att, det är förbjudet / tillåtet att.
  - `sv_conditions_formal` – "Provided that, unless: formal conditions" – förutsatt att, under förutsättning att, såvida inte, om inte, i fall att, med undantag av.
- **u36** · arts and literature · museum
  - `sv_som_om` – "As if: som om + past" – som om + preteritum/vore for an unreal comparison (Han målar som om han vore blind), det verkar som om, det ser ut som om.
  - `sv_perfect_conditional` – "Would have: skulle ha + supine" – skulle ha + supine (Jag skulle ha velat se pjäsen), the short form hade + supine as "would have".
- **u37** · history and memory · museum
  - `sv_unreal_past` – "If it had not happened: unreal past conditions" – Om … hade + supine, (så) hade / skulle … ha + supine (Om kriget inte hade börjat, hade staden sett annorlunda ut).
  - `sv_ha_omission` – "Written style: the supine without ha" – har/hade dropped in subordinate clauses (Det brev som hon skrivit …, efter att de anlänt), typical of history and news texts.
- **u38** · work: meetings, emails, negotiation · hotel
  - `sv_polite_requests` – "Could you possibly…: polite requests" – Skulle du kunna …, Jag undrar om …, Vore det möjligt att …, Jag vore tacksam om …; email openings and closings (Hej Anna!, Med vänlig hälsning, Tack på förhand).
  - `sv_reported_requests` – "She asked us to: reported commands" – be någon (att) + infinitive, säga åt någon att, uppmana, föreslå att + clause, påminna om att.
- **u39** · global issues, climate, migration · station
  - `sv_purpose_result` – "In order to, so that: purpose and result" – för att + infinitive, för att inte, så att + clause (subordinate order), så … att (så stort att …).
  - `sv_cause_prepositions` – "Because of, thanks to, due to" – på grund av, tack vare, till följd av, med anledning av + noun; vilket leder till; turning an eftersom-clause into a noun phrase.
- **u40** · mind and wellbeing · pharmacy
  - `sv_change_verbs` – "Become, get used to: verbs of change" – bli + adjective/noun, börja/sluta + infinitive, vänja sig vid, förändras vs förändra, utvecklas, komma att.
  - `sv_modal_perfect` – "Must have, should have: modal + ha + supine" – måste ha, kan ha, borde ha + supine (Hon måste ha glömt det, Jag borde ha sagt nej), skulle ha kunnat.

### C1 (u41–u50)
- **u41** · idioms and figurative speech · cafe
  - `sv_figurative_particles` – "Literal and figurative particle verbs" – the same verb with a stressed particle literally and figuratively (gå under, slå igenom, ta upp, komma över, falla bort); stressed particle vs unstressed preposition (hälsa på någon vs hälsa på).
  - `sv_similes` – "Quiet as a mouse: similes" – lika … som, som en …, fixed similes (tyst som en mus, arg som ett bi, hal som en ål, pigg som en mört, frisk som en nötkärna).
- **u42** · register: formal and casual, politeness · hotel
  - `sv_forms_of_address` – "Du, ni or no pronoun at all" – du as the norm, polite ni to older strangers and in some service settings, avoiding the pronoun (Vad önskas?, Får det lov att vara något mer?), titles only in letters.
  - `sv_spoken_forms` – "Nån, sen, mej: spoken Swedish in writing" – reduced forms nån, nåt, nåra, sen, mej, dej, sej, sa, la, va, ba, typ; where each is fine (chat, dialog) and where not (applications, reports).
- **u43** · academic language, arguing a point · school
  - `sv_formal_connectors` – "However, thus, moreover: academic connectors" – dock, emellertid, således, därmed, följaktligen, däremot, dessutom, nämligen, alltså; their position (dock and nämligen after the verb, never first).
  - `sv_nominal_style` – "Nominal style: from verbs to nouns" – -ning, -else, -ande/-ende, -het, -tion (genomförandet av, en ökning av, betydelsen av); rewriting a clause as a noun phrase and back.
- **u44** · politics and public life · post
  - `sv_extended_participles` – "The recently adopted law: long attributes" – participle phrases before the noun (det av riksdagen fattade beslutet, den nyligen valda regeringen, de i går publicerade siffrorna).
  - `sv_impersonal_formal` – "It was decided that: impersonal official style" – det + s-passive (det beslutades att, det har framförts kritik), det råder, det gäller, det framgår att; man vs passive in official texts.
- **u45** · humour, irony, wordplay · cafe
  - `sv_modal_particles` – "Ju, väl, nog, visst: small words with attitude" – ju (as we both know), väl (I suppose, surely), nog (probably), visst (of course), ändå, då; how they create irony (Det var ju smart!).
  - `sv_exclamations` – "What a mess! Exclamations" – Vad … (Vad snyggt det är!), Så … !, Vilken / vilket / vilka + noun!, Att du aldrig lär dig! (subordinate word order inside exclamations).
- **u46** · philosophy and values · museum
  - `sv_subjunctive_remnants` – "Vore, leve, må: the old subjunctive" – vore (would be), leve, må (Må det gå dig väl), vare sig … eller, Gud bevare; "det vore" in modern formal Swedish.
  - `sv_vilket_relatives` – "Which leads to…: vilken, vilket, vilka" – formal relatives, vilket for a whole clause (…, vilket är en paradox), preposition + vilken (den fråga om vilken), vad som / allt vad.
- **u47** · journalism and persuasion · museum
  - `sv_hearsay` – "Is said to have lied: reporting without vouching" – ska ha + supine (Ministern ska ha vetat om det), lär, sägs, påstås, uppges + infinitive; how news keeps its distance.
  - `sv_cleft_sentences` – "It was the editor who…: cleft sentences" – det är / det var X som …, det var därför som …, Vem var det som …? for focus and contrast.
- **u48** · business and negotiation · hotel
  - `sv_conditional_inversion` – "Should the price rise: conditions without om" – verb-first conditions (Skulle priset stiga, …; Hade vi vetat det, …; Blir det förseningar, …), the main clause after it inverted or with så.
  - `sv_infinitive_clauses` – "By signing, without asking" – genom att, utan att, i stället för att, efter att, innan + infinitive; perfect infinitive att ha + supine (Han förnekar att ha skrivit under).
- **u49** · psychology and human behaviour · pharmacy
  - `sv_completive_particles` – "Eat it up, read it through: completion" – particles that mark a finished action (äta upp, läsa ut, dricka ur, tänka igenom, skriva klart, bli färdig), close to aspect.
  - `sv_sjalv_varandra` – "Oneself and each other" – emphatic själv (Hon gjorde det själv), sig själv (tänka på sig själv, lura sig själv), varandra and varandras; själv/självt/själva.
- **u50** · the language itself: dialects, slang, its history · market
  - `sv_de_dem_dom` – "De, dem or dom? Norm and speech" – de (subject) vs dem (object), both said "dom"; dom in informal writing; hen (gender-neutral pronoun) and its use; pitch accent (anden/anden) mentioned in the note.
  - `sv_old_forms` – "Vi äro, till fots: Swedish of the past" – plural verb forms (vi äro, de voro, de gingo), skall, old dative and genitive fossils (till bords, till fots, till sjöss, på tiden, i livet), den gamle mannen (-e for a male).

### Scene hints (Swedish setting for each chapter)
Use these where the Spanish chapter has a Spanish-only scene; otherwise keep the Spanish chapter's situation.
- u1 a café in Uppsala, fika; hej, hej då, hejsan, tjena (casual), god morgon, tack, varsågod, ursäkta, förlåt; countries and languages incl. Sverige, svenska.
- u2 a family at home; mamma/pappa (everyday) and mor/far (formal) as separate words; mormor/farmor, morbror/farbror (mother's/father's side – a Swedish speciality); sambo.
- u3 a bakery (ett bageri, ett konditori): kanelbulle, kardemummabulle, limpa, knäckebröd, smörgås, filmjölk, en kopp kaffe, påtår.
- u4 a market square (torget, en marknad): Swedish fruit and vegetables, lingon, potatis; kronor, kilo, hekto.
- u5 the post office counter in a supermarket, apoteket, banken, biblioteket; en kölapp (queue ticket).
- u6 the central station (Centralen); tåg, pendeltåg, tunnelbana, spårvagn (Göteborg), färja (Gotland); enkel/tur och retur.
- u7 school day, weekdays; lunch at 11.30–12, fika at 15, dinner (middag) at 18.
- u8 free time: friluftsliv, hiking, skiing, singing in a choir, board games, reading in the summer house.
- u9 clothes for four seasons; mössa, vantar, regnjacka; "Det finns inget dåligt väder, bara dåliga kläder."
- u10 a small hotel in Visby or a hostel (ett vandrarhem); frukostbuffé.
- u11 a clothes shop: storlek, provrum, kvitto, rea, öppet köp (return policy).
- u12 cooking: köttbullar, pannkakor, ärtsoppa, laxpudding; dl, msk, tsk (recipe units).
- u13 vårdcentralen (health centre), personnummer, receptet, apoteket, sjukskriven.
- u14 a holiday on Gotland, in the mountains (fjällen) or abroad; the summer house, skärgården.
- u15 errands: skattekontoret, kommunen, polisen (passport), banken; a borough of a city.
- u16 a weekend: städning, loppis (flea market), grillning, bio.
- u17 jobs; fika at work, flextid, semester (5 weeks), föräldraledighet.
- u18 seasons: midnattssol, polarnatt, allemansrätten, svamp- och bärplockning, älg, ren, björk, gran.
- u19 sport: längdskidor, innebandy, fotboll, ishockey, orientering, simning; a local club (en förening).
- u20 plans: a birthday party, a namnsdag, an invitation to a summer house.
- u21 childhood memories: dagis/förskola, sommarlov, mormors stuga.
- u22 relationships: sambo, särbo, kärlek, att göra slut.
- u23 school system: grundskola, gymnasium, universitet, studielån; learning Swedish.
- u24 job interview: CV, personligt brev, provanställning, kollektivavtal, fika with the team.
- u25 media: morning paper, public radio and TV (say "radion", "tv"), local news, sociala medier.
- u26 the city and nature: sopsortering, pant (bottle deposit), cykelbanor, kollektivtrafik.
- u27 traditions: midsommar (midsommarstång, sill, jordgubbar), lucia, jul (julbord, glögg, pepparkakor), påsk (påskris, målade ägg), kräftskiva, valborg, fettisdagen (semla).
- u28 travel trouble: a delayed train, a lost suitcase at the airport, a noisy hotel room, compensation.
- u29 lifestyle: friskvård, motion, promenader, sömn in the light summer and dark winter, bastu.
- u30 stories: a crime novel (deckare) without real authors, a film night, a book club (bokcirkel).
- u31 a debate at a café: the four-day week, phones at the table, lagom.
- u32 society: generations, jämställdhet, föräldraledighet, urbanisering, glesbygd.
- u33 science: invented research teams, a lab in Lund, AI, data, integritet.
- u34 money: betala med kort / med mobilen; budget, lån, ränta, pension, kontantlöst samhälle.
- u35 law: allemansrätten, offentlighetsprincipen, hyreskontrakt, tingsrätten, nämndemän.
- u36 arts: a gallery in Göteborg, a theatre, a choir concert, poetry; invented artists only.
- u37 history: vikingatiden, stormaktstiden, emigration to America, industrialisation, folkhemmet – no living people.
- u38 work: a meeting (möte, dagordning, protokoll), emails, consensus culture, fika in meetings.
- u39 global: climate, renewable energy, migration and integration, aid – neutral tone.
- u40 wellbeing: utbrändhet, stress, balance, friluftsliv, talking to someone.
- u41 idioms: ta tjuren vid hornen, glida in på en räkmacka, inte se skogen för alla träd, det är ingen ko på isen, skägget i brevlådan.
- u42 register: a hotel reception with an elderly guest, a formal letter vs a chat message.
- u43 academic: a thesis seminar (opponering) at a university, uppsats, källor, referenser.
- u44 politics: riksdagen, regeringen, kommunfullmäktige, val every four years, invented parties and politicians.
- u45 humour: ordvitsar, understatement, self-irony, regional jokes told kindly.
- u46 values: jante-style modesty (Jantelagen), lagom, trust, freedom and responsibility.
- u47 journalism: a newsroom, fact-checking, ansvarig utgivare, the freedom of the press law (tryckfrihet).
- u48 business: a deal between two invented companies, avtal, offert, vite.
- u49 psychology: conformity, social pressure, defence mechanisms, attachment.
- u50 language: rikssvenska, skånska, gotländska, norrländska, finlandssvenska, multiethnic youth slang (respectfully), loanwords from Low German, French, English; SAOL, Språkrådet.

---

## 3. Pitfalls to explain in grammar notes
Pick the ones that fit your topic; one or two sentences each, in both bases.
- **One present form.** jag/du/hon/vi/de *talar*: no endings by person; Russian speakers tend to look for them, English speakers must not add -s.
- **Verb second.** After a fronted time or place word the verb comes before the subject: *I dag är jag trött*, never *I dag jag är trött*.
  English "Today I am…" and Russian free order both lead to this error.
- **"inte" moves.** Main clause: verb + inte (*Jag förstår inte*); subordinate clause: inte + verb (*eftersom jag inte förstår*).
- **The definite article is an ending,** and the possessive cancels it: *bilen*, but *min bil*, *Annas bil* (never *min bilen*).
  With an adjective both the front article and the ending: *den nya bilen* (Russian speakers forget den, English speakers the ending).
- **en/ett has to be learnt** with each noun; there is no reliable meaning rule (en hund, ett lejon). Adjectives and participles copy it: *ett rött hus*.
- **tycka / tro / tänka** are all "think": opinion – tycka, belief/guess – tro, thinking about/planning – tänka.
- **Location uses position verbs.** *Boken ligger på bordet*, *Lampan står i hörnet* – not *är*. Russian "лежит/стоит" helps; English speakers must learn it.
- **gå vs åka.** *Jag åker till Göteborg* (by train/car); *gå* only on foot. Russian идти/ехать maps well; English "go" does not.
- **sin vs hans.** *Erik tog sin jacka* (his own) vs *Erik tog hans jacka* (another man's) – like Russian «свой», unknown to English speakers.
- **"Must not" is får inte.** *Du måste inte komma* = you don't have to; *Du får inte komma* = you are not allowed to.
- **Professions without article:** *Hon är läkare* (like Russian, unlike English "a doctor").
- **Swedish needs a subject:** *Det regnar. Det är kallt.* (Russian «Холодно» has none); "det" also for "it is" in introductions: *Det är min bror*.
- **Location vs direction words:** *Jag är hemma* but *Jag går hem*; *Var bor du?* but *Vart ska du?*
- **One negation only:** *Jag har inga pengar* / *Jag har inte några pengar*, never *inte inga* (Russian «ничего не» and Spanish "no … nada" push the other way).
- **False friends:** *eventuellt* = possibly, *aktuell* = current, *semester* = holiday, *glass* = ice cream, *gift* = married (and poison),
  *rolig* = fun, *kock* = cook, *fart* = speed, *slut* = end. For Russian speakers: *magasin* = storehouse, not «магазин» (that is *en affär*, *en butik*).
- **Sounds:** o is often [u] (*bo*, *sko*), k/g/sk turn soft before e, i, y, ä, ö (*köpa*, *göra*, *skina*), sj-/tj-sounds, long vs short vowels
  (*glas* vs *glass*); the pitch accent tells *anden* (the duck) from *anden* (the spirit). Mention only where it helps.

---

## 4. Checklist for chapter writers
1. Open `es/uN.json`: copy level, place and the section keys (`uNs1…`) in the same order; write your own `title` for the chapter, dialog and reading.
2. **Sizes:** number of words and of sentences within ±10% of the Spanish chapter; dialog lines and reading lines **exactly** the same
   count as in Spanish; the same number of dialog and reading questions (2–3); 2 grammar topics with 3+ examples and 6–7 drills each.
3. **Words:** translate the Spanish chapter's word list into the natural Swedish counterparts, then adjust: drop Spanish-only words
   (articles el/la, ser/estar pairs, tú/usted forms, diminutives) and use Swedish words for the same section topic (`sections.json` "about").
   Every word sits in **exactly one** section; every section has words; each grammar id is listed in exactly one section.
4. **Ids are unique across the whole course.** Make them by rule 1.3. Do not add a word whose Swedish form is the obvious translation of a
   word the Spanish course teaches in an earlier chapter (it exists there already; use it freely in sentences). If two Spanish words become
   one Swedish word, keep one and pick a near-synonym or collocation for the other. A word needed in sentences but taught later: rephrase.
5. `w` by table 1.2 (nouns with en/ett, verbs as bare infinitive, adjectives in base form), `g` = `c` / `n` / `pl` / `""`, `r` = `k` = `""`, `tok` = `[]`.
   `pic` only for keys in `tools/pics.py`, and only when the word *is* that thing.
6. **Grammar:** use exactly the ids and themes of section 2 for your chapter, with English titles close to the ones given and natural Russian titles.
   Notes are 2–5 plain sentences; tables hold Swedish forms; drills have exactly one `___`, the answer among 3–4 distinct options, and a short `why`.
7. **Sentences:** words from this and earlier chapters plus the grammar taught so far; at most one new word per sentence.
   Lengths: A1 3–9 words, A2 5–10, B1 6–14, B2 8–18, C1 8–22. Put the other natural word order or synonym into `alt`
   (*I morgon åker jag* / *Jag åker i morgon*; *jobba* / *arbeta*).
8. **Dialog:** `who` is `pet` or `local`; du between them; one little scene of its own. **Reading:** `who` = `text`, quotes as ”…”.
9. Translations: 1–3 natural variants per sentence and word; Russian is native and uses «–», never «—»; Russian «вы»/«ты» by situation.
10. Names, towns and Swedish life from 1.6–1.7; no brand names, no famous real people; spelling and punctuation by 1.1 and 1.5.
11. Run `python tools/check_course.py sv --unit uN` and fix every error.
