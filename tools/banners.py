"""Banners over lesson tasks: ten little wide scenes per kind of task, shown in turn so the lesson does not look the same.

Drawn by tools/gen_art.py (jobs ban_<kind>), cut by tools/cut.py into ban_<kind>_<0..9>.webp.
"""

BANNERS = {
    # «Что это значит?» – a word to understand
    "meaning": [
        "a creature reading a big open book by a window, a question-mark-shaped curl of steam rising from a teacup",
        "two creatures puzzling over a blank signpost at a crossroads in town",
        "a creature with a magnifying glass looking closely at a blank paper note pinned to a door",
        "a creature on a library ladder pulling out a thick dictionary",
        "a creature holding a lantern in a cosy attic full of books and maps",
        "a creature at a market stall pointing at an unfamiliar fruit, the seller creature smiling",
        "a creature sitting under a tree with a notebook, a little lightbulb glowing above its head",
        "a creature opening a sealed letter on a doorstep",
        "two creatures on a bench, one whispering something into the other's ear",
        "a creature on a station platform looking up at a big blank departures board",
    ],
    # «Как это сказать?» – the word in the new language
    "word": [
        "a creature at a café counter about to order, the barista creature waiting",
        "a creature holding up a blank flashcard, thinking hard",
        "a creature waving hello from a balcony to a neighbour creature",
        "a creature at a shop till with a basket, about to speak to the cashier creature",
        "a creature asking directions from a creature in a little kiosk",
        "a creature with a phrasebook on a tram, practising under its breath",
        "a creature at a bakery window pointing at a loaf",
        "a creature knocking on a friend's door with flowers",
        "a creature at a hotel reception desk ringing the bell",
        "a creature with a suitcase greeting a host creature at a garden gate",
    ],
    # «Что ты слышишь?», dictation, building what you hear
    "listen": [
        "a creature wearing big headphones, eyes closed, little music notes floating",
        "a creature holding a seashell to its ear on a beach",
        "a creature next to an old radio with a glowing dial",
        "a creature cupping a paw to its ear at a busy market",
        "a creature on a park bench listening to a bird on a branch",
        "a creature by a gramophone with a spinning record",
        "two creatures with a tin-can telephone on a string between two windows",
        "a creature listening at a train station to an announcement from a loudspeaker",
        "a creature at a concert in a small square, a street musician creature playing guitar",
        "a creature in pyjamas listening to rain on the window at night",
    ],
    # «Вставь пропущенное» – a gap in a sentence
    "gap": [
        "a creature fitting the last piece into a jigsaw puzzle on a table",
        "a creature putting a missing brick into a little wall",
        "a creature placing the last book into a gap on a bookshelf",
        "a creature fixing a missing plank in a small wooden bridge",
        "a creature filling an empty slot in a box of colourful chocolates",
        "a creature planting a seedling in the one empty spot of a flower bed",
        "a creature hanging the last lantern in a string of lanterns",
        "a creature putting a missing tile into a mosaic",
        "a creature slotting a key into a lock on a garden gate",
        "a creature putting the last cup on a row of hooks in a kitchen",
    ],
    # questions about a story – «Ответь на вопрос»
    "question": [
        "a little creature raising its paw in a cosy classroom",
        "a creature detective with a deerstalker cap and magnifying glass",
        "two creatures talking over tea in a garden",
        "a creature interviewing another with a little microphone",
        "a creature looking at a big map spread on a table, finger on a spot",
        "a creature quiz host behind a little desk with a bell",
        "a creature at a fork in a forest path choosing the way",
        "a creature reading a newspaper on a park bench, surprised",
        "a creature with a notebook taking notes while another tells a story",
        "a creature peeking out from behind a curtain on a tiny stage",
    ],
    # «Переведи» – build a sentence from tiles
    "build": [
        "a creature building a tower from wooden blocks",
        "two creatures laying railway tracks for a toy train",
        "a creature threading colourful beads onto a string",
        "a creature arranging stones into a path across a stream",
        "a creature stacking boxes in a delivery van",
        "a creature placing fridge magnets on a fridge door",
        "a creature setting a table, putting plates and cups in order",
        "a creature hanging washing on a line, one piece at a time",
        "a creature building a little bridge from sticks over a puddle",
        "a creature lining up dominoes on the floor",
    ],
    # «Напиши» – typing or writing
    "type": [
        "a creature writing a letter with a quill at a desk by candlelight",
        "a creature typing on an old typewriter",
        "a creature writing in chalk on a blank blackboard",
        "a creature writing a postcard at a café table",
        "a creature writing on a laptop in a cosy armchair",
        "a creature writing in a diary in bed with a little lamp",
        "a creature drawing in the sand on a beach with a stick",
        "a creature writing a shopping list on a fridge notepad",
        "a creature signing a guest book at a hotel",
        "a creature writing on a frosty window with its paw",
    ],
    # «Скажи вслух» – speaking
    "speak": [
        "a creature singing into a microphone on a tiny stage under a spotlight",
        "a creature calling out with a paper megaphone from a hilltop",
        "a creature talking on an old phone with a curly cord",
        "a creature giving a little speech from a wooden crate in a park",
        "a creature practising in front of a mirror",
        "a creature telling a story to small creatures around a campfire",
        "a creature ordering loudly at a busy street food stall",
        "a creature calling a cat from a doorway",
        "a creature reading a poem aloud from a book in a garden",
        "a creature chatting happily with a neighbour over a fence",
    ],
    # «Найди пары» – matching
    "pairs": [
        "two creatures matching socks from a laundry basket",
        "a creature playing a memory card game on a rug",
        "two creatures dancing together in a little ballroom",
        "a creature matching keys to padlocks on a board",
        "two creatures holding the two halves of a broken heart-shaped cookie",
        "a creature pairing gloves on a market stall",
        "a creature putting lids onto matching jars in a pantry",
        "two creatures on a seesaw in a playground",
        "a creature sorting shoes into pairs in a hallway",
        "two creatures each holding one end of a long scarf",
    ],
    # «Новое слово» without a picture of its own
    "newword": [
        "a creature finding a glowing word-shaped pebble on a forest path",
        "a creature catching a falling leaf in its paws",
        "a creature opening a small gift box with a soft light coming out",
        "a creature pinning a blank new card onto a corkboard full of cards",
        "a creature watering a seedling that has just sprouted in a pot",
        "a creature picking up a sparkling shell on a beach",
        "a creature unrolling a small blank scroll at a desk",
        "a creature with a butterfly net catching a little glowing firefly",
        "a creature planting a flag on a small hill",
        "a creature putting a new jar on a pantry shelf full of jars",
    ],
    # a grammar rule
    "rule": [
        "a creature teacher pointing at a blank blackboard with a stick",
        "a creature building with gears and cogs at a workbench",
        "a creature studying a big blank map with a compass and ruler",
        "a creature arranging spice jars in neat rows on a shelf",
        "a creature conducting a tiny orchestra of other creatures",
        "a creature following a recipe book in a cosy kitchen",
        "a creature sorting letters into pigeonholes in a little post office",
        "a creature watering flowers planted in neat rows in a garden",
        "a creature at a sewing table following a paper pattern",
        "a creature at a train junction switching the points with a lever",
    ],
    # flash cards: review
    "review": [
        "a creature flipping through a box of index cards on a desk",
        "a creature looking through an old photo album on a sofa",
        "a creature watering a whole row of potted plants on a windowsill",
        "a creature turning over cards in a card game on a picnic blanket",
        "a creature dusting books on a shelf with a feather duster",
        "a creature rereading a stack of letters tied with a ribbon",
        "a creature checking a small vegetable garden with a basket",
        "a creature winding an old clock on a mantelpiece",
        "a creature feeding goldfish in a round bowl",
        "a creature walking a familiar path through a park in autumn",
    ],
    # writing characters by hand
    "write": [
        "a creature painting with an ink brush on a sheet of rice paper",
        "a creature practising strokes in the sand of a small zen garden with a rake",
        "a creature drawing with chalk on the pavement",
        "a creature tracing in the air with a sparkler at dusk",
        "a creature writing with a stick in fresh snow",
        "a creature grinding ink on an inkstone at a low table",
        "a creature drawing on a steamy bathroom mirror",
        "a creature carving into a pumpkin with a small tool",
        "a creature with a paintbrush at an easel in a garden",
        "a creature drawing lines in wet clay on a pottery wheel",
    ],
}

KINDS = list(BANNERS)
