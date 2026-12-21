# android-tv/ — application Android TV native

Ce dossier accueillera la **vraie application Android TV** : installable
(APK/AAB), interface TV native à la télécommande, serveur local embarqué
(HTTP + WebSocket), QR code vers l’IP locale de la TV, téléphones
iOS/Android qui rejoignent par navigateur sans installation, main privée sur
téléphone, partie 100 % locale faible latence.

Architecture complète, choix techniques, permissions, veille, build et
tests : voir [../ANDROID_TV_APP.md](../ANDROID_TV_APP.md).

## État (version 0.4.0)

Première version jouable, testée sur une Xiaomi TV (Android 11) : catalogue,
Vie en Sourires avec 3 extensions originales, Quiz du salon, serveur embarqué
et QR code. L’interface est faite de pages web (`app/src/main/assets/`)
affichées dans une WebView, pas encore en Compose for TV.

Compiler et installer (JDK 17) :

```bash
cd android-tv
./gradlew testDebugUnitTest assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Limites connues : pas de service au premier plan (quitter l’app peut perdre la
partie), pas de reprise après redémarrage.

## Structure cible

```text
android-tv/
  settings.gradle.kts
  build.gradle.kts
  app/
    build.gradle.kts
    src/main/
      AndroidManifest.xml
      java/.../MainActivity.kt
      java/.../ui/          Compose for TV : catalogue, salon, table, podium
      java/.../server/      Ktor embarqué, WebSocket, QR code, IP locale
      java/.../game/        Moteur Kotlin pur, porté depuis ../src/game.js
      java/.../platform/    Salon, profils, catalogue, sons, animations
      assets/phone/         Client téléphone web servi par la TV
      res/                  Bannière TV, icône, sons, thèmes
    src/test/               Tests du moteur
```

## Premiers pas attendus

1. Créer le projet Kotlin + Jetpack Compose for TV dans ce dossier.
2. Écran catalogue minimal + salon avec QR code vers l’IP locale de la TV.
3. Serveur Ktor embarqué servant le client téléphone et le WebSocket.
4. Porter le moteur de `../src/game.js` et `../src/cards.js` en Kotlin pur,
   avec les tests équivalents à `../test/game.test.js`.
5. APK debug installable par ADB, partie complète testée sur vraie TV avec
   un iPhone et un Android sur le même Wi-Fi.

Ne jamais commiter de keystore, mot de passe ou secret. Contenu 100 %
original : ne pas copier Smile Life.
