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

// Drei mögliche Zustände in einem State: lädt / Fehler / Daten (evtl. leer)
data class PostListState(
    val posts: List<Post> = emptyList(),
    val isLoading: Boolean = false,
    // null = kein Fehler
    val error: String? = null,
    // null = alle Posts, sonst Filter auf diesen User
    val selectedUserId: Int? = null,
    // jsonplaceholder hat die User 1–10 (echte App: Liste per GET /users laden)
    val userIds: List<Int> = (1..10).toList(),
)
class PostListViewModel(
    private val repository: PostRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(PostListState())
    val state: StateFlow<PostListState> = _state.asStateFlow()
    init {
        loadPosts()
    }

    // public: auch für "Erneut versuchen" im Fehlerfall
    fun loadPosts() {
        viewModelScope.launch {
            // vor dem Request: Ladeanzeige an, alten Fehler löschen
            _state.update { it.copy(isLoading = true, error = null) }
            // Result auswerten: genau einer der beiden Zweige läuft
            repository.getPosts(userId = _state.value.selectedUserId)
                .onSuccess { posts ->
                    _state.update { it.copy(posts = posts, isLoading = false) }
                }
                .onFailure { error ->
                    _state.update { it.copy(isLoading = false, error = error.toUserMessage()) }
                }
        }
    }
    // Klick auf einen Filter: auswählen bzw. erneut klicken = Filter aufheben
    // Danach neu laden – der Server filtert, nicht die App
    fun onUserSelected(userId: Int) {
        val newSelection = if (_state.value.selectedUserId == userId) null else userId
        _state.update { it.copy(selectedUserId = newSelection) }
        loadPosts()
    }
}