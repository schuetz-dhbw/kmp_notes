package de.dhbw.heidenheim.schuetz.notes.data.note

import de.dhbw.heidenheim.schuetz.notes.domain.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days

// Konkrete Implementierung des Interface-Vertrags
// Hier für Speicherung im Arbeitsspeicher -->  weg, sobald die App beendet wird
class InMemoryNoteRepository : NoteRepository {

    // Initiale Notizen hier hart gecodet
    private val notes = MutableStateFlow(
        listOf(
            // unterschiedliche Zeitpunkte: jetzt minus x Tage
            Note(id = 1, title = "Einkaufen", content = "Milch, Brot, Kaffee", createdAt = Clock.System.now() - 2.days),
            Note(id = 2, title = "Lernen", content = "Mathe-Übungen machen, KMP-Projekt anfangen", createdAt = Clock.System.now() - 1.days),
            Note(id = 3, title = "Geburtstag", content = "Geschenk für Anna besorgen", createdAt = Clock.System.now()),
        )
    )

    // Das Repository vergibt die IDs (vorher: notes.size + 1 im ViewModel)
    private var nextId = 4

    override fun getNotes(): Flow<List<Note>> = notes

    override fun getNote(id: Int): Flow<Note?> =
        notes.map { list -> list.find { it.id == id } }

    override suspend fun add(title: String, content: String) {
        val note = Note(id = nextId++, title = title, content = content, createdAt = Clock.System.now())
        notes.update { it + note }
    }

    override suspend fun update(id: Int, title: String, content: String) {
        notes.update { list ->
            list.map { if (it.id == id) it.copy(title = title, content = content) else it }
        }
    }

    override suspend fun delete(id: Int) {
        notes.update { list -> list.filterNot { it.id == id } }
    }

    override suspend fun toggleFavorite(id: Int) {
        notes.update { list ->
            list.map { if (it.id == id)
            it.copy(isFavorite = !it.isFavorite) else
            it }
        }
    }
}
