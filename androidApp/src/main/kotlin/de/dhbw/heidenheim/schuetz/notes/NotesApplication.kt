package de.dhbw.heidenheim.schuetz.notes

import android.app.Application
import de.dhbw.heidenheim.schuetz.notes.di.initKoin

// Läuft einmal beim Start des App-Prozesses, vor jeder Activity
// --> Koin wird nicht bei jeder Rotation neu gestartet
class NotesApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}
