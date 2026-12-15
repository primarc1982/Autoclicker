INSTAGRAM CLICKER – ANDROID-STUDIO-PROJEKT

WICHTIG
Dies ist ein Android-Quellprojekt, keine fertig signierte APK. In dieser Umgebung war kein Android SDK/Gradle installiert, daher konnte ich die APK nicht bauen oder auf einem Redmi testen.

Funktionen
- Schwebendes Overlay mit START / STOP / Schließen
- Android Accessibility Service
- Nur Instagram-Paket im Vordergrund
- Erkennt beschriftete Like-/Unlike-Steuerelemente
- Setzt nur bei eindeutig erkanntem, noch nicht geliktem Like ein Like
- Maximal 80 Likes pro Sitzung, mindestens 30 Sekunden Abstand
- Scrollt im Feed weiter
- Keine Kommentare, Follows, DMs, Stories oder Reels

Bauen
1. ZIP entpacken.
2. Projekt in Android Studio öffnen.
3. Gradle Sync abwarten.
4. Build > Build APK(s).
5. APK auf dem Android-Gerät installieren.

Einrichtung auf Android 14
1. App starten.
2. „Overlay-Berechtigung erteilen“ aktivieren.
3. „Bedienungshilfe aktivieren“ öffnen.
4. „Instagram Clicker Bedienungshilfe“ einschalten.
5. Zur App zurückkehren und Instagram öffnen.
6. Im schwebenden Panel START drücken.
7. STOP beendet die Automatik jederzeit.

Hinweise
- Instagram ändert gelegentlich seine Accessibility-Beschriftungen. Wenn „Like“ nicht eindeutig erkannt wird, scrollt die App weiter, statt blind zu tippen.
- Das Verhalten ist nicht auf jedem Instagram-Build garantiert. Vor normaler Nutzung mit einem Testkonto prüfen.
- Bei Warnungen oder Aktionsbeschränkungen in Instagram sofort STOP drücken.
- Automatisierte Likes können gegen Instagram-Nutzungsbedingungen verstoßen und zu Einschränkungen führen.
