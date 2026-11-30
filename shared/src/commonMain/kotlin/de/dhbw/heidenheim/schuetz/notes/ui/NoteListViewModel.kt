package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.dhbw.heidenheim.schuetz.notes.Note
import de.dhbw.heidenheim.schuetz.notes.data.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NoteListState(
    val notes: List<Note> = emptyList(),
    // true: neueste zuerst, false: älteste zuerst
    val sortNewestFirst: Boolean = true,
) {
    // Abgeleiteter Wert (wie canSave im Editor): sortierte Liste für die Anzeige
    val sortedNotes: List<Note>
        get() = if (sortNewestFirst) {
            notes.sortedByDescending { it.createdAt }
        } else {
            notes.sortedBy { it.createdAt }
        }
}

class NoteListViewModel(
    private val repository: NoteRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(NoteListState())
    val state: StateFlow<NoteListState> = _state.asStateFlow()

    init {
        // Liste aus dem Repository beobachten --> neue Notizen erscheinen automatisch
        viewModelScope.launch {
            repository.getNotes().collect { notes ->
                _state.update { it.copy(notes = notes) }
            }
        }
    }

    // Sortierung umdrehen (reiner Anzeige-Zustand, noch nicht gespeichert)
    fun onToggleSort() {
        _state.update { it.copy(sortNewestFirst = !it.sortNewestFirst) }
    }

    // Event aus der Liste: nur die ID kommt an, das Repository ändert die Daten
    fun onToggleFavorite(id: Int) {
        viewModelScope.launch {
            repository.toggleFavorite(id)
        }
    }

    fun onDelete(id: Int) {
        viewModelScope.launch {
            repository.delete(id)
        }
    }
}