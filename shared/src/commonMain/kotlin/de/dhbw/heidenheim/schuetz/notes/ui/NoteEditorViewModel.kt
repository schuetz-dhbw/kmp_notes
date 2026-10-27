package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.lifecycle.ViewModel
import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Immutable State: nur vals, Änderungen erzeugen mit copy() ein neues Objekt
data class NoteEditorState(
    val title: String = "",
    val content: String = "",
    val lastSavedAs: String = "",
)

class NoteEditorViewModel : ViewModel() {

    // Logger mit Tag --> in Logcat/Konsole nach "NoteEditor" filtern
    private val log = Logger.withTag("NoteEditor")

    // Veränderbar --> nur innerhalb des ViewModels!
    private val _state = MutableStateFlow(NoteEditorState())

    // Nur lesbar --> für die UI
    val state: StateFlow<NoteEditorState> = _state.asStateFlow()



    fun onTitleChange(title: String) {
        _state.update { it.copy(title = title) }
    }

    fun onContentChange(content: String) {
        _state.update { it.copy(content = content) }
    }

    fun onClear() {
        _state.update { it.copy(title = "", content = "") }
        log.d("Felder geleert")
    }

    fun onSave() {
        log.d("Speichern geklickt: ${_state.value.title}")
        _state.update { it.copy(lastSavedAs = it.title) }
    }
}