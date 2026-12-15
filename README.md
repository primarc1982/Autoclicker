# Instagram Clicker – Android Overlay

Ein Android-Projekt mit schwebendem Steuerfenster und Accessibility-Service.

## Projektstand

- Android-App mit Overlay-Steuerung: START / STOP / Schließen
- Instagram-Paket als Ziel-App
- Like-/Unlike-Erkennung anhand der zugänglichen UI-Beschriftung
- Obergrenze: **80 Likes pro Sitzung**
- Mindestabstand: **30 Sekunden**
- GitHub Actions Workflow zum automatischen Erstellen einer Debug-APK

## APK über GitHub Actions bauen

1. Den gesamten Inhalt dieses Projektordners in ein GitHub-Repository auf dem Branch `main` hochladen.
2. In GitHub den Reiter **Actions** öffnen.
3. Der Workflow **Android APK Build** startet automatisch nach einem Push. Er kann auch über **Run workflow** gestartet werden.
4. Nach erfolgreichem Lauf das Artefakt **InstagramClicker-debug-apk** herunterladen.
5. ZIP-Datei entpacken und `app-debug.apk` auf Android installieren.

Die GitHub Action baut eine Debug-APK. Sie ist nicht für eine Veröffentlichung im Play Store signiert.

## Installation und Einrichtung

1. APK installieren.
2. App öffnen und die Berechtigung für „Über anderen Apps anzeigen“ erteilen.
3. Android-Einstellungen → Bedienungshilfen öffnen.
4. **Instagram Clicker Bedienungshilfe** aktivieren.
5. Instagram öffnen.
6. Im schwebenden Panel **START** drücken. **STOP** beendet die Automatik.

## Grenzen und Sicherheit

- Die Erkennung hängt von den Accessibility-Beschriftungen der installierten Instagram-Version ab. Wenn eine Schaltfläche nicht eindeutig erkannt wird, kann die Aktion ausbleiben.
- Vor der Nutzung mit einem Testkonto prüfen.
- Automatisierte Likes können gegen Instagram-Nutzungsbedingungen verstoßen und zu Kontobeschränkungen führen.
- Bei Instagram-Warnungen, Captchas oder Aktionslimits sofort stoppen.
- Das Projekt enthält keine Umgehung von Sicherheitsmechanismen.

## Build-Konfiguration

- Java: 17
- Gradle: 8.9
- Android Gradle Plugin: 8.7.3
- Compile SDK: 35
- Target SDK: 34
- Minimum SDK: 26
