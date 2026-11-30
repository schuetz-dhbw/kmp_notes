package de.dhbw.heidenheim.schuetz.notes.di

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import de.dhbw.heidenheim.schuetz.notes.data.DATASTORE_FILE_NAME
import de.dhbw.heidenheim.schuetz.notes.data.createDataStore
import de.dhbw.heidenheim.schuetz.notes.db.NotesDatabase
import org.koin.dsl.module
import java.io.File

actual val platformModule = module {
    // Desktop: Datenbank als Datei im eigenen App-Ordner
    // schema = ...: legt die Tabellen beim ersten Start an
    single<SqlDriver> {
        val dbFile = File(appDataDir(), "notes.db")
        JdbcSqliteDriver(
            url = "jdbc:sqlite:${dbFile.absolutePath}",
            schema = NotesDatabase.Schema,
        )
    }
    // DataStore-Datei im selben App-Ordner wie die Datenbank
    single {
        createDataStore(File(appDataDir(), DATASTORE_FILE_NAME).absolutePath)
    }
}

// App-Ordner im Home-Verzeichnis, z. B. C:\Users\<Name>\.notes
// mkdirs(): legt den Ordner an, falls er noch nicht existiert
private fun appDataDir(): File =
    File(System.getProperty("user.home"), ".notes").apply { mkdirs() }
