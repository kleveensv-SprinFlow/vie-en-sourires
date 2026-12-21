# Illustrations des cartes : planches 5×4 générées par Codex CLI, puis découpées.
# Usage : python tools/gen_art.py <dossier_de_travail> [modèle_codex] [numéros de planches à refaire]
import json, os, re, subprocess, sys
from concurrent.futures import ThreadPoolExecutor
from PIL import Image, ImageChops, ImageOps

ROOT = os.path.join(os.path.dirname(__file__), '..', 'app', 'src', 'main')
OUT = os.path.join(ROOT, 'assets', 'art')
# Qui doit apparaître sur l'image, selon la famille de la carte.
PEOPLE = {'metier', 'rencontre', 'union', 'enfant', 'famille'}
THINGS = {'animal': 'the animal alone', 'nature': 'the animal or nature element alone', 'maison': 'the house or home alone',
          'luxe': 'the place or object alone', 'voyage': 'the destination, landscape or vehicle alone',
          'aventure': 'the destination, landscape or vehicle alone', 'achat': 'the object alone',
          'revenu': 'money and objects alone', 'etudes': 'study objects alone', 'malus': 'a dramatic symbolic object or situation',
          'speciale': 'a magical symbolic object or sky effect', 'transition': 'a symbolic object or place'}

def cards():
    art = json.loads(re.search(r'const ART=(\{.*?\});', open(os.path.join(ROOT, 'assets', 'cards-art.js'), encoding='utf-8').read(), re.S).group(1))
    kt = open(os.path.join(ROOT, 'java/com/vieensourires/tv/game/Catalogue.kt'), encoding='utf-8').read()
    for cid, title in re.findall(r'CardType\("([^"]+)", "([^"]+)"', kt):
        icon, cat = art[cid]
        show = 'one or two characters' if cat in PEOPLE else THINGS.get(cat, 'the object, animal or place alone, a character only if the card is about a person')
        yield dict(id=cid, title=title, icon=icon, show=show)

def prompt(sheet):
    cells = ' '.join(f"Cell {i+1}: card \"{c['title']}\" (hint: {c['icon']}; show {c['show']})." for i, c in enumerate(sheet))
    return ("Use your built-in image generation tool to create ONE landscape image (1536x1024), then copy it into the current directory as sheet.png. "
            "The image is a contact sheet of exactly 20 separate pictures in a strict grid of 5 columns x 4 rows of equal cells, "
            "touching edge to edge, no gaps, absolutely no text, letters or numbers anywhere. "
            "Unified style for every picture: original Japanese shonen action manga / anime illustration, crisp black ink line art, "
            "cel shading, vivid saturated colours, energetic composition. Any character is a brand new original design, family friendly: "
            "never an existing manga or anime character, no ninja headbands, village symbols or franchise emblems. "
            "Very important: follow the 'show' instruction of each cell. When it says alone, draw NO people at all, "
            "just a big clear house, animal, object or place with a simple background, like a collectible card illustration. "
            "One clear main subject per cell, big, centred, fully inside its cell, readable at a glance. "
            "Card titles are French and only tell you what to draw, never write them. Cells in reading order (left to right, top to bottom). "
            + cells + (" Remaining cells: a plain soft background." if len(sheet) < 20 else ""))

def seams(im, parts, axis):
    """Les cases ne sont pas toujours égales : on cherche la vraie séparation près de la position attendue."""
    grey = im.convert('L')
    if axis == 0:
        grey = grey.transpose(Image.TRANSPOSE)
    shifted = ImageChops.difference(grey.crop((0, 1, grey.width, grey.height)), grey.crop((0, 0, grey.width, grey.height - 1)))
    # Part de la ligne où la couleur change nettement d'un pixel à l'autre.
    edge = list(shifted.point(lambda v: 255 if v > 28 else 0).resize((1, shifted.height), Image.BOX).getdata())
    size, found = grey.height, [0]
    for k in range(1, parts):
        mid = round(size * k / parts)
        span = size // (parts * 7)
        found.append(max(range(mid - span, mid + span), key=lambda y: (edge[y], -abs(y - mid))) + 1)
    return found + [size]

def run(job):
    n, sheet, work, model = job
    d = os.path.join(work, f'sheet{n:02d}')
    os.makedirs(d, exist_ok=True)
    png = os.path.join(d, 'sheet.png')
    if not os.path.exists(png):
        with open(os.path.join(d, 'log.txt'), 'w', encoding='utf-8') as log:
            try:
                subprocess.run(['codex.cmd' if os.name == 'nt' else 'codex', 'exec', '--skip-git-repo-check', '-s', 'workspace-write', '-m', model, '-'],
                               cwd=d, input=prompt(sheet), text=True, encoding='utf-8', stdout=log, stderr=log, timeout=900)
            except subprocess.TimeoutExpired:
                pass
    if not os.path.exists(png):
        print('planche', n, 'ÉCHEC', flush=True)
        return
    im = Image.open(png).convert('RGB')
    xs, ys = seams(im, 5, 0), seams(im, 4, 1)
    for i, c in enumerate(sheet):
        col, row = i % 5, i // 5
        # Petite marge pour ne pas mordre sur la voisine, puis recadrage en 6:5 (384×320).
        box = (xs[col] + 6, ys[row] + 6, xs[col + 1] - 6, ys[row + 1] - 6)
        ImageOps.fit(im.crop(box), (384, 320), Image.LANCZOS, centering=(.5, .35)).save(os.path.join(OUT, c['id'] + '.webp'), quality=84)
    print('planche', n, 'ok', flush=True)

if __name__ == '__main__':
    work, model = sys.argv[1], sys.argv[2] if len(sys.argv) > 2 else 'gpt-6.1-sol'
    only = [int(a) for a in sys.argv[3:]]
    os.makedirs(OUT, exist_ok=True)
    all_cards = list(cards())
    sheets = [all_cards[i:i + 20] for i in range(0, len(all_cards), 20)]
    print(len(all_cards), 'cartes,', len(sheets), 'planches', flush=True)
    with ThreadPoolExecutor(4) as pool:
        list(pool.map(run, [(n, s, work, model) for n, s in enumerate(sheets) if not only or n in only]))
