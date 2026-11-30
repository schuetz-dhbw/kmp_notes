package de.dhbw.heidenheim.schuetz.notes.data

import de.dhbw.heidenheim.schuetz.notes.Post

// Zweites Repository, unabhängig von den Notizen (eigener Datenbereich)
// Kein Flow: ein Server meldet Änderungen nicht von selbst --> jeweils einmal abfragen
// Result: Netzwerk kann immer scheitern --> Erfolg ODER Fehler, kein Absturz
interface PostRepository {
    suspend fun getPosts(): Result<List<Post>>
}