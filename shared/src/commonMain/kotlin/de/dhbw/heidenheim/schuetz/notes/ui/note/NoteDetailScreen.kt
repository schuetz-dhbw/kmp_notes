package de.dhbw.heidenheim.schuetz.notes.ui.note

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.dhbw.heidenheim.schuetz.notes.domain.Note
import de.dhbw.heidenheim.schuetz.notes.ui.common.toDisplayString
import de.dhbw.heidenheim.schuetz.notes.ui.icons.arrowBack
import de.dhbw.heidenheim.schuetz.notes.ui.icons.delete
import de.dhbw.heidenheim.schuetz.notes.ui.icons.edit
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme
import kotlin.time.Clock

@Composable
fun NoteDetailScreen(
    viewModel: NoteDetailViewModel,
    onBack: () -> Unit,
    onEdit: (Int) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    // Nach dem Löschen gibt es nichts mehr anzuzeigen --> zurück
    LaunchedEffect(state.isDeleted) {
        if (state.isDeleted) onBack()
    }

    NoteDetailContent(
        state = state,
        onBack = onBack,
        onEdit = onEdit,
        onDelete = viewModel::onDelete,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteDetailContent(
    state: NoteDetailState,
    onBack: () -> Unit,
    onEdit: (Int) -> Unit,
    onDelete: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notiz") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = arrowBack, contentDescription = "Zurück")
                    }
                },
                // Aktionen rechts in der Leiste
                actions = {
                    if (state.note != null) {
                        IconButton(onClick = { onEdit(state.note.id) }) {
                            Icon(imageVector = edit, contentDescription = "Bearbeiten")
                        }
                        IconButton(onClick = onDelete) {
                            Icon(imageVector = delete, contentDescription = "Löschen")
                        }
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (state.note != null) {
                Text(
                    text = state.note.title,
                    style = MaterialTheme.typography.headlineMedium,
                )
                Text(
                    text = "Erstellt am ${state.note.createdAt.toDisplayString()}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = state.note.content,
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
    }
}

@Preview
@Composable
private fun NoteDetailContentPreview() {
    AppTheme {
        NoteDetailContent(
            state = NoteDetailState(
                note = Note(id = 1, title = "Einkaufen", content = "Milch, Brot, Kaffee", createdAt = Clock.System.now()),
            ),
            onBack = {},
            onEdit = {},
            onDelete = {},
        )
    }
}