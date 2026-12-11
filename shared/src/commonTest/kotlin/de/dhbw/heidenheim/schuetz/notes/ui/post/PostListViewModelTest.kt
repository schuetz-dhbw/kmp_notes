package de.dhbw.heidenheim.schuetz.notes.ui.post

import de.dhbw.heidenheim.schuetz.notes.data.post.PostRepository
import de.dhbw.heidenheim.schuetz.notes.domain.Post
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.io.IOException
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

// Fake statt echtem Server: liefert feste Antworten und merkt sich die Aufrufe
// Möglich, weil das ViewModel nur das Interface PostRepository kennt
private class FakePostRepository(
    var result: Result<List<Post>> = Result.success(emptyList()),
) : PostRepository {
    // userId jedes getPosts-Aufrufs, in Reihenfolge
    val requestedUserIds = mutableListOf<Int?>()

    // optional: Antwort zurückhalten, bis der Test sie freigibt
    var gate: CompletableDeferred<Unit>? = null

    override suspend fun getPosts(userId: Int?): Result<List<Post>> {
        requestedUserIds += userId
        gate?.await()
        return result
    }

    // Im PostListViewModel nicht verwendet
    override suspend fun getPost(id: Int): Result<Post> = error("nicht verwendet")
    override suspend fun deletePost(id: Int): Result<Unit> = error("nicht verwendet")
    override suspend fun createPost(title: String, body: String): Result<Post> = error("nicht verwendet")
    override suspend fun updatePost(post: Post): Result<Post> = error("nicht verwendet")
}

@OptIn(ExperimentalCoroutinesApi::class)
class PostListViewModelTest {

    private val posts = listOf(
        Post(id = 1, userId = 1, title = "Erster Post", body = "Text 1"),
        Post(id = 2, userId = 2, title = "Zweiter Post", body = "Text 2"),
    )

    // viewModelScope läuft auf Dispatchers.Main – im Test gibt es keinen UI-Thread
    // --> Main durch einen Test-Dispatcher ersetzen, den der Test selbst steuert
    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher())
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun loadingSucceeds_postsInState() = runTest {
        val repository = FakePostRepository(result = Result.success(posts))

        val viewModel = PostListViewModel(repository)
        // Coroutine aus init { loadPosts() } bis zum Ende laufen lassen
        advanceUntilIdle()

        val state = viewModel.state.value
        assertEquals(posts, state.posts)
        assertFalse(state.isLoading)
        assertNull(state.error)
    }

    @Test
    fun whileLoading_isLoadingTrue() = runTest {
        val repository = FakePostRepository(result = Result.success(posts))
        repository.gate = CompletableDeferred()

        val viewModel = PostListViewModel(repository)
        advanceUntilIdle()
        // Request hängt noch --> Ladeanzeige an
        assertTrue(viewModel.state.value.isLoading)

        repository.gate?.complete(Unit)
        advanceUntilIdle()
        assertFalse(viewModel.state.value.isLoading)
    }

    @Test
    fun loadingFails_errorInState() = runTest {
        val repository = FakePostRepository(result = Result.failure(IOException("offline")))

        val viewModel = PostListViewModel(repository)
        advanceUntilIdle()

        val state = viewModel.state.value
        // technische Exception --> Meldung aus toUserMessage()
        assertEquals("Keine Verbindung zum Server", state.error)
        assertFalse(state.isLoading)
        assertTrue(state.posts.isEmpty())
    }

    @Test
    fun retryAfterError_clearsError() = runTest {
        val repository = FakePostRepository(result = Result.failure(IOException("offline")))
        val viewModel = PostListViewModel(repository)
        advanceUntilIdle()

        // Verbindung wieder da, "Erneut versuchen"
        repository.result = Result.success(posts)
        viewModel.loadPosts()
        advanceUntilIdle()

        assertNull(viewModel.state.value.error)
        assertEquals(posts, viewModel.state.value.posts)
    }

    @Test
    fun selectUserTwice_resetsFilter() = runTest {
        val repository = FakePostRepository(result = Result.success(posts))
        val viewModel = PostListViewModel(repository)
        advanceUntilIdle()

        viewModel.onUserSelected(3)
        advanceUntilIdle()
        assertEquals(3, viewModel.state.value.selectedUserId)

        // gleicher User nochmal --> Filter aufheben
        viewModel.onUserSelected(3)
        advanceUntilIdle()
        assertNull(viewModel.state.value.selectedUserId)

        // der Server filtert: init (alle), User 3, wieder alle
        assertEquals(listOf(null, 3, null), repository.requestedUserIds)
    }
}
