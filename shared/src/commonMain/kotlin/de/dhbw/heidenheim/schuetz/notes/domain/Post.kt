package de.dhbw.heidenheim.schuetz.notes.domain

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
) {
    // jsonplaceholder liefert keine Bilder --> URL aus der userId bauen
    // randomuser.me hat feste Porträts 0–99 --> gleiche userId = immer gleiches Bild
    // Nur ein Getter, kein Feld --> wird nicht (de)serialisiert
    val avatarUrl: String
    get() {
        val folder = if (userId % 2 == 0) "women" else "men"
        return "https://randomuser.me/api/portraits/$folder/$userId.jpg"
    }
}