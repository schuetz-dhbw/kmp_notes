package de.dhbw.heidenheim.schuetz.notes.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

// Routen = Ziele für die Navigation; @Serializable, damit der Back Stack gespeichert werden kann
@kotlinx.serialization.Serializable
data object NoteListRoute : NavKey

// Route mit Parameter: nur die ID übergeben, nicht die ganze Notiz
@Serializable
data class NoteDetailRoute(val noteId: Int) : NavKey

@Serializable
data class NoteEditorRoute(val noteId: Int? = null) : NavKey

// Online-Bereich (API)
@Serializable
data object PostListRoute : NavKey

@Serializable
data class PostDetailRoute(val postId: Int) : NavKey

// null --> neuer Post
@Serializable
data class PostEditorRoute(val postId: Int? = null) : NavKey

// Liste aller Routen: Alle Routen registrieren ("Diese Routen gibt es")
// Neue Route --> neue subclass-Zeile
// Zum Speichern des Back Stacks auf allen Plattformen muss beim Wiederherstellen klar sein,
// welche Klasse ein Eintrag war (polymorphe Serialisierung)
val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(NoteListRoute::class, NoteListRoute.serializer())
            subclass(NoteDetailRoute::class, NoteDetailRoute.serializer())
            subclass(NoteEditorRoute::class, NoteEditorRoute.serializer())
            subclass(PostListRoute::class, PostListRoute.serializer())
            subclass(PostDetailRoute::class, PostDetailRoute.serializer())
            subclass(PostEditorRoute::class, PostEditorRoute.serializer())
        }
    }
}
