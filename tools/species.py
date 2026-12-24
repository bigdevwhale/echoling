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

# Greek
sp("meraki", "el", "μεράκι", "meraki", "putting your soul into what you do", "вкладывать душу в то, что делаешь",
   "a devoted artisan creature with warm sienna-red fur smudged with white flour and clay, a striped linen apron with paint dabs, a tiny paintbrush tucked behind one ear (its paws never hold it), focused shining eyes, a neat tail",
   "carefully shaping a small clay vase with both paws, completely absorbed", "GRAMMAR", "GRAMMAR_10")
sp("filotimo", "el", "φιλότιμο", "filotimo", "a sense of honour and doing right by others", "чувство чести: поступать по совести по отношению к другим",
   "a noble upright creature with pure white fur and Aegean-blue markings on its paws and ear tips, a small olive-leaf laurel wreath on its head, a calm dignified gaze, a long straight tail",
   "bowing slightly with one paw on its heart", "DEBT", "DEBT")
sp("kefi", "el", "κέφι", "kefi", "high spirits and joy", "веселье и кураж, радость через край",
   "a lively dancing creature with bright tangerine fur, a white handkerchief tied to one wrist, a wild grin, flying ear tufts, a long whip-like tail",
   "dancing on one leg with arms flung wide, waving its handkerchief", "SPEAK", "WARM_DAY")

# Indonesian
sp("jayus", "id", "jayus", "", "a joke so unfunny it is funny", "шутка настолько несмешная, что уже смешно",
   "a goofy creature with banana-yellow fur and brown speckles, a red clown nose, a crooked bow tie with polka dots, one big front tooth, a curly springy tail",
   "laughing at its own joke alone while a single cricket chirps beside it", "MISTAKES", "MISTAKES_100")
sp("gemas", "id", "gemas", "", "so cute you want to squeeze it", "такой милый, что хочется затискать",
   "an impossibly cute tiny creature with marshmallow-soft bubblegum-magenta fur, huge sparkling eyes, squishy round cheeks with little blush marks, a tiny pastel ribbon on one ear, a pom-pom tail",
   "squishing its own cheeks with both paws, eyes sparkling", "PAIRS", "PAIRS_20")
sp("santai", "id", "santai", "", "relaxed and unhurried", "расслабленный и неторопливый",
   "a laid-back sloth-like creature with soft coconut-brown fur, a woven palm-leaf hat, a colourful batik sarong around its waist, sleepy smiling eyes, long slow limbs",
   "swinging gently in a hammock between two palm trees, one leg dangling", "MIDDAY", "NOON")

# Vietnamese
sp("thuong", "vi", "thương", "", "tender caring love", "нежная заботливая любовь",
   "a tender motherly creature with soft lotus-pink fur and a cream chest, a pale green conical leaf hat hanging on its back by a ribbon, warm gentle eyes, a soft round tail",
   "tucking a tiny blanket around a sleeping chick, smiling", "BOND", "DAYS_30")
sp("xuexoa", "vi", "xuề xòa", "", "easy-going and not fussy", "простой, нетребовательный, лёгкий в общении",
   "a scruffy easy-going creature with rumpled khaki-olive fur, flip-flops on its feet, an untucked loose shirt with one button missing, a carefree crooked smile, a tufty tail",
   "shrugging with a lopsided smile, sitting on a tiny plastic stool", "MISTAKES_SOFT", "TEST_PASSED")
sp("hong", "vi", "hóng", "", "eagerly waiting for news or gossip", "жадно ждать новостей или сплетен",
   "a nosy eager creature with bright cobalt-blue fur, one enormous cupped ear much bigger than the other, a long craning neck, wide eyes, a twitching tail",
   "craning its neck over a fence with its big ear cupped, listening eagerly", "EXPLAIN", "ASK_10")

# Ukrainian
sp("zatyshok", "uk", "затишок", "zatyshok", "snug calm cosiness", "тихий тёплый уют",
   "a round sleepy creature with soft buttery-cream fur, an embroidered white shirt collar with red-and-black cross-stitch, a little woollen shawl with fringe, warm half-closed eyes, a short tail",
   "sitting by a tiny clay stove with a cup of herbal tea, totally at peace", "SHIELD", "COLD_DAY")
sp("mriia", "uk", "мрія", "mriia", "a dream one longs for", "заветная мечта",
   "a dreamy airy creature with pale lilac fur fading into wisps like clouds, small feathered wings on its back, a sunflower-yellow star-shaped mark on its forehead, a long floating ribbon-like tail",
   "floating slightly above the ground, reaching up toward a distant star", "BALANCE", "GOAL_EXACT")
sp("tuzhyty", "uk", "тужити", "tuzhyty", "to pine and long for someone", "тосковать и горевать по кому-то",
   "a willowy creature with deep wheat-gold fur and a crown-like wreath of blue cornflowers and trailing ribbons on its head, sad faraway eyes, a long drooping tail",
   "standing at a little wooden gate, gazing down an empty road", "OLD_WORDS", "OLD_WORD")

# Hebrew
sp("firgun", "he", "פירגון", "firgun", "sincere joy in another's success", "искренняя радость за чужой успех",
   "a warm-hearted creature with sunny honeydew-green fur, a tiny pair of cymbals hanging on its belt (its paws never hold them), a huge generous grin, star-shaped cheek marks, a waving tail",
   "clapping enthusiastically with tears of joy, cheering someone on", "FLAME", "PERFECT_3")
sp("chutzpah", "he", "חוצפה", "chutzpah", "cheeky boldness", "дерзкая наглость, смелость на грани нахальства",
   "a cocky small creature with spiky electric-crimson fur, a tiny black leather vest, one ear notched, a smug grin with one raised eyebrow, a stiff upright tail",
   "standing on a tall stool with paws on hips, chin up, totally unafraid", "PLACEMENT", "TEST_FAILED")
sp("davka", "he", "דווקא", "davka", "precisely so, just to go against expectations", "именно так, наперекор ожиданиям",
   "a contrary stubborn creature with zebra-like black-and-white striped fur, a tiny umbrella opened upside down on its back, crossed arms, a defiant smirk, a tail that curls the wrong way",
   "walking cheerfully in the opposite direction from a little arrow sign", "SECOND_TRY", "WRONG_THEN_RIGHT")

# Thai
sp("krengjai", "th", "เกรงใจ", "kreng jai", "not wanting to impose on others", "нежелание обременять других",
   "a polite shy creature with soft jasmine-white fur and pale saffron ear tips, a small orchid tucked behind one ear, paws pressed together in a polite greeting, eyes lowered modestly, a tail wrapped around its feet",
   "bowing slightly with paws together, stepping aside to let someone pass", "CHOICE_HINT", "NO_LESSON_3")
sp("sanuk", "th", "สนุก", "sanuk", "fun in everything you do", "умение находить веселье в любом деле",
   "a playful splashy creature with bright aquamarine fur covered in water droplets, a little water pistol holstered on its hip (its paws never hold it), a wide joyful grin, a flicking tail",
   "splashing water from a small bowl into the air, laughing", "PAIRS", "WEEKEND")
sp("maipenrai", "th", "ไม่เป็นไร", "mai pen rai", "never mind, it's all right", "ничего страшного, всё в порядке",
   "a serene smiling creature with soft golden-tan fur, a loose saffron-orange cloth draped over one shoulder, half-closed peaceful eyes, a gentle wave of one paw, a curled tail",
   "waving one paw softly with a calm smile, a little spilled cup beside it", "SHIELD", "STREAK_BROKEN")

# Norwegian
sp("kos", "no", "kos", "", "cosiness and good times together", "уют и приятное время вместе",
   "a cuddly creature with thick reindeer-brown fur and a creamy chest, a red-white-and-blue Nordic patterned knitted sweater, mittens on a string, rosy nose, a short tail",
   "toasting a marshmallow on a stick over a tiny campfire, content", "BOND", "EVENING")
sp("friluftsliv", "no", "friluftsliv", "", "love of life in the open air", "любовь к жизни на свежем воздухе",
   "an outdoorsy creature with forest-pine-green fur, a bright orange hiking backpack with a tiny rolled sleeping mat, sturdy little boots, a walking stick strapped to the pack, a bushy tail",
   "standing on a mountain rock breathing in the fresh air, arms spread wide", "OUTINGS", "FIRST_OUTING")
sp("dugnad", "no", "dugnad", "", "neighbours working together for free", "соседи сообща работают бесплатно на общее благо",
   "a helpful sturdy creature with steel-blue fur, yellow work gloves, a little red cap, a rake strapped across its back (its paws never hold it), rolled-up sleeves, a short stiff tail",
   "carrying one end of a long plank as if a neighbour holds the other, smiling", "REVIEW", "DAYS_14")

# Czech
sp("litost", "cs", "lítost", "", "sudden anguish at one's own misery", "внезапная мука при виде собственного ничтожества",
   "a moody creature with stormy dark-teal fur, a tiny dark rain cloud floating just over its head, a crumpled paper crown fallen to one side, sulky downturned mouth, a tail tied in a knot",
   "sitting in a puddle under its own little rain cloud, pouting", "SAD_DAY", "NO_LESSON_3")
sp("prozvonit", "cs", "prozvonit", "", "to ring and hang up so they call back", "позвонить и сбросить, чтобы тебе перезвонили",
   "a cheeky little creature with bright cherry-red fur, a coiled curly tail like an old telephone cord, an antenna-like tuft on its head, a mischievous wink",
   "holding a tiny old phone receiver away from its ear, about to hang up with a grin", "REMIND", "DAYS_7")
sp("pohoda", "cs", "pohoda", "", "easy well-being, when everything is fine", "лёгкое спокойное благополучие, когда всё хорошо",
   "a contented roly-poly creature with soft hazelnut-brown fur, a straw hat with a daisy in its band, a blade of grass between its teeth, lazy happy eyes, a relaxed fluffy tail",
   "lying in a meadow with paws behind its head, watching clouds", "CALM", "WARM_DAY")

# Danish
sp("pyt", "da", "pyt", "", "oh well, let it go", "ну и ладно, проехали",
   "a breezy carefree creature with soft powder-blue fur and a white tummy, a tiny red heart-shaped button on its chest like a 'let it go' button, a relaxed half-smile, a flicking tail",
   "pressing the little button on its chest and shrugging the trouble away", "MISTAKES_SOFT", "WRONG_THEN_RIGHT")
sp("arbejdsglaede", "da", "arbejdsglæde", "", "joy in one's work", "радость от своей работы",
   "a busy happy creature with bright copper-bronze fur, a tool apron full of tiny tools, a pencil behind its ear, a big satisfied smile, sleeves rolled up, a stiff upright tail",
   "hammering a little nail into a birdhouse, whistling happily", "HARD", "HARD_LESSON")
sp("morgenfrisk", "da", "morgenfrisk", "", "fresh and rested after a good night's sleep", "свежий и бодрый после хорошего сна",
   "a fresh bright-eyed creature with crisp ice-white and pale mint fur that looks freshly brushed, a little striped towel around its neck, wide-awake sparkling eyes, a perky upright tail",
   "stretching both arms up high with a big refreshed yawn at sunrise", "MORNING", "DAWN")

# Finnish
sp("myotahapea", "fi", "myötähäpeä", "", "embarrassment felt for someone else", "испанский стыд: неловкость за другого",
   "a sensitive creature with soft blush-salmon fur that turns crimson on its cheeks, huge ears it can fold down over its eyes, a small knitted hood, a tail curled tightly around itself",
   "covering its eyes with its ears and paws, peeking through, cringing", "MISTAKES", "TEST_FAILED")
sp("loyly", "fi", "löyly", "", "the steam that rises off the hot sauna stones", "пар, поднимающийся от горячих камней в сауне",
   "a misty warm creature with soft rosy-flushed pale-grey fur wrapped in a white towel, a small birch-twig whisk bundle tied to its back, wisps of steam rising from its head, a little wooden ladle-shaped tail",
   "sitting on a wooden bench in a cloud of steam, eyes closed in bliss", "COLD_DAY", "COLD_DAY")
sp("kaamos", "fi", "kaamos", "", "the polar night, when the sun does not rise", "полярная ночь, когда солнце не встаёт",
   "a quiet arctic creature with thick blue-black fur shimmering with faint green-and-violet aurora streaks along its back, small round ears, bright pale eyes, a long thick fluffy tail",
   "sitting in deep blue snow, looking up at the swirling northern lights", "NIGHT", "DAYS_30")

LANGS = ["en", "es", "fr", "de", "ja", "it", "ko", "zh", "ru", "pt", "tr",
         "ar", "hi", "nl", "pl", "sv", "el", "he", "th"]

# drawn with the rest, but their courses are not written yet: kept out of the app until they are
WAITING = {"id", "vi", "uk", "no", "cs", "da", "fi"}
LIVE = [s for s in S if s["lang"] not in WAITING]

# the egg sheets: the first 39 species were drawn in sheets of twelve before the new courses came; each wave of new ones follows in its own sheets
FIRST = 39
# the five courses of 1.5 brought 15 more (two sheets); the ten after them start sheets of their own, so the drawn ones stay
WAVES = [FIRST, 54]


def egg_sheets():
    bounds = WAVES + [len(S)]
    out = [S[i:min(i + 12, FIRST)] for i in range(0, FIRST, 12)]
    for a, b in zip(bounds, bounds[1:]):
        out += [S[i:min(i + 12, b)] for i in range(a, b, 12)]
    return out
