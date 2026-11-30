package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import de.dhbw.heidenheim.schuetz.notes.Post
import de.dhbw.heidenheim.schuetz.notes.ui.icons.arrowBack
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme

@Composable
fun PostListScreen(
    viewModel: PostListViewModel,
    onBack: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    PostListContent(
        state = state,
        onBack = onBack,
        onRetry = viewModel::loadPosts,
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostListContent(
    state: PostListState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Online-Posts") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = arrowBack, contentDescription = "Zurück")
                    }
                },
            )
        },
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        // Reihenfolge wichtig: erst Laden, dann Fehler, dann leer, sonst Liste
        when {
            state.isLoading -> LoadingState(modifier)
            state.error != null -> ErrorState(message = state.error, modifier = modifier, onRetry = onRetry)
            state.posts.isEmpty() -> ErrorState(message = "Keine Posts vorhanden", modifier = modifier)
            else -> LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(items = state.posts, key = { it.id }) { post ->
                    PostItem(post = post)
                }
            }
        }
    }
}
@Composable
fun PostItem(
    post: Post,
    modifier: Modifier = Modifier,
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = post.title,
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = post.body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
@Preview
@Composable
private fun PostListContentPreview() {
    AppTheme {
        PostListContent(
            state = PostListState(
                posts = listOf(
                    Post(id = 1, userId = 1, title = "Erster Post", body = "Inhalt des ersten Posts"),
                    Post(id = 2, userId = 2, title = "Zweiter Post", body = "Inhalt des zweiten Posts"),
                ),
            ),
            onBack = {},
            onRetry = {},
        )
    }
}