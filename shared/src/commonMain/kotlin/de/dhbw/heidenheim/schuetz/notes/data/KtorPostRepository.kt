package de.dhbw.heidenheim.schuetz.notes.data

import co.touchlab.kermit.Logger
import de.dhbw.heidenheim.schuetz.notes.Post
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlin.coroutines.cancellation.CancellationException

// Implementierung mit Ktor; den HttpClient bekommt sie von Koin
class KtorPostRepository(
    private val client: HttpClient,
) : PostRepository {
    override suspend fun getPosts(): Result<List<Post>> = safeCall {
        // GET https://jsonplaceholder.typicode.com/posts (Basis-URL aus defaultRequest)
        // body<…>(): JSON-Antwort --> List<Post>
        client.get("posts").body<List<Post>>()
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