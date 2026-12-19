"""The single source of Echoling's pets: each one is the living form of a word that has no translation.

lang: the language the word comes from (one of the course languages) or "" for wanderers (Nordic words).
desc: what it looks like (goes to Codex); sig: frame 4, its signature pose.
ability: what it does in study (domain/Abilities); egg: when its egg comes (domain/Eggs).
tools/build_catalog.py writes app/src/main/java/app/echoling/domain/Species.kt from this list.
"""

S = []


def sp(key, lang, word, tr, en, ru, desc, sig, ability, egg):
    S.append(dict(key=key, lang=lang, word=word, tr=tr, en=en, ru=ru, desc=desc, sig=sig, ability=ability, egg=egg))

# Japanese
sp("komorebi", "ja", "木漏れ日", "komorebi", "sunlight filtering through leaves", "солнечный свет сквозь листву",
   "a small round fluffy creature with warm golden-cream fur dappled with soft green leaf-shaped shadows and bright sun spots, two tiny leaf sprouts on its head like ears, a short fluffy tail",
   "basking happily with eyes half-closed in a patch of light, a few sun dots on its fur", "MORNING", "SUNNY_MORNING")
sp("tsundoku", "ja", "積ん読", "tsundoku", "buying books and letting them pile up unread", "покупать книги и не читать их, пока они копятся стопками",
   "a small stout creature with soft dusty-blue fur and round spectacles, carrying a tall wobbly stack of three closed hardback books on its back like a shell, little stubby legs",
   "sitting on a book, reading a tiny open book with great interest", "DEBT", "DEBT")
sp("wabisabi", "ja", "侘寂", "wabi-sabi", "beauty in things imperfect and old", "красота несовершенного и старого",
   "a small calm creature with a body like soft unglazed grey-brown clay, a few thin golden mended cracks across its back like kintsugi, a tiny moss tuft on its head, a short tail",
   "sitting very still in quiet contemplation, eyes closed, a single fallen maple leaf on its head", "MISTAKES_SOFT", "STREAK_BROKEN")

# Spanish
sp("sobremesa", "es", "sobremesa", "", "lingering at the table talking after a meal", "долгий разговор за столом после еды",
   "a plump round cheerful creature with terracotta-orange fur and a cream belly, a white checkered napkin tied around its neck, big expressive eyebrows, a curly tail",
   "chatting animatedly with one paw raised, a little steaming cup beside it", "SPEAK", "AFTER_DINNER")
sp("estrenar", "es", "estrenar", "", "to wear or use something for the very first time", "надеть или использовать что-то в первый раз",
   "a small proud creature with sleek lemon-yellow fur and a brand-new bright red scarf with a little paper price tag still on it, perky pointed ears, a fluffy tail",
   "showing off its new scarf with a proud twirl", "NEW_WORDS", "FIRST_UNIT")
sp("friolero", "es", "friolero", "", "someone who always feels cold", "тот, кто всегда мёрзнет",
   "a small shivering creature with pale lilac-blue fur, completely bundled up in a chunky knitted mint-green scarf and a striped woolly hat with ear flaps, only its big eyes and little nose peeking out",
   "hugging a warm cup of cocoa, steam rising, finally cosy", "COLD_DAY", "COLD_DAY")

# German
sp("fernweh", "de", "Fernweh", "", "an ache for faraway places", "тоска по дальним краям",
   "a slender creature with sandy-beige fur and very large ears shaped like small cream sails, a little brown leather satchel across its body, a long tail, gazing into the distance",
   "standing on tiptoes looking far away with a paw shading its eyes", "OUTINGS", "FIRST_OUTING")
sp("schlimmbesserung", "de", "Schlimmbesserung", "", "an improvement that makes things worse", "исправление, от которого стало только хуже",
   "a lovable scruffy creature with mustard-yellow fur covered in mismatched sewn-on fabric patches (a tartan one, a polka-dot one), one ear bandaged, a stitched tail",
   "proudly sewing one more patch on itself with a big needle and thread", "MISTAKES", "MISTAKES_100")
sp("fingerspitzengefuhl", "de", "Fingerspitzengefühl", "", "a fine instinctive feel for things", "чутьё, тонкое понимание кончиками пальцев",
   "a delicate thoughtful creature with soft slate-grey fur, very long elegant fingers with glowing pale-teal fingertips, tall tufted ears, a thin curled tail",
   "touching the air gently with one glowing fingertip, feeling something invisible", "GRAMMAR", "GRAMMAR_10")

# French
sp("flaneur", "fr", "flâneur", "", "one who strolls the streets idly, just to watch life", "тот, кто бродит по улицам без цели, просто глядя на жизнь",
   "a relaxed creature with soft charcoal-and-cream striped fur, a tiny navy beret tilted on its head, long legs, a long elegant tail curled like a question mark",
   "strolling leisurely with paws behind its back, looking around with curiosity", "LISTEN", "LISTEN_30")
sp("retrouvailles", "fr", "retrouvailles", "", "the joy of meeting again after a long time", "радость встречи после долгой разлуки",
   "a warm affectionate creature with rosy-peach fur and two little heart-shaped cheek marks, round ears, wide open arms ready for a hug, a fluffy pom-pom tail",
   "hugging itself tightly with a huge happy smile", "OLD_WORDS", "COMEBACK")
sp("escalier", "fr", "l'esprit de l'escalier", "", "thinking of the perfect reply too late, on the way out", "остроумие на лестнице: хороший ответ приходит, когда уже поздно",
   "a small pensive creature with periwinkle fur and a long tail that zigzags in little steps like a staircase, one finger raised as if it just thought of something, a tiny tuft on its head",
   "sitting on a little step, suddenly lifting a finger with a bright idea", "SECOND_TRY", "WRONG_THEN_RIGHT")

# Italian
sp("abbiocco", "it", "abbiocco", "", "the drowsiness after a big meal", "сонливость после сытного обеда",
   "a very round heavy-eyed creature with soft creamy-white fur and a basil-green belly patch, droopy ears, half-closed sleepy eyes, a tiny tail",
   "slumped happily beside an empty plate, belly full, nodding off", "SHORT", "AFTER_LUNCH")
sp("culaccino", "it", "culaccino", "", "the ring a cold glass leaves on a table", "след, который оставляет на столе холодный стакан",
   "a small sleek creature with cool turquoise fur covered in pale circular ring markings like watermarks, a glossy round tail, big clear eyes",
   "sitting next to a tall glass of lemonade, leaving a ring mark", "REVIEW", "HOT_DAY")
sp("meriggiare", "it", "meriggiare", "", "to rest in the shade at midday", "отдыхать в тени в полуденный зной",
   "a languid creature with warm ochre-gold fur and a soft olive-leaf crest on its head, long lazy limbs, a striped tail like dappled shade",
   "lounging on its back in shade under a single olive branch, totally relaxed", "MIDDAY", "NOON")

# Korean
sp("nunchi", "ko", "눈치", "nunchi", "sensing the mood of a room", "умение чувствовать настроение людей вокруг",
   "an alert gentle creature with soft lavender-grey fur, very large round attentive eyes, big rotating ears, a small fluffy tail, a calm watchful expression",
   "peeking around with ears turned, quietly reading the room", "CHOICE_HINT", "PERFECT_3")
sp("jeong", "ko", "정", "jeong", "a deep warm bond that grows over time", "глубокая тёплая привязанность, которая растёт со временем",
   "a soft round creature with warm honey-orange fur, a small glowing amber heart-shaped spot on its chest, rounded ears, a short thick tail",
   "holding a small bowl of warm rice soup out toward the viewer", "BOND", "DAYS_30")
sp("gilchi", "ko", "길치", "gilchi", "someone with no sense of direction", "тот, кто вечно теряется и путает дорогу",
   "a cheerful clumsy creature with mint-green fur, a tiny paper map held upside down, a little brass compass hanging on a string around its neck, one ear flopped, a curly tail",
   "spinning around confused, holding the map upside down", "PLACEMENT", "TEST_FAILED")

# Chinese
sp("yuanfen", "zh", "缘分", "yuánfèn", "the fated chance that brings people together", "судьба, которая сводит людей",
   "a graceful creature with snowy white fur and a long thin red thread loosely tied around its little finger and trailing behind it, slender ears, a long silky tail",
   "following the red thread with wonder", "PAIRS", "PAIRS_20")
sp("sajiao", "zh", "撒娇", "sājiāo", "acting cute to get one's way", "капризничать и ласкаться, чтобы добиться своего",
   "a tiny pudgy creature with pastel pink fur, huge pleading eyes, little round ears, puffed cheeks, a stubby tail",
   "pouting adorably with big pleading eyes and paws together", "REMIND", "NO_LESSON_3")
sp("jiayou", "zh", "加油", "jiāyóu", "go on! keep it up! (literally: add oil)", "давай, держись! (буквально «добавь масла»)",
   "an energetic creature with bright jade-green fur and a fiery orange crest of fur on its head like a little flame, a tiny red headband, a springy tail",
   "pumping both fists in the air, cheering loudly", "FLAME", "DAYS_7")

# Portuguese
sp("saudade", "pt", "saudade", "", "a sweet longing for what is gone", "светлая тоска по тому, что ушло",
   "a gentle, slightly translucent creature with misty sea-blue fur that fades to pale silver at the edges, soft sad-happy eyes, long drooping ears, a wispy tail",
   "gazing at the sea holding a small old photograph, smiling softly", "OLD_WORDS", "OLD_WORD")
sp("cafune", "pt", "cafuné", "", "running your fingers tenderly through someone's hair", "нежно перебирать пальцами чьи-то волосы",
   "an extra-fluffy creature with a huge soft cloud of creamy-caramel curly fur on its head, tiny paws, sleepy blissful eyes, a curly tail",
   "leaning its head into a gentle stroke, purring with closed eyes", "CALM", "EVENING")
sp("desenrascanco", "pt", "desenrascanço", "", "improvising a clever fix out of whatever is at hand", "выкрутиться и что-то придумать из того, что было под рукой",
   "a resourceful creature with rust-red fur, a pencil tucked behind one ear, a roll of tape on its wrist like a bracelet, a little tool belt with a spoon and a string, a bushy tail",
   "fixing a broken thing with tape and string, very pleased with itself", "TYPE", "TYPED_50")

# Russian
sp("toska", "ru", "тоска", "toska", "a deep aching longing with no clear reason", "глубокая душевная тоска без явной причины",
   "a shaggy long-haired creature with soft smoky-grey fur hanging over its eyes, a long droopy tail, a small worn knitted scarf, thoughtful and kind",
   "looking out at the rain from under its fur, a tiny cup of tea in its paws", "SAD_DAY", "RAIN")
sp("avos", "ru", "авось", "avos'", "trusting it will work out somehow", "надежда, что как-нибудь обойдётся",
   "a cheerful carefree creature with sunflower-yellow fur, a tiny four-leaf clover stuck behind its ear, crossed fingers, a relaxed wavy tail",
   "crossing its fingers and winking, totally relaxed", "LUCK", "TEST_PASSED")
sp("pochemuchka", "ru", "почемучка", "pochemuchka", "a child who keeps asking why", "ребёнок, который всё время спрашивает «почему?»",
   "a tiny curious creature with bright sky-blue fur and a single curly tuft of fur on top of its head curled like a question mark, huge curious eyes, little round ears, a short tail",
   "tilting its head with a puzzled look, one paw raised as if asking a question", "EXPLAIN", "ASK_10")

# English
sp("serendipity", "en", "serendipity", "", "a happy discovery made by chance", "счастливая случайная находка",
   "a whimsical creature with soft teal fur sprinkled with tiny golden star-like specks, a little glowing pebble hanging on a cord around its neck (its paws never hold it), big sparkling eyes, a long fluffy tail",
   "discovering a shiny little thing in the grass, delighted", "FINDS", "RANDOM")
sp("petrichor", "en", "petrichor", "", "the earthy smell of rain on dry ground", "запах земли после дождя",
   "a soft earthy creature with damp moss-green and warm soil-brown fur, a few tiny rain droplets glistening on its back, a little sprout on its head, round ears, a stubby tail",
   "sniffing the air with eyes closed in bliss, a few raindrops falling", "LISTEN", "AFTER_RAIN")
sp("lollygag", "en", "lollygag", "", "to dawdle and waste time pleasantly", "бездельничать и слоняться без дела",
   "a lanky floppy creature with soft periwinkle-and-white fur, long dangling arms, droopy ears, a sleepy lopsided grin, a long dragging tail",
   "dangling lazily over a branch with arms hanging down", "SHORT", "WEEKEND")

# Wanderers: Nordic words, not tied to a course
sp("mangata", "", "mångata", "", "the road-like reflection of the moon on water", "лунная дорожка на воде",
   "a long slender creature with deep midnight-blue fur and a shimmering silver-white stripe running down its back like moonlight on water, small crescent-shaped ears, a long tail",
   "glowing softly, sitting by dark water with its silver stripe shining", "NIGHT", "FULL_MOON")
sp("gokotta", "", "gökotta", "", "waking up early to hear the first birds sing", "встать на заре, чтобы послушать первых птиц",
   "a tousled sleepy creature with soft dawn-pink and pale yellow fur, a messy crest of feather-like tufts sticking up, big round eyes, small wing-like ear tufts",
   "singing a little morning song with its eyes closed and head raised", "DAWN", "DAWN")
sp("hygge", "", "hygge", "", "cosy contentment", "уют и душевное тепло",
   "a soft round creature with warm oatmeal-beige fur wrapped in a red-and-cream knitted blanket, wearing thick woolly socks, rosy cheeks",
   "snuggled under its blanket next to a small glowing candle", "SHIELD", "DAYS_14")
sp("utepils", "", "utepils", "", "the first drink outdoors on the first warm day", "первый напиток на улице в первый тёплый день",
   "a sunny creature with rosy-coral cheeks and bright apricot fur, tiny round sunglasses pushed up on its head, a little sun hat, a happy curly tail",
   "sitting in the sun with eyes closed, raising a small glass of lemonade", "SHORT", "WARM_DAY")
sp("lagom", "", "lagom", "", "not too much, not too little: just right", "в меру: ни много ни мало, а как раз",
   "a perfectly balanced calm creature with neat soft sage-green fur, symmetrical round ears, a tidy small tail, a serene smile",
   "balancing a single small pebble on its head, perfectly calm", "BALANCE", "GOAL_EXACT")
sp("sisu", "", "sisu", "", "quiet stubborn grit to keep going", "тихое упорство, когда сил уже нет",
   "a sturdy small creature with dense charcoal-grey fur, a determined frown, strong little shoulders, a short bristly tail, a tiny birch twig tucked behind one ear (its paws never hold it)",
   "pushing a heavy rock forward with determination", "HARD", "HARD_LESSON")

# Turkish
sp("yakamoz", "tr", "yakamoz", "", "the glitter of moonlight on the sea at night", "лунная дорожка и мерцание моря в ночи",
   "a sleek small creature with deep navy-blue fur scattered with tiny glowing silver-white specks like sparkles on night water, a crescent-shaped silver mark on its forehead, long whiskers, a wavy fin-like tail",
   "sitting on a pier at night, its sparkles shimmering, gazing at a moonlit path on the water", "NIGHT", "FULL_MOON")
sp("keyif", "tr", "keyif", "", "unhurried quiet pleasure, savouring the moment", "неспешное удовольствие, когда смакуешь момент",
   "a round relaxed creature with warm caramel-amber fur, half-closed contented eyes, a soft tuft of fur on its head, a fluffy curled tail, holding a small tulip-shaped glass of tea",
   "leaning back on a cushion sipping tea from a tulip glass, utterly content", "CALM", "AFTER_LUNCH")
sp("kolaygelsin", "tr", "kolay gelsin", "", "may it come easy – said to anyone at work", "«пусть легко идёт» – так говорят любому, кто трудится",
   "a cheerful hard-working small creature with sunny saffron-yellow fur, a rolled-up blue scarf tied on its head like a bandana (no horns, no antlers: only fluffy fur and soft ears under the scarf), sturdy little paws, a short bushy tail, a tiny broom strapped diagonally across its back like a sword (its paws never hold the broom)",
   "waving encouragingly with one paw raised, smiling warmly as if greeting someone at work", "HARD", "HARD_LESSON")

# Arabic
sp("tarab", "ar", "طرب", "tarab", "rapture that music brings", "упоение музыкой, восторг от песни",
   "a swaying creature with rich plum-purple fur and gold-tipped ear tufts, a small round wooden oud slung on its back by a braided cord (its paws never hold it), dreamy closed eyes, a long tail curling into a spiral",
   "swaying with eyes closed and head tilted back, a few golden musical notes floating around it", "LISTEN", "LISTEN_30")
sp("sahar", "ar", "سهر", "sahar", "staying up late into the night in good company", "засидеться до глубокой ночи в хорошей компании",
   "a night-owl creature with deep indigo fur speckled with tiny pale-gold dots, large round glowing amber eyes, a small brass lantern hanging from its curled tail, pointed tufted ears",
   "sitting on a floor cushion under a starry sky, laughing, its lantern glowing", "NIGHT", "EVENING")
sp("ghurba", "ar", "غربة", "ghurba", "the feeling of being a stranger far from home", "чувство чужого на чужбине, вдали от дома",
   "a lonely gentle creature with dusty desert-rose fur, a small battered travel suitcase with a faded sticker beside it, a long pale-blue shawl wrapped over its head and shoulders, big homesick eyes, a thin tail",
   "sitting on its suitcase looking at a tiny key on a string around its neck, missing home", "SAD_DAY", "RAIN")

# Hindi
sp("jugaad", "hi", "जुगाड़", "jugaad", "a clever improvised fix", "смекалистая находчивость: починить кое-как, но работает",
   "a scrappy inventive creature with bright marigold-orange fur, a bicycle-bell fastened on top of its head like a hat, one goggle lens pushed up on its forehead, a bent spoon and a rubber band tucked into a cloth waist sash, a kinked tail",
   "triumphantly holding up a little contraption built from a tin can, a wheel and string", "TYPE", "TYPED_50")
sp("chaska", "hi", "चस्का", "chaska", "a craving for something enjoyable you got hooked on", "пристрастие к чему-то приятному, на что подсел",
   "a greedy little creature with glossy chocolate-brown fur, a sugary pink tongue always peeking out, sticky crumbs on its cheeks, round tummy, a striped candy-cane red-and-white tail",
   "licking its lips while eyeing a tiny plate of sweets, unable to stop", "FLAME", "DAYS_7")
sp("viraha", "hi", "विरह", "viraha", "the ache of separation from someone loved", "тоска в разлуке с любимым",
   "a slender melancholy creature with dusky peacock-blue fur, a single long peacock feather standing up from its head, a small silver anklet with tiny bells on one leg, large tearful eyes, a long trailing feathery tail",
   "gazing up at dark monsoon clouds, one paw pressed to its chest", "REMIND", "COMEBACK")

# Dutch
sp("gezellig", "nl", "gezellig", "", "cosy togetherness", "тёплое уютное единение с близкими",
   "a round sociable creature with tulip-red fur and a cream muzzle, a little white knitted cap with an orange pom-pom, wooden clog-shaped feet, chubby cheeks, a short fluffy tail",
   "sitting with an arm raised, offering a small stroopwafel-like waffle to a friend", "BOND", "AFTER_DINNER")
sp("uitwaaien", "nl", "uitwaaien", "", "walking in the wind to clear your head", "гулять на ветру, чтобы проветрить голову",
   "a windswept creature with cornflower-blue and white fur blown all to one side, a long yellow scarf streaming out behind it, squinting happy eyes, ears flapping, a bushy tail streaming in the wind",
   "leaning into a strong wind on a dune, scarf flying, grinning", "OUTINGS", "COLD_DAY")
sp("voorpret", "nl", "voorpret", "", "the joy of looking forward to something", "радость предвкушения",
   "a bouncy excited creature with lime-green fur, a small paper calendar page stuck on its chest with one day circled in red, sparkling eyes, springy legs, a tail that wags so fast it blurs",
   "hopping up and down, clutching its calendar page, unable to wait", "NEW_WORDS", "WEEKEND")

# Polish
sp("kombinowac", "pl", "kombinować", "", "to wangle a clever way around a problem", "ловчить и изворачиваться, чтобы обойти препятствие",
   "a sly crafty creature with fox-like copper-orange fur and a white-tipped bushy tail, a flat grey newsboy cap, one eyebrow raised, a pencil and a folded scrap of paper with a scribbled plan in a vest pocket",
   "rubbing its paws together with a cunning grin, plotting", "CHOICE_HINT", "HARD_LESSON")
sp("zal", "pl", "żal", "", "sorrow mixed with regret", "печаль, смешанная с сожалением",
   "a wistful creature with soft ash-grey and pale violet fur, a single wilted red poppy tucked behind one ear, heavy-lidded sorrowful eyes, a long tail trailing on the ground",
   "sitting with its head bowed, holding a broken little clay cup", "MISTAKES_SOFT", "STREAK_BROKEN")
sp("poczciwy", "pl", "poczciwy", "", "simple-hearted and kind", "простодушный и добрый",
   "a big gentle bear-like creature with soft chestnut-brown fur, a red-and-white folk-patterned waistcoat, small round ears, kind crinkly eyes, a stubby tail",
   "holding out a freshly baked round loaf of bread with a warm smile", "SHIELD", "DAYS_14")

# Swedish
sp("fika", "sv", "fika", "", "a coffee break with something sweet and company", "перерыв на кофе со сладким и с хорошей компанией",
   "a cheerful creature with cinnamon-brown fur swirled like a cinnamon bun on its round back, a sprinkle of white pearl-sugar dots on its head, a small blue-and-white striped apron, a curly tail",
   "sipping from a small cup with a cinnamon bun on a saucer beside it", "SHORT", "AFTER_LUNCH")
sp("mysa", "sv", "mysa", "", "to be snug and cosy", "нежиться в уюте",
   "a very fluffy dumpling-shaped creature with soft heather-mauve fur, wearing big padded slippers shaped like little clouds, a tiny nightcap, eyes squeezed shut with happiness, a puffball tail",
   "curled up in a little nest of pillows, purring", "CALM", "EVENING")
sp("smultronstalle", "sv", "smultronställe", "", "a wild-strawberry patch: one's own secret favourite spot", "земляничная поляна: своё тайное любимое место",
   "a small secretive forest creature with strawberry-red fur covered in tiny pale-yellow seed-like freckles, a green leafy ruff around its neck like a strawberry top, a little woven basket on its back",
   "peeking out from behind a fern with a finger to its lips, guarding its hidden berry patch", "FINDS", "RANDOM")

LANGS = ["en", "es", "fr", "de", "ja", "it", "ko", "zh", "ru", "pt", "tr",
         "ar", "hi", "nl", "pl", "sv"]

# the egg sheets: the first 39 species were drawn in sheets of twelve before the five new courses came; the new ones follow in their own sheets
FIRST = 39


def egg_sheets():
    old, new = S[:FIRST], S[FIRST:]
    return [old[i:i + 12] for i in range(0, len(old), 12)] + [new[i:i + 12] for i in range(0, len(new), 12)]
