package de.dhbw.heidenheim.schuetz.notes.data

import de.dhbw.heidenheim.schuetz.notes.Post

// Zweites Repository, unabhängig von den Notizen (eigener Datenbereich)
// Kein Flow: ein Server meldet Änderungen nicht von selbst --> jeweils einmal abfragen
// Result: Netzwerk kann immer scheitern --> Erfolg ODER Fehler, kein Absturz
interface PostRepository {
    // userId = null --> alle Posts, sonst nur die Posts dieses Users
    suspend fun getPosts(userId: Int? = null): Result<List<Post>>

    suspend fun getPost(id: Int): Result<Post>

    // Unit: kein Inhalt, nur "hat geklappt" oder Fehler
    suspend fun deletePost(id: Int): Result<Unit>
}