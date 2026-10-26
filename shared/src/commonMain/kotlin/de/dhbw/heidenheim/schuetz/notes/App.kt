package de.dhbw.heidenheim.schuetz.notes

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import de.dhbw.heidenheim.schuetz.notes.ui.NoteEditorScreen
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme

@Composable
@Preview
fun App() {
    AppTheme {
        NoteEditorScreen()
    }
}