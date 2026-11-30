package de.dhbw.heidenheim.schuetz.notes.di

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import de.dhbw.heidenheim.schuetz.notes.data.DATASTORE_FILE_NAME
import de.dhbw.heidenheim.schuetz.notes.data.createDataStore
import de.dhbw.heidenheim.schuetz.notes.db.NotesDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platformModule = module {
    // Android: SQLite ist Teil des Betriebssystems, der Treiber braucht nur den Context
    // androidContext() kommt aus initKoin { androidContext(...) } in NotesApplication
    single<SqlDriver> {
        AndroidSqliteDriver(
            schema = NotesDatabase.Schema,
            context = androidContext(),
            name = "notes.db",
        )
    }
    // DataStore-Datei im privaten Speicher der App (wird beim Deinstallieren gelöscht)
    single {
        createDataStore(androidContext().filesDir.resolve(DATASTORE_FILE_NAME).absolutePath)
    }
}