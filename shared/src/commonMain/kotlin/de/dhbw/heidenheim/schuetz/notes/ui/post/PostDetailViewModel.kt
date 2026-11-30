package de.dhbw.heidenheim.schuetz.notes.ui.post

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.dhbw.heidenheim.schuetz.notes.domain.Post
import de.dhbw.heidenheim.schuetz.notes.data.note.NoteRepository
import de.dhbw.heidenheim.schuetz.notes.data.post.PostRepository
import de.dhbw.heidenheim.schuetz.notes.data.toUserMessage
import de.dhbw.heidenheim.schuetz.notes.ui.note.MAX_CONTENT_LENGTH
import de.dhbw.heidenheim.schuetz.notes.ui.note.MAX_TITLE_LENGTH
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PostDetailState(
    val post: Post? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    // Wird nach dem Löschen true --> Screen navigiert zurück (wie bei den Notizen)
    val isDeleted: Boolean = false,
    // Wird nach "Als Notiz übernehmen" true --> Button deaktivieren, Hinweis zeigen
    val isImported: Boolean = false,
)
class PostDetailViewModel(
    // ID aus der Route PostDetailRoute
    private val postId: Int,
    private val repository: PostRepository,
    // Zweites Repository: lokale Notizen (SQLDelight) – das ViewModel verbindet beide Bereiche
    private val noteRepository: NoteRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(PostDetailState())
    val state: StateFlow<PostDetailState> = _state.asStateFlow()
    init {
        loadPost()
    }
    fun loadPost() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            repository.getPost(postId)
                .onSuccess { post -> _state.update { it.copy(post = post, isLoading = false) } }
                .onFailure { error -> _state.update { it.copy(isLoading = false, error = error.toUserMessage()) } }
        }
    }

    // Lokale Kopie anlegen: API-Daten --> eigene Notiz (danach unabhängig vom Server)
    fun onImport() {
        val post = _state.value.post ?: return
        viewModelScope.launch {
            noteRepository.add(
                // gleiche Grenzen wie im Notiz-Editor (Titel der API sind oft länger)
                title = post.title.take(MAX_TITLE_LENGTH),
                content = post.body.take(MAX_CONTENT_LENGTH),
            )
            _state.update { it.copy(isImported = true) }
        }
    }

    fun onDelete() {
        viewModelScope.launch {
            repository.deletePost(postId)
                .onSuccess { _state.update { it.copy(isDeleted = true) } }
                .onFailure { error -> _state.update { it.copy(error = error.toUserMessage()) } }
        }
    }
}