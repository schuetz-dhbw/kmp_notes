package de.dhbw.heidenheim.schuetz.notes.data.post

import co.touchlab.kermit.Logger
import de.dhbw.heidenheim.schuetz.notes.domain.Post
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlin.coroutines.cancellation.CancellationException

// Implementierung mit Ktor; den HttpClient bekommt sie von Koin
class KtorPostRepository(
    private val client: HttpClient,
) : PostRepository {
    override suspend fun getPosts(userId: Int?): Result<List<Post>> = safeCall {
        // GET https://jsonplaceholder.typicode.com/posts (Basis-URL aus defaultRequest)
        // body<…>(): JSON-Antwort --> List<Post>
        client.get("posts") {
            // Query-Parameter: hängt ?userId=3 an die URL (nur wenn gefiltert wird)
            if (userId != null) {
                parameter("userId", userId)
            }
        }.body<List<Post>>()
    }

    override suspend fun getPost(id: Int): Result<Post> = safeCall {
        // GET /posts/1 --> ein einzelnes Objekt
        client.get("posts/$id").body<Post>()
    }

    // <Unit>: Antwort wird nicht gebraucht, nur Erfolg/Fehler
    override suspend fun deletePost(id: Int): Result<Unit> = safeCall<Unit> {
        // DELETE /posts/1; jsonplaceholder antwortet mit 200, löscht aber nicht wirklich
        client.delete("posts/$id")
    }
    override suspend fun createPost(title: String, body: String): Result<Post> = safeCall {
        // POST /posts mit JSON im Body; id = 0, die echte ID vergibt der Server
        // (jsonplaceholder antwortet immer mit id = 101)
        client.post("posts") {
            contentType(ContentType.Application.Json)
            setBody(Post(id = 0, userId = 1, title = title, body = body))
        }.body<Post>()
    }
    override suspend fun updatePost(post: Post): Result<Post> = safeCall {
        // PUT /posts/1: ersetzt den ganzen Post
        client.put("posts/${post.id}") {
            contentType(ContentType.Application.Json)
            setBody(post)
        }.body<Post>()
    }
}

private val log = Logger.withTag("PostRepository")

// Führt einen Request aus und verpackt das Ergebnis in ein Result
// Ausnahme: CancellationException weiterwerfen – ein abgebrochener Request
// (z. B. Screen verlassen) ist kein Fehler, sondern gewollt
private suspend fun <T> safeCall(block: suspend () -> T): Result<T> =
    try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        // technische Details ins Log, die Oberfläche bekommt nur das Result
        log.e("Request fehlgeschlagen", e)
        Result.failure(e)
    }