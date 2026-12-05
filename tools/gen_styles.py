"""Trial backgrounds in several atmospheric styles, for choosing one (art/sheets/style_<k>_<lang>.png).

    python tools/gen_styles.py fr            # all styles for Paris
    python tools/gen_styles.py fr A C        # only these styles
"""
import sys
from concurrent.futures import ThreadPoolExecutor

import gen_art as g

PLACES = {
    "en": ("London: Big Ben and the Houses of Parliament, Tower Bridge, the dome of St Paul's, rows of brick terraced houses with chimney pots, the Thames winding between them",
           "a grassy park hilltop: an old cast-iron lamp post on the left, a wooden park bench at one side, a red telephone box at the far right edge"),
    "es": ("Seville: the Giralda bell tower and the cathedral, the Torre del Oro by the Guadalquivir river, white-washed houses with terracotta roofs, palm trees",
           "a sunny rooftop terrace: a low white parapet faced with blue-and-white azulejo tiles along the far edge, terracotta pots of red geraniums, an orange tree in a big pot on the left"),
    "de": ("Cologne: the tall twin spires of the Gothic cathedral, the arched iron Hohenzollern railway bridge over the Rhine, narrow colourful old-town houses with stepped gables",
           "a grassy riverside meadow on the opposite bank: a low stone wall along the far edge, a lamp post on the left, a big chestnut tree at the left edge"),
    "ja": ("a Japanese town below snow-capped Mount Fuji: a red five-storey pagoda among pink cherry trees, dark-tiled wooden houses, a calm lake",
           "a hillside shrine terrace: a short stone path, a stone tōrō lantern on the left, a low wooden fence along the far edge, a cherry-blossom branch hanging into the top corner"),
    "it": ("Venice: the Grand Canal lined with colourful palazzi with arched windows, the stone Rialto bridge, the brick bell tower of Saint Mark, red-tiled roofs with funnel chimneys",
           "an altana, a wooden rooftop terrace above the roofs: flower boxes, a wooden railing along the far edge, a short laundry line on the left"),
    "ko": ("Seoul: the curved dark-tiled roofs of Gyeongbokgung palace and of a hanok village, green Namsan mountain with the slim N Seoul Tower, the city beyond",
           "the stone-paved courtyard of a hanok on a hill: a low tiled wall along the far edge, a big brown onggi clay jar on the left, a crooked pine tree at the left edge"),
    "zh": ("Guilin: tall green karst peaks, the winding Li river with a bamboo raft, a slim many-tiered pagoda, white-walled village houses with black tiled roofs",
           "a hillside tea terrace: a stone path, a low bamboo fence along the far edge, red paper lanterns on a wooden post on the left, a weeping willow at the left edge"),
    "ru": ("Moscow: the red brick Kremlin wall and towers with red stars, the colourful onion domes of Saint Basil's Cathedral, a white bell tower with a golden dome, the Moskva river",
           "a park terrace on a high riverside hill: white birch trees on the left, a cast-iron fence along the far edge, an old lamp post, a park bench at one side"),
    "pt": ("Lisbon: colourful houses with tiled facades on steep hills, São Jorge castle on top, the wide Tagus river, the red suspension bridge far off, a yellow tram on a street",
           "a miradouro viewpoint terrace: a black-and-white mosaic cobblestone pavement, a wrought-iron railing along the far edge, a jacaranda tree with purple blossom on the left"),
    "fr": ("Paris: the Eiffel Tower, cream Haussmann buildings with grey zinc mansard roofs and chimney pots, the towers of Notre-Dame far off, the Seine glinting between them",
           "a small grassy terrace at the top of Montmartre: old worn stone steps at one side, a low wrought-iron railing along the far edge, a single old street lamp on the left"),
}

STYLES = {
    "A": "Hand-painted gouache illustration like a classic European children's picture book: visible brush texture, soft edges, golden-hour light, warm haze over the city, long soft shadows, rich but harmonious colours, strong atmospheric perspective.",
    "B": "Lush hand-painted animated-film background art: huge sunlit cumulus clouds, a luminous sky, a crisp detailed city, saturated but natural colours, warm summer afternoon light, painterly but clean.",
    "C": "Atmospheric detailed 16-bit pixel art like a modern cozy indie game: crisp pixels, careful dithering in the sky, late-evening sunset glow, the first warm lit windows, layered depth with soft haze.",
    "D": "Loose watercolour with fine ink lines like a page from a travel sketchbook: wet washes bleeding softly, the paper texture showing, warm morning light, airy and luminous.",
    "E": "Painted digital illustration at blue hour just after sunset: deep blue sky with the first stars, warm glowing windows across the whole city, the landmark lit golden, the street lamp casting a warm pool of light on the ground.",
    "F": "Mid-century children's travel-book illustration from the late 1950s: flat opaque gouache shapes, a limited palette of about six colours, naive charming perspective, buildings simplified into playful blocks with tiny hand-drawn windows, visible dry-brush texture and off-white paper showing through, crayon-like line accents.",
    "G": "A colour linocut / woodblock print: bold hand-carved lines and gouge marks, only four flat ink colours plus the cream paper, slightly uneven ink coverage and a little misregistration between colours, strong graphic shapes, no gradients at all.",
    "H": "A risograph print in three spot inks (deep blue, warm red, mustard yellow) on cream paper: visible grain and halftone dots, inks overprinting into new colours, slightly misaligned layers, flat simplified shapes, bold and handmade.",
    "I": "Hand-placed pixel art like a classic early-1990s point-and-click adventure game background: a strict limited palette of about 32 colours, flat colour areas with careful manual dithering, no smooth gradients, no glow, no bloom, chunky readable shapes, low detail density.",
}

STRICT = ("Avoid everything that makes a picture look machine-made: no glow, no bloom, no lens flare, no light rays, no bokeh, no haze filter, "
          "no glossy surfaces, no photorealism, no hyper-detail, no airbrushed smooth gradients, no over-saturated sunset colours. "
          "Keep it deliberately simple and hand-made, with confident flat shapes and empty calm areas.")


def prompt(lang, k):
    city, near = PLACES[lang]
    return g.HEAD + f"""Image: a background for the main screen of a cozy mobile app, portrait 9:16, filling the whole image edge to edge (no frame, no border).
It must feel atmospheric and alive, like a moment you want to stay in – not a postcard, not a map, not a diagram.
Composition, seen from a viewpoint above the city:
- Top 12%: open sky only (interface buttons will cover it).
- From 12% to 55% of the height: the city spread out below and beyond: {city}. Signboards blank.
- From 55% to the bottom: the near foreground, {near}.
- From 56% to 68% of the height, across the middle, the ground is open, flat and uncluttered: three small creatures will stand there later. Below 68% the ground continues simply (buttons will cover it).
Style: {STYLES[k]}
{STRICT if k in "FGHI" else ""}
No water pier, no boats in the foreground. No animals, no creatures, no people, no text, no letters, no numbers, no signature, no watermark."""


def main():
    langs = sys.argv[1].split(",") if sys.argv[1] != "all" else list(PLACES)
    ks = sys.argv[2:] or list(STYLES)
    names = []
    for lang in langs:
        for k in ks:
            g.JOBS[f"style_{k}_{lang}"] = (prompt(lang, k), False)
            names.append(f"style_{k}_{lang}")
    g.OUT.mkdir(parents=True, exist_ok=True)
    with ThreadPoolExecutor(5) as ex:
        list(ex.map(g.run, names))


if __name__ == "__main__":
    main()
