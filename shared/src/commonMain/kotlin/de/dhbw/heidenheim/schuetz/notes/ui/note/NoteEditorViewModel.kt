package de.dhbw.heidenheim.schuetz.notes.ui.note

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import de.dhbw.heidenheim.schuetz.notes.data.note.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Immutable State: nur vals, Änderungen erzeugen mit copy() ein neues Objekt
data class NoteEditorState(
    val title: String = "",
    val content: String = "",
    val titleError: String? = null,
    val contentError: String? = null,
    // false --> neue Notiz, true --> bestehende Notiz bearbeiten
    val isEditMode: Boolean = false,
    // Wird nach dem Speichern true --> Screen navigiert zurück
    val isSaved: Boolean = false,
) {
    // Abgeleiteter Wert: Speichern nur mit Titel und ohne Fehler
    val canSave: Boolean
        get() = title.isNotBlank() && titleError == null && contentError == null
}

const val MAX_TITLE_LENGTH = 40
const val MAX_CONTENT_LENGTH = 500

// Repository kommt von außen und wird über den Konstruktor übergeben
// --> ViewModel kennt nur das Interface
class NoteEditorViewModel(
    // ID aus der Route: null bei neuer Notiz
    private val noteId: Int?,
    private val repository: NoteRepository,
) : ViewModel() {

    // Logger mit Tag --> in Logcat/Konsole nach "NoteEditor" filtern
    private val log = Logger.withTag("NoteEditor")

    // Veränderbar --> nur innerhalb des ViewModels!
    private val _state = MutableStateFlow(NoteEditorState())

    // Nur lesbar --> für die UI
    val state: StateFlow<NoteEditorState> = _state.asStateFlow()

    init {
        // Beim Bearbeiten: bestehende Notiz einmal laden und ins Formular übernehmen
        if (noteId != null) {
            viewModelScope.launch {
                val note = repository.getNote(noteId).first()
                if (note != null) {
                    _state.update { it.copy(title = note.title, content = note.content) }
                }
            }
        }
    }

    fun onTitleChange(title: String) {
        _state.update { it.copy(title = title, titleError = validateTitle(title)) }
    }

    fun onContentChange(content: String) {
        _state.update { it.copy(content = content, contentError = validateContent(content)) }
    }

    fun onSave() {
        val current = _state.value
        if (!current.canSave) return

        val title = current.title.trim()
        // Coroutine im viewModelScope: läuft, solange das ViewModel lebt
        viewModelScope.launch {
            if (noteId == null) {
                // Repository vergibt die ID
                repository.add(title = title, content = current.content.trim())
            } else {
                repository.update(id = noteId, title = title, content = current.content.trim())
            }
            log.i("Notiz gespeichert: $title")
            // Erst nach dem Speichern: Navigation über den State anstoßen
            _state.update { it.copy(isSaved = true) }
        }
    }

    // Validierung im ViewModel, nicht im Composable
    private fun validateTitle(title: String): String? =
        if (title.length > MAX_TITLE_LENGTH) "Höchstens $MAX_TITLE_LENGTH Zeichen erlaubt" else null

    private fun validateContent(content: String): String? =
        if (content.length > MAX_CONTENT_LENGTH) "Höchstens $MAX_CONTENT_LENGTH Zeichen erlaubt" else null
}