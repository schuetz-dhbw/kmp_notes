package de.dhbw.heidenheim.schuetz.notes

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import de.dhbw.heidenheim.schuetz.notes.navigation.NoteDetailRoute
import de.dhbw.heidenheim.schuetz.notes.navigation.NoteEditorRoute
import de.dhbw.heidenheim.schuetz.notes.navigation.NoteListRoute
import de.dhbw.heidenheim.schuetz.notes.navigation.navConfig
import de.dhbw.heidenheim.schuetz.notes.ui.NoteDetailScreen
import de.dhbw.heidenheim.schuetz.notes.ui.NoteEditorScreen
import de.dhbw.heidenheim.schuetz.notes.ui.NoteListScreen
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
@Preview
fun App() {
    AppTheme {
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
            },
        )
    }
}
