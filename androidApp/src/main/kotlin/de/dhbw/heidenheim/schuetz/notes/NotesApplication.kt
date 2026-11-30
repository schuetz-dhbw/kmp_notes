package de.dhbw.heidenheim.schuetz.notes

import android.app.Application
import de.dhbw.heidenheim.schuetz.notes.di.initKoin
import org.koin.android.ext.koin.androidContext

// Läuft einmal beim Start des App-Prozesses, vor jeder Activity
// --> Koin wird nicht bei jeder Rotation neu gestartet
class NotesApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            // Context an Koin übergeben --> im Plattformmodul per androidContext() abrufbar
            androidContext(this@NotesApplication)
        }
    }
}
