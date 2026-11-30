package de.dhbw.heidenheim.schuetz.notes.ui.note

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.dhbw.heidenheim.schuetz.notes.domain.Note
import de.dhbw.heidenheim.schuetz.notes.ui.common.toDisplayString
import de.dhbw.heidenheim.schuetz.notes.ui.icons.add
import de.dhbw.heidenheim.schuetz.notes.ui.icons.cloud
import de.dhbw.heidenheim.schuetz.notes.ui.icons.darkMode
import de.dhbw.heidenheim.schuetz.notes.ui.icons.delete
import de.dhbw.heidenheim.schuetz.notes.ui.icons.lightMode
import de.dhbw.heidenheim.schuetz.notes.ui.icons.star
import de.dhbw.heidenheim.schuetz.notes.ui.icons.starFilled
import de.dhbw.heidenheim.schuetz.notes.ui.icons.swapVert
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days

// Stateful: holt den State aus dem ViewModel, Navigation kommt als Callback von außen
@Composable
fun NoteListScreen(
    viewModel: NoteListViewModel,
    onAddClick: () -> Unit,
    onNoteClick: (Int) -> Unit,
    // Theme gehört nicht zu diesem Screen --> kommt als Wert + Callback aus App.kt
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onOnlineClick: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    NoteListContent(
        state = state,
        onAddClick = onAddClick,
        onNoteClick = onNoteClick,
        onToggleFavorite = viewModel::onToggleFavorite,
        onDelete = viewModel::onDelete,
        onToggleSort = viewModel::onToggleSort,
        isDarkMode = isDarkMode,
        onToggleDarkMode = onToggleDarkMode,
        onOnlineClick = onOnlineClick,
    )
}

// Stateless: nur Darstellung
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteListContent(
    state: NoteListState,
    onAddClick: () -> Unit,
    onNoteClick: (Int) -> Unit,
    onToggleFavorite: (Int) -> Unit,
    onDelete: (Int) -> Unit,
    onToggleSort: () -> Unit,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onOnlineClick: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notizen") },
                actions = {
                    // Wechsel in den Online-Bereich (API)
                    IconButton(onClick = onOnlineClick) {
                        Icon(imageVector = cloud, contentDescription = "Online-Posts")
                    }
                    IconButton(onClick = onToggleSort) {
                        Icon(
                            imageVector = swapVert,
                            // Beschreibt, was der Klick bewirkt
                            contentDescription = if (state.sortNewestFirst) {
                                "Älteste zuerst anzeigen"
                            } else {
                                "Neueste zuerst anzeigen"
                            },
                        )
                    }
                    IconButton(onClick = onToggleDarkMode) {
                        // Icon zeigt, wohin umgeschaltet wird
                        Icon(
                            imageVector = if (isDarkMode) lightMode else darkMode,
                            contentDescription = if (isDarkMode) "Helles Design" else "Dunkles Design",
                        )
                    }
                },
            )
        },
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
                items(items = state.sortedNotes, key = { it.id }) { note ->
                    // animateItem(): andere Einträge rücken animiert nach (dank key)
                    SwipeToDeleteBox(
                        onDelete = { onDelete(note.id) },
                        modifier = Modifier.animateItem(),
                    ) {
                        NoteItem(
                            note = note,
                            // Klick meldet nur die ID nach oben --> App.kt navigiert
                            onClick = { onNoteClick(note.id) },
                            onToggleFavorite = { onToggleFavorite(note.id) },
                        )
                    }
                }
            }
        }
    }
}

// Wischen von rechts nach links löscht den Eintrag
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SwipeToDeleteBox(
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    // Merkt sich, wie weit gerade gewischt wird
    val dismissState = rememberSwipeToDismissBoxState()

    SwipeToDismissBox(
        state = dismissState,
        modifier = modifier,
        // nur in eine Richtung wischen erlauben
        enableDismissFromStartToEnd = false,
        // wird aufgerufen, sobald weit genug gewischt wurde
        onDismiss = { onDelete() },
        // sichtbar hinter dem Eintrag während des Wischens
        backgroundContent = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        MaterialTheme.colorScheme.errorContainer,
                        MaterialTheme.shapes.medium
                    )
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterEnd,
            ) {
                Icon(
                    imageVector = delete,
                    contentDescription = "Löschen",
                    tint = MaterialTheme.colorScheme.onErrorContainer,
                )
            }
        },
    ) {
        content()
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
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
        ) {
            // weight(1f): Text nimmt den restlichen Platz, Stern bleibt rechts
            Column(modifier = Modifier.weight(1f)) {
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
                Text(
                    text = note.createdAt.toDisplayString(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            // Eigener Klickbereich innerhalb der Card
            IconButton(onClick = onToggleFavorite) {
                Icon(
                    imageVector = if (note.isFavorite) starFilled else star,
                    contentDescription = if (note.isFavorite) "Favorit entfernen" else "Als Favorit markieren",
                    tint = if (note.isFavorite) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                )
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
                    Note(
                        id = 1,
                        title = "Einkaufen",
                        content = "Milch, Brot, Kaffee",
                        createdAt = Clock.System.now() - 1.days
                    ),
                    Note(
                        id = 2,
                        title = "Vorlesung",
                        content = "Navigation 3 vorbereiten",
                        createdAt = Clock.System.now()
                    ),
                ),
            ),
            onAddClick = {},
            onNoteClick = {},
            onToggleFavorite = {},
            onDelete = {},
            onToggleSort = {},
            isDarkMode = false,
            onToggleDarkMode = {},
            onOnlineClick = {},
        )
    }
}