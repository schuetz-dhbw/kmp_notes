package de.dhbw.heidenheim.schuetz.notes.data

import kotlinx.coroutines.flow.Flow

// Einstellungen der App: gleiches Prinzip wie beim NoteRepository
// Lesen als Flow, Schreiben als suspend
interface SettingsRepository {
    fun getSortNewestFirst(): Flow<Boolean>
    suspend fun setSortNewestFirst(newestFirst: Boolean)
}