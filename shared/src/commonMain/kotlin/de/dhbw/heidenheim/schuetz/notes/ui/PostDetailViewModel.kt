package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.dhbw.heidenheim.schuetz.notes.Post
import de.dhbw.heidenheim.schuetz.notes.data.PostRepository
import de.dhbw.heidenheim.schuetz.notes.data.toUserMessage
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
)
class PostDetailViewModel(
    // ID aus der Route PostDetailRoute
    private val postId: Int,
    private val repository: PostRepository,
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
    fun onDelete() {
        viewModelScope.launch {
            repository.deletePost(postId)
                .onSuccess { _state.update { it.copy(isDeleted = true) } }
                .onFailure { error -> _state.update { it.copy(error = error.toUserMessage()) } }
        }
    }
}