# Vie en Sourires — Cartes et règles complètes

> Document de référence pour Claude Desktop / Claude Code : liste complète des cartes originales, descriptions, visuels à créer en code, extensions et règles.
> Jeu **original** inspiré des mécaniques générales de parcours de vie. Ne jamais copier les cartes, noms, textes, visuels ou logo de Smile Life ou d’un autre jeu.

## Résumé du contenu

- **Deck de base : 83 cartes différentes, 195 exemplaires** en partie classique.
- **Extensions : 10 extensions, 120 cartes différentes, 255 exemplaires.**
- **Total catalogue : 203 cartes différentes, 450 exemplaires.**
- Direction visuelle : **sobre premium**, bleu nuit profond, doré fin, turquoise discret, beaucoup d’espace, typographie élégante lisible à 3 mètres sur TV et en main sur téléphone.
- Chaque visuel doit être créé **en code** (Compose Canvas / SVG / CSS) : formes, dégradés, icônes vectorielles, silhouettes simples, particules fines. Pas d’images copiées, pas de personnages reconnaissables, pas de texte minuscule.

## Comment Claude doit utiliser ce document

1. Créer un modèle de données unique : `id`, `name`, `category`, `smiles`, `copies`, `condition`, `effect`, `description`, `icon`, `palette`, `composition`, `animation`, `sound`, `extension`.
2. Générer chaque carte par un composant réutilisable : fond, cadre doré fin, icône centrale, composition, nom, sourires, condition courte, effet court.
3. Sur TV : carte posée lisible de loin, grand moment animé plein écran pour union, enfant, maison, héritage, victoire, malus important.
4. Sur téléphone : carte sélectionnée en grand, explication simple, cartes jouables avec liseré doré, cartes non jouables atténuées avec raison.
5. Les sons sont des signatures courtes, jamais agressives. Le son principal sort de la TV ; le téléphone peut vibrer légèrement.
6. L’extension adulte est **optionnelle, désactivable, 18+**, suggestive et non explicite : aucun visuel graphique, aucune nudité, consentement toujours explicite dans les effets.

## Règles complètes

### Installation salon TV + téléphones

1. L’hôte ouvre l’application Android TV native **Vie en Sourires** sur la TV.
2. Il choisit le mode : courte, classique, famille douce, adulte 18+ si tous les joueurs sont majeurs et d’accord.
3. Il choisit les extensions actives. L’extension adulte est désactivée par défaut.
4. La TV crée la partie, affiche un **QR code** et un code court de secours.
5. Chaque joueur scanne le QR code avec son téléphone iOS ou Android. Aucune installation, aucun compte.
6. Chaque joueur choisit nom, couleur et avatar. La TV affiche les joueurs connectés en direct.
7. L’hôte démarre quand 2 à 6 joueurs sont prêts.
8. La TV montre la table commune ; chaque téléphone garde la main privée. La TV ne reçoit jamais les mains.
9. Toute la partie reste en local sur le Wi-Fi de la maison, avec faible latence. Si un téléphone se déconnecte, il rouvre le lien et retrouve sa place.

### Objectif

Avoir le plus de **sourires** à la fin de la partie, en construisant une vie : études, métier, revenus, rencontres, union, enfants, animaux, maison, voyages, moments, projets, tout en évitant ou absorbant les coups durs.

### Mise en place

- 2 à 6 joueurs.
- Mélanger le deck choisi selon le mode et les extensions.
- Distribuer **5 cartes** à chaque joueur.
- Poser le reste en pioche au centre de la TV. La défausse commence vide.
- Le joueur avec le moins de sourires dans sa main de départ commence ; en cas d’égalité, le plus jeune dans le salon commence, sinon tirage au sort par la TV.
- Chaque joueur a un plateau visible sur TV : études, métier, revenus, rencontre/union, enfants, animaux, maison, voyages, moments, malus subis, sourires.

### Tour de jeu

À son tour, le joueur actif fait dans l’ordre :

1. **Piocher** : prendre 1 carte de la pioche, ou prendre la première carte de la défausse si elle est jouable immédiatement.
2. **Jouer une carte** : poser 1 carte devant soi si sa condition est remplie, ou poser 1 malus sur un adversaire valide, ou activer 1 spéciale.
3. **Ou défausser** : si aucune carte ne convient, défausser 1 carte.
4. **Fin du tour** : la main revient à 5 cartes maximum. Si une spéciale permet une pose supplémentaire, elle est résolue avant la fin du tour.
5. La TV anime la carte jouée, met à jour les sourires et passe au joueur suivant.

Règles de pose :

- Une carte dont la condition n’est pas remplie ne peut pas être posée ; le téléphone explique pourquoi.
- Les cartes posées restent devant le joueur sauf effet contraire : démission, divorce, séparation, échange, malus ciblé.
- Les sourires d’une carte posée comptent immédiatement, sauf carte temporaire précisée dans son effet.
- Un joueur ne peut pas avoir deux unions actives en même temps.
- Un joueur peut avoir plusieurs enfants, animaux, voyages, moments et revenus.
- Un joueur ne peut avoir qu’un métier principal actif, sauf carte qui autorise une activité secondaire.
- Les maisons se remplacent : si un joueur pose une maison supérieure, l’ancienne est défaussée mais ses sourires déjà gagnés restent acquis, sauf variante stricte choisie avant la partie.

### Chaîne Études → Métier → Revenu

- Les cartes **Études** se posent librement, sauf niveaux supérieurs qui demandent des études déjà posées.
- Les **Métiers** demandent un niveau d’études ou une condition spéciale.
- Les **Revenus** demandent un métier actif.
- Les revenus servent de condition pour maison, voyages, achats et luxe. Ils ne sont pas dépensés sauf effet contraire.
- Exemple : Formation express → Artisan du quartier → Premier salaire → Premier studio.
- Si un joueur démissionne, il défausse son métier et les revenus liés, puis peut repartir sur une autre voie.

### Chaîne Rencontre → Union → Enfant

- Les **Rencontres** se posent librement ou avec condition légère.
- L’**Union** demande une rencontre posée.
- Les **Enfants** demandent une union posée, sauf adoption qui peut aussi demander une maison stable selon la carte.
- Les cartes famille élargie renforcent enfants, moments et maison.
- Séparation et divorce retirent l’union, mais les enfants restent sur le plateau du joueur qui les a posés.
- Après séparation ou divorce, une nouvelle rencontre peut relancer la chaîne.

### Animaux, maison, voyages, achats, moments

- Les **Animaux** sont libres sauf conditions de revenu ou de maison pour les grands animaux.
- La **Maison** demande des revenus. Une union peut réduire le nombre de revenus requis de 1 si la carte le précise ou en mode famille.
- Les **Voyages** demandent des revenus ; les langues réduisent le coût.
- Les **Achats** demandent des revenus et donnent des bonus de style de vie.
- Les **Moments** sont libres et représentent les souvenirs, l’amitié, la fierté, la famille.

### Malus ciblés

- Un malus se pose sur un adversaire valide choisi sur le téléphone.
- La cible perd les sourires indiqués ou subit l’effet écrit.
- Un joueur ne peut pas descendre sous 0 sourire total.
- Les protections annulent le malus si leur condition correspond : bouclier, amitié, animal, santé, confiance, épargne, juriste, etc.
- On ne peut pas cibler un joueur qui vient de subir deux malus d’affilée, sauf carte Chaos qui précise le contraire. Cela évite l’acharnement.
- En mode famille douce, les malus sont réduits à -1 maximum et les cartes dures sont retirées.

### Spéciales

- Les spéciales modifient le tour : piocher, échanger, protéger, copier, rejouer, prendre dans la défausse.
- Une spéciale jouée compte comme la carte du tour, sauf si elle dit explicitement de poser une carte supplémentaire.
- Les effets sont résolus immédiatement et annoncés sur la TV sans révéler les mains.

### Démission, réorientation, séparation, divorce

- **Démission** : retirer métier et revenus liés, piocher selon la carte, repartir librement.
- **Réorientation** : remplacer un métier par un autre métier de la main si la condition est remplie.
- **Séparation apaisée** : retirer l’union sans perdre les enfants ni la maison.
- **Divorce** : retirer l’union et éventuellement un revenu, avec pénalité de sourires selon la carte.
- Ces cartes sont des choix de vie, pas des punitions automatiques : elles peuvent ouvrir une meilleure voie.

### Fin de partie et score

- La partie se termine quand la pioche est vide et que le joueur actif termine son tour.
- On termine le tour de table pour que chaque joueur ait joué le même nombre de tours, sauf mode courte.
- Les cartes restées en main ne comptent pas.
- Score final = sourires des cartes posées + bonus de fin - malus non annulés.
- Le joueur avec le plus de sourires gagne.
- Égalité : le joueur avec le plus de cartes posées gagne ; si égalité encore, le joueur avec le moins de malus subis gagne ; sinon victoire partagée et podium commun.
- La TV affiche podium, classement, moments forts, cartes marquantes et bouton Rejouer.

### Variantes

- **Partie courte** : deck de base réduit, retirer les cartes à 4 sourires et plus sauf union/enfant/maison, viser 20 minutes.
- **Partie classique** : deck de base complet, 35 à 50 minutes selon le nombre de joueurs.
- **Famille douce** : base + Enfants & Famille douce + Animaux & Nature, malus adoucis, pas d’adulte, pas de divorce dur.
- **Grande vie** : base + 3 extensions au choix, partie longue, score plus élevé.
- **Adulte 18+** : base + Adulte coquin uniquement si tous les joueurs sont majeurs, consentants, et si l’hôte active l’option. Désactivable avant la partie, jamais imposée.
- **Coopérative salon** : score commun contre un objectif de sourires fixé par la TV ; les malus deviennent des événements à surmonter ensemble.

## Deck de base complet

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `etude-formation-express` | Formation express | etudes | 1 | 3 | Aucune | Pose devant toi; débloque les métiers niveau 1 | Un premier pas simple et solide. | diplôme | violet nuit / doré | carnet ouvert, tampon doré | pages qui se tournent, halo doré | papier doux + carillon léger |
| `etude-annee-passerelle` | Année passerelle | etudes | 1 | 3 | Aucune | Pose; pioche 1 puis défausse 1 | Tu changes de voie sans perdre ton élan. | pont | violet nuit / doré | pont fin entre deux rives | pages qui se tournent, halo doré | papier doux + carillon léger |
| `etude-licence` | Licence réussie | etudes | 2 | 3 | Aucune | Pose; débloque métiers niveau 2 | Des années de travail qui ouvrent des portes. | chapeau universitaire | violet nuit / doré | chapeau au-dessus de livres sobres | pages qui se tournent, halo doré | papier doux + carillon léger |
| `etude-master` | Master spécialisé | etudes | 3 | 2 | 1 carte Études posée | Pose; débloque métiers niveau 3 | Tu deviens une référence dans ton domaine. | médaille académique | violet nuit / doré | médaille sur fond bleu nuit | pages qui se tournent, halo doré | papier doux + carillon léger |
| `etude-doctorat` | Doctorat | etudes | 4 | 1 | 2 cartes Études posées | Pose; +1 sourire si un métier niveau 3 suit | La persévérance finit par briller. | livre relié | violet nuit / doré | livre épais, liseré doré | pages qui se tournent, halo doré | papier doux + carillon léger |
| `etude-ecole-art` | École d’art | etudes | 2 | 3 | Aucune | Pose; débloque métiers créatifs | Tu apprends à transformer les idées en œuvres. | palette | violet nuit / doré | palette minimaliste, trois touches | pages qui se tournent, halo doré | papier doux + carillon léger |
| `etude-apprentissage` | Apprentissage terrain | etudes | 2 | 3 | Aucune | Pose; débloque métiers manuels | Le savoir-faire se construit avec les mains. | outils | violet nuit / doré | outils alignés, lumière atelier | pages qui se tournent, halo doré | papier doux + carillon léger |
| `etude-langues` | Langues du monde | etudes | 2 | 3 | Aucune | Pose; voyages coûtent 1 revenu de moins | Tu peux parler au monde entier. | bulles de dialogue | violet nuit / doré | bulles fines autour d’un globe | pages qui se tournent, halo doré | papier doux + carillon léger |
| `metier-artisan` | Artisan du quartier | metier | 2 | 3 | Études niveau 1 | Pose; débloque revenus | Un métier concret, apprécié près de chez toi. | marteau | bleu nuit / turquoise | atelier chaleureux, établi en bois | carte qui se pose, badge qui s’allume | validation feutrée |
| `metier-soignant` | Soignant | metier | 3 | 2 | Études niveau 2 | Pose; annule le premier malus reçu | Tu aides les autres chaque jour. | croix douce | bleu nuit / turquoise | silhouette et halo apaisant | carte qui se pose, badge qui s’allume | validation feutrée |
| `metier-enseignant` | Enseignant | metier | 3 | 2 | Études niveau 2 | Pose; pioche 1 quand un enfant est posé | Tu transmets ce qui compte. | tableau | bleu nuit / turquoise | tableau, craie, lumière du matin | carte qui se pose, badge qui s’allume | validation feutrée |
| `metier-developpeur` | Développeur | metier | 3 | 2 | Études niveau 2 | Pose; débloque revenus tech | Tu construis des outils pour demain. | code | bleu nuit / turquoise | fenêtre de code abstraite | carte qui se pose, badge qui s’allume | validation feutrée |
| `metier-cuisinier` | Cuisinier | metier | 2 | 3 | Études niveau 1 | Pose; moments famille +1 sourire | Ton talent rassemble autour de la table. | toque | bleu nuit / turquoise | assiette dressée, vapeur dorée | carte qui se pose, badge qui s’allume | validation feutrée |
| `metier-architecte` | Architecte | metier | 4 | 1 | Études niveau 3 | Pose; maisons +1 sourire | Tu dessines les lieux où la vie grandit. | plan | bleu nuit / turquoise | plan de maison en lignes dorées | carte qui se pose, badge qui s’allume | validation feutrée |
| `metier-juriste` | Juriste | metier | 4 | 1 | Études niveau 3 | Pose; protège d’un malus ciblé | Tu défends les règles du jeu. | balance | bleu nuit / turquoise | balance stylisée, fond sombre | carte qui se pose, badge qui s’allume | validation feutrée |
| `metier-entrepreneur` | Entrepreneur | metier | 3 | 2 | Études niveau 1 | Pose; revenus variables +1 si pile ou face favorable | Tu oses créer ta propre route. | fusée discrète | bleu nuit / turquoise | courbe ascendante, point lumineux | carte qui se pose, badge qui s’allume | validation feutrée |
| `metier-sportif` | Sportif pro | metier | 3 | 2 | Aucune; max 1 par joueur | Pose; débloque revenus sport | Ton corps devient ton instrument. | ligne de départ | bleu nuit / turquoise | piste de nuit, ligne dorée | carte qui se pose, badge qui s’allume | validation feutrée |
| `metier-artiste` | Artiste | metier | 3 | 2 | École d’art ou Études niveau 1 | Pose; cartes créatives +1 | Tu donnes une forme aux émotions. | pinceau | bleu nuit / turquoise | toile abstraite sobre | carte qui se pose, badge qui s’allume | validation feutrée |
| `revenu-premier-salaire` | Premier salaire | revenu | 2 | 3 | Métier posé | Pose; débloque achats niveau 1 | Le travail commence à porter ses fruits. | enveloppe | vert profond / doré | enveloppe crème, sceau doré | pièces sobres qui montent | tintement métallique doux |
| `revenu-regulier` | Revenu régulier | revenu | 2 | 3 | Métier posé | Pose; compte comme 1 revenu | Une base stable pour construire. | calendrier | vert profond / doré | calendrier, coche turquoise | pièces sobres qui montent | tintement métallique doux |
| `revenu-prime` | Belle prime | revenu | 3 | 2 | Métier posé | Pose; compte comme 2 revenus ce tour | Un effort reconnu au bon moment. | étoile | vert profond / doré | étoile dorée sur document | pièces sobres qui montent | tintement métallique doux |
| `revenu-promotion` | Promotion | revenu | 3 | 2 | Métier + 1 revenu | Pose; métier gagne +1 sourire permanent | On te confie de nouvelles responsabilités. | escalier | vert profond / doré | marches lumineuses | pièces sobres qui montent | tintement métallique doux |
| `revenu-freelance` | Mission freelance | revenu | 2 | 3 | Métier posé | Pose; pioche 1 | Une mission courte, un vrai coup de pouce. | ordinateur portable | vert profond / doré | bureau minimal, tasse fumante | pièces sobres qui montent | tintement métallique doux |
| `revenu-epargne` | Épargne prudente | revenu | 2 | 3 | 1 revenu posé | Pose; protège d’une perte de revenu | Tu gardes une marge pour les imprévus. | coffre | vert profond / doré | coffre simple, lumière intérieure | pièces sobres qui montent | tintement métallique doux |
| `revenu-heritage` | Héritage familial | revenu | 4 | 1 | Aucune | Pose; compte comme 3 revenus pour un achat | Un coup de main venu de la famille. | clé ancienne | vert profond / doré | clé dorée sur velours bleu | pièces sobres qui montent | tintement métallique doux |
| `revenu-vente-reussie` | Vente réussie | revenu | 3 | 2 | Métier ou achat posé | Pose; compte comme 2 revenus | Ton idée trouve son public. | étiquette | vert profond / doré | étiquette élégante, ruban | pièces sobres qui montent | tintement métallique doux |
| `rencontre-cafe` | Rencontre au café | rencontre | 1 | 3 | Aucune | Pose; débloque union | Un café, un sourire, et tout commence. | tasses | rose poudré / doré | deux tasses, vapeur en cœur discret | deux silhouettes qui se rapprochent | piano doux |
| `rencontre-voyage` | Rencontre en voyage | rencontre | 2 | 3 | Aucune | Pose; si voyage posé, +1 | Le hasard aime les beaux décors. | gare | rose poudré / doré | quai au crépuscule, deux silhouettes | deux silhouettes qui se rapprochent | piano doux |
| `rencontre-amis` | Présenté par des amis | rencontre | 1 | 3 | Aucune | Pose; débloque union | Les proches avaient vu juste. | cercle d’amis | rose poudré / doré | silhouettes autour d’une table | deux silhouettes qui se rapprochent | piano doux |
| `rencontre-travail` | Rencontre au travail | rencontre | 1 | 3 | Métier posé | Pose; débloque union | Un regard entre deux réunions. | badge | rose poudré / doré | deux badges, lumière douce | deux silhouettes qui se rapprochent | piano doux |
| `rencontre-sport` | Rencontre sportive | rencontre | 2 | 3 | Aucune | Pose; cartes sport +1 | Vous avancez au même rythme. | chaussures | rose poudré / doré | deux paires côte à côte | deux silhouettes qui se rapprochent | piano doux |
| `union-ceremonie` | Cérémonie d’union | union | 3 | 2 | Rencontre posée | Pose; débloque enfants et maison duo | Vous choisissez d’avancer ensemble. | anneaux | bordeaux doux / doré | deux anneaux entrelacés | anneaux qui se rejoignent, lumière chaude | cordes + carillon |
| `union-pacs` | Pacte de vie | union | 3 | 2 | Rencontre posée | Pose; achats maison réduits de 1 revenu | Un engagement clair et tendre. | signature | bordeaux doux / doré | deux signatures, plume dorée | anneaux qui se rejoignent, lumière chaude | cordes + carillon |
| `union-mariage-intime` | Mariage intime | union | 4 | 1 | Rencontre + 1 revenu | Pose; +1 si moment famille ensuite | Peu d’invités, beaucoup d’émotion. | arche | bordeaux doux / doré | arche fleurie sobre au couchant | anneaux qui se rejoignent, lumière chaude | cordes + carillon |
| `union-renouvellement` | Renouvellement des vœux | union | 3 | 2 | Union posée depuis au moins 1 tour | Pose sur union; annule un malus couple | Vous vous choisissez encore. | bougies | bordeaux doux / doré | deux bougies, halo chaud | anneaux qui se rejoignent, lumière chaude | cordes + carillon |
| `enfant-arrivee` | Un enfant arrive | enfant | 3 | 2 | Union posée | Pose; débloque famille | La famille grandit, la maison aussi. | berceau | abricot / crème | berceau, mobile étoilé | berceau qui balance doucement | boîte à musique |
| `enfant-jumeaux` | Jumeaux | enfant | 5 | 1 | Union posée | Pose; compte comme 2 enfants | Double bonheur, double organisation. | deux berceaux | abricot / crème | deux berceaux symétriques | berceau qui balance doucement | boîte à musique |
| `enfant-adoption` | Adoption | enfant | 4 | 1 | Union ou maison posée | Pose; compte comme enfant | Une famille se choisit avec le cœur. | mains | abricot / crème | mains qui se rejoignent | berceau qui balance doucement | boîte à musique |
| `enfant-premier-pas` | Premiers pas | enfant | 2 | 3 | Enfant posé | Pose; +1 si maison posée | Un petit pas, une immense fierté. | petits pas | abricot / crème | empreintes dorées sur parquet | berceau qui balance doucement | boîte à musique |
| `enfant-reussite` | Réussite scolaire | enfant | 3 | 2 | Enfant posé | Pose | Tu vois grandir ce que tu as semé. | diplôme enfant | abricot / crème | cartable et étoile | berceau qui balance doucement | boîte à musique |
| `animal-chien` | Chien fidèle | animal | 2 | 3 | Aucune | Pose; protège d’un malus fatigue | Il t’attend toujours avec joie. | chien | sauge / crème | chien assis, lumière de salon | empreinte qui apparaît, animal qui cligne | petit son joyeux |
| `animal-chat` | Chat de maison | animal | 2 | 3 | Aucune | Pose; pioche 1 si maison posée | Indépendant, mais toujours là. | chat | sauge / crème | chat sur rebord de fenêtre | empreinte qui apparaît, animal qui cligne | petit son joyeux |
| `animal-oiseau` | Oiseau chanteur | animal | 1 | 3 | Aucune | Pose | Un réveil en musique douce. | oiseau | sauge / crème | oiseau sur branche fine | empreinte qui apparaît, animal qui cligne | petit son joyeux |
| `animal-poisson` | Aquarium apaisant | animal | 1 | 3 | Aucune | Pose; annule stress | Le calme nage dans le salon. | poisson | sauge / crème | aquarium minimal, bulles | empreinte qui apparaît, animal qui cligne | petit son joyeux |
| `animal-cheval` | Cheval partenaire | animal | 3 | 2 | 1 revenu posé | Pose; voyages nature +1 | Une confiance qui se construit au pas. | cheval | sauge / crème | cheval au crépuscule | empreinte qui apparaît, animal qui cligne | petit son joyeux |
| `maison-studio` | Premier studio | maison | 2 | 3 | 1 revenu | Pose; débloque déco | Un chez-toi à ton image. | clé | bleu nuit / ambre | porte entrouverte, lumière chaude | fenêtres qui s’allument une à une | clé + accord chaleureux |
| `maison-appartement` | Appartement lumineux | maison | 3 | 2 | 2 revenus | Pose | De la place pour respirer. | fenêtres | bleu nuit / ambre | façade sobre, fenêtres allumées | fenêtres qui s’allument une à une | clé + accord chaleureux |
| `maison-jardin` | Maison avec jardin | maison | 4 | 1 | 3 revenus | Pose; animaux +1 | Un arbre, une table, des soirées dehors. | maison jardin | bleu nuit / ambre | maison, arbre, guirlande discrète | fenêtres qui s’allument une à une | clé + accord chaleureux |
| `maison-campagne` | Maison de campagne | maison | 4 | 1 | 3 revenus | Pose; moments famille +1 | Le week-end commence dès la porte. | chaumière moderne | bleu nuit / ambre | maison claire, collines | fenêtres qui s’allument une à une | clé + accord chaleureux |
| `maison-loft` | Loft atelier | maison | 4 | 1 | 3 revenus + métier créatif ou tech | Pose | Grand espace, grandes idées. | verrière | bleu nuit / ambre | verrière, canapé, lumière bleue | fenêtres qui s’allument une à une | clé + accord chaleureux |
| `voyage-weekend` | Week-end surprise | voyage | 2 | 3 | 1 revenu | Pose | Deux jours qui rechargent tout. | valise | turquoise / sable | valise, billet, soleil levant | ligne de trajet qui se dessine | vent léger + cloche |
| `voyage-grand` | Grand voyage | voyage | 3 | 2 | 2 revenus | Pose | Des souvenirs pour longtemps. | avion | turquoise / sable | trajet doré sur carte sombre | ligne de trajet qui se dessine | vent léger + cloche |
| `voyage-roadtrip` | Road trip | voyage | 3 | 2 | 1 revenu | Pose; +1 si union posée | La route devient une histoire. | route | turquoise / sable | route vers horizon turquoise | ligne de trajet qui se dessine | vent léger + cloche |
| `voyage-ile` | Île lointaine | voyage | 4 | 1 | 3 revenus | Pose | Le temps ralentit enfin. | île | turquoise / sable | île minimaliste, mer calme | ligne de trajet qui se dessine | vent léger + cloche |
| `achat-velo` | Vélo du quotidien | achat | 1 | 3 | 1 revenu | Pose | La ville devient plus simple. | vélo | graphite / doré | vélo contre mur clair | objet qui se révèle sous un voile | clic premium |
| `achat-voiture` | Voiture familiale | achat | 2 | 3 | 2 revenus | Pose; voyages +1 | Prête pour les départs improvisés. | voiture | graphite / doré | voiture sobre de nuit | objet qui se révèle sous un voile | clic premium |
| `achat-instrument` | Instrument de musique | achat | 2 | 3 | 1 revenu | Pose; moments +1 | La maison gagne une bande-son. | piano | graphite / doré | touches de piano, lumière dorée | objet qui se révèle sous un voile | clic premium |
| `achat-bibliotheque` | Bibliothèque | achat | 2 | 3 | 1 revenu | Pose; études futures +1 | Des mondes entiers sur une étagère. | livres | graphite / doré | étagère élégante | objet qui se révèle sous un voile | clic premium |
| `achat-jardinage` | Kit de jardinage | achat | 1 | 3 | Maison posée | Pose | Tu fais pousser la patience. | plante | graphite / doré | pot, jeunes pousses | objet qui se révèle sous un voile | clic premium |
| `moment-famille` | Moment en famille | moment | 2 | 3 | Aucune | Pose | Un repas simple, beaucoup de rires. | table | crème / turquoise | table dressée, silhouettes | souvenir qui se pose comme une photo | souffle chaleureux |
| `moment-amitie` | Amitié fidèle | moment | 2 | 3 | Aucune | Pose; protège d’un malus moral | Les bons amis traversent les années. | mains serrées | crème / turquoise | deux mains, fond crème | souvenir qui se pose comme une photo | souffle chaleureux |
| `moment-anniversaire` | Anniversaire surprise | moment | 3 | 2 | Aucune | Pose; pioche 1 | Tout le monde était dans le secret. | gâteau | crème / turquoise | gâteau sobre, bougies dorées | souvenir qui se pose comme une photo | souffle chaleureux |
| `moment-reussite-perso` | Fierté personnelle | moment | 2 | 3 | Aucune | Pose | Tu mesures le chemin parcouru. | miroir | crème / turquoise | silhouette face au lever du soleil | souvenir qui se pose comme une photo | souffle chaleureux |
| `malus-panne` | Panne imprévue | malus | -1 | 3 | Cible un adversaire | Cible perd 1 sourire | Un souci qui coûte du temps. | clé à molette | ardoise / corail | voiture arrêtée, warning discret | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `malus-fatigue` | Grosse fatigue | malus | -1 | 3 | Cible un adversaire | Cible passe un tour et perd 1; annulé par animal chien | Impossible de se lever. | lune | ardoise / corail | canapé, lumière basse | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `malus-facture` | Facture salée | malus | -1 | 2 | Cible avec revenu | Cible perd son dernier revenu et 1 | Le courrier vide le compte. | enveloppe rouge douce | ardoise / corail | enveloppe, cachet corail | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `malus-retard` | Retard en chaîne | malus | -1 | 3 | Cible un adversaire | Cible défausse 1 carte au hasard | Tout se décale d’un cran. | horloge | ardoise / corail | horloge, lignes de vitesse | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `malus-dispute` | La rupture | malus | -1 | 3 | Cible en couple | Cible perd son union et 1; annulé par désir partagé ou confiance | Un mot de trop, et chacun part de son côté. | nuage | ardoise / corail | deux silhouettes dos à dos | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `malus-blessure` | Petite blessure | malus | -1 | 2 | Cible un adversaire | Cible perd 1; sportif perd 2 | Repos forcé, moral à protéger. | pansement | ardoise / corail | pansement stylisé | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `malus-poste` | Poste supprimé | malus | -1 | 3 | Cible avec métier | Cible perd son métier et 1 | Le bureau ferme du jour au lendemain. | carton | ardoise / corail | carton de bureau | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `malus-envol` | Départ du nid | malus | -1 | 2 | Cible avec enfant | Cible perd un enfant et 1 | La chambre est vide, le silence aussi. | valise | ardoise / corail | valise près d’une porte | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `speciale-coup-pouce` | Coup de pouce | speciale | 2 | 3 | Aucune | Pose; pioche 1 | Un proche te donne un vrai coup de main. | main tendue | bleu nuit / or vif | main vers lumière | éclat central, particules fines | arpège lumineux |
| `speciale-nouveau-depart` | Nouveau départ | speciale | 1 | 2 | Aucune | Pose; pioche 2 puis défausse 1 | Tu repars sur de bonnes bases. | aube | bleu nuit / or vif | horizon clair, chemin | éclat central, particules fines | arpège lumineux |
| `speciale-etoile` | Étoile filante | speciale | 2 | 2 | Aucune | Prends la première défausse jouable et pose-la | Un souhait tombe au bon moment. | étoile filante | bleu nuit / or vif | étoile sur ciel bleu nuit | éclat central, particules fines | arpège lumineux |
| `speciale-arc-ciel` | Arc-en-ciel | speciale | 2 | 2 | Aucune | Pose; animaux +1 chacun, max +2 | Après la pluie, les couleurs reviennent. | arc-en-ciel | bleu nuit / or vif | arc fin, nuages sobres | éclat central, particules fines | arpège lumineux |
| `speciale-protection` | Bouclier du quotidien | speciale | 1 | 3 | Aucune | Pose; bloque le prochain malus | Tu as prévu le coup. | bouclier | bleu nuit / or vif | bouclier doré minimal | éclat central, particules fines | arpège lumineux |
| `speciale-echange` | Échange de cartes | speciale | 1 | 2 | Aucune | Échange 1 carte de ta main avec la défausse | Parfois, il faut changer de plan. | flèches | bleu nuit / or vif | deux flèches courbes | éclat central, particules fines | arpège lumineux |
| `transition-demission` | Démission choisie | transition | 1 | 3 | Métier posé | Défausse ton métier et ses revenus; pioche 2 | Tu quittes pour mieux te retrouver. | porte | gris bleu / turquoise | porte ouverte sur lumière | page qui se tourne, horizon qui s’ouvre | souffle + note claire |
| `transition-reorientation` | Réorientation | transition | 2 | 3 | Métier ou études posés | Remplace un métier par un métier de ta main | Nouvelle voie, même courage. | boussole | gris bleu / turquoise | boussole dorée | page qui se tourne, horizon qui s’ouvre | souffle + note claire |
| `transition-separation` | Séparation apaisée | transition | 0 | 2 | Union posée | Défausse union; garde enfants/maison; pioche 2 | Deux routes, avec respect. | chemins | gris bleu / turquoise | deux chemins qui se séparent doucement | page qui se tourne, horizon qui s’ouvre | souffle + note claire |
| `transition-divorce` | Divorce | transition | -1 | 2 | Union posée | Défausse union et 1 revenu si possible; pioche 2 | Une page se tourne, pas sans douleur. | anneau posé | gris bleu / turquoise | anneau sur table, lumière froide | page qui se tourne, horizon qui s’ouvre | souffle + note claire |
| `transition-sabbatique` | Année sabbatique | transition | 2 | 2 | Métier posé | Pose; voyages +1; revenus suspendus ce tour | Le temps devient un luxe choisi. | hamac | gris bleu / turquoise | hamac entre deux arbres | page qui se tourne, horizon qui s’ouvre | souffle + note claire |
| `transition-retraite` | Retraite sereine | transition | 4 | 1 | Métier + 3 revenus | Pose; fin de partie +1 si maison posée | Le temps libre devient un art. | fauteuil | gris bleu / turquoise | fauteuil face au jardin | page qui se tourne, horizon qui s’ouvre | souffle + note claire |

## Extensions originales

### Extension Famille élargie

12 cartes différentes, 29 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `fam-grands-parents` | Grands-parents présents | famille | 3 | 2 | Aucune | Pose; enfants +1 chacun max +2 | La mémoire de la famille veille. | arbre généalogique | terracotta / crème | arbre aux branches dorées | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-cousinade` | Cousinade | famille | 2 | 3 | Aucune | Pose; pioche 1 | Des rires qui traversent les générations. | guirlande | terracotta / crème | longue table de fête | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-belle-famille` | Belle-famille accueillante | famille | 2 | 3 | Union posée | Pose | On t’ouvre la porte et le cœur. | porte fleurie | terracotta / crème | porte, fleurs sobres | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-parrain` | Parrain ou marraine | famille | 2 | 2 | Enfant posé | Pose sur enfant | Un lien choisi pour la vie. | étoile protectrice | terracotta / crème | étoile au-dessus du berceau | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-repas-dimanche` | Repas du dimanche | famille | 2 | 3 | Aucune | Pose | La tradition qui rassemble. | plat familial | terracotta / crème | plat fumant au centre | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-album` | Album de famille | famille | 2 | 3 | Moment posé | Pose; moments +1 | Les souvenirs prennent place. | album | terracotta / crème | album ouvert, photos abstraites | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-aide-parents` | Aide aux parents | famille | 2 | 3 | 1 revenu | Pose; bloque un malus famille | Tu rends un peu de ce que tu as reçu. | mains | terracotta / crème | mains âgées et jeunes | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-fete-voisins` | Fête des voisins | famille | 2 | 3 | Maison posée | Pose | Le quartier devient une famille. | tables de rue | terracotta / crème | rue douce, lanternes | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-bebe-surprise` | Bébé surprise | famille | 3 | 2 | Union posée | Pose comme enfant; défausse 1 | La vie décide parfois avant nous. | chaussons | terracotta / crème | petits chaussons crème | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-adolescent` | Adolescent autonome | famille | 2 | 2 | Enfant posé | Pose | Il grandit, tu apprends à lâcher. | sac à dos | terracotta / crème | silhouette vers horizon | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-reconciliation` | Réconciliation | famille | 3 | 2 | Malus dispute reçu ou famille posée | Annule un malus et +2 | Un pardon qui libère. | pont | terracotta / crème | pont au lever du soleil | silhouettes réunies autour d’une table | rires lointains feutrés |
| `fam-maison-familiale` | Maison familiale | famille | 4 | 1 | Maison + famille posées | Pose | Les murs gardent les voix aimées. | maison arbre | terracotta / crème | maison dans un grand arbre | silhouettes réunies autour d’une table | rires lointains feutrés |

### Extension Carrière & Business

12 cartes différentes, 24 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `biz-startup` | Startup lancée | business | 3 | 2 | Métier tech/business | Pose; revenus business +1 | Une idée devient une entreprise. | graphique | noir bleu / doré | courbe dorée ascendante | graphique qui monte, sceau qui se pose | clic + accord confiant |
| `biz-client-majeur` | Client majeur | business | 3 | 2 | Métier posé | Pose comme revenu 2 | La confiance des grands jours. | poignée de main | noir bleu / doré | poignée de main sobre | graphique qui monte, sceau qui se pose | clic + accord confiant |
| `biz-equipe` | Première équipe | business | 3 | 2 | Startup ou entrepreneur | Pose | On ne construit plus seul. | silhouettes | noir bleu / doré | équipe autour d’une table | graphique qui monte, sceau qui se pose | clic + accord confiant |
| `biz-bureau` | Bureau lumineux | business | 3 | 2 | 2 revenus | Pose | Un lieu pour faire grandir les projets. | bureau | noir bleu / doré | bureau vitré de nuit | graphique qui monte, sceau qui se pose | clic + accord confiant |
| `biz-investisseur` | Investisseur convaincu | business | 4 | 1 | Startup posée | Pose comme 3 revenus | Quelqu’un croit en ta vision. | sceau | noir bleu / doré | sceau doré sur dossier | graphique qui monte, sceau qui se pose | clic + accord confiant |
| `biz-echec-utile` | Échec utile | business | 2 | 3 | Métier posé | Pose; pioche 2 défausse 1 | Tu apprends plus vite que tu ne tombes. | ampoule | noir bleu / doré | ampoule réparée au fil doré | graphique qui monte, sceau qui se pose | clic + accord confiant |
| `biz-burnout` | Burn-out | malus | -2 | 2 | Cible avec métier | Cible passe un tour et perd 2; annulé par sabbatique | Le corps dit stop. | batterie vide | ardoise / corail | batterie presque vide | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `biz-concurrent` | Concurrent agressif | malus | -1 | 2 | Cible entrepreneur/startup | Cible perd 1 et défausse 1 | Le marché ne fait pas de cadeau. | échecs | ardoise / corail | pièces d’échecs sobres | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `biz-prix` | Prix de l’innovation | business | 4 | 1 | Métier niveau 3 ou startup | Pose | Ton travail est reconnu publiquement. | trophée | noir bleu / doré | trophée minimal doré | graphique qui monte, sceau qui se pose | clic + accord confiant |
| `biz-formation-equipe` | Formation d’équipe | business | 2 | 3 | Métier posé | Pose | Tu fais grandir les autres. | cercle | noir bleu / doré | cercle de chaises, lumière | graphique qui monte, sceau qui se pose | clic + accord confiant |
| `biz-vente-entreprise` | Vente de l’entreprise | business | 5 | 1 | Startup + équipe | Pose; défausse startup | Tu récoltes des années d’audace. | signature | noir bleu / doré | signature sur contrat élégant | graphique qui monte, sceau qui se pose | clic + accord confiant |
| `biz-teletravail` | Télétravail idéal | business | 2 | 3 | Métier tech | Pose; maison +1 | Le bureau tient dans un coin de lumière. | fenêtre | noir bleu / doré | bureau face à fenêtre | graphique qui monte, sceau qui se pose | clic + accord confiant |

### Extension Voyage & Aventure

12 cartes différentes, 23 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `voy-train-nuit` | Train de nuit | aventure | 3 | 2 | 1 revenu | Pose | Tu t’endors ici, tu te réveilles ailleurs. | train | turquoise / orange doux | train sous lune dorée | carte du monde qui se déplie | vent + percussions légères |
| `voy-montagne` | Refuge de montagne | aventure | 3 | 2 | 1 revenu | Pose | L’air pur remet les idées en place. | montagne | turquoise / orange doux | refuge, pics bleus | carte du monde qui se déplie | vent + percussions légères |
| `voy-desert` | Nuit dans le désert | aventure | 4 | 1 | 2 revenus | Pose | Le silence devient immense. | dune | turquoise / orange doux | dunes, étoiles fines | carte du monde qui se déplie | vent + percussions légères |
| `voy-plongee` | Plongée lumineuse | aventure | 3 | 2 | 2 revenus | Pose | Un autre monde, juste sous la surface. | masque | turquoise / orange doux | rayons dans l’eau turquoise | carte du monde qui se déplie | vent + percussions légères |
| `voy-tour-monde` | Tour du monde | aventure | 6 | 1 | 4 revenus | Pose; fin +1 si langues posées | Une vie entière en un voyage. | globe | turquoise / orange doux | globe, trajet doré | carte du monde qui se déplie | vent + percussions légères |
| `voy-perdu` | Perdu puis retrouvé | aventure | 2 | 3 | Voyage posé | Pose; pioche 1 | Les détours font les histoires. | boussole | turquoise / orange doux | boussole, chemin sinueux | carte du monde qui se déplie | vent + percussions légères |
| `voy-rencontre-locale` | Rencontre locale | aventure | 2 | 3 | Voyage posé | Pose | Un inconnu devient un souvenir. | thé | turquoise / orange doux | deux verres de thé | carte du monde qui se déplie | vent + percussions légères |
| `voy-photo-legendaire` | Photo légendaire | aventure | 3 | 2 | Voyage posé | Pose | L’instant parfait, capturé. | appareil photo | turquoise / orange doux | cadre photo sur paysage | carte du monde qui se déplie | vent + percussions légères |
| `voy-tempete` | Tempête en mer | malus | -1 | 2 | Cible avec voyage | Cible perd 1 | La nature rappelle qui commande. | vague | ardoise / corail | vague stylisée | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `voy-sac-perdu` | Sac perdu | malus | -1 | 2 | Cible avec voyage | Cible défausse 1 | Tout recommencer, ou presque. | valise vide | ardoise / corail | valise ouverte vide | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `voy-aurore` | Aurore boréale | aventure | 4 | 1 | 2 revenus | Pose | Le ciel danse en silence. | aurore | turquoise / orange doux | voiles turquoise sur neige | carte du monde qui se déplie | vent + percussions légères |
| `voy-pelerinage` | Chemin intérieur | aventure | 3 | 2 | Aucune | Pose; annule fatigue | Marcher pour se retrouver. | sentier | turquoise / orange doux | sentier vers lumière | carte du monde qui se déplie | vent + percussions légères |

### Extension Animaux & Nature

12 cartes différentes, 25 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `nat-refuge` | Adoption en refuge | nature | 3 | 2 | Aucune | Pose comme animal | Tu offres une seconde chance. | patte | vert forêt / crème | patte dorée, porte ouverte | feuilles qui dansent | oiseaux discrets |
| `nat-jardin-partage` | Jardin partagé | nature | 2 | 3 | Maison ou appartement | Pose | La terre se cultive ensemble. | pousses | vert forêt / crème | rangées de jeunes plantes | feuilles qui dansent | oiseaux discrets |
| `nat-ruche` | Ruche du jardin | nature | 2 | 2 | Maison jardin | Pose | Le miel demande de la patience. | ruche | vert forêt / crème | ruche stylisée, abeilles fines | feuilles qui dansent | oiseaux discrets |
| `nat-foret` | Bain de forêt | nature | 2 | 3 | Aucune | Pose; annule fatigue | Respirer sous les arbres. | arbres | vert forêt / crème | forêt bleu-vert, rayon | feuilles qui dansent | oiseaux discrets |
| `nat-veterinaire` | Vétérinaire dévoué | nature | 2 | 2 | Animal posé | Protège tous tes animaux | Il veille sur tes compagnons. | croix patte | vert forêt / crème | patte et croix douce | feuilles qui dansent | oiseaux discrets |
| `nat-animal-rare` | Compagnon rare | nature | 4 | 1 | Animal posé | Pose | Une présence qui change la maison. | licorne sobre | vert forêt / crème | silhouette féerique non enfantine | feuilles qui dansent | oiseaux discrets |
| `nat-potager` | Potager généreux | nature | 3 | 2 | Maison jardin | Pose; moments famille +1 | Tu manges ce que tu as semé. | légumes | vert forêt / crème | panier de légumes élégant | feuilles qui dansent | oiseaux discrets |
| `nat-orage` | Orage sur le jardin | malus | -1 | 2 | Cible maison/jardin | Cible perd 1 | La nature reprend sa part. | éclair | ardoise / corail | nuage, éclair doré | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `nat-escapade-chien` | Escapade du chien | malus | -1 | 2 | Cible avec chien | Cible défausse 1 | Il revient, mais tard. | laisse | ardoise / corail | laisse vide, traces | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `nat-oiseaux` | Retour des oiseaux | nature | 2 | 3 | Maison posée | Pose | Le printemps s’annonce en chantant. | nid | vert forêt / crème | nid, œufs pastel | feuilles qui dansent | oiseaux discrets |
| `nat-lac` | Maison près du lac | nature | 4 | 1 | 3 revenus | Pose comme maison | L’eau calme au bout du jardin. | lac | vert forêt / crème | maison, reflet sur lac | feuilles qui dansent | oiseaux discrets |
| `nat-protection` | Protection animale | nature | 3 | 2 | Animal posé | Bloque malus animal et +2 | Tu défends ceux qui ne parlent pas. | bouclier patte | vert forêt / crème | bouclier, patte centrale | feuilles qui dansent | oiseaux discrets |

### Extension Maison & Luxe

12 cartes différentes, 21 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `luxe-renovation` | Rénovation réussie | luxe | 3 | 2 | Maison posée | Pose | Le vieux devient nouveau. | rouleau | noir / or | mur moitié avant/après | reflet qui traverse la carte | note de piano grave |
| `luxe-terrasse` | Terrasse au couchant | luxe | 3 | 2 | Maison posée | Pose | Les soirées ont un décor. | terrasse | noir / or | terrasse, ciel doré | reflet qui traverse la carte | note de piano grave |
| `luxe-piscine` | Piscine privée | luxe | 4 | 1 | Maison + 3 revenus | Pose | L’été à domicile. | piscine | noir / or | bassin turquoise de nuit | reflet qui traverse la carte | note de piano grave |
| `luxe-cuisine-chef` | Cuisine de chef | luxe | 3 | 2 | Maison + 2 revenus | Pose; moments +1 | Chaque repas devient une fête. | cuisine | noir / or | îlot, suspensions dorées | reflet qui traverse la carte | note de piano grave |
| `luxe-voiture-collection` | Voiture de collection | luxe | 4 | 1 | 3 revenus | Pose | Un objet qui traverse le temps. | voiture ancienne | noir / or | profil élégant, reflet | reflet qui traverse la carte | note de piano grave |
| `luxe-montre` | Montre héritée | luxe | 3 | 2 | Aucune | Pose | Le temps transmis en cadeau. | montre | noir / or | montre sur velours | reflet qui traverse la carte | note de piano grave |
| `luxe-oeuvre-art` | Œuvre d’art | luxe | 4 | 1 | 2 revenus | Pose | Un mur qui raconte une histoire. | cadre | noir / or | cadre doré, abstrait sobre | reflet qui traverse la carte | note de piano grave |
| `luxe-weekend-spa` | Week-end spa | luxe | 3 | 2 | 2 revenus | Pose; annule fatigue | Le corps dit merci. | spa | noir / or | bassin, bougies, pierre | reflet qui traverse la carte | note de piano grave |
| `luxe-dette` | Crédit trop lourd | malus | -2 | 2 | Cible maison/luxe | Cible perd son dernier revenu et 2 | Le confort peut coûter cher. | chaîne dorée | ardoise / corail | chaîne fine sur maison | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `luxe-voisin-bruyant` | Voisin bruyant | malus | -1 | 2 | Cible maison | Cible perd 1 | Le calme n’est pas garanti. | haut-parleur | ardoise / corail | mur, ondes sonores | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `luxe-maison-reve` | Maison de rêve | luxe | 6 | 1 | Maison + 4 revenus | Pose | Celle que tu dessinais enfant. | villa | noir / or | villa sobre, lumières chaudes | reflet qui traverse la carte | note de piano grave |
| `luxe-deco` | Décoration signature | luxe | 2 | 3 | Maison posée | Pose | Ton style, jusque dans les détails. | lampe | noir / or | lampe sculpturale | reflet qui traverse la carte | note de piano grave |

### Extension Chance & Chaos

12 cartes différentes, 23 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `chaos-loterie` | Petit gain de loterie | chaos | 4 | 1 | Aucune | Pose comme 3 revenus | La chance passe, tu la saisis. | ticket | indigo / corail | ticket doré, confettis sobres | cartes qui tourbillonnent puis se stabilisent | whoosh joueur |
| `chaos-rencontre-imprevue` | Rencontre imprévue | chaos | 2 | 3 | Aucune | Pose comme rencontre | Le hasard écrit parfois bien. | parapluie | indigo / corail | deux silhouettes sous parapluie | cartes qui tourbillonnent puis se stabilisent | whoosh joueur |
| `chaos-echange-vies` | Échange de vies | chaos | 0 | 1 | Aucune | Échange une carte posée non protégée avec un adversaire | Et si tu vivais sa vie un instant ? | masques | indigo / corail | deux masques élégants | cartes qui tourbillonnent puis se stabilisent | whoosh joueur |
| `chaos-tourbillon` | Tourbillon de cartes | chaos | 1 | 2 | Aucune | Chaque joueur défausse 1 puis pioche 1 | Tout bouge, tout recommence. | tourbillon | indigo / corail | cartes en spirale | cartes qui tourbillonnent puis se stabilisent | whoosh joueur |
| `chaos-miroir` | Miroir du destin | chaos | 2 | 2 | Aucune | Copie l’effet sourire de la dernière carte posée, max +3 | Le destin te renvoie un clin d’œil. | miroir | indigo / corail | miroir ovale doré | cartes qui tourbillonnent puis se stabilisent | whoosh joueur |
| `chaos-retournement` | Retournement | chaos | 2 | 2 | Malus reçu ce tour | Annule le malus et pioche 2 | La roue tourne. | roue | indigo / corail | roue fine, aiguille dorée | cartes qui tourbillonnent puis se stabilisent | whoosh joueur |
| `chaos-panne-generale` | Panne générale | malus | -1 | 2 | Tous les adversaires | Chaque adversaire perd 1, max total 3 | La ville s’éteint un instant. | ampoule éteinte | ardoise / corail | ampoule sombre, ville bleue | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `chaos-rumeur` | Rumeur tenace | malus | -1 | 2 | Cible un adversaire | Cible perd 1; annulé par amitié | Les mots circulent vite. | bulles | ardoise / corail | bulles de rumeur grises | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `chaos-tresor` | Trésor oublié | chaos | 3 | 2 | Maison posée | Pose comme revenu 2 | Derrière le mur, une surprise. | coffret | indigo / corail | coffret ancien entrouvert | cartes qui tourbillonnent puis se stabilisent | whoosh joueur |
| `chaos-double-tour` | Double élan | chaos | 1 | 2 | Aucune | Pose une seconde carte ce tour | Quand tout s’aligne, avance. | double flèche | indigo / corail | deux flèches dorées | cartes qui tourbillonnent puis se stabilisent | whoosh joueur |
| `chaos-vol-carte` | Main baladeuse | malus | 0 | 2 | Cible un adversaire | Prends 1 carte au hasard de sa main, donne-lui 1 des tiennes | Un échange pas vraiment consenti. | main | ardoise / corail | main, carte glissée | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `chaos-bonne-etoile` | Bonne étoile | chaos | 3 | 2 | Aucune | Pose; protège du prochain malus | Tu es né sous un bon ciel. | étoile | indigo / corail | étoile dorée, halo | cartes qui tourbillonnent puis se stabilisent | whoosh joueur |

### Extension Sport & Santé

12 cartes différentes, 29 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `sport-course` | Première course | sport | 2 | 3 | Aucune | Pose | Tu franchis ta première ligne. | dossard | bleu électrique / blanc cassé | dossard, piste de nuit | ligne d’arrivée, pulsation | souffle + clap |
| `sport-marathon` | Marathon terminé | sport | 4 | 1 | Course posée | Pose | 42 kilomètres de volonté. | médaille | bleu électrique / blanc cassé | médaille, ruban turquoise | ligne d’arrivée, pulsation | souffle + clap |
| `sport-coach` | Coach personnel | sport | 2 | 3 | 1 revenu | Pose; sport +1 | Quelqu’un croit en ton rythme. | sifflet | bleu électrique / blanc cassé | silhouettes, chronomètre | ligne d’arrivée, pulsation | souffle + clap |
| `sport-sommeil` | Sommeil réparateur | sport | 2 | 3 | Aucune | Pose; annule fatigue | La récupération est un entraînement. | lune | bleu électrique / blanc cassé | chambre calme, lune fine | ligne d’arrivée, pulsation | souffle + clap |
| `sport-nutrition` | Assiette équilibrée | sport | 2 | 3 | Aucune | Pose | L’énergie commence dans l’assiette. | assiette | bleu électrique / blanc cassé | assiette colorée sobre | ligne d’arrivée, pulsation | souffle + clap |
| `sport-blessure` | Blessure sérieuse | malus | -2 | 2 | Cible sportif/course | Cible perd 2 | Le corps impose une pause. | genou | ardoise / corail | silhouette, zone corail | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `sport-victoire` | Victoire locale | sport | 3 | 2 | Course posée | Pose | Le quartier connaît ton nom. | podium | bleu électrique / blanc cassé | podium minimal, lumière | ligne d’arrivée, pulsation | souffle + clap |
| `sport-equipe` | Équipe du dimanche | sport | 2 | 3 | Aucune | Pose; amitié +1 | On gagne ensemble, on rit ensemble. | ballon | bleu électrique / blanc cassé | ballon, silhouettes | ligne d’arrivée, pulsation | souffle + clap |
| `sport-yoga` | Yoga du matin | sport | 2 | 3 | Aucune | Pose; bloque stress | Respirer avant de courir. | lotus | bleu électrique / blanc cassé | silhouette, soleil levant | ligne d’arrivée, pulsation | souffle + clap |
| `sport-record` | Record personnel | sport | 3 | 2 | Course ou sportif | Pose | Tu bats ton ancien toi. | chronomètre | bleu électrique / blanc cassé | chrono doré, ligne | ligne d’arrivée, pulsation | souffle + clap |
| `sport-surentrainement` | Surentraînement | malus | -1 | 2 | Cible sport | Cible perd 1 | Trop, c’est trop. | batterie | ardoise / corail | batterie orange | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `sport-sante-fer` | Santé de fer | sport | 3 | 2 | 2 cartes sport/santé | Bloque malus santé | Ton corps te remercie. | bouclier cœur | bleu électrique / blanc cassé | cœur et bouclier | ligne d’arrivée, pulsation | souffle + clap |

### Extension Créatif & Célébrité

12 cartes différentes, 22 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `crea-premier-concert` | Premier concert | creatif | 3 | 2 | Artiste ou instrument | Pose | La scène tremble, puis t’adopte. | micro | prune / doré | micro, projecteur doré | projecteur qui s’ouvre | applaudissements feutrés |
| `crea-livre` | Livre publié | creatif | 4 | 1 | Artiste/études | Pose | Ton nom sur une couverture. | livre | prune / doré | livre en vitrine | projecteur qui s’ouvre | applaudissements feutrés |
| `crea-viral` | Vidéo virale | creatif | 3 | 2 | Aucune | Pose; pioche 1 | Le monde regarde, un instant. | play | prune / doré | bouton play, particules | projecteur qui s’ouvre | applaudissements feutrés |
| `crea-expo` | Exposition personnelle | creatif | 4 | 1 | Artiste | Pose | Tes œuvres trouvent leur public. | galerie | prune / doré | galerie sobre, cadres | projecteur qui s’ouvre | applaudissements feutrés |
| `crea-fans` | Fans fidèles | creatif | 2 | 3 | Créatif posé | Pose | Ils reviennent pour toi. | cœurs | prune / doré | silhouettes, cœurs discrets | projecteur qui s’ouvre | applaudissements feutrés |
| `crea-scandale` | Polémique | malus | -2 | 2 | Cible créatif/célèbre | Cible perd 2 | La lumière brûle parfois. | flash | ardoise / corail | flashs, silhouette | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `crea-prix` | Prix du public | creatif | 4 | 1 | Créatif posé | Pose | Le public a choisi. | trophée étoile | prune / doré | étoile sur socle | projecteur qui s’ouvre | applaudissements feutrés |
| `crea-collab` | Collaboration rêvée | creatif | 3 | 2 | Artiste | Pose | Deux talents, une œuvre. | duo | prune / doré | deux silhouettes, piano | projecteur qui s’ouvre | applaudissements feutrés |
| `crea-studio` | Studio créatif | creatif | 3 | 2 | 2 revenus | Pose | Un lieu pour créer sans fin. | studio | prune / doré | studio, lumière chaude | projecteur qui s’ouvre | applaudissements feutrés |
| `crea-inspiration` | Inspiration soudaine | creatif | 2 | 3 | Aucune | Pioche 2, pose éventuellement 1 créative | L’idée arrive sans prévenir. | ampoule | prune / doré | ampoule dorée, carnet | projecteur qui s’ouvre | applaudissements feutrés |
| `crea-burnout-creatif` | Page blanche | malus | -1 | 2 | Cible artiste | Cible défausse 1 | Rien ne vient, pour l’instant. | page blanche | ardoise / corail | page vide, crayon posé | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `crea-legende` | Légende vivante | creatif | 6 | 1 | 3 cartes créatives | Pose | Ton nom traverse les générations. | affiche | prune / doré | affiche élégante, nom doré | projecteur qui s’ouvre | applaudissements feutrés |

### Extension Adulte coquin 18+ (optionnelle, non explicite)

12 cartes différentes, 29 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `adulte-regard` | Regard qui dure | adulte | 2 | 3 | Rencontre ou union; 18+ activé | Pose; couple +1 | Tout commence par un silence complice. | regard | bordeaux / or rose | deux profils, lumière tamisée | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-diner-chandelles` | Dîner aux chandelles | adulte | 2 | 3 | Union/rencontre; 18+ | Pose | La table est petite, l’ambiance immense. | bougies | bordeaux / or rose | bougies, verres, flou doré | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-weekend-amoureux` | Week-end amoureux | adulte | 3 | 2 | Union + 1 revenu; 18+ | Pose | Deux jours rien que pour vous. | clé hôtel | bordeaux / or rose | clé, porte entrouverte, lumière chaude | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-danse-lente` | Danse lente | adulte | 2 | 3 | Rencontre/union; 18+ | Pose | La musique fait le reste. | vinyle | bordeaux / or rose | vinyle, silhouettes enlacées sobres | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-message-nocturne` | Message nocturne | adulte | 2 | 3 | Rencontre; 18+ | Pose; pioche 1 | Un texto qui fait sourire dans le noir. | téléphone | bordeaux / or rose | téléphone, lune, bulle discrète | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-surprise` | Surprise coquine | adulte | 3 | 2 | Union; 18+; consentement mutuel | Pose | Tu avais tout prévu, sauf son sourire. | cadeau | bordeaux / or rose | boîte cadeau, ruban bordeaux | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-bain-moussant` | Bain moussant | adulte | 2 | 2 | Maison; 18+ | Pose; annule fatigue | La vapeur, les bougies, le calme. | bain | bordeaux / or rose | baignoire, mousse, bougies | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-jeu-de-role-doux` | Jeu de rôle doux | adulte | 3 | 2 | Union; 18+; consentement explicite | Pose | Vous inventez un autre scénario, en riant. | masques | bordeaux / or rose | masques élégants, théâtre | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-desir-partage` | Désir partagé | adulte | 3 | 2 | Union; 18+ | Pose; bloque dispute | L’envie est là, des deux côtés. | flamme douce | bordeaux / or rose | flamme stylisée, halo | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-lendemain-tendre` | Lendemain tendre | adulte | 2 | 3 | Carte adulte posée; 18+ | Pose | Le café au lit prolonge la nuit. | café lit | bordeaux / or rose | plateau petit-déjeuner, draps crème | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |
| `adulte-jalousie` | Petite jalousie | malus | -1 | 2 | Cible union; 18+ | Cible perd 1; annulé par confiance | Un regard de trop, un cœur qui pique. | miroir | ardoise / corail | miroir, silhouette floue | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `adulte-confiance` | Confiance totale | adulte | 3 | 2 | Union; 18+ | Bloque malus couple; +2 | Vous pouvez tout vous dire. | mains | bordeaux / or rose | mains entrelacées, lumière douce | lumière tamisée, voile qui se soulève sans montrer | jazz doux, jamais explicite |

### Extension Enfants & Famille douce

12 cartes différentes, 30 exemplaires.

| id | Carte | Catégorie | Sourires | Exemplaires | Condition | Effet | Description | Icône | Palette | Composition visuelle à coder | Animation | Son |
|---|---|---|---:|---:|---|---|---|---|---|---|---|---|
| `doux-cabane` | Cabane dans le salon | doux | 2 | 3 | Enfant ou maison | Pose | Un château en coussins. | cabane | pastel / crème | cabane, guirlande douce | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-histoire-soir` | Histoire du soir | doux | 2 | 3 | Enfant posé | Pose | Encore une page, promis. | livre enfant | pastel / crème | livre ouvert, étoiles | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-gouter` | Goûter maison | doux | 2 | 3 | Aucune | Pose | Le sucre et les rires. | gâteau | pastel / crème | gâteau simple, table claire | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-velo-enfant` | Premier vélo | doux | 2 | 2 | Enfant posé | Pose | Tu cours derrière, puis tu lâches. | petit vélo | pastel / crème | vélo enfant, parc | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-doudou` | Doudou retrouvé | doux | 2 | 2 | Enfant posé | Annule un malus moral | La crise est finie. | peluche | pastel / crème | peluche sobre, lumière | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-dessin` | Dessin sur le frigo | doux | 2 | 3 | Enfant posé | Pose | Le plus beau musée de la maison. | dessin | pastel / crème | dessin coloré sur frigo | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-pique-nique` | Pique-nique | doux | 2 | 3 | Aucune | Pose | Une nappe, un arbre, du temps. | panier | pastel / crème | panier, prairie douce | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-chien-enfant` | Ami à quatre pattes | doux | 3 | 2 | Enfant + animal | Pose | Ils grandissent ensemble. | enfant chien | pastel / crème | silhouettes enfant et chien | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-ecole-joie` | École joyeuse | doux | 2 | 3 | Enfant posé | Pose | Apprendre en souriant. | cartable | pastel / crème | cartable, soleil | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-nuit-etoiles` | Nuit sous les étoiles | doux | 3 | 2 | Maison/famille | Pose | Compter les étoiles jusqu’au sommeil. | tente | pastel / crème | tente, ciel étoilé | nuages et étoiles qui glissent | berceuse instrumentale |
| `doux-colere` | Grosse colère | malus | -1 | 2 | Cible enfant/famille | Cible perd 1 | Les émotions débordent. | nuage | ardoise / corail | nuage gris, éclair doux | carte qui tremble, vignette sombre | son sec, jamais agressif |
| `doux-calins` | Câlins réparateurs | doux | 3 | 2 | Famille posée | Annule malus et +2 | Tout va mieux après. | cœur | pastel / crème | silhouettes enlacées | nuages et étoiles qui glissent | berceuse instrumentale |

## Équilibrage conseillé

- Base classique : garder les exemplaires indiqués pour une partie de 35 à 50 minutes.
- À 2 joueurs : retirer 20 % des malus et les cartes uniques à très fort score si la partie semble trop swing.
- À 5-6 joueurs : ajouter une extension ou doubler les cartes libres de base : moments, animaux, rencontres, études niveau 1.
- Ne jamais activer toutes les extensions en même temps sauf mode Grande vie : choisir 1 à 3 extensions pour garder une identité claire.
- L’extension adulte ne doit jamais être mélangée sans accord explicite de tous les joueurs majeurs.

## Checklist visuelle pour Claude

- [ ] Composant carte TV et téléphone partagé, lisible de loin.
- [ ] Icônes vectorielles originales par carte, pas d’emoji comme icône principale.
- [ ] Palette par catégorie respectée, direction sobre premium.
- [ ] Animation d’entrée, pose, malus, protection, grand moment, podium.
- [ ] Son court par catégorie, volume TV réglable, option silence.
- [ ] État jouable / non jouable avec raison claire sur téléphone.
- [ ] Main privée jamais envoyée à la TV.
- [ ] Extension adulte désactivée par défaut, verrou 18+ et consentement dans le salon.
