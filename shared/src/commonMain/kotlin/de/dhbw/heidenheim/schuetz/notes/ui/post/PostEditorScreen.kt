package de.dhbw.heidenheim.schuetz.notes.ui.post

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.dhbw.heidenheim.schuetz.notes.domain.Post
import de.dhbw.heidenheim.schuetz.notes.ui.icons.arrowBack
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme

@Composable
fun PostEditorScreen(
    viewModel: PostEditorViewModel,
    onBack: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    PostEditorContent(
        state = state,
        onTitleChange = viewModel::onTitleChange,
        onBodyChange = viewModel::onBodyChange,
        onSend = viewModel::onSend,
        onBack = onBack,
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostEditorContent(
    state: PostEditorState,
    onTitleChange: (String) -> Unit,
    onBodyChange: (String) -> Unit,
    onSend: () -> Unit,
    onBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (state.isEditMode) "Post bearbeiten" else "Neuer Post") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = arrowBack, contentDescription = "Zurück")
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
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            OutlinedTextField(
                value = state.title,
                onValueChange = onTitleChange,
                label = { Text("Titel") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = state.body,
                onValueChange = onBodyChange,
                label = { Text("Text") },
                minLines = 3,
                modifier = Modifier.fillMaxWidth(),
            )
            Button(
                onClick = onSend,
                enabled = state.canSend,
            ) {
                Text(if (state.isSending) "Wird gesendet …" else "An Server senden")
            }
            if (state.error != null) {
                Text(
                    text = state.error,
                    color = MaterialTheme.colorScheme.error,
                )
            }
            // Antwort des Servers anzeigen: so sieht man, was zurückkommt
            if (state.serverResponse != null) {
                ServerResponseCard(post = state.serverResponse)
            }
        }
    }
}
@Composable
private fun ServerResponseCard(post: Post) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = "Antwort vom Server",
                style = MaterialTheme.typography.titleMedium,
            )
            Text("ID: ${post.id}, User: ${post.userId}")
            Text("Titel: ${post.title}")
            Text(
                // jsonplaceholder ist ein Fake-Server: Antwort korrekt, gespeichert wird nichts
                text = "Hinweis: jsonplaceholder speichert Änderungen nicht dauerhaft.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
@Preview
@Composable
private fun PostEditorContentPreview() {
    AppTheme {
        PostEditorContent(
            state = PostEditorState(
                title = "Neuer Post",
                body = "Text",
                serverResponse = Post(id = 101, userId = 1, title = "Neuer Post", body = "Text"),
            ),
            onTitleChange = {},
            onBodyChange = {},
            onSend = {},
            onBack = {},
        )
    }
}