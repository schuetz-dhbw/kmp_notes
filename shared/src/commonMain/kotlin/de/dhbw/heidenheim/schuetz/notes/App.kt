package de.dhbw.heidenheim.schuetz.notes

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import de.dhbw.heidenheim.schuetz.notes.navigation.NoteDetailRoute
import de.dhbw.heidenheim.schuetz.notes.navigation.NoteEditorRoute
import de.dhbw.heidenheim.schuetz.notes.navigation.NoteListRoute
import de.dhbw.heidenheim.schuetz.notes.navigation.PostDetailRoute
import de.dhbw.heidenheim.schuetz.notes.navigation.PostEditorRoute
import de.dhbw.heidenheim.schuetz.notes.navigation.PostListRoute
import de.dhbw.heidenheim.schuetz.notes.navigation.navConfig
import de.dhbw.heidenheim.schuetz.notes.ui.note.NoteDetailScreen
import de.dhbw.heidenheim.schuetz.notes.ui.note.NoteEditorScreen
import de.dhbw.heidenheim.schuetz.notes.ui.note.NoteListScreen
import de.dhbw.heidenheim.schuetz.notes.ui.post.PostDetailScreen
import de.dhbw.heidenheim.schuetz.notes.ui.post.PostEditorScreen
import de.dhbw.heidenheim.schuetz.notes.ui.post.PostListScreen
import de.dhbw.heidenheim.schuetz.notes.ui.theme.ThemeViewModel
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
@Preview
fun App() {
    // ViewModel für die ganze App (außerhalb von NavDisplay, also nicht pro Screen)
    val themeViewModel: ThemeViewModel = koinViewModel()
    val darkModeSetting by themeViewModel.darkMode.collectAsStateWithLifecycle()
    // Gespeicherte Einstellung, sonst System-Einstellung
    val isDarkMode = darkModeSetting ?: isSystemInDarkTheme()

    AppTheme(darkTheme = isDarkMode) {

        // Back Stack = Liste von Routen mit Startroute; letzter Eintrag wird angezeigt
        // rememberNavBackStack speichert Back Stack
        val backStack = rememberNavBackStack(navConfig, NoteListRoute)

        NavDisplay(
            backStack = backStack,
            // Was passiert bei System-Zurück (Android)? Obersten Eintrag entfernen
            onBack = { backStack.removeLastOrNull() },
            entryDecorators = listOf(
                // pro Eintrag bleibt rememberSaveable erhalten
                rememberSaveableStateHolderNavEntryDecorator(),
                // Eigenes ViewModel pro Eintrag; wird beim Entfernen aus dem Back Stack aufgeräumt
                rememberViewModelStoreNavEntryDecorator(),
            ),
            // Zuordnung Route --> Screen ("Tabelle")
            entryProvider = entryProvider {
                entry<NoteListRoute> {
                    NoteListScreen(
                        // Koin erzeugt das ViewModel samt Repository
                        viewModel = koinViewModel(),
                        onAddClick = { backStack.add(NoteEditorRoute()) },
                        onNoteClick = { id -> backStack.add(NoteDetailRoute(id)) },
                        isDarkMode = isDarkMode,
                        // umschalten = Gegenteil der aktuellen Anzeige speichern
                        onToggleDarkMode = { themeViewModel.setDarkMode(!isDarkMode) },
                        onOnlineClick = { backStack.add(PostListRoute) },
                    )
                }
                // route = die konkrete Route mit ihren Parametern
                entry<NoteDetailRoute> { route ->
                    NoteDetailScreen(
                        // Parameter aus der Route an Koin übergeben
                        viewModel = koinViewModel { parametersOf(route.noteId) },
                        onBack = { backStack.removeLastOrNull() },
                        onEdit = { id -> backStack.add(NoteEditorRoute(id)) },
                    )
                }
                entry<NoteEditorRoute> { route ->
                    NoteEditorScreen(
                        viewModel = koinViewModel { parametersOf(route.noteId) },
                        onBack = { backStack.removeLastOrNull() },
                    )
                }
                entry<PostListRoute> {
                    PostListScreen(
                        viewModel = koinViewModel(),
                        onBack = { backStack.removeLastOrNull() },
                        onPostClick = { id -> backStack.add(PostDetailRoute(id)) },
                        onAddClick = { backStack.add(PostEditorRoute()) },
                    )
                }
                entry<PostDetailRoute> { route ->
                    PostDetailScreen(
                        viewModel = koinViewModel { parametersOf(route.postId) },
                        onBack = { backStack.removeLastOrNull() },
                        onEdit = { id -> backStack.add(PostEditorRoute(id)) },
                    )
                }
                entry<PostEditorRoute> { route ->
                    PostEditorScreen(
                        viewModel = koinViewModel { parametersOf(route.postId) },
                        onBack = { backStack.removeLastOrNull() },
                    )
                }
            },
        )
    }
}