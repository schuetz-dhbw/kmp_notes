package de.dhbw.heidenheim.schuetz.notes

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import de.dhbw.heidenheim.schuetz.notes.di.initKoin

fun main() {
    // Koin vor dem ersten Fenster starten
    initKoin()

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Notes",
        ) {
            App()
        }
    }
}