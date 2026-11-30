package de.dhbw.heidenheim.schuetz.notes.data

import co.touchlab.kermit.Logger
import de.dhbw.heidenheim.schuetz.notes.Post
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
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