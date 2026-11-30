package de.dhbw.heidenheim.schuetz.notes.domain

import kotlin.time.Instant

data class Note(
    val id: Int,
    val title: String,
    val content: String,
    // Instant: Zeitpunkt (UTC) unabhängig von Zeitzone und Format
    val createdAt: Instant,
    val isFavorite: Boolean = false,
)
