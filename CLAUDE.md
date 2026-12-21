# CLAUDE.md — Vie en Sourires

Brief pour Claude Desktop / Claude Code. Lis ce fichier avant de modifier le projet.

## Le projet

Jeu de cartes de vie familial **original**, direction **sobre premium** (bleu nuit profond, doré fin, turquoise discret, beaucoup d’espace, typographie élégante lisible de loin).
Expérience cible : **la TV est la table centrale** (plateaux, scores en sourires, tour en cours, QR code) ; **chaque joueur joue depuis son smartphone** (main privée), en rejoignant par **QR code** sur le même Wi-Fi. Aucun compte, aucune installation côté joueurs.

## Règle d’or — propriété intellectuelle

Le jeu est inspiré des mécaniques générales des jeux de parcours de vie, mais **ne copie jamais** les cartes, noms, textes, visuels, logo ou règles détaillées de Smile Life ou d’un autre jeu existant. Toutes les cartes de `src/cards.js` sont originales : garde-les ainsi, écris les nouvelles dans le même esprit.

## Architecture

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

## Prochaines étapes suggérées

1. Écran de fin soigné sur TV (podium) et bouton « Rejouer ».
2. Animations sobres des grands moments (union, enfant, maison) sur la TV.
3. Plus de cartes originales et équilibrage (partie courte / classique).
4. Joueurs IA pour tester seul.
5. Sons discrets et retour haptique sur téléphone.
6. Plus tard seulement : hébergement en ligne (HTTPS + domaine) si le jeu doit sortir du réseau local ; emballage Android TV (TWA/WebView) si besoin d’une vraie app TV.
