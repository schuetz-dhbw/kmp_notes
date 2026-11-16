package de.dhbw.heidenheim.schuetz.notes

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import de.dhbw.heidenheim.schuetz.notes.data.InMemoryNoteRepository
import de.dhbw.heidenheim.schuetz.notes.data.NoteRepository
import de.dhbw.heidenheim.schuetz.notes.ui.NoteEditorScreen
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme

// Vorläufig: eine Repo-Instanz für die ganze App, manuell erzeugt
// --> Wird später mit Koin durch Dependency Injection ersetzt
val noteRepository: NoteRepository = InMemoryNoteRepository()
@Composable
@Preview
fun App() {
    AppTheme {
        NoteEditorScreen()
    }
}