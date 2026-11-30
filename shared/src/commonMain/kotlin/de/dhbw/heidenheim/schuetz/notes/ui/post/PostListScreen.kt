package de.dhbw.heidenheim.schuetz.notes.ui.post

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import de.dhbw.heidenheim.schuetz.notes.domain.Post
import de.dhbw.heidenheim.schuetz.notes.ui.common.Avatar
import de.dhbw.heidenheim.schuetz.notes.ui.common.ErrorState
import de.dhbw.heidenheim.schuetz.notes.ui.common.LoadingState
import de.dhbw.heidenheim.schuetz.notes.ui.icons.add
import de.dhbw.heidenheim.schuetz.notes.ui.icons.arrowBack
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme

@Composable
fun PostListScreen(
    viewModel: PostListViewModel,
    onBack: () -> Unit,
    onPostClick: (Int) -> Unit,
    onAddClick: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    PostListContent(
        state = state,
        onBack = onBack,
        onRetry = viewModel::loadPosts,
        onPostClick = onPostClick,
        onAddClick = onAddClick,
        onUserSelected = viewModel::onUserSelected,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostListContent(
    state: PostListState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    onPostClick: (Int) -> Unit,
    onAddClick: () -> Unit,
    onUserSelected: (Int) -> Unit,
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
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(imageVector = add, contentDescription = "Neuer Post")
            }
        },
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            // Filter bleibt sichtbar – auch beim Laden und bei Fehlern
            UserFilterRow(
                userIds = state.userIds,
                selectedUserId = state.selectedUserId,
                onUserSelected = onUserSelected,
            )
            // weight(1f): restlicher Platz unter dem Filter
            val modifier = Modifier.weight(1f)
            // Reihenfolge wichtig: erst Laden, dann Fehler, dann leer, sonst Liste
            when {
                state.isLoading -> LoadingState(modifier)
                state.error != null -> ErrorState(
                    message = state.error,
                    modifier = modifier,
                    onRetry = onRetry
                )

                state.posts.isEmpty() -> ErrorState(
                    message = "Keine Posts vorhanden",
                    modifier = modifier
                )

                else -> LazyColumn(
                    modifier = modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(items = state.posts, key = { it.id }) { post ->
                        PostItem(post = post, onClick = { onPostClick(post.id) })
                    }
                }
            }
        }
    }
}

// Waagrechte Liste mit Filtern (LazyRow)
@Composable
private fun UserFilterRow(
    userIds: List<Int>,
    selectedUserId: Int?,
    onUserSelected: (Int) -> Unit,
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(items = userIds, key = { it }) { userId ->
            // FilterChip: Material-3-Element zum An-/Abwählen
            FilterChip(
                selected = userId == selectedUserId,
                onClick = { onUserSelected(userId) },
                label = { Text("User $userId") },
            )
        }
    }
}

@Composable
fun PostItem(
    post: Post,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Avatar(url = post.avatarUrl, size = 40.dp)
            Column {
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
}

@Preview
@Composable
private fun PostListContentPreview() {
    AppTheme {
        PostListContent(
            state = PostListState(
                posts = listOf(
                    Post(
                        id = 1,
                        userId = 1,
                        title = "Erster Post",
                        body = "Inhalt des ersten Posts"
                    ),
                    Post(
                        id = 2,
                        userId = 2,
                        title = "Zweiter Post",
                        body = "Inhalt des zweiten Posts"
                    ),
                ),
            ),
            onBack = {},
            onRetry = {},
            onPostClick = {},
            onAddClick = {},
            onUserSelected = {},
        )
    }
}