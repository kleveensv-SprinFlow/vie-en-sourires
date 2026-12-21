# Application Android TV native — objectif principal

Décision produit du **21 décembre 2026** : l’objectif n’est pas seulement une
page web servie par un PC. L’objectif principal est une **vraie application
Android TV installable** (APK en développement, AAB pour le Play Store plus
tard), qui héberge elle-même la partie en local.

Expérience cible, de bout en bout :

1. On allume la TV et on ouvre l’application depuis l’écran d’accueil
   Android TV / Google TV, comme Netflix ou YouTube.
2. L’app affiche le **catalogue de jeux locaux**, navigable à la
   télécommande (flèches + OK + retour), lisible à 3 mètres.
3. On choisit **Vie en Sourires**, le premier jeu.
4. L’app TV démarre son **serveur local embarqué** (HTTP + WebSocket) et
   affiche un **QR code** vers l’adresse IP locale de la TV, plus un code
   court de partie.
5. Chaque joueur scanne le QR code avec son téléphone, **iPhone ou
   Android**, sans rien installer, sans compte. Le navigateur du téléphone
   ouvre le client joueur servi par la TV.
6. Le joueur choisit son **nom**, sa **couleur** et son **avatar**, puis joue
   avec sa **main privée** sur son téléphone.
7. La TV affiche la table commune, les scores, le tour en cours, les
   **animations** et le **sound design premium**. Les mains privées ne sont
   jamais envoyées à l’écran TV.
8. Toute la partie se passe **100 % en local**, sur le Wi-Fi de la maison,
   avec une **faible latence**. Aucun PC, aucun serveur en ligne, aucun
   compte.

Le prototype web actuel (`src/`, `public/`, lancé par `npm start` sur un PC)
reste la **référence moteur et règles** : il prouve les règles, le salon QR,
la main privée et le temps réel. Il sert d’environnement de développement et
de test rapide. Le produit final, lui, vit dans `android-tv/`.

## Architecture recommandée

### Vue d’ensemble

```text
┌──────────────────────────────────────────────────────────────┐
│ Application Android TV (Kotlin)                              │
│                                                              │
│  Interface TV native          Serveur local embarqué        │
│  Jetpack Compose for TV       HTTP + WebSocket (Ktor)        │
│  Catalogue, salon QR,         Sert le client téléphone,      │
│  table, animations, sons      valide les actions, diffuse    │
│  Télécommande D-pad           l’état de la partie            │
│                                                              │
│  Moteur de jeu (Kotlin, pur)  QR code -> IP locale de la TV  │
└──────────────────────────────┬───────────────────────────────┘
                               │ Wi-Fi local
              ┌────────────────┼────────────────┐
              ▼                ▼                ▼
        Téléphone iOS    Téléphone Android   Téléphone …
        Navigateur       Navigateur          Navigateur
        Main privée      Main privée         Main privée
        Nom/avatar       Nom/avatar          Nom/avatar
```

### Choix techniques

| Brique | Choix recommandé | Pourquoi |
|---|---|---|
| Langage | **Kotlin** | Standard Android, coroutines pour le réseau et le temps réel. |
| Interface TV | **Jetpack Compose for TV** (`androidx.tv:tv-material`, `tv-foundation`) | Composants pensés pour la TV : focus D-pad, grandes cartes, lisibilité de loin. Alternative historique : Leanback, aujourd’hui en maintenance ; Compose for TV est la voie actuelle. |
| Serveur embarqué | **Ktor** (serveur CIO ou Netty) avec **WebSockets** | Kotlin natif, coroutines, sert les fichiers statiques du client téléphone et le canal temps réel dans le même processus. |
| Alternative serveur | **NanoHTTPD** + WebSocket | Plus petit et très simple si Ktor pose problème sur une box TV ancienne ; moins riche, à garder en plan B. |
| Client téléphone | **Page web servie par la TV** (HTML/CSS/JS, aucun build) | Zéro installation iOS/Android, mise à jour instantanée avec l’app TV. Réutiliser l’esprit de `public/play.html`. |
| Temps réel | **WebSocket natif** (pas Socket.IO côté TV) | Léger, standard navigateur, suffisant : intentions du téléphone, état validé diffusé par la TV. Le prototype PC garde Socket.IO ; le protocole de messages doit être documenté et partagé. |
| QR code | Génération locale dans l’app (ex. ZXing) | Le QR encode `http://IP-LOCALE-DE-LA-TV:PORT/play?code=XXXX`. Aucun service externe. |
| État de partie | En mémoire dans l’app TV, sauvegarde locale légère | La partie survit à un redémarrage de l’app si possible ; jamais de cloud obligatoire. |
| Sons | `SoundPool` / ExoPlayer (Media3) côté TV | Le son sort de la TV ; téléphones silencieux ou haptiques. |
| Animations | Compose animations + transitions plein écran | Grands moments : union, enfant, maison, héritage, coup dur, podium. |

### Structure du dossier `android-tv/`

À créer par Claude Desktop / Claude Code, sans toucher au prototype web :

```text
android-tv/
  settings.gradle.kts
  build.gradle.kts
  app/
    build.gradle.kts
    src/main/
      AndroidManifest.xml        Déclaration TV : LEANBACK_LAUNCHER,
                                 uses-feature leanback, bannière TV
      java/.../MainActivity.kt   Point d’entrée, plein écran
      java/.../ui/               Compose for TV : catalogue, salon,
                                 table, podium, réglages
      java/.../server/           Serveur Ktor embarqué, routes HTTP,
                                 WebSocket, QR code, IP locale
      java/.../game/             Moteur de jeu Kotlin pur (porté
                                 depuis src/game.js + src/cards.js),
                                 testable sans Android
      java/.../platform/         Coquille commune : salon, profils,
                                 catalogue, sons, animations
      assets/phone/              Client téléphone web servi par la TV
      res/                       Bannière TV, icône, sons, thèmes
    src/test/                    Tests du moteur (JUnit)
  README.md                      Build, installation, tests salon
```

Règles de découpage :

- Le **moteur de jeu** (`game/`) est du Kotlin pur, sans Android, sans
  réseau : mêmes règles que `src/game.js`, tests unitaires équivalents à
  `test/game.test.js`. C’est la source de vérité des règles côté TV.
- La **coquille plateforme** (`platform/`) ne connaît pas Vie en Sourires :
  salon QR, profils nom/couleur/avatar, catalogue, podium, sons. Les jeux
  suivants la réutilisent.
- Le **serveur** ne fait que transporter : il reçoit des intentions
  (piocher, poser, défausser…), le moteur valide, l’état public part vers
  la TV, l’état privé part uniquement vers le téléphone concerné.
- **Privé reste privé** : la vue TV ne contient jamais les mains. Même
  règle que `publicState` / `privateState` dans le prototype.

### Découverte de l’IP locale de la TV

- Récupérer l’adresse IPv4 de l’interface Wi-Fi (ou Ethernet) de la TV via
  `ConnectivityManager` / `NetworkInterface`, en ignorant loopback et
  adresses link-local.
- Choisir un port fixe documenté (ex. **8080** ou **3000** pour rester
  cohérent avec le prototype) ; si le port est pris, essayer les suivants
  et afficher le port réellement utilisé dans le QR code.
- Le QR code encode l’URL complète :
  `http://192.168.1.50:8080/play?code=4821` (exemple).
- Afficher aussi l’URL et le code court en texte sur la TV, pour les
  téléphones qui ne scannent pas.
- Gérer le changement d’IP (redémarrage box, DHCP) : régénérer le QR code
  à chaque ouverture du salon, ne jamais coder une IP en dur.
- Plus tard, optionnel : nom mDNS / `.local` (NSD Android) pour une adresse
  lisible. Le QR code reste la voie principale, zéro saisie.

### Permissions et réseau

Permissions à déclarer dans le manifeste :

- `android.permission.INTERNET` — obligatoire pour ouvrir des sockets,
  même uniquement en local.
- `android.permission.ACCESS_NETWORK_STATE` et
  `android.permission.ACCESS_WIFI_STATE` — lire l’état réseau et l’IP.
- `android.permission.FOREGROUND_SERVICE` (+ type adapté) — seulement si
  le serveur doit survivre quand l’app passe en arrière-plan, voir
  ci-dessous.
- `android.permission.WAKE_LOCK` — seulement si nécessaire pendant une
  partie, avec parcimonie.

Points de vigilance :

- **HTTP en clair en local** : les téléphones ouvrent `http://IP:PORT`.
  Côté app TV, autoriser le trafic en clair vers le réseau local
  (`usesCleartextTraffic` ou configuration réseau ciblée). Côté téléphone,
  le navigateur accepte le HTTP local ; ne pas promettre de HTTPS local
  (certificats impossibles proprement sur IP de salon).
- **Aucune donnée ne sort du salon** : pas d’analytics obligatoires, pas de
  compte, pas d’appel cloud pour jouer. Si un jour un service en ligne
  optionnel apparaît, il ne doit jamais casser le mode local.
- **Wi-Fi invité / isolation client** : certaines box isolent les appareils
  entre eux ; les téléphones ne verront pas la TV. Le message d’aide du
  salon doit le dire simplement : même Wi-Fi, pas le réseau invité.
- **Ethernet** : si la TV est branchée en câble, l’IP locale reste valable ;
  les téléphones en Wi-Fi doivent être sur le même réseau local.

### Service au premier plan et veille

- Pendant une partie, l’app est au premier plan sur la TV : le serveur
  embarqué peut vivre dans le processus de l’app, sans service séparé.
  C’est le cas simple à viser d’abord.
- Si l’utilisateur appuie sur Accueil ou change d’entrée HDMI en pleine
  partie, Android peut geler ou tuer le processus. Pour robustesse salon :
  - démarrer un **service au premier plan** pendant la partie, avec une
    notification discrète « Partie en cours — Vie en Sourires » ;
  - déclarer le type de service adapté et demander la permission
    correspondante selon la version d’Android ;
  - arrêter le service proprement à la fin de la partie ou à la fermeture
    du salon.
- **Veille TV** : empêcher l’écran de s’éteindre pendant une partie active
  (`FLAG_KEEP_SCREEN_ON` sur l’activité de jeu), le relâcher dans les menus.
  Ne pas empêcher la veille indéfiniment hors partie.
- **Reconnexion** : un téléphone qui se verrouille, perd le Wi-Fi ou ferme
  son onglet doit retrouver sa place (jeton de session local, comme le
  prototype). La TV qui redémarre l’app doit proposer de reprendre la
  partie sauvegardée localement.

### Interface TV native

- Navigation **télécommande uniquement** : flèches, OK, retour. Focus
  toujours visible, jamais d’élément important hors écran, marges de
  sécurité TV (overscan) respectées.
- Écrans : accueil/catalogue, fiche jeu, salon QR (joueurs en direct),
  table de partie, grand moment plein écran, podium, réglages (son,
  langue, aide réseau).
- Lisibilité à 3 mètres : très grands textes, contraste fort, direction
  **sobre premium** (bleu nuit profond, doré fin, turquoise discret).
- Déclaration TV complète : catégorie `LEANBACK_LAUNCHER`, bannière TV
  320×180, `uses-feature android.software.leanback` (required=false si
  l’app doit aussi tourner sur téléphone/tablette plus tard), pas d’écran
  tactile requis.
- Penser Google TV et Android TV : boîtiers (Chromecast avec Google TV,
  box opérateurs), TV intégrées (Sony, TCL, Philips…), performances très
  variables. Viser des animations fluides sur du matériel modeste.

### Client téléphone servi par la TV

- Page web légère, aucun build, aucun compte, ouverte par le QR code.
- Parcours : prénom → couleur → avatar → salon → main privée → actions
  (piocher, poser, défausser, fin du tour) → podium.
- Gros boutons tactiles, une action claire à la fois, cartes jouables mises
  en lumière, explication courte, haptique via `navigator.vibrate` quand
  disponible.
- Mémoire locale du profil (nom, couleur, avatar, jeton de session) dans
  le navigateur du téléphone.
- Tester Safari iOS et Chrome Android : WebSocket, vibration, plein écran,
  verrouillage d’écran, retour dans l’onglet.

### Animations et sound design

- TV : arrivée d’un joueur, carte posée sur la table, grands moments
  (union, enfant, maison, héritage, coup dur), score qui monte, tour en
  cours, podium.
- Sons courts et cohérents : rejoindre, piocher, poser, valider, tour
  suivant, signatures des grands moments, ambiance très légère optionnelle
  et coupable d’un geste.
- Le son sort de la TV. Volume et coupure dans les réglages de l’app.
- Respecter le matériel modeste : animations Compose sobres, pas d’effets
  qui font chuter les images par seconde sur une box d’entrée de gamme.

## Build, installation, tests

### Prérequis développement

- Android Studio récent, JDK fourni, SDK Android avec émulateur **Android
  TV** (image système TV) pour les premiers tests.
- Une vraie Android TV / Google TV pour les tests salon : l’émulateur ne
  prouve ni le QR code, ni le Wi-Fi réel, ni la télécommande.
- Téléphones de test : au moins un iPhone (Safari) et un Android (Chrome).

### APK debug, puis release

```bash
cd android-tv
./gradlew assembleDebug        # APK de développement
./gradlew test                 # tests du moteur de jeu
./gradlew bundleRelease        # AAB pour le Play Store, plus tard
```

- **Debug** : installation directe sur la TV de test, logs, itérations
  rapides.
- **Release** : signature propre (keystore gardé hors dépôt, jamais
  commité), minification prudente, tests sur plusieurs TV.
- Ne jamais commiter de keystore, mot de passe ou secret dans Git.

### Installation sur la TV

1. Activer le **mode développeur** sur la TV (Réglages → À propos →
   cliquer plusieurs fois sur le numéro de build).
2. Activer le **débogage USB** ou le **débogage sans fil** selon la TV.
3. Installer par ADB :

```bash
adb connect IP-DE-LA-TV:5555        # si débogage réseau
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

4. Alternative sans ADB : copier l’APK sur clé USB et l’installer via un
   gestionnaire de fichiers sur la TV (autoriser l’installation depuis
   cette source).
5. Lancer l’app depuis l’écran d’accueil TV, créer un salon, scanner le QR
   code avec un iPhone et un Android sur le même Wi-Fi, jouer une partie
   complète.

### Tests à valider avant de dire « ça marche »

- [ ] L’app s’installe et se lance depuis l’accueil Android TV / Google TV.
- [ ] Navigation complète à la télécommande, focus toujours visible.
- [ ] Le QR code pointe vers l’IP locale réelle de la TV et s’ouvre sur
      iPhone Safari et Android Chrome, sans installation.
- [ ] 2 à 6 joueurs rejoignent, profils nom/couleur/avatar affichés sur TV.
- [ ] Partie complète : pioche, pose, défausse, malus, fin, podium.
- [ ] Les mains privées n’apparaissent jamais sur la TV.
- [ ] Latence ressentie quasi instantanée sur le Wi-Fi du salon.
- [ ] Verrouillage téléphone, perte Wi-Fi brève, retour dans la partie.
- [ ] Appui Accueil pendant la partie, retour dans l’app, partie retrouvée.
- [ ] Veille écran empêchée pendant la partie, normale dans les menus.
- [ ] Sons et animations fluides sur une TV/box modeste.
- [ ] Redémarrage de la TV, relance de l’app, nouveau salon sans réglage.

### Publication Play Store, plus tard

- Compte développeur Google Play, fiche TV dédiée (bannière, captures TV,
  description), AAB signé, piste de test fermé d’abord.
- Respecter les exigences Android TV du Play Store : navigation
  télécommande, bannière, pas de tactile requis, politique de
  confidentialité (simple ici : partie locale, pas de compte).
- Le modèle reste : le salon installe l’app TV une fois ; les invités ne
  installent rien. Packs et store de jeux ensuite, voir
  [PLATFORM.md](PLATFORM.md) et [ROADMAP.md](ROADMAP.md).

## Ce qu’il ne faut pas faire

- Ne pas transformer le client téléphone en application à installer : la
  promesse QR code sans installation est centrale.
- Ne pas dépendre d’un serveur en ligne pour jouer dans le salon.
- Ne pas copier les cartes, textes, visuels ou règles détaillées de Smile
  Life ou d’un autre jeu : contenu 100 % original.
- Ne pas casser le prototype web existant : il reste la référence moteur
  et l’outil de test rapide sur PC.
- Ne pas envoyer d’informations privées à l’écran TV.
- Ne pas commiter de secrets, keystores ou mots de passe.
