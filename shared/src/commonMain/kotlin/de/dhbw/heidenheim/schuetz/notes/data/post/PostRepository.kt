package de.dhbw.heidenheim.schuetz.notes.data.post

import de.dhbw.heidenheim.schuetz.notes.domain.Post

// Zweites Repository, unabhängig von den Notizen (eigener Datenbereich)
// Kein Flow: ein Server meldet Änderungen nicht von selbst --> jeweils einmal abfragen
// Result: Netzwerk kann immer scheitern --> Erfolg ODER Fehler, kein Absturz
interface PostRepository {
    // userId = null --> alle Posts, sonst nur die Posts dieses Users
    suspend fun getPosts(userId: Int? = null): Result<List<Post>>

    suspend fun getPost(id: Int): Result<Post>

    // Unit: kein Inhalt, nur "hat geklappt" oder Fehler
    suspend fun deletePost(id: Int): Result<Unit>

    // Rückgabe: der Post, wie der Server ihn gespeichert hat (mit neuer ID)
    suspend fun createPost(title: String, body: String): Result<Post>
    suspend fun updatePost(post: Post): Result<Post>
}