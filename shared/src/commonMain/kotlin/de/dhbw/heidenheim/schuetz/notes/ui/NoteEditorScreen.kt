package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import de.dhbw.heidenheim.schuetz.notes.noteRepository
import de.dhbw.heidenheim.schuetz.notes.ui.icons.delete
import de.dhbw.heidenheim.schuetz.notes.ui.icons.save
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme

// Verbindet ViewModel und UI: holt den State, reicht Events weiter
@Composable
fun NoteEditorScreen(
    // ViewModel überlebt Configuration Changes (z. B. Rotation)
    viewModel: NoteEditorViewModel = viewModel { NoteEditorViewModel(noteRepository) },
) {
    // StateFlow aus dem ViewModel als Compose-State beobachten
    val state by viewModel.state.collectAsStateWithLifecycle()

    NoteEditorContent(
        state = state,
        onTitleChange = viewModel::onTitleChange,
        onContentChange = viewModel::onContentChange,
        onClear = viewModel::onClear,
        onSave = viewModel::onSave,
    )
}

// Zustandslos (State Hoisting): Daten rein, Events als Callbacks raus
@Composable
fun NoteEditorContent(
    state: NoteEditorState,
    onTitleChange: (String) -> Unit,
    onContentChange: (String) -> Unit,
    onClear: () -> Unit,
    onSave: () -> Unit,
) {
    // Scaffold: Grundgerüst für den Screen --> bringt Abstände zu Statusbar / Navigationsleiste mit
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "Neue Notiz",
                style = MaterialTheme.typography.headlineMedium,
            )
            OutlinedTextField(
                value = state.title,
                onValueChange = onTitleChange,
                label = { Text("Titel") },
                singleLine = true,
                isError = state.titleError != null,
                supportingText = {
                    if (state.titleError != null) Text(state.titleError)
                },
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = state.content,
                onValueChange = onContentChange,
                label = { Text("Inhalt") },
                minLines = 5,
                isError = state.contentError != null,
                supportingText = {
                    if (state.contentError != null) Text(state.contentError)
                },
                modifier = Modifier.fillMaxWidth(),
            )
            // Zeichenzähler --> Neuberechnung bei Zeichenänderung in content
            Text(
                text = "${state.content.length} Zeichen",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.align(Alignment.End),
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.align(Alignment.End),
            ) {
                OutlinedButton(onClick = onClear) {
                    Icon(
                        imageVector = delete,
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.IconSize)
                    )
                    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                    Text("Löschen")
                }
                Button(onClick = onSave, enabled = state.canSave) {
                    Icon(
                        imageVector = save,
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.IconSize)
                    )
                    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                    Text("Speichern")
                }
            }
            // Rückmeldung beim Speichern
            if (state.lastSavedAs.isNotEmpty()) {
                Text("Zuletzt gespeichert als: ${state.lastSavedAs}")
            }
            HorizontalDivider()
            Text(
                text = "Gespeicherte Notizen: ${state.notes.size}",
                style = MaterialTheme.typography.titleMedium,
            )
            // Einfache Ausgabe, eine richtige Liste folgt in Block 4/5
            state.notes.forEach { note ->
                Text("• ${note.title}")
            }
        }
    }
}

// Dank State Hoisting Preview ohne ViewModel darstellbar
@Preview
@Composable
private fun NoteEditorContentPreview() {
    AppTheme(darkTheme = false) {
        NoteEditorContent(
            state = NoteEditorState(title = "Einkaufen", content = "Milch, Brot, Kaffee"),
            onTitleChange = {},
            onContentChange = {},
            onClear = {},
            onSave = {},
        )
    }
}

@Preview
@Composable
private fun NoteEditorContentDarkPreview() {
    AppTheme(darkTheme = true) {
        NoteEditorContent(
            state = NoteEditorState(title = "Einkaufen", content = "Milch, Brot, Kaffee"),
            onTitleChange = {},
            onContentChange = {},
            onClear = {},
            onSave = {},
        )
    }
}