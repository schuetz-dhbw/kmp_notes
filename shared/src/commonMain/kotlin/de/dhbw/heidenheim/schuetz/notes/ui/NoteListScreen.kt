package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.dhbw.heidenheim.schuetz.notes.Note
import de.dhbw.heidenheim.schuetz.notes.ui.icons.add
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme

// Stateful: holt den State aus dem ViewModel, Navigation kommt als Callback von außen
@Composable
fun NoteListScreen(
    viewModel: NoteListViewModel,
    onAddClick: () -> Unit,
    onNoteClick: (Int) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    NoteListContent(
        state = state,
        onAddClick = onAddClick,
        onNoteClick = onNoteClick,
    )
}

// Stateless: nur Darstellung
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteListContent(
    state: NoteListState,
    onAddClick: () -> Unit,
    onNoteClick: (Int) -> Unit,
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Notizen") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(imageVector = add, contentDescription = "Neue Notiz")
            }
        },
    ) { innerPadding ->
        // Vorerst Column + forEach --> LazyColumn in Block 5
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .fillMaxSize(),
        ) {
            state.notes.forEach { note ->
                Text(
                    text = note.title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        // Klick meldet nur die ID nach oben --> App.kt navigiert
                        .clickable { onNoteClick(note.id) }
                        .padding(vertical = 12.dp),
                )
                HorizontalDivider()
            }
        }
    }
}

@Preview
@Composable
private fun NoteListContentPreview() {
    AppTheme {
        NoteListContent(
            state = NoteListState(
                notes = listOf(
                    Note(id = 1, title = "Einkaufen", content = "Milch, Brot, Kaffee"),
                    Note(id = 2, title = "Vorlesung", content = "Navigation 3 vorbereiten"),
                ),
            ),
            onAddClick = {},
            onNoteClick = {},
        )
    }
}