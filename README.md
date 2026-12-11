# Notes – Kotlin Multiplatform Demo App

*Deutsche Fassung weiter unten.*

Notes is the demo app for my lecture on Kotlin Multiplatform (course "Moderne Konzepte der Informatik", DHBW Heidenheim). It runs on Android and Desktop (JVM) from a single shared codebase: local notes with favorites, sorting and swipe-to-delete, plus a second feature that loads, filters, creates and deletes posts from a REST API.

**Targets:** Android (min. API 30) and Desktop (JVM)

| Android | Desktop |
|---|---|
| <img src="docs/android.png" width="250"> | <img src="docs/desktop.png" width="450"> |

**Stack:**

| Area | Libraries |
|---|---|
| UI | Compose Multiplatform, Material 3 |
| Architecture | MVVM with `ViewModel` and `StateFlow`, repository interfaces |
| Dependency injection | Koin |
| Navigation | Navigation 3 |
| Persistence | SQLDelight (notes), DataStore (settings), kotlinx-datetime |
| Networking | Ktor client with kotlinx-serialization ([JSONPlaceholder](https://jsonplaceholder.typicode.com/) as fake API) |
| Images | Coil |
| Logging | Kermit |

**Structure of the history:** The app grows from lecture to lecture. Each state is tagged (`termin-01` … `termin-07`), and every commit adds one step, so the history can be read like a tutorial. Comments in the code are in German because the code is used for teaching.

**Run it** in Android Studio via the run configurations `androidApp` / `desktopApp`, or from the terminal:

```bash
./gradlew :androidApp:assembleDebug   # Android APK
./gradlew :desktopApp:run             # Desktop
```

**Tests** live in `shared/src/commonTest` and run on both targets: unit tests for `PostListViewModel` (with a fake repository and `kotlinx-coroutines-test`) and for `InMemoryNoteRepository`. Tagged as `tests`.

```bash
./gradlew :shared:jvmTest :shared:testAndroidHostTest
```

---

# Notes – Demo-App zur Vorlesung „Moderne Konzepte der Informatik“

Demo-Projekt zum Thema Kotlin Multiplatform in der Vorlesung „Moderne Konzepte der Informatik“ an der DHBW Heidenheim.
Die App wird von Termin zu Termin weiterentwickelt. Jeder Stand ist als eigener Tag verfügbar (`termin-01`, `termin-02`, …).

**Targets:** Android (min. API 30) und Desktop (JVM)

**Stack:** Kotlin Multiplatform, Compose Multiplatform, Koin, Navigation 3, SQLDelight, DataStore, kotlinx-datetime, Ktor, kotlinx-serialization, Coil, Kermit

## Tags

| Tag | Inhalt |
|---|---|
| `termin-01` | Projektstruktur |
| `termin-02` | Compose: Editor-Screen, Theme, Typografie, Logging mit Kermit |
| `termin-03` | ViewModel, StateFlow, State Hoisting, Validierung |
| `termin-04` | Repository-Interface, Navigation 3, Dependency Injection mit Koin |
| `termin-05` | Listen mit LazyColumn, Empty State, Favoriten, Swipe to Delete |
| `termin-06` | Persistenz mit SQLDelight, kotlinx-datetime, Einstellungen mit DataStore |
| `termin-07` | API-Anbindung mit Ktor (GET, POST, PUT, DELETE), Fehlerbehandlung, Bilder mit Coil |

Einen Stand auschecken: `git checkout termin-04`

Ergänzungen ohne eigenen Vorlesungstermin bekommen einen Themen-Tag:

| Tag | Inhalt |
|---|---|
| `tests` | Unit-Tests für `PostListViewModel` (Fake-Repository, `kotlinx-coroutines-test`) und `InMemoryNoteRepository` |

## Projekt starten

In Android Studio über das Run-Widget (`androidApp` bzw. `desktopApp`) oder im Terminal:

- Android (APK bauen): `./gradlew :androidApp:assembleDebug`
- Desktop: `./gradlew :desktopApp:run`
- Desktop mit Hot Reload: `./gradlew :desktopApp:hotRun --auto`

- Tests (Desktop und Android): `./gradlew :shared:jvmTest :shared:testAndroidHostTest`

Unter Windows `.\gradlew.bat` statt `./gradlew` verwenden.

## Projektstruktur

- `shared/src/commonMain` – gemeinsamer Code für alle Plattformen
  - `domain` – Datenklassen (`Note`, `Post`)
  - `data` – Repositories (SQLDelight, Ktor, DataStore)
  - `ui` – Screens und ViewModels
  - `navigation`, `di` – Routen und Koin-Module
- `shared/src/commonTest` – Unit-Tests, laufen auf beiden Plattformen
- `shared/src/androidMain`, `shared/src/jvmMain` – plattformspezifischer Code (z. B. Datenbank-Treiber)
- `androidApp`, `desktopApp` – Einstiegspunkte der Apps
