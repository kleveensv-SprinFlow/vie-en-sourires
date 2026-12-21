"""Génère Catalogue.kt et cards-art.js à partir de CARTES-ET-REGLES.md (source unique).

Usage : python android-tv/tools/gen_cards.py
Les colonnes du document donnent les textes et les visuels ; la table RULES
ci-dessous traduit les conditions et effets pour le moteur.

req (toutes à remplir, '|' = ou) : etude1..3 nEtude2 job rev1..4 union unionOld
rencontre maison jardin foyer enfant animal chien moment voyage famille startup
equipe tech business creatif artiste entrepreneur instrument sportif course
sport2 crea3 adulte luxe dispute rencontreOuUnion
fx : u1..u3 (revenus) draw1 draw2 discard1 extra extraCrea coin loseJob
loseUnion loseRevenue replaceJob takeDiscard swapDiscard mirror tourbillon
swapVie steal all randHand perChild perAnimal loseStartup
mod:tag (+1 aux cartes suivantes) if:cond (+1 si) end:cond (+1 en fin)
"""
import json, pathlib, re

ROOT = pathlib.Path(__file__).resolve().parents[2]
EXT_IDS = {
    'Deck de base complet': 'base', 'Extension Famille élargie': 'famille',
    'Extension Carrière & Business': 'business', 'Extension Voyage & Aventure': 'aventure',
    'Extension Animaux & Nature': 'nature', 'Extension Maison & Luxe': 'luxe',
    'Extension Chance & Chaos': 'chaos', 'Extension Sport & Santé': 'sport',
    'Extension Créatif & Célébrité': 'creatif',
    'Extension Adulte coquin 18+ (optionnelle, non explicite)': 'adulte',
    'Extension Enfants & Famille douce': 'douce',
}
# id: (req ou cible, fx, tags, protège contre, soigne, type de malus)
RULES = {}
def r(cid, req='', fx='', tags='', guard='', cure='', kind=''):
    RULES[cid] = (req, fx, tags, guard, cure, kind)

r('etude-formation-express', tags='niv1'); r('etude-annee-passerelle', fx='draw1 discard1', tags='niv1')
r('etude-licence', tags='niv2'); r('etude-master', 'etude1', tags='niv3')
r('etude-doctorat', 'nEtude2', 'mod:metier3', 'niv3'); r('etude-ecole-art', tags='niv1 ecoleart')
r('etude-apprentissage', tags='niv1'); r('etude-langues', tags='niv1 langues')
r('metier-artisan', 'etude1'); r('metier-soignant', 'etude2', guard='any'); r('metier-enseignant', 'etude2', tags='enseignant')
r('metier-developpeur', 'etude2', tags='tech'); r('metier-cuisinier', 'etude1', 'mod:moment')
r('metier-architecte', 'etude3', 'mod:maison', 'metier3'); r('metier-juriste', 'etude3', tags='metier3', guard='any')
r('metier-entrepreneur', 'etude1', tags='business entrepreneur'); r('metier-sportif', tags='sportif sport')
r('metier-artiste', 'ecoleart|etude1', 'mod:creatif', 'artiste creatif')
r('revenu-premier-salaire', 'job', 'u1'); r('revenu-regulier', 'job', 'u1'); r('revenu-prime', 'job', 'u2')
r('revenu-promotion', 'job rev1', 'u1'); r('revenu-freelance', 'job', 'u1 draw1')
r('revenu-epargne', 'rev1', 'u1', guard='revenu'); r('revenu-heritage', fx='u3'); r('revenu-vente-reussie', 'job', 'u2')
r('rencontre-cafe'); r('rencontre-voyage', fx='if:voyage'); r('rencontre-amis'); r('rencontre-travail', 'job')
r('rencontre-sport', fx='mod:sport')
r('union-ceremonie', 'rencontre'); r('union-pacs', 'rencontre', tags='pacs'); r('union-mariage-intime', 'rencontre rev1', 'mod:moment')
r('union-renouvellement', 'unionOld', cure='couple', tags='renouvellement')
r('enfant-arrivee', 'union', tags='enfant famille'); r('enfant-jumeaux', 'union', tags='enfant famille')
r('enfant-adoption', 'union|maison', tags='enfant famille'); r('enfant-premier-pas', 'enfant', 'if:maison', 'famille')
r('enfant-reussite', 'enfant', tags='famille')
r('animal-chien', tags='chien', guard='fatigue'); r('animal-chat', fx='chat'); r('animal-oiseau')
r('animal-poisson', guard='stress', cure='stress'); r('animal-cheval', 'rev1', 'mod:voyage')
r('maison-studio', 'rev1'); r('maison-appartement', 'rev2', tags='appart'); r('maison-jardin', 'rev3', 'mod:animal', 'jardin')
r('maison-campagne', 'rev3', 'mod:moment'); r('maison-loft', 'rev3 creatif|rev3 tech')
r('voyage-weekend', 'rev1'); r('voyage-grand', 'rev2'); r('voyage-roadtrip', 'rev1', 'if:union'); r('voyage-ile', 'rev3')
r('achat-velo', 'rev1'); r('achat-voiture', 'rev2', 'mod:voyage'); r('achat-instrument', 'rev1', 'mod:moment', 'instrument creatif')
r('achat-bibliotheque', 'rev1', 'mod:etudes'); r('achat-jardinage', 'maison')
r('moment-famille'); r('moment-amitie', guard='moral'); r('moment-anniversaire', fx='draw1'); r('moment-reussite-perso')
r('malus-panne', kind='materiel'); r('malus-fatigue', kind='fatigue sante'); r('malus-facture', 'rev1', kind='revenu')
r('malus-retard', fx='randHand', kind='stress'); r('malus-dispute', 'rencontreOuUnion', kind='couple moral dispute')
r('malus-blessure', kind='sante')
r('speciale-coup-pouce', fx='draw1'); r('speciale-nouveau-depart', fx='draw2 discard1'); r('speciale-etoile', fx='takeDiscard')
r('speciale-arc-ciel', fx='perAnimal'); r('speciale-protection', guard='any'); r('speciale-echange', fx='swapDiscard')
r('transition-demission', 'job', 'loseJob draw2'); r('transition-reorientation', 'job|etude1', 'replaceJob')
r('transition-separation', 'union', 'loseUnion draw2'); r('transition-divorce', 'union', 'loseUnion loseRevenue draw2')
r('transition-sabbatique', 'job', 'mod:voyage', 'sabbatique', guard='burnout', cure='burnout')
r('transition-retraite', 'job rev3', 'end:maison')
r('fam-grands-parents', fx='perChild', tags='famille'); r('fam-cousinade', fx='draw1', tags='famille')
r('fam-belle-famille', 'union', tags='famille'); r('fam-parrain', 'enfant', tags='famille'); r('fam-repas-dimanche', tags='famille')
r('fam-album', 'moment', 'mod:moment', 'famille'); r('fam-aide-parents', 'rev1', tags='famille', guard='famille')
r('fam-fete-voisins', 'maison', tags='famille'); r('fam-bebe-surprise', 'union', 'discard1', 'enfant famille')
r('fam-adolescent', 'enfant', tags='famille'); r('fam-reconciliation', 'dispute|famille', tags='famille', cure='any')
r('fam-maison-familiale', 'maison famille', tags='famille')
r('biz-startup', 'tech|business', 'mod:revenu', 'startup business'); r('biz-client-majeur', 'job', 'u2')
r('biz-equipe', 'startup|entrepreneur', tags='equipe'); r('biz-bureau', 'rev2'); r('biz-investisseur', 'startup', 'u3')
r('biz-echec-utile', 'job', 'draw2 discard1'); r('biz-burnout', 'job', kind='burnout stress sante')
r('biz-concurrent', 'entrepreneur|startup', 'randHand', kind='travail'); r('biz-prix', 'metier3|startup')
r('biz-formation-equipe', 'job'); r('biz-vente-entreprise', 'startup equipe', 'loseStartup'); r('biz-teletravail', 'tech', 'mod:maison')
for c in ('voy-train-nuit', 'voy-montagne'): r(c, 'rev1')
for c in ('voy-desert', 'voy-plongee', 'voy-aurore'): r(c, 'rev2')
r('voy-tour-monde', 'rev4', 'end:langues'); r('voy-perdu', 'voyage', 'draw1'); r('voy-rencontre-locale', 'voyage')
r('voy-photo-legendaire', 'voyage'); r('voy-tempete', 'voyage', kind='voyage'); r('voy-sac-perdu', 'voyage', 'randHand', kind='voyage')
r('voy-pelerinage', guard='fatigue', cure='fatigue')
r('nat-refuge', tags='animal'); r('nat-jardin-partage', 'maison'); r('nat-ruche', 'jardin')
r('nat-foret', guard='fatigue', cure='fatigue'); r('nat-veterinaire', 'animal', guard='animal'); r('nat-animal-rare', 'animal', tags='animal')
r('nat-potager', 'jardin', 'mod:moment'); r('nat-orage', 'maison', kind='maison'); r('nat-escapade-chien', 'chien', 'randHand', kind='animal')
r('nat-oiseaux', 'maison'); r('nat-lac', 'rev3', tags='maison'); r('nat-protection', 'animal', guard='animal')
r('luxe-renovation', 'maison'); r('luxe-terrasse', 'maison'); r('luxe-piscine', 'maison rev3')
r('luxe-cuisine-chef', 'maison rev2', 'mod:moment'); r('luxe-voiture-collection', 'rev3'); r('luxe-montre')
r('luxe-oeuvre-art', 'rev2'); r('luxe-weekend-spa', 'rev2', guard='fatigue', cure='fatigue')
r('luxe-dette', 'maison|luxe', kind='maison'); r('luxe-voisin-bruyant', 'maison', kind='maison')
r('luxe-maison-reve', 'maison rev4', tags='maison'); r('luxe-deco', 'maison')
r('chaos-loterie', fx='u3'); r('chaos-rencontre-imprevue', tags='rencontre'); r('chaos-echange-vies', fx='swapVie')
r('chaos-tourbillon', fx='tourbillon'); r('chaos-miroir', fx='mirror'); r('chaos-retournement', 'malusRecu', 'draw2', cure='any')
r('chaos-panne-generale', fx='all', kind='materiel'); r('chaos-rumeur', kind='moral rumeur')
r('chaos-tresor', 'maison', 'u2'); r('chaos-double-tour', fx='extra'); r('chaos-vol-carte', fx='steal', kind='vol')
r('chaos-bonne-etoile', guard='any')
r('sport-course', tags='course'); r('sport-marathon', 'course'); r('sport-coach', 'rev1', 'mod:sport')
r('sport-sommeil', guard='fatigue', cure='fatigue'); r('sport-nutrition'); r('sport-blessure', 'sportif|course', kind='sante')
r('sport-victoire', 'course'); r('sport-equipe', fx='mod:moment'); r('sport-yoga', guard='stress', cure='stress')
r('sport-record', 'course|sportif'); r('sport-surentrainement', 'sport', kind='sante'); r('sport-sante-fer', 'sport2', guard='sante')
r('crea-premier-concert', 'artiste|instrument'); r('crea-livre', 'artiste|etude1'); r('crea-viral', fx='draw1')
r('crea-expo', 'artiste'); r('crea-fans', 'creatif'); r('crea-scandale', 'creatif', kind='moral'); r('crea-prix', 'creatif')
r('crea-collab', 'artiste'); r('crea-studio', 'rev2'); r('crea-inspiration', fx='draw2 extraCrea')
r('crea-burnout-creatif', 'artiste', 'randHand', kind='stress moral'); r('crea-legende', 'crea3')
r('adulte-regard', 'rencontreOuUnion', 'mod:adulte'); r('adulte-diner-chandelles', 'rencontreOuUnion')
r('adulte-weekend-amoureux', 'union rev1'); r('adulte-danse-lente', 'rencontreOuUnion')
r('adulte-message-nocturne', 'rencontre', 'draw1'); r('adulte-surprise', 'union'); r('adulte-bain-moussant', 'maison', guard='fatigue', cure='fatigue')
r('adulte-jeu-de-role-doux', 'union'); r('adulte-desir-partage', 'union', guard='dispute'); r('adulte-lendemain-tendre', 'adulte')
r('adulte-jalousie', 'union', kind='couple jalousie moral'); r('adulte-confiance', 'union', guard='couple jalousie')
r('doux-cabane', 'enfant|maison'); r('doux-histoire-soir', 'enfant'); r('doux-gouter'); r('doux-velo-enfant', 'enfant')
r('doux-doudou', 'enfant', cure='moral'); r('doux-dessin', 'enfant'); r('doux-pique-nique'); r('doux-chien-enfant', 'enfant animal')
r('doux-ecole-joie', 'enfant'); r('doux-nuit-etoiles', 'maison|famille'); r('doux-colere', 'famille', kind='moral famille')
r('doux-calins', 'famille', cure='any')

cards, ext = [], None
for line in (ROOT / 'CARTES-ET-REGLES.md').read_text(encoding='utf-8').splitlines():
    if line.startswith('## ') or line.startswith('### '):
        ext = line.lstrip('# ').strip()
    if line.startswith('| `'):
        c = [x.strip() for x in line.strip().strip('|').split('|')]
        cid = c[0].strip('`')
        cards.append(dict(id=cid, name=c[1], cat=c[2], smiles=int(c[3]), copies=int(c[4]), condition=c[5],
                          effect=c[6], desc=c[7], icon=c[8], palette=c[9], composition=c[10],
                          animation=c[11], sound=c[12], ext=EXT_IDS[ext]))

missing = [c['id'] for c in cards if c['id'] not in RULES]
extra = set(RULES) - {c['id'] for c in cards}
assert not missing and not extra, f'règles manquantes {missing} ; en trop {extra}'
assert len(cards) == 201 and sum(c['copies'] for c in cards) == 445

def q(s):
    return json.dumps(s, ensure_ascii=False).replace('$', '\\$')

kt = ['// Généré par android-tv/tools/gen_cards.py depuis CARTES-ET-REGLES.md : ne pas modifier à la main.',
      'package com.vieensourires.tv.game', '', 'val CATALOGUE: List<CardType> = listOf(']
for c in cards:
    req, fx, tags, guard, cure, kind = RULES[c['id']]
    args = [c['id'], c['name'], c['cat'], c['smiles'], c['copies'], c['condition'], c['effect'], c['desc'],
            c['ext'], req, fx, tags, guard, cure, kind]
    kt.append('    CardType(' + ', '.join(str(a) if isinstance(a, int) else q(a) for a in args) + '),')
kt.append(')')
(ROOT / 'android-tv/app/src/main/java/com/vieensourires/tv/game/Catalogue.kt').write_text('\n'.join(kt) + '\n', encoding='utf-8', newline='\n')

art = {c['id']: [c['icon'], c['cat']] for c in cards}
(ROOT / 'android-tv/app/src/main/assets/cards-art.js').write_text(
    '// Généré par android-tv/tools/gen_cards.py : icône et catégorie de chaque carte.\n'
    'const ART=' + json.dumps(art, ensure_ascii=False, separators=(',', ':')) + ';\n', encoding='utf-8', newline='\n')
print(len(cards), 'cartes générées ;', len({c['icon'] for c in cards}), 'icônes')
