package de.dhbw.heidenheim.schuetz.notes.data.note

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

// Repository ohne Datenbank --> direkt testbar, kein Fake nötig
// first(): aktuellen Wert aus dem Flow lesen
class InMemoryNoteRepositoryTest {

    @Test
    fun add_assignsNextId() = runTest {
        val repository = InMemoryNoteRepository()

        repository.add(title = "Neu", content = "Inhalt")

        val notes = repository.getNotes().first()
        assertEquals(4, notes.size)
        // 3 Startnotizen --> neue Notiz bekommt ID 4
        val added = notes.last()
        assertEquals(4, added.id)
        assertEquals("Neu", added.title)
        assertFalse(added.isFavorite)
    }

    @Test
    fun update_changesOnlyThisNote() = runTest {
        val repository = InMemoryNoteRepository()
        val before = repository.getNotes().first()

        repository.update(id = 2, title = "Geändert", content = "Neuer Inhalt")

        val after = repository.getNotes().first()
        assertEquals("Geändert", after.first { it.id == 2 }.title)
        // andere Notizen unverändert
        assertEquals(before.filter { it.id != 2 }, after.filter { it.id != 2 })
    }

    @Test
    fun toggleFavorite_twice_restoresState() = runTest {
        val repository = InMemoryNoteRepository()

        repository.toggleFavorite(1)
        assertTrue(repository.getNote(1).first()!!.isFavorite)

        repository.toggleFavorite(1)
        assertFalse(repository.getNote(1).first()!!.isFavorite)
    }

    @Test
    fun delete_removesNote() = runTest {
        val repository = InMemoryNoteRepository()

        repository.delete(1)

        assertNull(repository.getNote(1).first())
        assertEquals(listOf(2, 3), repository.getNotes().first().map { it.id })
    }
}
