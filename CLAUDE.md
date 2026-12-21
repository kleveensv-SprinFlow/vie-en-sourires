# CLAUDE.md — Vie en Sourires

Brief pour Claude Desktop / Claude Code. Lis ce fichier avant de modifier le projet.

## Le projet

**Vie en Sourires** est le premier jeu d’une **plateforme de jeux locaux** (décision du 21 décembre 2026) : catalogue de jeux sur la TV, joueurs qui rejoignent par QR code depuis n’importe quel smartphone iOS/Android sans installation ni compte, partie 100 % locale faible latence, profils joueurs (nom, couleur, avatar), animations et sound design premium, puis d’autres jeux sur la même coquille. Lis [PLATFORM.md](PLATFORM.md) pour la vision et l’architecture cible, et [ROADMAP.md](ROADMAP.md) pour les phases. Le code actuel est la phase 1 : un seul jeu, serveur sur un PC du salon. Toute évolution doit rapprocher de la plateforme sans casser le prototype jouable.

Le jeu lui-même : cartes de vie familial **original**, direction **sobre premium** (bleu nuit profond, doré fin, turquoise discret, beaucoup d’espace, typographie élégante lisible de loin).
Expérience cible : **la TV est la table centrale** (plateaux, scores en sourires, tour en cours, QR code) ; **chaque joueur joue depuis son smartphone** (main privée), en rejoignant par **QR code** sur le même Wi-Fi. Aucun compte, aucune installation côté joueurs.

## Règle d’or — propriété intellectuelle

Le jeu est inspiré des mécaniques générales des jeux de parcours de vie, mais **ne copie jamais** les cartes, noms, textes, visuels, logo ou règles détaillées de Smile Life ou d’un autre jeu existant. Toutes les cartes de `src/cards.js` sont originales : garde-les ainsi, écris les nouvelles dans le même esprit.

## Architecture

Architecture cible de la plateforme (détail dans [PLATFORM.md](PLATFORM.md)) : TV hôte affichant le catalogue puis la table commune, téléphone manette privée rejoint par QR code, hôte local qui valide les actions et diffuse l’état en temps réel. Aujourd’hui l’hôte est un PC du salon ; la cible phase 4 est une app Android TV qui héberge elle-même le serveur local. Garde le code découpé pour que la coquille commune (salon QR, profils, temps réel, animations, sons, podium) puisse servir à d’autres jeux sans réécrire Vie en Sourires.

Code actuel (phase 1) :

- `src/server.js` — Express + Socket.IO. Sert `/tv` et `/play`, crée les parties (code 4 chiffres), génère le QR code vers `/play?code=XXXX` à partir de l’hôte utilisé pour ouvrir la page TV, diffuse l’état. Les parties vivent en mémoire (pas de base de données).
- `src/game.js` — moteur pur, sans réseau : `createGame`, `addPlayer`, `startGame`, `draw`, `playCard`, `discard`, `endTurn`, `publicState` (vue TV, **jamais les mains**), `privateState` (vue joueur). Toute règle nouvelle va ici, avec un test.
- `src/cards.js` — définitions de cartes originales (`type`, `requires`, `smiles`, `copies`, `target`, `bonusDraw`).
- `public/tv.html`, `public/play.html`, `public/style.css` — front vanilla, aucun build. TV : lisible à 3 mètres, gros textes. Téléphone : gros boutons tactiles, main privée, cartes jouables mises en lumière.

## Règles actuelles du prototype

2–6 joueurs, 5 cartes. Tour : pioche → pose ou défausse → fin de tour (main ≤ 5). Chaînes Études→Métier→Revenu et Rencontre→Union→Enfant ; maison/voyage exigent un revenu ; malus sur un adversaire ; fin quand la pioche est vide, plus de sourires gagne.

## Commandes

```bash
npm install
npm start      # serveur sur http://localhost:3000/tv (+ IP locale affichée)
npm run dev    # rechargement automatique
npm test       # tests du moteur (node --test)
```

## Conventions

- Code simple et lisible, pas de framework front, pas de build, pas de base de données tant que le local suffit.
- Français dans l’interface et les messages joueurs ; identifiants de code en anglais.
- Ne jamais envoyer la main d’un joueur à la TV ni aux autres joueurs.
- Valider chaque action côté serveur (tour, condition de carte, cible) : ne jamais faire confiance au client.
- Après chaque modification du moteur : `npm test`. Après chaque modification serveur/front : lancer `npm start` et tester un vrai parcours TV + 2 téléphones (ou 2 onglets).

## Prochaines étapes

Suis [ROADMAP.md](ROADMAP.md). En résumé :

1. **Phase 1 — Vie en Sourires jouable au salon** : partie complète testée TV + téléphones réels iPhone/Android, écran de fin podium + « Rejouer », reconnexion propre, équilibrage partie courte / classique, joueurs IA pour tester seul.
2. **Phase 2 — Profils, animations, sons** : nom / couleur / avatar avec mémoire locale sur le téléphone, salon TV vivant, animations des grands moments (union, enfant, maison, coup dur), sound design premium sur la TV, haptique téléphone.
3. **Phase 3 — Catalogue multi-jeux** : écran catalogue TV navigable à la télécommande, coquille commune extraite (salon QR, profils, temps réel, animations, sons, podium), deuxième jeu original simple (quiz ou votes).
4. **Phase 4 — App Android TV hôte** : l’app TV embarque le serveur local, plus besoin de PC ; le mode PC reste l’environnement de développement.
5. **Phase 5 — Packs et store** : packs de cartes et de contenu, boutique dans le catalogue, statistiques de salon locales. Hébergement en ligne seulement en option, jamais au détriment du modèle local sans compte.
