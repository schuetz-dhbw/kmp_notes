package de.dhbw.heidenheim.schuetz.notes.ui.note

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.dhbw.heidenheim.schuetz.notes.domain.Note
import de.dhbw.heidenheim.schuetz.notes.data.note.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NoteDetailState(
    // null, solange noch nicht geladen (oder nicht vorhanden)
    val note: Note? = null,
    // Wird nach dem Löschen true --> Screen navigiert zurück
    val isDeleted: Boolean = false,
)

class NoteDetailViewModel(
    // ID aus der Route NoteDetailRoute
    private val noteId: Int,
    private val repository: NoteRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(NoteDetailState())
    val state: StateFlow<NoteDetailState> = _state.asStateFlow()

    init {
        // Notiz beobachten --> nach dem Bearbeiten sofort aktuell
        viewModelScope.launch {
            repository.getNote(noteId).collect { note ->
                _state.update { it.copy(note = note) }
            }
        }
    }

    fun onDelete() {
        viewModelScope.launch {
            repository.delete(noteId)
            _state.update { it.copy(isDeleted = true) }
        }
    }
}