"""Picture words: one Codex-drawn picture per key, used by «picture and word» tasks.

Course words point at a picture with "pic": "<key>". Sheets are 4x4, in this order.
"""

PICS = [
    # food and drink
    ("apple", "a red apple"), ("bread", "a loaf of bread"), ("water", "a glass of water"), ("coffee", "a cup of coffee on a saucer"),
    ("tea", "a cup of tea with a tea bag string"), ("milk", "a bottle of milk"), ("cheese", "a wedge of cheese with holes"), ("egg", "a white egg"),
    ("fish", "a raw fish on a plate"), ("meat", "a raw steak"), ("rice", "a bowl of white rice"), ("soup", "a bowl of soup with a spoon"),
    ("cake", "a slice of layered cake"), ("banana", "a banana"), ("orange", "an orange fruit"), ("tomato", "a red tomato"),
    ("potato", "a potato"), ("carrot", "a carrot"), ("sugar", "a bowl of sugar cubes"), ("wine", "a glass of red wine"),
    ("beer", "a glass of beer"), ("juice", "a glass of orange juice"), ("icecream", "an ice cream cone"), ("salad", "a bowl of green salad"),
    ("chicken", "a roast chicken leg"), ("pizza", "a pizza"), ("sandwich", "a sandwich"), ("chocolate", "a bar of chocolate"),
    ("lemon", "a lemon"), ("grapes", "a bunch of grapes"), ("strawberry", "a strawberry"), ("pasta", "a plate of spaghetti"),
    # home and things
    ("house", "a small house"), ("door", "a wooden door"), ("window", "a window with curtains"), ("table", "a wooden table"),
    ("chair", "a wooden chair"), ("bed", "a bed with a pillow"), ("lamp", "a table lamp"), ("key", "a door key"),
    ("book", "a closed book"), ("pen", "a pen"), ("phone", "a smartphone"), ("computer", "a laptop"),
    ("bag", "a handbag"), ("clock", "a round wall clock with hands (no numbers)"), ("umbrella", "an open umbrella"), ("money", "a few coins and a banknote"),
    ("ticket", "a train ticket (no text)"), ("letter", "a sealed envelope"), ("newspaper", "a folded newspaper (squiggles, no real text)"), ("glasses", "a pair of glasses"),
    ("cup", "an empty mug"), ("plate", "an empty plate"), ("spoon", "a spoon"), ("knife", "a table knife and a fork"),
    ("bottle", "an empty glass bottle"), ("box", "a cardboard box"), ("picture", "a framed landscape picture"), ("sofa", "a sofa"),
    ("television", "a television set"), ("fridge", "a fridge"), ("shower", "a shower head with water"), ("toothbrush", "a toothbrush"),
    # town and travel
    ("car", "a small car"), ("bus", "a city bus"), ("train", "a train"), ("bicycle", "a bicycle"),
    ("plane", "an airplane"), ("boat", "a small boat"), ("taxi", "a taxi car"), ("map", "a folded map"),
    ("suitcase", "a suitcase"), ("passport", "a passport (no text)"), ("camera", "a camera"), ("bridge", "a small stone bridge"),
    ("shop", "a small shop front with an awning (no text)"), ("school", "a school building with a bell"), ("hospital", "a hospital building with a red cross"), ("church", "a small church"),
    # clothes
    ("shirt", "a shirt"), ("shoes", "a pair of shoes"), ("hat", "a hat"), ("dress", "a dress"),
    ("coat", "a winter coat"), ("trousers", "a pair of trousers"), ("socks", "a pair of socks"), ("scarf", "a scarf"),
    # nature and weather
    ("sun", "the sun"), ("moon", "a crescent moon"), ("rain", "a cloud with rain"), ("snow", "a snowflake"),
    ("tree", "a tree"), ("flower", "a flower"), ("mountain", "a mountain"), ("sea", "a sea wave"),
    ("star", "a star"), ("cloud", "a white cloud"), ("fire", "a campfire"), ("leaf", "an autumn leaf"),
    # animals
    ("dog", "a dog"), ("cat", "a cat"), ("bird", "a small bird"), ("horse", "a horse"),
    ("cow", "a cow"), ("mouse", "a mouse"), ("rabbit", "a rabbit"), ("bear", "a bear"),
    # people and body
    ("hand", "a hand waving"), ("eye", "an eye"), ("heart", "a red heart"), ("baby", "a baby in a blanket"),
    ("ball", "a ball"), ("guitar", "a guitar"), ("gift", "a gift box with a ribbon"), ("bell", "a bell"),
    # more things
    ("pear", "a pear"), ("onion", "an onion"), ("salt", "a salt shaker"), ("butter", "a block of butter on a dish"),
    ("soap", "a bar of soap"), ("towel", "a folded towel"), ("mirror", "a round mirror"), ("notebook", "a spiral notebook"),
    ("watch", "a wristwatch (no numbers)"), ("ring", "a gold ring"), ("candle", "a lit candle"), ("kite", "a kite"),
]

assert len(PICS) % 16 == 0, len(PICS)
KEYS = [k for k, _ in PICS]


def _more():
    """The second batch (pics_more.tsv): (key, brief) pairs, and every english gloss that points at a picture."""
    import pathlib
    pairs, gloss, same = [], {}, False
    for line in (pathlib.Path(__file__).parent / "pics_more.tsv").read_text(encoding="utf-8").splitlines():
        if line.startswith("#same") or line.startswith("#code"):
            same = True  # drawn by tools/colours.py, or an existing picture: glosses only
            continue
        if not line.strip() or line.startswith("#"):
            continue
        p = line.split("\t")
        if not same:
            pairs.append((p[0], p[2]))
        for g in p[1].split("|"):
            gloss[g.strip().lower()] = p[0]
    return pairs, gloss


MORE, GLOSS = _more()
PICS = PICS + MORE
KEYS = [k for k, _ in PICS]
assert len(PICS) % 16 == 0, len(PICS)
