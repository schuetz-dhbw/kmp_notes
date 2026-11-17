package de.dhbw.heidenheim.schuetz.notes.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json.Default.serializersModule
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

// Routen = Ziele für die Navigation; @Serializable, damit der Back Stack gespeichert werden kann
@kotlinx.serialization.Serializable
data object NoteListRoute : NavKey

@Serializable
data object NoteEditorRoute : NavKey

// Liste aller Routen: Alle Routen registrieren ("Diese Routen gibt es")
// Neue Route --> neue subclass-Zeile
// Zum Speichern des Back Stacks auf allen Plattformen muss beim Wiederherstellen klar sein,
// welche Klasse ein Eintrag war (polymorphe Serialisierung)
val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(NoteListRoute::class, NoteListRoute.serializer())
            subclass(NoteEditorRoute::class, NoteEditorRoute.serializer())
        }
    }
}
