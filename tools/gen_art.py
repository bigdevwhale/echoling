"""Draws Echoling's art with the Codex CLI image tool.

Codex saves images into ~/.codex/generated_images/<session>/; the image of the session named in
the run's output is copied to art/sheets/<id>.png. Already present sheets are skipped.
Pet prompts attach art/ref/nightjar.png (Wildling's moon cat) as the style reference, like Knackling.

    python tools/gen_art.py               # everything missing
    python tools/gen_art.py pet_komorebi town_es   # only these
    python tools/gen_art.py 'pet_*'       # a prefix
    python tools/gen_art.py --list
"""
import re
import shutil
import subprocess
import json
import sys
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))
from species import S, egg_sheets  # noqa: E402
from pics import PICS  # noqa: E402

OUT = ROOT / "art" / "sheets"
REF = ROOT / "art" / "ref" / "nightjar.png"
GEN = Path.home() / ".codex" / "generated_images"
HEAD = "Use your image generation tool to create ONE image. Do nothing else (no file copying, no code).\n\n"

PALETTE = ("Restrained muted palette like an old storybook, soft and warm, never neon, never candy-bright, not glossy, not 3D.")

STYLE = (
    "Style: EXACTLY the style of the attached reference sprite sheet (a moon cat): detailed 16-bit pixel art like a modern cozy indie game, "
    "crisp pixels, clean dark outline, 3-4 tone shading ramps, soft fluffy fur drawn in tufts, cute round proportions, big shiny eyes with a highlight. "
    "Draw a DIFFERENT creature, not the cat from the reference: only copy its art style, outline, shading, size and cuteness. "
    "Use the creature's own colours exactly as described (no green moss or leaves unless described). It is an invented creature, the living spirit of a word, not a real animal. "
    "Correct anatomy: exactly two eyes, two arms and two legs (or four short legs), one tail at most, never extra limbs."
)
GRID = (
    "Layout: 3 columns x 2 rows of equal square cells on a flat solid pure magenta (#FF00FF) background. "
    "One creature per cell, centered, with clear margin; nothing touches the cell borders. No text, no letters, no grid lines, "
    "no shadows on the background, no other objects except those listed."
)
FRAMES = """1) a tiny baby: small, round and chibi, big head, sitting, a little unsure
2) young: a bit bigger, curious, one paw raised
3) grown up: sitting proud and calm, content
4) grown up, {sig}
5) grown up, cheering, jumping with joy
6) grown up, asleep, curled up, peaceful face"""


def pet(s):
    return HEAD + f"""Image: a sprite sheet for a cozy language-learning app. The creature is the living form of the word «{s['word']}» ({s['en']}): {s['desc']}.
{STYLE}
{GRID}
Cells, left to right, top to bottom:
{FRAMES.format(sig=s['sig'])}
The same character and palette in every cell (smaller in cells 1 and 2), facing three-quarters right.
Count the limbs in every cell before finishing: exactly four legs in total (two front paws, two hind feet), never a third front paw; when the front paws hold something, both front paws are on it and no other paw appears near the chest."""


OBJ = (
    "Style: detailed 16-bit pixel art like a modern cozy indie game, crisp pixels, clean dark outline, 3-4 tone shading ramps. " + PALETTE + " "
    "These are plain inanimate objects: NO faces, NO eyes, NO mouths, NO blush, nothing alive about them unless it is an animal."
)


def objects(title, cols, rows, items, extra=""):
    listed = "\n".join(f"{i + 1}) {t}" for i, t in enumerate(items))
    return HEAD + f"""Image: {title}
{OBJ} {extra}
Layout: {cols} columns x {rows} rows of equal square cells on a flat solid pure magenta (#FF00FF) background. One object per cell, centered, about 75% of the cell, with clear margin; nothing touches the cell borders; no text, no letters, no numbers, no grid lines, no shadows on the background.
Objects in order (left to right, top to bottom):
{listed}"""


SCENE = (
    "Style: detailed 16-bit pixel art like a modern cozy indie game, crisp pixels, 3-4 tone shading ramps, soft bright daylight. " + PALETTE + " "
    "Calm and uncluttered, nothing random added for decoration."
)

TOWNS = {
    "en": "London on the Thames: the Big Ben clock tower and the Houses of Parliament, Tower Bridge further along, a red double-decker bus and a red phone box on the embankment, plane trees",
    "es": "Seville on the Guadalquivir: the Giralda bell tower and the cathedral, the golden Torre del Oro by the water, white-washed houses with terracotta roofs, orange trees and palm trees",
    "fr": "Paris on the Seine: the Eiffel Tower rising above cream Haussmann buildings with grey zinc mansard roofs and wrought-iron balconies, the towers of Notre-Dame, green bookseller stalls on the far quay",
    "de": "Cologne on the Rhine: the tall twin-spired Gothic cathedral, the arched iron railway bridge, a row of narrow colourful old-town houses with stepped gables along the riverbank",
    "ja": "a Japanese town under Mount Fuji: the snow-capped Fuji filling the far sky, a red five-storey pagoda on a hill, pink cherry blossom trees, dark wooden machiya houses with tiled roofs and paper lanterns",
    "it": "Venice: the Grand Canal lined with colourful old palazzi with arched windows, the stone Rialto bridge, the tall brick bell tower of Saint Mark, striped mooring poles",
    "ko": "Seoul: the Gyeongbokgung palace gate with gently curved dark tile roofs and painted beams, hanok houses, green Namsan mountain behind with the slim N Seoul Tower on top",
    "zh": "a Chinese river town in Guilin: tall green karst mountain peaks behind, a slim many-tiered pagoda, white-walled houses with black tiled roofs, red paper lanterns, willows",
    "ru": "Moscow on the Moskva river: the red brick Kremlin wall and towers with red stars, the colourful onion domes of Saint Basil's Cathedral, a golden-domed white bell tower",
    "pt": "Lisbon on the Tagus: colourful houses with blue-and-white tiled facades climbing steep hills, São Jorge castle on the top, a yellow tram, the white Belém Tower by the water",
    "tr": "Istanbul on the Bosphorus: the round stone Galata Tower with its pointed cone roof above old houses, the great domes and slim minarets of a mosque on the far hill, a white ferry with a red funnel, seagulls, a simit seller's red cart on the quay",
    "ar": "Cairo on the Nile: sand-coloured old houses with carved wooden window screens, slim stone minarets and domes of the old city, tall palm trees, white felucca sailing boats on the water",
    "hi": "Varanasi on the Ganges: steep stone ghat steps down to the river, old temples with carved spires and small orange flags, pastel houses stacked up the bank, marigold garlands",
    "nl": "Amsterdam on a canal: narrow tall brick canal houses with bell and step gables leaning together, a white arched drawbridge, bicycles along the railings, elm trees",
    "pl": "Kraków on the Vistula: the red-brick Wawel castle and its cathedral with golden and green domes on a hill, the two unequal towers of Saint Mary's church, old-town houses with red roofs",
    "sv": "Stockholm by the water: the old town Gamla stan with tall ochre, red and yellow houses and green copper spires, the brick tower of the City Hall with three golden crowns",
    "el": "a Greek harbour town on the sea: white cube houses with blue doors and shutters climbing a rocky hill, a blue-domed white chapel with a bell, an old windmill, bougainvillea",
    "id": "a Javanese town on a river: red-tiled joglo houses, coconut palms and rice terraces, a grey stone stupa temple on a green hill, a smoking volcano far behind",
    "vi": "Hội An on the Thu Bồn river: low yellow old houses with dark tiled roofs, the little covered pagoda bridge, silk lanterns of many colours strung over the street, bougainvillea",
    "uk": "Kyiv on the Dnipro: golden domes and the white bell tower of an old monastery on green hills, the blue-and-white baroque Saint Andrew's church above the river, chestnut trees",
    "he": "old Jaffa by the sea: honey-coloured stone houses and arches climbing a hill, the stone clock tower, the bell tower of a seaside church, fishing boats in the little port, palm trees",
    "th": "Bangkok on the Chao Phraya: the tall white-and-porcelain spire of a riverside temple, golden temple roofs with layered orange and green tiles, wooden stilt houses, a long-tail boat",
    "no": "Bergen on the fjord: the row of colourful wooden Hanseatic warehouses with steep gables on the quay, green mountains rising steeply behind, fishing boats",
    "cs": "Prague on the Vltava: the stone Charles Bridge with dark statues and towers, the castle and the Gothic spires of the cathedral on the hill, red roofs and baroque domes",
    "da": "Copenhagen at Nyhavn: a row of brightly painted old gabled townhouses along the canal, old wooden sailing ships with tall masts moored at the quay, copper-green spires",
    "fi": "Helsinki by the sea: the white neoclassical cathedral with green domes on top of wide steps, the red-brick orthodox cathedral with golden onion domes, the market square by the harbour",
}


def town(lang):
    return HEAD + f"""Image: a background for a calm mobile app screen, portrait 9:16, filling the whole image edge to edge (no frame, no border).
Scene, seen from the front like a 2D game: a quiet river crossing.
- Top 12%: a calm open sky with two or three soft clouds.
- From 12% to 48% of the height: on the FAR bank of the river, {TOWNS[lang]}, climbing a gentle slope, small and detailed, all signboards blank.
- From 48% to 62%: a calm wide river with gentle ripples and a small empty wooden ferry boat tied to a post.
- From 62% to the bottom: the NEAR bank: a wide flat wooden landing pier and a sandy path. On the far left a small cosy wooden ferry-keeper's hut with a lit window; on the right a lantern on a post. The middle of the pier, from 70% to 90% of the height, is a wide flat EMPTY space where little creatures will be drawn later.
{SCENE}
No animals, no creatures, no people, no text, no letters, no numbers, no signature."""


BLD = ["a small café with tables outside", "a bakery", "a train station", "a post office", "a market stall with fruit", "a school",
       "a home with a small garden", "a park pavilion with a bench", "a museum", "a small hotel", "a pharmacy", "a little shop with a big window"]


def buildings(lang):
    style = TOWNS[lang].split(":", 1)[1]
    return objects(f"a sprite sheet of twelve small separate buildings for a cozy language-learning app's town map, all in the style of {TOWNS[lang].split(':')[0]} ({style}). "
                   "Each building stands alone on a tiny patch of ground, front view, the same scale.", 4, 3, BLD,
                   "Every signboard is BLANK (plain wood or plain colour, no letters). No people, no animals.")


EGG_SHEETS = egg_sheets()


def eggs(part):
    items = [f"an egg whose colours and painted pattern hint at a creature that is {s['desc'].split(',')[0].replace('a small ', '').replace('a ', '')}" for s in part]
    items += ["a plain cream egg"] * (12 - len(items))
    return objects("a sprite sheet of 12 decorated eggs for a cozy language-learning app, each a different egg, upright.", 4, 3, items)


ICONS = [
    ("home", "a small wooden ferry-keeper's hut"), ("city", "a little town of three roofs"), ("book", "an open dictionary with a ribbon"), ("paw", "a small round paw print"),
    ("flame", "a small warm flame in a lantern"), ("shell", "a pearly sea shell"), ("mic", "a vintage microphone"), ("ear", "a pair of headphones"),
    ("pen", "a pencil"), ("tiles", "three wooden word tiles (blank)"), ("bolt", "a lightning bolt"), ("cards", "a small stack of index cards"),
    ("star", "a golden star"), ("chest", "a small wooden chest"), ("gear", "a brass cog wheel"), ("letter", "a sealed envelope with a wax seal"),
]

DECOR = [
    "a string of paper lanterns hanging between two thin poles", "a wooden park bench", "a lemon tree in a terracotta pot", "a small round café table with two chairs",
    "a watering can beside a pot of herbs", "a striped deck chair", "a brass telescope on a tripod", "a wooden mailbox on a post (blank)",
    "a big pot of sunflowers", "a stack of old books", "a bicycle with a basket", "a wooden signpost with four blank arrows",
    "a gramophone on a small stool", "a small market cart with flowers", "a wooden bird house on a pole", "a little bell on a wooden frame",
]

STAMPS = [
    "a passport ink stamp with a coffee cup", "a passport ink stamp with a train", "a passport ink stamp with a croissant", "a passport ink stamp with a shopping bag",
    "a passport ink stamp with a speech bubble", "a passport ink stamp with a map pin", "a passport ink stamp with a film strip", "a passport ink stamp with a book",
    "a passport ink stamp with a music note", "a passport ink stamp with a telephone", "a passport ink stamp with an envelope", "a passport ink stamp with a fork and spoon",
    "a passport ink stamp with a ticket", "a passport ink stamp with a sun", "a passport ink stamp with a heart", "a passport ink stamp with a key",
]

# the outings added by level (stamp_16 … stamp_63), three more sheets in the same ink
STAMPS_MORE = [
    "a passport ink stamp with a waving hand", "a passport ink stamp with a name badge", "a passport ink stamp with a shopping list on a clipboard", "a passport ink stamp with a teapot",
    "a passport ink stamp with a pile of coins", "a passport ink stamp with a cloud and an umbrella", "a passport ink stamp with an old television set", "a passport ink stamp with a folded restaurant menu card",
    "a passport ink stamp with a hammock between two palm trees", "a passport ink stamp with a picture postcard", "a passport ink stamp with a smartphone showing a play triangle", "a passport ink stamp with a pair of dice",
    "a passport ink stamp with a photo camera", "a passport ink stamp with a basket of fruit", "a passport ink stamp with a calendar page", "a passport ink stamp with a folded newspaper",
    "a passport ink stamp with a pin board and notes", "a passport ink stamp with two hands shaking", "a passport ink stamp with a classical museum with columns", "a passport ink stamp with a parcel box and a curved arrow",
    "a passport ink stamp with a suitcase", "a passport ink stamp with a vintage microphone", "a passport ink stamp with five small stars", "a passport ink stamp with a school chalkboard",
    "a passport ink stamp with a film clapperboard", "a passport ink stamp with balance scales", "a passport ink stamp with a thick novel and a ribbon bookmark", "a passport ink stamp with a lectern",
    "a passport ink stamp with a jester hat", "a passport ink stamp with a typewriter", "a passport ink stamp with a campfire", "a passport ink stamp with a light bulb",
    "a passport ink stamp with a necktie", "a passport ink stamp with two arrows chasing each other in a circle", "a passport ink stamp with headphones", "a passport ink stamp with a megaphone",
    "a passport ink stamp with a sun rising over the sea", "a passport ink stamp with an easel and a chart", "a passport ink stamp with a fountain pen", "a passport ink stamp with an old radio set",
    "a passport ink stamp with sunglasses", "a passport ink stamp with two theatre masks", "a passport ink stamp with a laurel wreath", "a passport ink stamp with a lifebuoy",
    "a passport ink stamp with a marble bust of a poet", "a passport ink stamp with a jack-in-the-box", "a passport ink stamp with a round table and chairs", "a passport ink stamp with a scroll and a quill",
]


def sad(s):
    return HEAD + f"""Image: one sprite for a cozy language-learning app: the creature from the attached sprite sheet (the living form of the word «{s['word']}», {s['en']}: {s['desc']}), grown up as in its third cell.
{STYLE.replace("a moon cat", "this very creature")}
Layout: one square image on a flat solid pure magenta (#FF00FF) background, the creature centered, about 70% of the image, nothing touching the borders. No text, no letters, no shadows on the background, no other objects.
Pose: sitting, sad and pleading: big glossy eyes brimming with tears, two clear light-blue tears rolling down its cheeks, a wobbly little frown, ears or head drooping, front paws together at the chest. Sweet and a bit dramatic, not scary.
Exactly the same character, colours and markings as in the attached sheet, facing three-quarters right; exactly four legs."""


JOBS = {}
for s in S:
    JOBS["pet_" + s["key"]] = (pet(s), True)
    JOBS["sad_" + s["key"]] = (sad(s), OUT / f"pet_{s['key']}.png")
for i, part in enumerate(EGG_SHEETS):
    JOBS[f"eggs{i}"] = (eggs(part), False)
for lang in TOWNS:
    JOBS["town_" + lang] = (town(lang), False)
    JOBS["bld_" + lang] = (buildings(lang), False)
JOBS["icons"] = (objects("a sprite sheet of 16 chunky pixel-art interface icons for a cozy language-learning app, bold readable silhouettes.", 4, 4, [t for _, t in ICONS]), False)
ICONS2 = ["a green parrot sitting, beak open as if repeating a word", "a small notebook diary with a little bar chart drawn on its open page",
          "a small brass ship anchor", "a stack of three old books with a ribbon bookmark", "a glowing light bulb", "a small hourglass with sand",
          "a brass compass", "a magnifying glass"]
JOBS["icons2"] = (objects("a sprite sheet of 8 chunky pixel-art interface icons for a cozy language-learning app, bold readable silhouettes.", 4, 2, ICONS2), False)
CHAPTERS = [
    "two speech bubbles", "a cosy little house with a heart on the door", "a croissant and a round loaf of bread", "a wicker basket with fruit and vegetables",
    "a wooden street signpost with blank arrows", "a small red locomotive", "an alarm clock beside a tear-off calendar (blank page)", "a guitar",
    "a striped scarf and an umbrella", "a brass hotel room key with a blank tag", "a shopping bag with a dress on a hanger", "a cooking pot with a wooden spoon",
    "a stethoscope and a medicine bottle", "a travel suitcase with blank stickers", "a folded paper map with a red pin", "a photo camera with two photos",
    "a leather briefcase", "a tree half green and half autumn orange", "a football and a tennis racket", "an envelope with a red wax seal",
    "an old photo album", "two hearts", "a graduation cap on a stack of books", "a neck tie and a sheet of paper with blank lines",
    "a newspaper and a smartphone", "a green leaf with tiny city buildings", "a festive paper lantern with confetti", "a suitcase with a broken handle and a stopwatch",
    "a red apple and a small dumbbell", "a film reel and an open book", "a wooden lectern with a microphone", "a balance scale",
    "a microscope", "a piggy bank with gold coins", "a judge's gavel", "a painter's palette with a brush",
    "an old rolled parchment scroll", "a laptop with a small envelope above it", "a globe on a stand", "a lotus flower",
    "a magic oil lamp", "a top hat and a bow tie", "a fountain pen on a stack of papers", "a ballot box",
    "a smiling theatre mask", "a classical marble bust", "a vintage microphone", "two hands shaking",
    "a small hedge maze", "a quill pen and an ink pot",
]
for i in range(0, len(CHAPTERS), 16):
    part = CHAPTERS[i:i + 16]
    JOBS[f"chap{i // 16}"] = (objects("a sprite sheet of 16 clear charming pixel-art emblems for the chapters of a language course, each instantly recognisable.", 4, 4, part + ["a small star"] * (16 - len(part))), False)
SECTIONS = [s for v in json.loads((ROOT / "app" / "src" / "main" / "assets" / "course" / "sections.json").read_text(encoding="utf-8")).values() for s in v]
for i in range(0, len(SECTIONS), 16):
    part = [s["art"] for s in SECTIONS[i:i + 16]]
    JOBS[f"sec{i // 16}"] = (objects("a sprite sheet of 16 small clear charming pixel-art emblems for the sections of a language course, each instantly recognisable, simple bold shapes that read at 48 px.", 4, 4, part + ["a small star"] * (16 - len(part))), False)
VIGNETTE = (
    "Style: detailed 16-bit pixel art like a modern cozy indie game, crisp pixels, 3-4 tone shading ramps, soft warm light. " + PALETTE + " "
    "The actors are small cute round fluffy creatures (living spirits of words, invented, not real animals, two eyes, simple limbs) in a cosy little town; no humans. "
    "Every sign, paper and screen is blank: no text, no letters, no numbers anywhere."
)
for i in range(0, len(SECTIONS), 4):
    part = SECTIONS[i:i + 4]
    listed = "\n".join(f"{k + 1}) a little scene for «{s['title']['en']}»: {s['about']} – {s['art']} appears somewhere in it" for k, s in enumerate(part))
    JOBS[f"scn{i // 4}"] = (HEAD + f"""Image: four separate square vignettes for the story lessons of a cozy language-learning app, in a 2 x 2 grid, square overall, separated by straight white gutters about 3% wide; each vignette fills its square edge to edge.
{VIGNETTE}
Each vignette shows one small everyday situation clearly, with one or two creatures doing it, seen from the front like a 2D game.
Vignettes (left to right, top to bottom):
{listed}""", False)
from banners import BANNERS  # noqa: E402
for _kind, _items in BANNERS.items():
    _listed = "\n".join(f"{k + 1}) {t}" for k, t in enumerate(_items))
    JOBS[f"ban_{_kind}"] = (HEAD + f"""Image: ten separate wide banner pictures for the tasks of a cozy language-learning app, laid out as 2 columns x 5 rows; each picture is exactly twice as wide as it is tall and fills its rectangle edge to edge; the pictures are separated by straight pure white (#FFFFFF) gutters about 3% of the image wide, with a white margin of the same width around the sheet.
{VIGNETTE}
Each picture is one calm little scene with one or two creatures, seen from the front like a 2D game, with its own background, leaving some quiet space around the action.
Pictures (left to right, top to bottom):
{_listed}""", False)
DECOR_STYLE = ("Style: hand-placed pixel art like a classic early-1990s point-and-click adventure game: a strict limited palette, flat colour areas with careful manual dithering, "
               "no smooth gradients, no glow, chunky readable shapes, a thin dark outline. " + PALETTE + " Plain inanimate objects: no faces, no eyes.")
JOBS["feather"] = (objects("a sprite sheet of 4 coin-like currency icons for a cozy language-learning app: a single soft quill feather, warm cream and gold with a touch of teal at the tip, bold readable silhouette that reads at 24 px.", 2, 2,
    ["a single quill feather tilted 30 degrees", "the same feather, slightly curved", "the same feather with a tiny sparkle", "two feathers crossed"]).replace(OBJ, DECOR_STYLE), False)
JOBS["decor"] = (objects("a sprite sheet of 16 cozy decorations for a garden terrace, all seen side-on from the same slightly-above eye level like a 2D game, each standing upright on its own base.", 4, 4, DECOR).replace(OBJ, DECOR_STYLE), False)
JOBS["stamps"] = (objects("a sprite sheet of 16 round and rectangular passport ink stamps in faded red, blue and green ink, slightly irregular like real rubber stamps.", 4, 4, STAMPS), False)
for _i in range(0, len(STAMPS_MORE), 16):
    JOBS[f"stamps{_i // 16 + 2}"] = (objects("a sprite sheet of 16 round and rectangular passport ink stamps in faded red, blue and green ink, slightly irregular like real rubber stamps.", 4, 4, STAMPS_MORE[_i:_i + 16]), False)
OBJ_PEOPLE = (
    "Style: detailed 16-bit pixel art like a modern cozy indie game, crisp pixels, clean dark outline, 3-4 tone shading ramps. " + PALETTE + " "
    "Inanimate objects have NO faces. People are cute small chibi figures (big head, simple dot eyes, rosy cheeks), full body, "
    "each with the clothes or props that make the word obvious; an action is shown by one person clearly doing it. "
    "Never use magenta or hot pink anywhere in the pictures (pink things are soft peach-pink)."
)
for i in range(0, len(PICS), 16):
    _items = [t for _, t in PICS[i:i + 16]]
    _title = "a sprite sheet of 16 simple clear pictures for vocabulary flash cards, each instantly recognisable."
    JOBS[f"pics{i // 16}"] = (objects(_title, 4, 4, _items) if i < 128 else objects(_title, 4, 4, _items).replace(OBJ, OBJ_PEOPLE), False)
JOBS["appicon"] = (HEAD + """Image: an app icon, square 1:1, the picture fills the whole square edge to edge (no border, no rounded corners, no text, no letters).
Subject: in detailed 16-bit pixel art like a modern cozy indie game, a small round fluffy golden-cream creature with sun spots on its fur and two leaf sprouts on its head sitting in a tiny wooden boat with a lit paper lantern on a pole; the figures are centred and fit inside the middle 60% of the square, big clear shapes that read at small size.
Background: flat calm deep teal water colour with two soft lighter ripple lines.
No sparkles, no rays, nothing else in the picture.""", True)

ICON_HEAD = HEAD + """Image: an app icon, square 1:1, the picture fills the whole square edge to edge (no border, no rounded corners, no text, no letters).
Style: detailed 16-bit pixel art like a modern cozy indie game; the figures are centred and fit inside the middle 60% of the square, big clear shapes that read at small size.
"""
ICON_TAIL = " No water, no boat, no sparkles, no rays, nothing else in the picture."
ICON_VARIANTS = {
    "a": "Subject: a small round fluffy golden-cream creature with sun spots on its fur and two leaf sprouts on its head, smiling, holding a big soft cream quill feather like a flag. Background: flat warm coral-orange with a faint lighter circle behind the creature.",
    "b": "Subject: a small round fluffy golden-cream creature with sun spots on its fur and two leaf sprouts on its head peeking happily out of the round window of a tiny cosy cottage with a red roof and a warm lit window. Background: flat soft sky blue.",
    "c": "Subject: two small word-spirit creatures side by side greeting each other: a round fluffy golden-cream one with leaf sprouts and a small round mint-green one with a tiny flower, a blank white speech bubble with no letters above them. Background: flat sunny yellow.",
    "d": "Subject: a small round fluffy golden-cream creature with sun spots on its fur and two leaf sprouts on its head sitting on top of an open book whose pages curl up like little waves, a cream quill feather tucked behind its sprout. Background: flat deep teal with a faint lighter circle behind the creature.",
}
# second round (2026-12-05): close-ups, fewer things, bolder shapes for 48 px
ICON_VARIANTS.update({
    "e": "Subject: a close-up of a small round fluffy golden-cream creature with sun spots on its fur and two leaf sprouts on its head, filling most of the middle of the square, mouth open as if saying its first word, a small blank cream speech bubble with no letters floating at its upper right. Background: flat deep teal.",
    "f": "Subject: a small round fluffy golden-cream creature with sun spots on its fur and two leaf sprouts on its head, sitting and holding a glowing paper lantern in both paws, warm light on its face. Background: flat dusk indigo-teal with three tiny pixel stars.",
    "g": "Subject: a small round fluffy golden-cream creature with sun spots on its fur and two leaf sprouts on its head, hatching from a big cream egg with a teal zigzag band, the top half of the shell resting on its head like a hat, delighted. Background: flat warm coral.",
    "h": "Subject: a small round fluffy golden-cream creature with sun spots on its fur and two leaf sprouts on its head and a small mint-green round creature with a tiny flower, cheek to cheek, both smiling, one shared blank cream speech bubble with no letters above them. Background: flat deep teal with a faint lighter circle behind them.",
})
# the talking one again, clean fur: the sun spots read as stains at icon size
_CLEAN = ("a close-up of a small round fluffy creature with clean, even, plain golden-cream fur (one single fur colour, no spots, no patches, "
          "no markings, no stains, no pattern on the body at all, only soft fluffy shading) and two green leaf sprouts on its head, "
          "rosy cheeks, filling most of the middle of the square, mouth open as if saying its first word, "
          "a small blank cream speech bubble with no letters floating at its upper right")
ICON_VARIANTS.update({
    "e2": f"Subject: {_CLEAN}. Background: flat deep teal.",
    "e3": f"Subject: {_CLEAN}; simple bold pixel shapes with a clean dark outline and few colours. Background: flat deep teal.",
})
for _k, _v in ICON_VARIANTS.items():
    JOBS[f"appicon_{_k}"] = (ICON_HEAD + _v + ICON_TAIL, True)

NAV = ["a tiny cosy cottage with a red tiled roof, a little chimney and one warm lit window",
       "a wooden signpost with two arrow boards pointing opposite ways, standing on a small tuft of grass",
       "a small stack of two study flash cards, the top card cream with a gold star on it",
       "a single round paw print of a cute fluffy creature, warm peach-orange pads"]
NAV_EXTRA = ("These are tab-bar icons that must read at 28 px: big chunky simple silhouettes, low detail, thick dark outline, "
             "the same pixel size, outline colour and shading as the creatures in the attached reference sheet, so they look like part of the same game.")
JOBS["nav"] = (objects("a sprite sheet of 4 tab-bar icons for a cozy language-learning app with pixel-art pets.", 2, 2, NAV, NAV_EXTRA), True)
JOBS["nav2"] = JOBS["nav"]

# postcards: one sheet of twelve little scenes per language, in the town's pixel style
CARD_LANGS = ["en", "es", "de", "ja", "it", "ko", "zh", "ru", "pt", "fr", "tr",
              "ar", "hi", "nl", "pl", "sv",
              "el", "id", "vi", "uk", "he", "th", "no", "cs", "da", "fi"]


def cards(lang):
    data = json.loads((ROOT / "app" / "src" / "main" / "assets" / "postcards" / f"{lang}.json").read_text(encoding="utf-8"))
    listed = "\n".join(f"{i + 1}) {c['art']}" for i, c in enumerate(data[:12]))
    return HEAD + f"""Image: twelve small square picture postcards of {TOWNS[lang].split(':')[0].split(' on ')[0]} for a cozy language-learning app, laid out as a grid of 4 columns x 3 rows.
{SCENE}
Layout: 4 columns x 3 rows of equal SQUARE pictures, each filling its square edge to edge, separated by straight pure white (#FFFFFF) gutters about 4% of the image wide, and a white margin of the same width around the whole sheet. No frames inside the pictures, no rounded corners, no stamps.
Each picture is a complete little scene with its own background and sky, like a vintage travel postcard in pixel art.
No text, no letters, no numbers, no signs with writing, no signature. People may appear only small and simple in the distance.
Pictures in order (left to right, top to bottom):
{listed}"""


for _l in CARD_LANGS:
    if not (ROOT / "app" / "src" / "main" / "assets" / "postcards" / f"{_l}.json").exists():
        continue
    JOBS[f"cards_{_l}"] = (cards(_l), False)


def image_of(output):
    m = re.search(r"session id:\s*([0-9a-f-]+)", output)
    if not m:
        return None
    pngs = sorted((GEN / m.group(1)).glob("*.png"), key=lambda p: p.stat().st_mtime)
    return pngs[-1] if pngs else None


def run(name):
    prompt, ref = JOBS[name]
    dst = OUT / f"{name}.png"
    if dst.exists():
        print("skip", name, flush=True)
        return
    cmd = [shutil.which("codex.cmd") or shutil.which("codex") or "codex", "exec", "--skip-git-repo-check", "--sandbox", "read-only"]
    if ref:
        cmd += ["-i", str(REF if ref is True else ref)]
    cmd += ["-"]
    r = None
    for _ in range(2):
        r = subprocess.run(cmd, input=prompt, text=True, encoding="utf-8", errors="replace", capture_output=True, cwd=str(ROOT))
        p = image_of((r.stdout or "") + (r.stderr or ""))
        if p is not None:
            shutil.copy(p, dst)
            print("ok", name, flush=True)
            return
    print("FAIL", name, (r.stdout or "")[-300:], (r.stderr or "")[-300:], flush=True)


def main():
    OUT.mkdir(parents=True, exist_ok=True)
    args = sys.argv[1:]
    if args == ["--list"]:
        print("\n".join(JOBS))
        return
    names = [k for k in JOBS if not args or k in args or any(a.endswith("*") and k.startswith(a[:-1]) for a in args)]
    with ThreadPoolExecutor(4) as ex:
        list(ex.map(run, names))


if __name__ == "__main__":
    main()
