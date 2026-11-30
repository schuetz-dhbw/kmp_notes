package de.dhbw.heidenheim.schuetz.notes.ui.post

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.dhbw.heidenheim.schuetz.notes.domain.Post
import de.dhbw.heidenheim.schuetz.notes.ui.common.Avatar
import de.dhbw.heidenheim.schuetz.notes.ui.common.ErrorState
import de.dhbw.heidenheim.schuetz.notes.ui.common.LoadingState
import de.dhbw.heidenheim.schuetz.notes.ui.icons.arrowBack
import de.dhbw.heidenheim.schuetz.notes.ui.icons.delete
import de.dhbw.heidenheim.schuetz.notes.ui.icons.download
import de.dhbw.heidenheim.schuetz.notes.ui.icons.edit
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme

@Composable
fun PostDetailScreen(
    viewModel: PostDetailViewModel,
    onBack: () -> Unit,
    onEdit: (Int) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    // Nach erfolgreichem DELETE zurück
    LaunchedEffect(state.isDeleted) {
        if (state.isDeleted) onBack()
    }
    PostDetailContent(
        state = state,
        onBack = onBack,
        onEdit = onEdit,
        onDelete = viewModel::onDelete,
        onRetry = viewModel::loadPost,
        onImport = viewModel::onImport,
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostDetailContent(
    state: PostDetailState,
    onBack: () -> Unit,
    onEdit: (Int) -> Unit,
    onDelete: () -> Unit,
    onRetry: () -> Unit,
    onImport: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Post") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = arrowBack, contentDescription = "Zurück")
                    }
                },
                actions = {
                    if (state.post != null) {
                        IconButton(onClick = { onEdit(state.post.id) }) {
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
        val modifier = Modifier.padding(innerPadding)
        when {
            state.isLoading -> LoadingState(modifier)
            state.error != null -> ErrorState(
                message = state.error,
                modifier = modifier,
                onRetry = onRetry
            )
            state.post != null -> Column(
                modifier = modifier
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = state.post.title,
                    style = MaterialTheme.typography.headlineMedium,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Avatar(url = state.post.avatarUrl, size = 48.dp)
                    Text(
                        text = "Post ${state.post.id} von User ${state.post.userId}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Text(
                    text = state.post.body,
                    style = MaterialTheme.typography.bodyLarge,
                )
                OutlinedButton(
                    onClick = onImport,
                    enabled = !state.isImported,
                ) {
                    Icon(
                        imageVector = download,
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.IconSize),
                    )
                    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                    Text(if (state.isImported) "Als Notiz gespeichert" else "Als Notiz übernehmen")
                }
            }
        }
    }
}
@Preview
@Composable
private fun PostDetailContentPreview() {
    AppTheme {
        PostDetailContent(
            state = PostDetailState(
                post = Post(
                    id = 1,
                    userId = 1,
                    title = "Erster Post",
                    body = "Inhalt des ersten Posts"
                ),
            ),
            onBack = {},
            onEdit = {},
            onDelete = {},
            onRetry = {},
            onImport = {},
        )
    }
}