# Roadmap — plateforme de jeux locaux

Vision : une plateforme de jeux de soirée en local, TV + smartphones par
QR code, sans installation iOS/Android, partie 100 % locale faible latence,
animations et sound design premium, profils joueurs (nom, avatar, couleur),
catalogue de jeux. **Vie en Sourires** est le premier jeu.

Objectif principal précisé le 21 décembre 2026 : une **vraie application
Android TV native installable** (APK/AAB), interface télécommande, serveur
local embarqué dans la TV, QR code vers l’IP locale de la TV. Le prototype
web servi par un PC est la référence moteur/règles et l’outil de test, pas
le produit final.

Détail : [CARTES-ET-REGLES.md](CARTES-ET-REGLES.md), [PLATFORM.md](PLATFORM.md) et
[ANDROID_TV_APP.md](ANDROID_TV_APP.md).

## Phase 1 — Prototype de référence jouable au salon (PC)

Objectif : une vraie partie complète, du scan du QR code au podium, dans des
conditions réelles de salon.

- [x] Prototype local : serveur, écran TV avec QR code, écran téléphone avec
      main privée, salon, démarrage, pioche / pose / défausse / fin de tour,
      scores en sourires, fin à pioche vide.
- [ ] Tester une partie complète TV + au moins 2 téléphones réels (iPhone et
      Android) sur le même Wi-Fi ; corriger ce qui gêne.
- [ ] Écran de fin soigné sur TV : podium, classement, bouton « Rejouer ».
- [ ] Reconnexion propre : un joueur qui ferme son onglet retrouve sa place ;
      la TV qui recharge retrouve la partie.
- [ ] Équilibrage de base : partie courte et partie classique, nombre de
      cartes, rythme des chaînes de vie.
- [ ] Joueurs IA simples pour tester seul et compléter une table.

Critère de sortie : une partie de 2 à 6 joueurs se joue de bout en bout sans
aide technique, et on a envie d’en relancer une.

## Phase 2 — Profils, animations, sons

Objectif : passer de « ça marche » à « c’est beau et vivant ».

- [ ] Profils joueurs : nom, couleur, avatar ; mémoire locale sur le
      téléphone pour retrouver son profil à la partie suivante.
- [ ] Salon TV vivant : arrivée des joueurs animée, prêt / pas prêt,
      démarrage clair.
- [ ] Animations des grands moments : union, enfant, maison, héritage,
      coup dur ; carte jouée qui se pose sur la table ; score qui monte.
- [ ] Sound design : interface, signatures des grands moments, ambiance
      légère optionnelle ; son sur la TV, haptique sur les téléphones.
- [ ] Direction sobre premium appliquée partout : bleu nuit, doré fin,
      turquoise discret, lisibilité TV à 3 mètres.

Critère de sortie : quelqu’un qui entre dans le salon comprend le jeu en
regardant la TV, et les grands moments font réagir la pièce.

## Phase 3 — Catalogue multi-jeux

Objectif : transformer la coquille en plateforme.

- [ ] Écran catalogue sur la TV : grandes cartes de jeux, navigation
      télécommande (flèches + OK + retour), nombre de joueurs et durée.
- [ ] Extraire la coquille commune : salon QR, profils, temps réel,
      animations, sons, podium — réutilisable par chaque jeu.
- [ ] Deuxième jeu original, simple et rapide à comprendre (quiz familial ou
      votes et débats), pour prouver que la coquille tient.
- [ ] Puis, selon l’envie : blind test, dessin deviné, bluff, réflexes,
      version enfants. Toujours des jeux originaux.

Critère de sortie : lancer un deuxième jeu ne demande que ses règles et ses
écrans, pas de réécrire le salon, les profils ni le temps réel.

## Phase 4 — Application Android TV native (objectif principal)

Objectif : une vraie app TV installable. On allume la TV, on ouvre l’app,
on joue. Aucun PC, aucun navigateur TV à ouvrir à la main.

Architecture détaillée : [ANDROID_TV_APP.md](ANDROID_TV_APP.md).
Code dans `android-tv/`, sans casser le prototype web de référence.

- [ ] Projet Kotlin + Jetpack Compose for TV dans `android-tv/` :
      déclaration Leanback, bannière TV, navigation télécommande complète.
- [ ] Serveur local embarqué Ktor (HTTP + WebSocket ; NanoHTTPD en plan B)
      servant le client téléphone et le temps réel.
- [ ] Découverte de l’IP locale de la TV, QR code vers
      `http://IP-TV:PORT/play?code=XXXX`, code court affiché en secours.
- [ ] Moteur de jeu porté en Kotlin pur depuis `src/game.js` /
      `src/cards.js`, tests équivalents à `test/game.test.js`.
- [ ] Catalogue, salon QR, table, grands moments animés, podium, sons TV.
- [ ] Profils nom / couleur / avatar, main privée jamais envoyée à la TV.
- [ ] Permissions réseau, HTTP local, service au premier plan pendant la
      partie si nécessaire, écran maintenu éveillé en partie, reconnexions.
- [ ] APK debug installé par ADB/USB, partie complète testée sur vraie
      Android TV / Google TV avec iPhone et Android sur le même Wi-Fi.
- [ ] APK/AAB release signé proprement (keystore hors dépôt), puis
      publication Play Store TV plus tard.
- [ ] Garder le mode PC comme environnement de développement et de test.

Critère de sortie : de l’allumage de la TV au premier scan de QR code, aucune
étape technique visible, et une partie complète se joue sans PC.

## Phase 5 — Packs et store

Objectif : faire vivre le catalogue dans la durée.

- [ ] Packs de contenu : nouvelles cartes Vie en Sourires, thèmes de quiz,
      ambiances visuelles et sonores, jeux supplémentaires.
- [ ] Boutique simple dans le catalogue TV : le salon débloque un pack une
      fois ; les invités jouent toujours sans installation ni compte.
- [ ] Statistiques de salon locales : victoires, sourires cumulés, records —
      stockées sur l’hôte, sans compte en ligne.
- [ ] Seulement si le besoin apparaît : hébergement en ligne optionnel pour
      jouer à distance, sans jamais casser le modèle local de référence.

Critère de sortie : un pack s’ajoute au catalogue sans toucher aux jeux
existants, et une soirée complète reste possible 100 % hors ligne.

## Principes qui traversent toutes les phases

- Zéro installation et zéro compte côté joueurs ; QR code, nom, jouer.
- Partie 100 % locale, faible latence, données des joueurs dans le salon.
- Informations privées jamais envoyées à la TV ni aux autres joueurs.
- Validation des actions côté hôte, jamais confiance au client.
- Jeux et contenus 100 % originaux.
- Sobre premium, lisible de loin, gros boutons, une action claire à la fois.
