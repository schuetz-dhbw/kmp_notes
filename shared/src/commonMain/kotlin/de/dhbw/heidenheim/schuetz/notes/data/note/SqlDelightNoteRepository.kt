package de.dhbw.heidenheim.schuetz.notes.data.note

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import de.dhbw.heidenheim.schuetz.notes.db.NoteEntity
import de.dhbw.heidenheim.schuetz.notes.db.NotesDatabase
import de.dhbw.heidenheim.schuetz.notes.domain.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlin.time.Clock
import kotlin.time.Instant

// Zweite Implementierung desselben Interfaces: Notizen in einer SQLite-Datenbank
// ViewModels und UI merken davon nichts --> Austausch nur im Koin-Modul
class SqlDelightNoteRepository(
    database: NotesDatabase,
) : NoteRepository {

    // Von SQLDelight aus Note.sq erzeugt: eine Funktion pro benannter Query
    private val queries = database.noteQueries

    override fun getNotes(): Flow<List<Note>> =
        queries.selectAll()
            // Query als Flow: liefert neu, sobald sich die Tabelle ändert
            .asFlow()
            // Ergebnis als Liste lesen, im Hintergrund (Dispatchers.IO)
            .mapToList(Dispatchers.IO)
            // NoteEntity (Datenbank) --> Note (App)
            .map { entities -> entities.map { it.toNote() } }

    override fun getNote(id: Int): Flow<Note?> =
        queries.selectById(id.toLong())
            .asFlow()
            // null, falls es die Notiz nicht (mehr) gibt
            .mapToOneOrNull(Dispatchers.IO)
            .map { it?.toNote() }

    // Schreiben: Datenbankzugriff nicht auf dem UI-Thread --> withContext(Dispatchers.IO)
    override suspend fun add(title: String, content: String) {
        withContext(Dispatchers.IO) {
            queries.insert(
                title = title,
                content = content,
                // aktueller Zeitpunkt, gespeichert als Zahl
                createdAt = Clock.System.now().toEpochMilliseconds(),
            )
        }
    }

    override suspend fun update(id: Int, title: String, content: String) {
        withContext(Dispatchers.IO) {
            queries.update(title = title, content = content, id = id.toLong())
        }
    }

    override suspend fun delete(id: Int) {
        withContext(Dispatchers.IO) {
            queries.delete(id.toLong())
        }
    }

    override suspend fun toggleFavorite(id: Int) {
        withContext(Dispatchers.IO) {
            queries.toggleFavorite(id.toLong())
        }
    }
}

// Mapping: Datenbank-Typ --> Modell der App
// INTEGER kommt als Long an; isFavorite ist 0 oder 1; createdAt sind Millisekunden
private fun NoteEntity.toNote(): Note =
    Note(
        id = id.toInt(),
        title = title,
        content = content,
        createdAt = Instant.fromEpochMilliseconds(createdAt),
        isFavorite = isFavorite == 1L,
    )
