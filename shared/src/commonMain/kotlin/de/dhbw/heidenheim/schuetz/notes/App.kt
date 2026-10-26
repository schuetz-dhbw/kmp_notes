package de.dhbw.heidenheim.schuetz.notes

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import de.dhbw.heidenheim.schuetz.notes.ui.NoteEditorScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        NoteEditorScreen()
    }
}