package de.dhbw.heidenheim.schuetz.notes.di

import de.dhbw.heidenheim.schuetz.notes.data.InMemoryNoteRepository
import de.dhbw.heidenheim.schuetz.notes.data.NoteRepository
import de.dhbw.heidenheim.schuetz.notes.ui.NoteDetailViewModel
import de.dhbw.heidenheim.schuetz.notes.ui.NoteEditorViewModel
import de.dhbw.heidenheim.schuetz.notes.ui.NoteListViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

// Koin-Modul = "Bauplan": wie wird welches Objekt erzeugt?
val appModule = module {
    // single: genau eine Instanz für die ganze App
    // Typ ist das Interface --> Implementierung austauschbar (später: z.B. SQLDelight)
    single<NoteRepository> { InMemoryNoteRepository() }

    // viewModel: neue Instanz pro Screen, Lebensdauer wie ein ViewModel
    // get() holt eine passende Abhängigkeit aus Koin (hier: das Repository)
    viewModel { NoteListViewModel(get()) }

    // params: Werte aus koinViewModel { parametersOf(...) }, hier die ID aus der Route
    viewModel { params -> NoteDetailViewModel(noteId = params.get(), repository = get()) }
    viewModel { params -> NoteEditorViewModel(noteId = params.getOrNull(), repository = get()) }
}

// Einmal beim App-Start aufrufen (Android: Application, Desktop: main)
fun initKoin() {
    startKoin {
        modules(appModule)
    }
}