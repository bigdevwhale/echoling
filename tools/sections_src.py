"""The sections every chapter is cut into, the same in all languages (a chapter is one theme everywhere).

Each line: ru title | en title | what belongs there (for whoever sorts the words) | the emblem to draw.
build: python tools/sections_src.py  ->  app/src/main/assets/course/sections.json
"""
import json
from pathlib import Path

SRC = """
u1
Здороваемся | Saying hello | greetings and goodbyes, times of day | a hand waving above a rising sun
Вежливые слова | Magic words | please, thank you, sorry, yes, no, excuse me | a small gift box with a bow
Кто ты? | Who are you? | pronouns, to be, names, nice to meet you, how are you | a blank name badge on a ribbon
Откуда ты | Where from | countries, nationalities, languages, where are you from | a small globe with a red pin
u2
Родители и дети | Parents and children | mother, father, son, daughter, brother, sister, family | a mother and child bird in a nest
Большая семья | The whole family | grandparents, aunts, uncles, cousins, relatives, married, single | a family tree with round leaves
Какие они | What they are like | describing people: age, looks, character | a hand mirror
Мой дом | My home | rooms, home, possessives, pets | a little window with a cat on the sill
u3
Хлеб и выпечка | Bread and pastries | bakery goods, bread, cakes | a croissant on a paper bag
Завтрак | Breakfast | breakfast foods, drinks, coffee, milk, sugar | a cup of coffee and a boiled egg in a cup
За столом | At the table | cutlery, dishes, hungry, thirsty, tasty | a fork, a spoon and a plate
Заказываю | I'd like… | ordering, wanting, how much, quantities, paying | a small bell on a counter
u4
Фрукты и овощи | Fruit and vegetables | fruit, vegetables | a wooden crate of apples and carrots
Числа | Numbers | numbers, counting | three wooden counting blocks
Сколько стоит? | How much? | prices, money, cheap, expensive, paying | a coin purse with coins
Торгуемся на рынке | At the stall | quantities, kilos, buying and selling, market phrases | a hanging market scale with a basket
u5
Улицы и места | Streets and places | places in town, buildings, shops | a lamp post on a street corner
Где это? | Where is it? | position words, near, far, next to, in front of | a wooden signpost with blank arrows
Как пройти | Finding the way | directions, asking the way, maps, left, right, straight | a folded paper map with a dotted path
Город вокруг | Around town | town life, old/new, big/small, finding, knowing, asking | a park bench under a tree
u6
Транспорт | Getting around | kinds of transport | a small yellow tram
Билеты | Tickets | tickets, platforms, single, return, timetable | a train ticket with a hole punched (blank)
Отправление | Departures | departing, arriving, waiting, early, late, fast, slow | a big station clock
В пути | On the way | travelling, luggage, getting on and off, seats | a suitcase with a strap
u7
Дни недели | Days of the week | weekdays, week, weekend | a tear-off calendar (blank page)
Который час | What time is it | hours, minutes, telling the time, parts of the day | an alarm clock
Мой день | My day | daily routine verbs, getting up, sleeping, working | a toothbrush and a pillow
Как часто | How often | always, sometimes, never, usually, school things | a small hourglass
u8
Увлечения | Hobbies | hobbies, free time activities | a ball of yarn with knitting needles
Спорт и игры | Sport and games | sports, games, playing | a football
Музыка и кино | Music and films | music, instruments, cinema, books | a small guitar and a film ticket
Мне нравится | I like it | liking, loving, hating, opinions, why, because | a small red heart
u9
Цвета | Colours | colours | a painter's palette with blobs of paint
Одежда | Clothes | clothes, shoes, accessories | a coat on a hanger
Погода | The weather | weather words, sun, rain, snow, cold, hot | a cloud with sun peeking out
Одеться по погоде | Dressing for the weather | what to wear for the weather, seasons | four small leaves in green, yellow, orange and white
u10
Бронирую номер | Booking a room | booking, rooms, single, double, nights, prices | a brass room key with a blank tag
У стойки | At reception | check-in, check-out, passport, reception phrases | a small reception bell
В номере | In the room | furniture, things in a room, on, under | a bed with a fluffy pillow
Просьбы | Could you…? | polite requests, problems, answers | a little note pinned with a pin
u11
В магазине одежды | At the clothes shop | shop words, shop assistant, sizes | a shopping bag
Примерочная | The fitting room | trying on, fits, too big, too small, mirror | a curtain on a ring rail
Какой выбрать? | Which one? | this, that, describing clothes, materials, styles | two shirts on hangers
На кассе | At the till | paying, sales, receipts, returns, discounts | a receipt curling from a till
u12
Продукты | Ingredients | ingredients, kitchen staples | a jar of flour and an egg
На кухне | In the kitchen | kitchen tools, pots, pans, oven | a cooking pot with a lid
Готовим | Cooking | cooking verbs, cut, boil, fry, mix | a wooden spoon stirring a bowl
Рецепт | The recipe | recipe words, quantities, tastes, serving | a recipe card with a small drawing of a pie (no text)
u13
Тело | The body | body parts | a small wooden artist's mannequin
Мне плохо | I feel ill | symptoms, illnesses, pain, fever | a thermometer
У врача | At the doctor's | doctor, appointment, examination, advice | a stethoscope
Аптека | The pharmacy | medicine, pills, prescriptions, getting better | a medicine bottle and a pill box
u14
Куда поедем | Where to go | destinations, holidays, travel types | a sun hat and sunglasses
Сборы | Packing | packing, luggage, documents, things to take | an open suitcase
Дорога | The journey | flights, trains, booking, travel | a small aeroplane
На отдыхе | On holiday | sightseeing, beach, excursions, experiences | a beach umbrella in the sand
u15
Места в городе | Places in town | places in town, buildings, the post office | an envelope with a stamp | u5s1
Как пройти | Finding the way | directions, turning, crossing, how far | a piggy bank | u5s3
Городские службы | Errands | offices, services, police, documents, queues | a rubber stamp and an ink pad
Какой район? | Which part of town? | describing and comparing areas: near, far, quiet, noisy, better | a balance scale
u16
Выходные | The weekend | weekend activities, going out, visiting | a picnic basket
Дома | At home | housework, chores, staying in | a broom and a bucket
Что случилось | What happened | events, telling what happened, past time words | a small newspaper (squiggles, no text)
Впечатления | How it was | describing experiences, fun, boring, tired | a photo with a curled corner
u17
Профессии | Jobs | jobs and professions | a builder's hard hat
На работе | At work | workplace, office, colleagues, boss, tasks | a desk lamp over papers
Рабочий день | The working day | schedules, meetings, shifts, salary | a coffee mug next to a laptop
Раньше и сейчас | Then and now | how things used to be, changes in work | an old pocket watch
u18
Времена года | The seasons | seasons, months, nature through the year | a tree half green and half autumn orange
Природа | Nature | landscape, mountains, rivers, forests, sea | a mountain with a river
Животные и растения | Animals and plants | animals, birds, plants, flowers | a bird on a flowering branch
Погода и климат | Weather and climate | weather, temperature, storms, superlatives | a little cloud with a lightning bolt
u19
Спорт | Sport | sports, teams, matches, training | a trophy cup
Увлечения | Hobbies | hobbies, crafts, collecting, games | a paint brush and a sketchbook
Как часто и как долго | How often, how long | frequency, duration, regular habits | a stopwatch
Соревнования | Competitions | winning, losing, scores, competitions | a medal on a ribbon
u20
Планы | Plans | plans, future, intentions, calendar | a notebook with a ribbon bookmark
Приглашения | Invitations | inviting, accepting, refusing | an envelope with a heart seal
Встречаемся | Let's meet | arranging to meet, time and place, being late | two coffee cups side by side
Праздник | The party | parties, birthdays, celebrations, gifts | a birthday cake with candles
u21
Детство | Childhood | childhood, growing up, school years | a teddy bear
Воспоминания | Memories | remembering, forgetting, nostalgia | an old photo album
Перемены в жизни | Life changes | moving, milestones, turning points | a winding path with a milestone stone
Тогда и теперь | Then and now | comparing past and present, telling stories | an old film camera
Люди из прошлого | People from the past | old friends, relatives, meeting again | a bundle of letters tied with string
u22
Чувства | Feelings | emotions, happy, sad, angry, afraid | a smiling and a frowning paper mask
Дружба | Friendship | friends, trust, support, falling out | two hands making a pinky promise
Любовь | Love | love, dating, partners, marriage | two hearts linked
Ссоры и примирения | Arguments and making up | arguing, apologising, forgiving | a broken heart mended with a plaster
Характер | Character | personality traits | a small chess knight
u23
Школа и университет | School and university | schools, universities, subjects, degrees | a graduation cap
На занятиях | In class | lessons, homework, exams, marks | a notebook and a pencil
Как учиться | How to learn | study methods, memory, mistakes, progress | a light bulb above an open book
Языки | Languages | learning languages, speaking, understanding | two speech bubbles of different colours
Советы | Advice | recommendations, should, important that | a lighthouse
u24
Поиск работы | Job hunting | CV, vacancies, applying | a magnifying glass over a sheet of paper
Собеседование | The interview | interviews, skills, experience, strengths | two chairs facing each other
Карьера | Career | promotion, career, ambitions, training | a ladder leaning on a wall
Условия работы | Working conditions | contracts, salary, hours, holidays, quitting | a signed contract with a pen
Рабочие отношения | People at work | colleagues, teams, managers, cooperation | three small mugs on a tray
u25
Новости | The news | news, newspapers, headlines, reporting | a rolled newspaper
Телевидение и радио | TV and radio | television, radio, programmes, series | an old radio set
Интернет | The internet | websites, searching, downloading, online | a laptop with a small cursor arrow
Соцсети | Social media | posting, sharing, likes, followers, messages | a smartphone with a heart bubble
Мнения о медиа | Media and trust | fake news, advertising, influence, opinion | a megaphone
u26
Город | The city | city life, traffic, buildings, noise | a row of tall city houses
Транспорт и движение | Traffic | public transport, cars, bikes, pollution | a bicycle
Природа в опасности | Nature at risk | pollution, climate, deforestation, species | a wilting flower in a pot
Как помочь | What we can do | recycling, saving energy, sorting waste | a green recycling bin
Город будущего | Future city | green spaces, sustainable living, plans | a tiny house with solar panels and a tree
u27
Праздники | Holidays | public holidays, festivals, celebrations | a string of paper lanterns
Традиции | Traditions | customs, rituals, beliefs, superstitions | a lucky horseshoe
Праздничный стол | Festive food | festive meals, sweets, toasts | a festive pie
Подарки и поздравления | Gifts and wishes | presents, wishes, congratulations, cards | a wrapped gift with a ribbon
Обычаи разных стран | Customs around the world | cultures, differences, etiquette | a small globe with flags (blank)
u28
Опоздания и отмены | Delays and cancellations | delays, cancellations, missed connections | a stopwatch and a broken clock hand
Багаж | Luggage | lost luggage, damaged bags, claims | a suitcase with a broken handle
В гостинице | Hotel trouble | room problems, noise, broken things, cleanliness | a dripping tap
Жалобы | Complaints | complaining, refunds, compensation, formal phrases | a letter with a red seal
Решаем проблемы | Sorting it out | solutions, help desks, apologies, staying calm | a toolbox
u29
Здоровый образ жизни | Healthy living | healthy habits, diet, exercise | a red apple and a dumbbell
Еда и диета | Food and diet | nutrition, vitamins, eating habits | a bowl of salad
Сон и отдых | Sleep and rest | sleep, stress, relaxation | a crescent moon on a pillow
Болезни и лечение | Illness and treatment | illnesses, treatment, hospitals, recovery | a hospital bed with a cross
Привычки | Habits | good and bad habits, giving up, motivation | a calendar page with tick marks (no numbers)
u30
Кино | Films | film genres, actors, scenes, directing | a film reel
Книги | Books | genres, authors, chapters, plots | a stack of books
Рассказываем историю | Telling a story | narration, plot, beginning, ending | an open storybook with a castle popping up
Герои | Characters | heroes, villains, characters, describing them | a knight's helmet
Впечатления и отзывы | Reviews | opinions about films and books, recommending | five golden stars in a row
u31
Своё мнение | Having an opinion | expressing opinions, agreeing, disagreeing | a big speech bubble next to a small one
Спор | Debate | arguments, counter-arguments, debate | two crossed quills
Доводы | Evidence | reasons, facts, proof, examples | a magnifying glass over a footprint
Уступки и оговорки | Yes, but… | conceding, hedging, nuance, discourse markers | a scale tipping slightly
Вывод | Conclusion | summing up, conclusions | a key
u32
Поколения | Generations | young and old, generations, values | an old and a new pocket watch
Общество | Society | social groups, inequality, community | a circle of small houses
Перемены | Change | social change, trends, progress | a weather vane
Семья сегодня | Family today | modern family, roles, equality | two pairs of shoes, a big and a small
Город и деревня | City and country | urbanisation, migration, rural life | a windmill
u33
Наука | Science | scientific fields, research, discoveries | a microscope
Эксперимент | The experiment | method, hypotheses, data, results | a glass flask with bubbling liquid
Техника | Technology | devices, inventions, engineering | a brass cog wheel
Цифровой мир | The digital world | computers, AI, data, privacy | a circuit chip
Наука и общество | Science and us | ethics, benefits, risks | a light bulb with a leaf inside
u34
Бюджет | Budget | income, expenses, saving, budgeting | a notebook with coins on it
Банк | Banking | accounts, loans, interest, cards, debt | a bank vault door
Покупки | Shopping | consumer habits, bargains, online shopping | a shopping cart
Права покупателя | Consumer rights | complaints, guarantees, refunds | a shield with a tick mark
Экономика | The economy | prices, inflation, markets, crisis | a chart arrow going up
u35
Законы | Laws | laws, rules, obligations, permissions | a judge's gavel
Суд | The court | trials, judges, lawyers, witnesses, verdicts | a courthouse with columns
Преступление | Crime | crimes, police, punishment | a pair of handcuffs
Права человека | Rights | human rights, freedoms, equality | an open bird cage with a bird flying out
Договоры и документы | Contracts and papers | contracts, tenancy, bureaucracy, signatures | a scroll with a wax seal
u36
Живопись | Painting | painting, artists, styles, galleries | an easel with a canvas
Литература | Literature | literary genres, authors, poetry | a quill and an open book
Театр и музыка | Theatre and music | stage, performance, concerts | theatre curtains
Как это сделано | How it's made | technique, style, composition, interpretation | a brush and a chisel
Впечатления от искусства | Art and feelings | reactions to art, criticism, taste | a framed picture with a small heart
u37
Эпохи | Eras | historical periods, centuries, empires | an hourglass with ancient columns
События | Events | wars, revolutions, treaties, discoveries | a crossed sword and olive branch
Память | Memory | remembering, monuments, commemoration | a monument on a plinth
Источники | Sources | archives, documents, evidence, historians | an old rolled parchment
Уроки истории | Lessons of history | consequences, what if, interpretation | an owl on a book
u38
Совещание | The meeting | meetings, agendas, minutes, presentations | a table with three chairs and a jug
Деловая переписка | Business emails | emails, formal phrases, attachments | an envelope held by a paper clip
Переговоры | Negotiation | offers, compromise, deadlines, conditions | two hands shaking
Проект | The project | planning, tasks, responsibilities, results | a clipboard with ticks
Клиенты и партнёры | Clients and partners | clients, suppliers, contracts, service | a handshake over a contract
u39
Климат | Climate | climate change, emissions, weather extremes | a melting ice cube on a globe
Ресурсы | Resources | water, energy, food, scarcity | a water drop and a lightning bolt
Миграция | Migration | migration, refugees, borders, integration | a suitcase on a road
Бедность и неравенство | Poverty and inequality | poverty, inequality, aid | an empty bowl and a coin
Что делать | Solutions | cooperation, policies, activism | hands holding a small globe
u40
Эмоции | Emotions | complex feelings, moods | a weather vane with a heart
Стресс | Stress | stress, burnout, pressure, anxiety | a tangled ball of string
Забота о себе | Self-care | rest, mindfulness, balance, boundaries | a cup of tea with steam
Перемены в себе | Changing yourself | becoming, habits, growth | a seedling in a pot
Поддержка | Support | help, therapy, talking, listening | two hands holding a small lantern
u41
Тело в выражениях | Body idioms | idioms with body parts | a hand with a small tied string on the finger
Животные в выражениях | Animal idioms | idioms with animals | a fox in a hat
Пословицы | Proverbs | proverbs and sayings | an old book with a ribbon
Сравнения | Similes | comparisons, as … as | two identical peas in a pod
Говорим иносказательно | Figurative speech | metaphor, hint, euphemism, figurative language | a mask on a stick
Застывшие фразы | Set phrases | fixed expressions and collocations | a chain of three links
u42
Вежливость | Politeness | polite formulas, formal requests | a top hat
Официальный стиль | Formal style | formal letters, official phrases | a fountain pen on headed paper (blank)
Разговорная речь | Casual speech | colloquial words, informal phrases | a speech bubble with a smile
Сленг | Slang | slang words | a baseball cap turned backwards
Этикет | Etiquette | manners, tact, register, forms of address | a teacup on a saucer with raised little finger handle
Сервис | At your service | service register, hotel and shop formulas | a silver tray with a bell
u43
Наука и исследование | Research | research vocabulary, methods, sources | a magnifying glass over a book
Аргументация | Argument | claims, reasoning, evidence, counter-arguments | a balance scale with two weights
Связки | Linking words | formal connectors, discourse markers | three linked rings
Логика и ошибки | Logic and fallacies | logical fallacies, flaws, contradictions | a broken chain link
Академическое письмо | Academic writing | thesis, papers, citations, structure | a stack of papers with a paper clip
Университетская жизнь | University life | lectures, supervisors, exams, conferences | an old university building with a clock tower
u44
Власть | Government | institutions, parliament, ministers | a domed parliament building
Выборы | Elections | voting, campaigns, candidates, results | a ballot box
Законотворчество | Law-making | bills, debates, votes, vetoes | a scroll with a ribbon
Партии и идеи | Parties and ideas | parties, ideologies, left, right, coalition | two flags crossed (blank)
Скандалы и ответственность | Scandals | corruption, resignations, accountability | a cracked crown
Гражданское общество | Civil society | protests, petitions, activism, local government | a megaphone and a raised fist
u45
Виды юмора | Kinds of humour | humour types, comedy genres | a jester's hat
Смех | Laughter | ways of laughing, giggle, burst out laughing | a laughing round face like a sun
Ирония и сарказм | Irony and sarcasm | irony, sarcasm, understatement | a winking mask
Игра слов | Wordplay | puns, palindromes, tongue twisters | building blocks with blank faces
Подшучиваем | Teasing | teasing, mocking, banter | a feather tickling
Сатира и сцена | Satire and stage | satire, parody, stand-up, sketches | a microphone on a small stage
u46
Философия | Philosophy | philosophical schools, concepts | a classical marble bust
Ценности | Values | values, virtues, principles | a heart on a pedestal
Добро и зло | Right and wrong | ethics, conscience, guilt, morality | a scale with a feather and a stone
Смысл жизни | Meaning of life | meaning, purpose, happiness, fate | a winding staircase into clouds
Вера и сомнение | Faith and doubt | belief, religion, doubt, scepticism | a candle with a question-shaped smoke curl
Свобода и выбор | Freedom and choice | freedom, choice, responsibility | an open door with light coming through
u47
Журналистика | Journalism | newsroom, reporters, editors, sources | a press badge on a lanyard (blank)
Факты и проверка | Fact-checking | facts, verification, fake news, corrections | a magnifying glass with a tick
Убеждение | Persuasion | rhetoric, persuasion, manipulation | a fishing hook with a tiny star
Реклама и пропаганда | Ads and propaganda | advertising, propaganda, slogans | a billboard (blank)
Цензура и свобода слова | Censorship | censorship, free speech, leaks | a padlock on a book
Читаем между строк | Reading between the lines | bias, framing, subtext | a pair of glasses on a newspaper
u48
Деловые переговоры | Negotiating | offers, concessions, leverage, closing | two chess pieces facing each other
Сделка | The deal | contracts, terms, clauses, signing | a contract with a pen and a seal
Финансы компании | Company finance | profit, loss, investment, costs | a stack of coins with a chart
Рынок и конкуренты | Market and rivals | competition, market share, strategy | a chess board
Риски | Risks | risks, guarantees, force majeure, breaches | a tightrope walker's balance pole
Управление | Management | leadership, decisions, delegating | a ship's wheel
u49
Мышление | Thinking | cognitive biases, perception, reasoning | a brain made of a ball of string
Эмоции и поступки | Emotions and actions | impulse, emotional reactions, motivation | a heart with a little spring
Поведение в группе | Group behaviour | conformity, peer pressure, roles | a flock of small birds
Характер | Personality | personality traits, temperament | a set of nesting dolls (plain)
Защитные механизмы | Defences | defence mechanisms, denial, coping | a small knight's shield
Отношения | Relationships | attachment, conflicts, manipulation | two puzzle pieces
u50
Как устроен язык | How language works | linguistics terms: grammar, sounds, syllables | building blocks with blank faces
Диалекты | Dialects | dialects, accents, regional words | a map with different coloured patches
Сленг и молодёжь | Slang | slang and youth language | a skateboard
История языка | History of the language | origins, borrowings, old forms | an old parchment with an ink pot
Письмо и норма | Writing and norms | spelling, norms, punctuation, dictionaries | a quill and a dictionary
Язык и общество | Language and society | politeness, gender, prestige, change | a speech bubble with a crown
"""


def parse():
    out, unit = {}, None
    for line in SRC.strip().split("\n"):
        line = line.strip()
        if not line:
            continue
        if line.startswith("u") and "|" not in line:
            unit = line
            out[unit] = []
            continue
        parts = [x.strip() for x in line.split("|")]
        ru, en, about, art = parts[:4]
        item = {"key": f"{unit}s{len(out[unit]) + 1}", "title": {"ru": ru, "en": en}, "about": about, "art": art}
        if len(parts) > 4:
            item["pic"] = "sec_" + parts[4]  # borrow another section's emblem
        out[unit].append(item)
    return out


if __name__ == "__main__":
    data = parse()
    assert len(data) == 50, len(data)
    path = Path(__file__).resolve().parent.parent / "app" / "src" / "main" / "assets" / "course" / "sections.json"
    path.write_text(json.dumps(data, ensure_ascii=False, indent=1), encoding="utf-8")
    print(sum(len(v) for v in data.values()), "sections ->", path)
