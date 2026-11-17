package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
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
        // Leere Liste: Hinweis statt leerem Bildschirm
        if (state.notes.isEmpty()) {
            EmptyState(modifier = Modifier.padding(innerPadding))
        } else {
            // LazyColumn: erzeugt nur die sichtbaren Einträge (+ kleiner Puffer)
            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                // Abstand um die ganze Liste
                contentPadding = PaddingValues(16.dp),
                // Abstand zwischen den Einträgen
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // key: eindeutige ID --> Compose erkennt Einträge wieder (Löschen, Verschieben)
                items(items = state.notes, key = { it.id }) { note ->
                    NoteItem(
                        note = note,
                        // Klick meldet nur die ID nach oben --> App.kt navigiert
                        onClick = { onNoteClick(note.id) },
                    )
                }
            }
        }
    }
}

    @Composable
    private fun EmptyState(modifier: Modifier = Modifier) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Noch keine Notizen",
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    text = "Mit + eine neue Notiz anlegen",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }

// Ein Eintrag der Liste als eigenes Composable --> übersichtlich und wiederverwendbar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteItem(
    note: Note,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = note.title,
                style = MaterialTheme.typography.titleMedium,
            )
            // Vorschau: nur die erste Zeile, Rest mit "…"
            Text(
                text = note.content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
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