package de.dhbw.heidenheim.schuetz.notes.ui.common

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

// Eigenes Format, z. B. 01.12.2026, 09:30 (unabhängig von der Sprache des Geräts)
private val germanDateTime = LocalDateTime.Format {
    day()
    char('.')
    monthNumber()
    char('.')
    year()
    chars(", ")
    hour()
    char(':')
    minute()
}
// Instant (UTC) --> Ortszeit des Geräts --> Text
// Formatieren gehört zur Darstellung, deshalb im ui-Paket
fun Instant.toDisplayString(): String =
    toLocalDateTime(TimeZone.currentSystemDefault()).format(germanDateTime)