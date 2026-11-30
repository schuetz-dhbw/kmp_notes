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

// Drei mögliche Zustände in einem State: lädt / Fehler / Daten (evtl. leer)
data class PostListState(
    val posts: List<Post> = emptyList(),
    val isLoading: Boolean = false,
    // null = kein Fehler
    val error: String? = null,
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
            repository.getPosts()
                .onSuccess { posts ->
                    _state.update { it.copy(posts = posts, isLoading = false) }
                }
                .onFailure { error ->
                    _state.update { it.copy(isLoading = false, error = error.toUserMessage()) }
                }
        }
    }
}