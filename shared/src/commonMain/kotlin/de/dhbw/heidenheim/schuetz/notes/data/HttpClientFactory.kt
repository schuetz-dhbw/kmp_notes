package de.dhbw.heidenheim.schuetz.notes.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import co.touchlab.kermit.Logger as KermitLogger

// Fake-REST-API zum Ausprobieren (Posts, Users, …)
const val BASE_URL = "https://jsonplaceholder.typicode.com/"

// Kermit-Logger mit eigenem Tag --> in Logcat/Konsole nach "HTTP" filtern
private val httpLog = KermitLogger.withTag("HTTP")
// HttpClient() ohne Engine: Ktor nimmt die Engine, die als Dependency vorhanden ist
// (hier OkHttp in androidMain und jvmMain) --> kein expect/actual nötig

fun createHttpClient(): HttpClient = HttpClient {
    // Statuscodes 4xx/5xx als Exception behandeln
    // (Standard: auch 404 gilt als "Antwort erhalten" und body() scheitert erst beim JSON)
    expectSuccess = true

    // Plugin: JSON <--> Kotlin-Objekte mit kotlinx.serialization (wie bei den Routen)
    install(ContentNegotiation) {
        json(
            Json {
                // Felder in der Antwort, die unsere Klasse nicht hat, ignorieren
                ignoreUnknownKeys = true
            },
        )
    }
    // Plugin: jeden Request und jede Antwort protokollieren (für die Fehlersuche)
    install(Logging) {
        // Ausgabe über Kermit statt println
        logger = object : Logger {
            override fun log(message: String) {
                httpLog.d(message)
            }
        }
        // INFO: Methode, URL, Statuscode; für mehr Details: HEADERS, BODY oder ALL
        level = LogLevel.INFO
    }
    // Basis-URL für alle Requests --> später reicht client.get("posts")
    defaultRequest {
        url(BASE_URL)
    }
}