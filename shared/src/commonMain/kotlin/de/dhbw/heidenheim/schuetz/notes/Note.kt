package de.dhbw.heidenheim.schuetz.notes

data class Note(
    val id: Int,
    val title: String,
    val content: String,
    val isFavorite: Boolean = false,
)
