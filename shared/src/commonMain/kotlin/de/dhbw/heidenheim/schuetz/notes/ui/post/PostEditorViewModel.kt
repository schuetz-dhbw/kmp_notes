package de.dhbw.heidenheim.schuetz.notes.ui.post

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.dhbw.heidenheim.schuetz.notes.data.post.PostRepository
import de.dhbw.heidenheim.schuetz.notes.data.toUserMessage
import de.dhbw.heidenheim.schuetz.notes.domain.Post
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PostEditorState(
    val title: String = "",
    val body: String = "",
    val isEditMode: Boolean = false,
    // true, während der Request läuft --> Button deaktivieren
    val isSending: Boolean = false,
    val error: String? = null,
    // Antwort des Servers nach POST/PUT (zum Anzeigen)
    val serverResponse: Post? = null,
) {
    val canSend: Boolean
        get() = title.isNotBlank() && !isSending
}
class PostEditorViewModel(
    // null --> neuer Post (POST), sonst bestehender Post (PUT)
    private val postId: Int?,
    private val repository: PostRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(PostEditorState(isEditMode = postId != null))
    val state: StateFlow<PostEditorState> = _state.asStateFlow()
    // userId des geladenen Posts; bei neuen Posts fest 1 (keine Anmeldung in der Demo)
    private var userId = 1
    init {
        // Beim Bearbeiten: Post einmal laden und ins Formular übernehmen
        if (postId != null) {
            viewModelScope.launch {
                repository.getPost(postId)
                    .onSuccess { post ->
                        userId = post.userId
                        _state.update { it.copy(title = post.title, body = post.body) }
                    }
                    .onFailure { error -> _state.update { it.copy(error = error.toUserMessage()) } }
            }
        }
    }
    fun onTitleChange(title: String) {
        _state.update { it.copy(title = title) }
    }
    fun onBodyChange(body: String) {
        _state.update { it.copy(body = body) }
    }
    fun onSend() {
        val current = _state.value
        if (!current.canSend) return
        viewModelScope.launch {
            _state.update { it.copy(isSending = true, error = null, serverResponse = null) }
            val result = if (postId == null) {
                // POST: neuen Post anlegen, ID vergibt der Server
                repository.createPost(title = current.title.trim(), body = current.body.trim())
            } else {
                // PUT: bestehenden Post komplett ersetzen
                repository.updatePost(
                    Post(id = postId, userId = userId, title = current.title.trim(), body = current.body.trim()),
                )
            }
            result
                .onSuccess { post -> _state.update { it.copy(isSending = false, serverResponse = post) } }
                .onFailure { error -> _state.update { it.copy(isSending = false, error = error.toUserMessage()) } }
        }
    }
}