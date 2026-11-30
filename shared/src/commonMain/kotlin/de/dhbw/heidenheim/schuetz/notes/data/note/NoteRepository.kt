package de.dhbw.heidenheim.schuetz.notes.data.note

import de.dhbw.heidenheim.schuetz.notes.domain.Note
import kotlinx.coroutines.flow.Flow

// Vertrag für den Datenzugriff:
// ViewModels kennen nur dieses Interface, nicht die konkrete Implementierung
interface NoteRepository {

    // Lesen als Flow: liefert bei jeder Änderung automatisch die neue Liste
    fun getNotes(): Flow<List<Note>>

    fun getNote(id: Int): Flow<Note?>

    // Schreiben als suspend-Funktionen: später mit Datenbank-Zugriff im Hintergrund
    suspend fun add(title: String, content: String)

    suspend fun update(id: Int, title: String, content: String)

    suspend fun delete(id: Int)

    suspend fun toggleFavorite(id: Int)
}