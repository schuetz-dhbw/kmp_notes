package de.dhbw.heidenheim.schuetz.notes.ui.note

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.dhbw.heidenheim.schuetz.notes.data.note.NoteRepository
import de.dhbw.heidenheim.schuetz.notes.data.settings.SettingsRepository
import de.dhbw.heidenheim.schuetz.notes.domain.Note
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
    private val settings: SettingsRepository,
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
        // Gespeicherte Sortierung beobachten (gleiches Muster wie bei den Notizen)
        viewModelScope.launch {
            settings.getSortNewestFirst().collect { newestFirst ->
                _state.update { it.copy(sortNewestFirst = newestFirst) }
            }
        }
    }

    // Sortierung umdrehen und speichern
    // State wird NICHT direkt geändert: der Flow aus dem DataStore liefert den neuen Wert
    fun onToggleSort() {
        viewModelScope.launch {
            settings.setSortNewestFirst(!_state.value.sortNewestFirst)
        }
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