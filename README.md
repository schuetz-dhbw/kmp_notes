# Notes – Demo-App zur Vorlesung „Moderne Konzepte der Informatik“

Demo-Projekt zur Vorlesung "Kotlin Multiplatform" an der DHBW Heidenheim.
Die App wird von Block zu Block weiterentwickelt. Jeder Stand ist als eigener Tag verfügbar (`termin-01`, `termin-02`, …).

**Targets:** Android (min. API 30) und Desktop (JVM)
**Stack:** Kotlin Multiplatform, Compose Multiplatform – weitere Libraries kommen im Lauf der Vorlesung dazu

## Projekt starten

In Android Studio über das Run-Widget (`androidApp` bzw. `desktopApp`) oder im Terminal:

- Android (APK bauen): `./gradlew :androidApp:assembleDebug`
- Desktop: `./gradlew :desktopApp:run`
- Desktop mit Hot Reload: `./gradlew :desktopApp:hotRun --auto`

Unter Windows `.\gradlew.bat` statt `./gradlew` verwenden.

## Projektstruktur

- `shared/src/commonMain` – gemeinsamer Code für alle Plattformen (UI, Logik)
- `shared/src/androidMain`, `shared/src/jvmMain` – plattformspezifischer Code
- `androidApp`, `desktopApp` – Einstiegspunkte der Apps