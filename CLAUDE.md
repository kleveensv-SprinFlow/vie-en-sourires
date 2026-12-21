# CLAUDE.md — Vie en Sourires

Brief pour Claude Desktop / Claude Code. Lis ce fichier avant de modifier le projet.

## Le projet

**Vie en Sourires** est le premier jeu d’une **plateforme de jeux locaux** (décision du 21 décembre 2026) : catalogue de jeux sur la TV, joueurs qui rejoignent par QR code depuis n’importe quel smartphone iOS/Android sans installation ni compte, partie 100 % locale faible latence, profils joueurs (nom, couleur, avatar), animations et sound design premium, puis d’autres jeux sur la même coquille.

**Objectif principal, précisé le 21 décembre 2026 : une vraie application Android TV native installable** (APK/AAB), interface TV télécommande, serveur local embarqué dans l’app TV (HTTP + WebSocket), QR code vers l’IP locale de la TV, client téléphone web servi par la TV. Pas seulement une page web servie par un PC. Lis [CARTES-ET-REGLES.md](CARTES-ET-REGLES.md) pour le catalogue complet des cartes/extensions/règles et les visuels à générer en code. Lis [ANDROID_TV_APP.md](ANDROID_TV_APP.md) pour l’architecture précise, [PLATFORM.md](PLATFORM.md) pour la vision, [ROADMAP.md](ROADMAP.md) pour les phases. Le code web actuel est la phase 1 et la **référence moteur/règles** : un seul jeu, serveur sur un PC du salon. Crée l’app native dans `android-tv/` sans casser ce prototype jouable.

Le jeu lui-même : cartes de vie familial **original**, direction **sobre premium** (bleu nuit profond, doré fin, turquoise discret, beaucoup d’espace, typographie élégante lisible de loin).
Expérience cible : **la TV est la table centrale** (plateaux, scores en sourires, tour en cours, QR code) ; **chaque joueur joue depuis son smartphone** (main privée), en rejoignant par **QR code** sur le même Wi-Fi. Aucun compte, aucune installation côté joueurs.

## Règle d’or — propriété intellectuelle

Le jeu est inspiré des mécaniques générales des jeux de parcours de vie, mais **ne copie jamais** les cartes, noms, textes, visuels, logo ou règles détaillées de Smile Life ou d’un autre jeu existant. Toutes les cartes de `src/cards.js` sont originales : garde-les ainsi, écris les nouvelles dans le même esprit.

## Architecture

Architecture cible (détail dans [ANDROID_TV_APP.md](ANDROID_TV_APP.md) et [PLATFORM.md](PLATFORM.md)) : **application Android TV native** en Kotlin + Jetpack Compose for TV, catalogue et table commune à la télécommande, serveur local embarqué Ktor (HTTP + WebSocket, NanoHTTPD en plan B), QR code vers l’IP locale de la TV, client téléphone web servi par la TV, moteur Kotlin pur porté depuis `src/game.js`. Aujourd’hui l’hôte de référence est un PC du salon ; ce n’est pas le produit final. Garde le code découpé pour que la coquille commune (salon QR, profils, temps réel, animations, sons, podium) puisse servir à d’autres jeux sans réécrire Vie en Sourires.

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

Suis [ROADMAP.md](ROADMAP.md) et [ANDROID_TV_APP.md](ANDROID_TV_APP.md). En résumé :

1. **Phase 1 — Prototype de référence jouable au salon (PC)** : partie complète testée TV + téléphones réels iPhone/Android, écran de fin podium + « Rejouer », reconnexion propre, équilibrage partie courte / classique, joueurs IA pour tester seul.
2. **Phase 2 — Profils, animations, sons** : nom / couleur / avatar avec mémoire locale sur le téléphone, salon TV vivant, animations des grands moments (union, enfant, maison, coup dur), sound design premium sur la TV, haptique téléphone.
3. **Phase 3 — Catalogue multi-jeux** : écran catalogue TV navigable à la télécommande, coquille commune extraite (salon QR, profils, temps réel, animations, sons, podium), deuxième jeu original simple (quiz ou votes).
4. **Phase 4 — Application Android TV native, objectif principal** : créer le projet Kotlin + Compose for TV dans `android-tv/`, serveur Ktor embarqué, QR code vers l’IP locale de la TV, moteur porté en Kotlin pur avec tests, APK debug installé par ADB/USB, partie complète sur vraie TV sans PC, puis AAB release et Play Store plus tard. Le mode PC reste l’environnement de développement et la référence règles.
5. **Phase 5 — Packs et store** : packs de cartes et de contenu, boutique dans le catalogue, statistiques de salon locales. Hébergement en ligne seulement en option, jamais au détriment du modèle local sans compte.

Quand Kleveens demande de créer l’app TV : travaille dans `android-tv/`, ne casse pas le prototype web, explique en français simple ce qui est installé, comment lancer l’APK sur la TV et comment les téléphones rejoignent par QR code.
