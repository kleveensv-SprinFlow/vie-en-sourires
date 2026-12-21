# android-tv/ — application Android TV native

Ce dossier accueillera la **vraie application Android TV** : installable
(APK/AAB), interface TV native à la télécommande, serveur local embarqué
(HTTP + WebSocket), QR code vers l’IP locale de la TV, téléphones
iOS/Android qui rejoignent par navigateur sans installation, main privée sur
téléphone, partie 100 % locale faible latence.

Architecture complète, choix techniques, permissions, veille, build et
tests : voir [../ANDROID_TV_APP.md](../ANDROID_TV_APP.md).

## État

Squelette documentaire pour l’instant. Le code Android complet est à créer
ici par Claude Desktop / Claude Code, sans casser le prototype web local à
la racine du dépôt (`src/`, `public/`), qui sert de référence moteur et
règles.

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
