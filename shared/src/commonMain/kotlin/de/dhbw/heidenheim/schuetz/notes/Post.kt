package de.dhbw.heidenheim.schuetz.notes

import kotlinx.serialization.Serializable

// Modell für die API: Feldnamen = Schlüssel im JSON
// {"userId": 1, "id": 1, "title": "...", "body": "..."}
// @Serializable: kotlinx.serialization erzeugt den Code zum Umwandeln (wie bei den Routen)
@Serializable
data class Post(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String,
)