# Plateforme de jeux locaux TV + smartphones

Décision produit du **21 décembre 2026** : ce projet n’est pas seulement un jeu.
C’est le premier titre d’une **plateforme de jeux de soirée en local**, pensée pour
le salon : la TV est l’écran commun, chaque smartphone devient une manette
privée, et personne n’installe rien.

Précision du même jour : l’objectif principal est une **vraie application
Android TV native et installable** (APK/AAB), pas seulement une page web
servie par un PC. L’app TV affiche le catalogue, héberge le serveur local
embarqué (HTTP + WebSocket), montre le QR code vers son IP locale, et les
téléphones iOS/Android rejoignent par navigateur sans installation.
Architecture détaillée : [ANDROID_TV_APP.md](ANDROID_TV_APP.md). Cartes, extensions et règles : [CARTES-ET-REGLES.md](CARTES-ET-REGLES.md). Le prototype
web lancé depuis un PC reste la référence moteur/règles et l’outil de test
rapide, pas le produit final.

**Vie en Sourires** est le premier jeu de la plateforme. Il sert de preuve
d’expérience : si rejoindre, jouer, regarder et rejouer est fluide et beau sur
ce jeu, la même coquille servira aux suivants.

## La promesse

1. On allume la TV et on choisit un jeu dans le catalogue.
2. La TV affiche un **QR code** et un code de partie.
3. Chaque joueur scanne avec son téléphone, **iPhone ou Android**, sans
   installation, sans compte, sans mot de passe.
4. Il choisit son **nom**, sa **couleur** et son **avatar**.
5. La partie se déroule **100 % en local**, sur le réseau de la maison, avec
   une **faible latence** : les actions partent du téléphone et s’affichent sur
   la TV quasi instantanément.
6. La TV montre ce que tout le monde doit voir ; le téléphone garde ce qui est
   privé (main de cartes, choix, réponses secrètes selon le jeu).

Zéro friction : pas de manettes à acheter ou à appairer, pas d’applications à
installer pour les invités, pas de comptes à créer, pas d’attente.

## Architecture cible

```text
┌──────────────────────────────────────────────┐  Wi-Fi   ┌─────────────────┐
│ Application Android TV native                │  local   │ Téléphone       │
│ Interface TV télécommande, catalogue,        │ ◄──────► │ Navigateur      │
│ table commune, animations, sons, QR code     │          │ Manette privée  │
│ Serveur local embarqué HTTP + WebSocket      │          │ Main / choix    │
│ Moteur de jeu, parties, état, temps réel     │          │ Nom, avatar     │
└──────────────────────────────────────────────┘          └─────────────────┘
Prototype de référence : même expérience servie par un PC du salon
(npm start), pour développer et tester les règles rapidement.
```

### TV hôte / catalogue

- Écran d’accueil sobre premium : catalogue de jeux en grandes cartes,
  lisible à 3 mètres, navigable à la télécommande (flèches + OK + retour).
- Pour chaque jeu : titre, nombre de joueurs, durée, ambiance, bouton Jouer.
- Au lancement : salon de partie avec QR code, code court, joueurs connectés
  en direct (nom, couleur, avatar), bouton Démarrer quand tout le monde est là.
- Pendant la partie : table commune, scores, tour en cours, grands moments
  animés. La TV ne reçoit **jamais** les informations privées des joueurs
  (mains de cartes, réponses secrètes).

### Téléphone manette privée

- Page web ouverte par le QR code, dans le navigateur du téléphone :
  **aucune installation**, iOS et Android, aucun compte.
- Profil léger à l’arrivée : nom, couleur, avatar. La session est retrouvée
  automatiquement si l’onglet est fermé puis rouvert sur le même téléphone.
- Interface tactile simple : gros boutons, une action claire à la fois,
  explication courte de ce qui est jouable, retour haptique quand c’est utile.
- Le téléphone ne décide jamais des règles : il envoie des intentions,
  l’hôte valide et diffuse le nouvel état.

### Hôte local : l’application Android TV

- **Cible principale** : une application Android TV native installable
  (Kotlin, Jetpack Compose for TV) qui embarque le serveur local
  (Ktor HTTP + WebSocket, ou NanoHTTPD en plan B), sert le client téléphone,
  génère le QR code vers l’IP locale de la TV et valide les actions.
  Détail complet : [ANDROID_TV_APP.md](ANDROID_TV_APP.md), code dans
  `android-tv/`.
- Le prototype actuel tourne sur un PC du salon (`npm start`) : il sert de
  référence moteur/règles et d’environnement de test, pas de produit final.
- Alternatives possibles plus tard : mini-serveur domestique (type
  Raspberry Pi) ou hébergement en ligne optionnel. Le modèle de référence
  reste le **local sans compte** : la partie vit sur le réseau de la maison,
  les données des joueurs ne sortent pas du salon.

### Temps réel et latence

- Communication par WebSocket natif entre l’app TV et chaque téléphone
  (Socket.IO dans le prototype PC de référence).
- En local, l’aller-retour d’une action se compte en millisecondes ou
  dizaines de millisecondes : largement assez pour des jeux de cartes, de
  quiz, de vote ou de dessin. Le ressenti premium viendra des animations,
  pas de la vitesse brute.
- Conditions d’une bonne expérience : même Wi-Fi pour tout le monde, éviter
  les réseaux invités qui isolent les appareils, hôte éveillé pendant la
  partie.

## Profils joueurs

- Nom affiché partout (TV, téléphone, podium).
- Couleur personnelle, reprise dans les plateaux, les cartes posées, les
  animations et le classement.
- Avatar simple et élégant (initiale stylisée, icône ou illustration sobre),
  sans photo obligatoire.
- Aucun compte : le profil vit le temps de la partie, avec une mémoire locale
  sur le téléphone pour retrouver son nom et sa couleur à la partie suivante.
- Plus tard, si utile : statistiques de salon (victoires, sourires cumulés)
  stockées localement sur l’hôte, toujours sans compte en ligne.

## Animations et sound design

Direction **sobre premium** : bleu nuit profond, doré fin, turquoise discret,
beaucoup d’espace, typographie élégante lisible de loin. Pas de cartoon
enfantin, pas de surcharge.

Animations à soigner, dans cet ordre :

1. Arrivée d’un joueur dans le salon (nom + couleur + avatar sur la TV).
2. Carte jouée : elle part du téléphone et se pose sur la table TV.
3. Grands moments de Vie en Sourires : union, enfant, maison, héritage,
   coup dur — plein écran bref, lumière dorée ou voile sombre selon l’émotion.
4. Changement de tour, score qui monte, joueur actif mis en lumière.
5. Fin de partie : podium animé, classement, bouton Rejouer.

Sound design, discret et cohérent :

- Sons courts d’interface : rejoindre, piocher, poser, valider, tour suivant.
- Signatures sonores des grands moments (union, naissance, maison, malus).
- Ambiance musicale très légère et optionnelle, coupable d’un geste.
- Le son sort de la TV ; les téléphones restent silencieux ou haptiques.
- Dans l’app TV native, le son est géré par l’application (SoundPool /
  Media3) ; dans le prototype navigateur, il démarre après une interaction.

## Catalogue de jeux futurs

La coquille plateforme (catalogue, salon QR, profils, temps réel, animations,
sons) est commune ; chaque jeu apporte ses règles et ses écrans.

Idées de catalogue, toutes originales :

1. **Vie en Sourires** — jeu de cartes de parcours de vie. Premier jeu, en
   cours.
2. **Quiz familial** — questions sur la TV, réponses privées sur téléphone,
   classement en direct.
3. **Blind test** — extraits audio sur la TV, réponses au téléphone.
4. **Dessin deviné** — un joueur dessine sur son téléphone, les autres
   devinent, la TV montre le dessin en grand.
5. **Votes et débats** — questions d’ambiance, votes secrets, révélation
   animée sur la TV.
6. **Bluff** — réponses inventées, vote pour la vraie, points de tromperie.
7. **Réflexes** — mini-jeux courts de rapidité et de précision au tactile.
8. **Version enfants** — règles simplifiées, grandes images, parties courtes.

Chaque jeu doit respecter les mêmes règles plateforme : zéro installation
côté joueurs, informations privées jamais envoyées à la TV, validation côté
hôte, lisibilité TV à 3 mètres, gros boutons téléphone.

## Packs et store, plus tard

Quand le catalogue existera, une boutique locale pourra proposer des packs :
nouvelles cartes pour Vie en Sourires, thèmes de quiz, ambiances visuelles et
sonores, jeux supplémentaires. Le modèle reste simple : le salon achète ou
débloque un pack une fois, les invités continuent de jouer sans rien installer
ni créer de compte.

## Règles non négociables

- **Originalité** : aucun jeu de la plateforme ne copie les cartes, textes,
  visuels, noms ou règles détaillées d’un jeu existant.
- **Local d’abord** : la partie fonctionne sur le réseau de la maison, sans
  compte et sans dépendance à un serveur en ligne.
- **Privé reste privé** : mains, réponses secrètes et choix en cours ne sont
  jamais diffusés à la TV ni aux autres joueurs.
- **Sobre premium** : la direction visuelle et sonore reste élégante, adulte
  et familiale.
- **Simple pour les invités** : scanner, choisir un nom, jouer. Tout le reste
  est le problème de la plateforme, pas celui des joueurs.
