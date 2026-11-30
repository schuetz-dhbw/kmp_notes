package de.dhbw.heidenheim.schuetz.notes.data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.io.IOException

// Technische Exception --> verständliche Meldung für die Oberfläche
fun Throwable.toUserMessage(): String = when (this) {
    // 4xx: Fehler in der Anfrage, z. B. 404 = Adresse gibt es nicht
    is ClientRequestException -> "Anfrage fehlgeschlagen (Status ${response.status.value})"
    // 5xx: Problem auf dem Server
    is ServerResponseException -> "Serverfehler (Status ${response.status.value})"
    // keine Verbindung: kein Internet, Server nicht erreichbar, Timeout
    is IOException -> "Keine Verbindung zum Server"
    // alles andere, z. B. JSON passt nicht zur Klasse
    else -> "Unerwarteter Fehler: ${this::class.simpleName}"
}
