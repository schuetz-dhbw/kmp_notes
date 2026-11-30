package de.dhbw.heidenheim.schuetz.notes.data.settings

import kotlinx.coroutines.flow.Flow

// Einstellungen der App: gleiches Prinzip wie beim NoteRepository
// Lesen als Flow, Schreiben als suspend
interface SettingsRepository {
    fun getSortNewestFirst(): Flow<Boolean>
    suspend fun setSortNewestFirst(newestFirst: Boolean)

    // null = noch nichts gespeichert (dann gilt die System-Einstellung)
    fun getDarkMode(): Flow<Boolean?>
    suspend fun setDarkMode(darkMode: Boolean)
}