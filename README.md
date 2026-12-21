# Vie en Sourires — plateforme de jeux locaux, app Android TV native + téléphones

Jeu de cartes de vie familial **original**, inspiré des mécaniques générales des jeux de parcours de vie (études, métier, rencontres, famille, maison…), sans copier les cartes, textes ni visuels de Smile Life ou d’un autre jeu.

Direction : **sobre premium** — bleu nuit profond, doré fin, turquoise discret.
La **TV affiche la table centrale** et un **QR code** ; chaque joueur rejoint depuis **son smartphone** (main privée sur le téléphone), sur le **même Wi-Fi**, sans compte et sans installation — **iPhone et Android**, juste en scannant le QR code. La partie se passe **100 % en local**, avec une faible latence.

## La vision plateforme

Vie en Sourires est le **premier jeu** d’une plateforme de jeux de soirée en local : catalogue de jeux sur la TV, joueurs qui rejoignent par QR code avec leur nom, leur couleur et leur avatar, animations et sound design premium, puis d’autres jeux (quiz, blind test, dessin, votes…) sur la même coquille.

**Objectif principal : une vraie application Android TV native installable** (APK/AAB), interface télécommande, serveur local embarqué dans la TV (HTTP + WebSocket), QR code vers l’IP locale de la TV, téléphones iOS/Android par navigateur sans installation, partie 100 % locale. Pas seulement une page web servie par un PC.

- [ANDROID_TV_APP.md](ANDROID_TV_APP.md) — architecture de l’app TV native : Kotlin, Compose for TV, serveur Ktor embarqué, IP locale, permissions, veille, build APK/AAB, installation ADB/USB, Play Store.
- [CARTES-ET-REGLES.md](CARTES-ET-REGLES.md) — catalogue complet des cartes originales, extensions, visuels à créer en code et règles complètes.
- [PLATFORM.md](PLATFORM.md) — vision, architecture TV hôte / téléphone manette privée, profils, animations et sons, catalogue futur.
- [ROADMAP.md](ROADMAP.md) — les phases, du prototype de référence à l’app Android TV native puis au catalogue et aux packs.
- [android-tv/](android-tv/README.md) — dossier de la future application Android TV native.

Le prototype actuel à la racine du dépôt correspond à la phase 1 : un seul jeu, serveur lancé depuis un PC du salon. Il sert de **référence moteur et règles** et d’outil de test rapide ; le produit final est l’app TV native. Les instructions ci-dessous concernent ce prototype PC.

## Ce qu’il faut

- Un PC Windows (ou Mac/Linux) qui fera tourner le serveur, branché au même Wi-Fi que la TV et les téléphones.
- **Node.js 18 ou plus** : https://nodejs.org (version LTS).
- Une Android TV (ou n’importe quel écran) avec un navigateur.
- Les smartphones des joueurs.

## Installation (une seule fois)

Ouvre un terminal dans le dossier du projet (dans l’Explorateur Windows : clic droit dans le dossier → « Ouvrir dans le terminal »), puis :

```powershell
npm install
```

## Lancer une partie

```powershell
npm start
```

Le terminal affiche des adresses, par exemple :

```text
Sur ce PC        : http://localhost:3000/tv
Sur le réseau    : http://192.168.1.42:3000/tv   <- ouvre cette adresse sur la TV
```

1. **Sur la TV** : ouvre le navigateur et va sur l’adresse « Sur le réseau » (avec l’IP de ton PC), par exemple `http://192.168.1.42:3000/tv`.
2. Clique **« Créer la partie »** : la TV affiche un **QR code** et un **code à 4 chiffres**.
3. **Chaque joueur** scanne le QR code avec son téléphone, entre son prénom, puis **Rejoindre**.
4. Quand tout le monde est dans le salon (2 à 6 joueurs), clique **« Démarrer »** sur la TV.
5. À son tour, chaque joueur joue depuis son téléphone : **Piocher → Poser ou Défausser → Fin du tour**. La TV montre la table, les plateaux et les sourires en direct.

Pour arrêter le serveur : `Ctrl + C` dans le terminal.

## Trouver l’IP locale du PC sous Windows

Si l’adresse affichée ne marche pas, vérifie l’IP du PC : touche Windows → tape `cmd` → Entrée → tape :

```powershell
ipconfig
```

Cherche **« Adresse IPv4 »** sous ta carte Wi-Fi (souvent `192.168.1.x` ou `192.168.0.x`). L’adresse TV est alors `http://CETTE-IP:3000/tv`.

> Important : ouvre la page TV avec **l’IP locale**, pas avec `localhost`. Le QR code est construit à partir de l’adresse utilisée pour ouvrir la page TV : si tu ouvres la TV via `localhost`, les téléphones ne pourront pas suivre le QR code.

## Pare-feu Windows

Au premier `npm start`, Windows peut demander d’autoriser Node.js sur le réseau : choisis **« Réseaux privés »** et **Autoriser**. Si tu as cliqué « Annuler » et que les téléphones n’arrivent pas à se connecter : Paramètres → Confidentialité et sécurité → Sécurité Windows → Pare-feu → « Autoriser une application » → coche **Node.js** pour les réseaux privés.

## Android TV

Prototype PC actuel :

- Utilise le navigateur de la TV (ou installe un navigateur depuis le Play Store de la TV si aucun n’est présent).
- Mets la page en plein écran si le navigateur le propose.
- La télécommande ne sert qu’à créer/démarrer la partie : le jeu se joue sur les téléphones.

Produit cible : **application Android TV native installable**, lancée depuis l’écran d’accueil de la TV, sans PC et sans navigateur à ouvrir. Voir [ANDROID_TV_APP.md](ANDROID_TV_APP.md) et le dossier [android-tv/](android-tv/README.md).

## Dépannage

| Problème | Solution |
|---|---|
| Le téléphone ne charge pas la page | Même Wi-Fi que le PC ? IP correcte ? Pare-feu Node autorisé (voir ci-dessus) ? |
| « Code de partie introuvable » | Le serveur a été redémarré entre-temps (les parties vivent en mémoire). Recrée une partie sur la TV. |
| Le QR code mène à `localhost` | Tu as ouvert la TV via `localhost`. Rouvre-la via l’IP locale du PC, puis recrée la partie. |
| Un joueur a fermé son onglet | Il rouvre le lien du QR code : sa session est retrouvée automatiquement sur le même téléphone. |
| Port 3000 déjà utilisé | Lance avec un autre port : PowerShell `$env:PORT=3001; npm start`, puis utilise `:3001` dans les adresses. |
| La TV et le PC ne se voient pas | Évite le Wi-Fi « invité » et les répéteurs qui isolent les appareils ; branche le PC en Ethernet si possible. |

## Règles du prototype

- 2 à 6 joueurs, 5 cartes en main. À ton tour : pioche 1 carte, pose 1 carte (ou défausse), puis fin du tour (main ramenée à 5).
- Chaînes de vie : **Études → Métier → Revenu**, **Rencontre → Union → Enfant**. Maison et voyage demandent un revenu. Animal, moments et coups de pouce sont libres.
- Les **malus** se posent sur un adversaire (−1 sourire). La partie se termine quand la pioche est vide : le plus de sourires gagne.
- Les mains sont privées : la TV ne les reçoit jamais.

## Structure du projet

```text
src/server.js   Serveur Express + Socket.IO, QR code, salons de partie
src/game.js     Moteur de jeu pur (règles, tours, scores) — testable
src/cards.js    Cartes originales du jeu
public/tv.html  Écran TV (table centrale + QR code)
public/play.html Écran téléphone (main privée)
public/style.css Direction sobre premium
test/           Tests du moteur (npm test)
PLATFORM.md     Vision et architecture de la plateforme de jeux locaux
ANDROID_TV_APP.md Architecture de l’app Android TV native (objectif principal)
android-tv/     Future application Android TV native (Kotlin, Compose for TV)
ROADMAP.md      Phases de développement, du prototype à l’app TV native
CLAUDE.md       Brief pour Claude Desktop / Claude Code
```

## Commandes

```powershell
npm install   # installer les dépendances
npm start     # lancer le serveur
npm run dev   # lancer avec rechargement automatique
npm test      # tester le moteur de jeu
```
