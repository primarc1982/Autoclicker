# GitHub-Setup

## Repository anlegen

Lege ein neues Repository mit dem Namen `InstagramClicker` an. Ein leeres Repository ohne README/License/.gitignore ist am einfachsten.

## Dateien hochladen

Lade den gesamten Inhalt dieses Ordners hoch, sodass `.github/workflows/android-build.yml` direkt im Repository unter `.github/workflows/` liegt.

## Build ausführen

- Push auf `main` startet den Build automatisch.
- Alternativ: **Actions → Android APK Build → Run workflow**.
- Nach Abschluss: **Artifacts → InstagramClicker-debug-apk**.

## Ergebnis

Im Artefakt liegt `app-debug.apk`. Das Artefakt ist 14 Tage verfügbar und kann erneut gebaut werden, wann immer der Workflow gestartet wird.
