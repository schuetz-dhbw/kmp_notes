package de.dhbw.heidenheim.schuetz.notes.di

import de.dhbw.heidenheim.schuetz.notes.data.settings.DataStoreSettingsRepository
import de.dhbw.heidenheim.schuetz.notes.data.post.KtorPostRepository
import de.dhbw.heidenheim.schuetz.notes.data.note.NoteRepository
import de.dhbw.heidenheim.schuetz.notes.data.post.PostRepository
import de.dhbw.heidenheim.schuetz.notes.data.settings.SettingsRepository
import de.dhbw.heidenheim.schuetz.notes.data.note.SqlDelightNoteRepository
import de.dhbw.heidenheim.schuetz.notes.data.createHttpClient
import de.dhbw.heidenheim.schuetz.notes.db.NotesDatabase
import de.dhbw.heidenheim.schuetz.notes.ui.note.NoteDetailViewModel
import de.dhbw.heidenheim.schuetz.notes.ui.note.NoteEditorViewModel
import de.dhbw.heidenheim.schuetz.notes.ui.note.NoteListViewModel
import de.dhbw.heidenheim.schuetz.notes.ui.post.PostDetailViewModel
import de.dhbw.heidenheim.schuetz.notes.ui.post.PostEditorViewModel
import de.dhbw.heidenheim.schuetz.notes.ui.post.PostListViewModel
import de.dhbw.heidenheim.schuetz.notes.ui.theme.ThemeViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

// Koin-Modul = "Bauplan": wie wird welches Objekt erzeugt?
val appModule = module {
    // Datenbank aus dem Treiber der jeweiligen Plattform (get() --> platformModule)
    single { NotesDatabase(get()) }
    // Typ ist das Interface --> nur diese Zeile ändert sich beim Austausch
    // (vorher: InMemoryNoteRepository(); bleibt als Fake für Tests/Previews im Projekt)
    single<NoteRepository> { SqlDelightNoteRepository(get()) }

    // Einstellungen; der DataStore kommt aus dem platformModule
    single<SettingsRepository> { DataStoreSettingsRepository(get()) }

    // Ein HttpClient für die ganze App (teuer in der Erzeugung, hält Verbindungen offen)
    single { createHttpClient() }

    // API-Repository; get() --> der HttpClient von oben
    single<PostRepository> { KtorPostRepository(get()) }

    // viewModel: neue Instanz pro Screen, Lebensdauer wie ein ViewModel
    // get() holt eine passende Abhängigkeit aus Koin (hier: das Repository)
    // zwei Abhängigkeiten: NoteRepository und SettingsRepository (Koin erkennt sie am Typ)
    viewModel { NoteListViewModel(get(), get()) }
    viewModel { ThemeViewModel(get()) }

    // params: Werte aus koinViewModel { parametersOf(...) }, hier die ID aus der Route
    viewModel { params -> NoteDetailViewModel(noteId = params.get(), repository = get()) }
    viewModel { params -> NoteEditorViewModel(noteId = params.getOrNull(), repository = get()) }

    // Online-Bereich (API)
    viewModel { PostListViewModel(get()) }
    viewModel { params ->
        PostDetailViewModel(postId = params.get(), repository = get(), noteRepository = get())
    }
    viewModel { params -> PostEditorViewModel(postId = params.getOrNull(), repository = get()) }
}

// Einmal beim App-Start aufrufen (Android: Application, Desktop: main)
// config: optionale Einstellungen der Plattform, z. B. androidContext() auf Android
// (Lambda mit Empfänger wie startKoin { ... } selbst; Standard: leer)
fun initKoin(config: KoinAppDeclaration = {}) {
    startKoin {
        config()
        // gemeinsames Modul + Modul der jeweiligen Plattform
        modules(appModule, platformModule)
    }
}