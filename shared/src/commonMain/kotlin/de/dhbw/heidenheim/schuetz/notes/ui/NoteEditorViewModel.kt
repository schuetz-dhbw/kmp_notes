package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.lifecycle.ViewModel
import co.touchlab.kermit.Logger
import de.dhbw.heidenheim.schuetz.notes.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Immutable State: nur vals, Änderungen erzeugen mit copy() ein neues Objekt
data class NoteEditorState(
    val title: String = "",
    val content: String = "",
    val lastSavedAs: String = "",
    val titleError: String? = null,
    val contentError: String? = null,
    val notes: List<Note> = emptyList(),
) {
    // Abgeleiteter Wert: Speichern nur mit Titel und ohne Fehler
    val canSave: Boolean
        get() = title.isNotBlank() && titleError == null && contentError == null
}

const val MAX_TITLE_LENGTH = 40
const val MAX_CONTENT_LENGTH = 500

class NoteEditorViewModel : ViewModel() {

    // Logger mit Tag --> in Logcat/Konsole nach "NoteEditor" filtern
    private val log = Logger.withTag("NoteEditor")

    // Veränderbar --> nur innerhalb des ViewModels!
    private val _state = MutableStateFlow(NoteEditorState())

    // Nur lesbar --> für die UI
    val state: StateFlow<NoteEditorState> = _state.asStateFlow()

    fun onTitleChange(title: String) {
        _state.update { it.copy(title = title, titleError = validateTitle(title)) }
    }

    fun onContentChange(content: String) {
        _state.update { it.copy(content = content, contentError = validateContent(content)) }
    }

    fun onClear() {
        // Nur das Formular leeren, gespeicherte Notizen bleiben erhalten
        _state.update { it.copy(title = "", content = "", titleError = null, contentError = null) }
        log.d("Felder geleert")
    }

    fun onSave() {
        val current = _state.value
        if (!current.canSave) return

        val note = Note(
            id = current.notes.size + 1, // vorläufig, ab Termin 4 vergibt das Repository die IDs
            title = current.title.trim(),
            content = current.content.trim(),
        )
        // Neue Liste statt add(): State bleibt immutable
        _state.update { NoteEditorState(notes = it.notes + note, lastSavedAs = note.title) }
        log.i("Notiz gespeichert: ${note.title}")
    }

    // Validierung im ViewModel, nicht im Composable
    private fun validateTitle(title: String): String? =
        if (title.length > MAX_TITLE_LENGTH) "Höchstens $MAX_TITLE_LENGTH Zeichen erlaubt" else null

    private fun validateContent(content: String): String? =
        if (content.length > MAX_CONTENT_LENGTH) "Höchstens $MAX_CONTENT_LENGTH Zeichen erlaubt" else null
}