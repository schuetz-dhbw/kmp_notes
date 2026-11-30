package de.dhbw.heidenheim.schuetz.notes.data.settings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Einstellungen als Schlüssel-Wert-Paare in einer Datei (DataStore Preferences)
// Für einzelne Werte ist eine Datenbanktabelle zu viel
class DataStoreSettingsRepository(
    private val dataStore: DataStore<Preferences>,
) : SettingsRepository {
    // Schlüssel mit Typ: der Wert unter "sort_newest_first" ist immer ein Boolean
    private val sortNewestFirstKey = booleanPreferencesKey("sort_newest_first")
    private val darkModeKey = booleanPreferencesKey("dark_mode")

    override fun getSortNewestFirst(): Flow<Boolean> =
    // data: Flow mit allen gespeicherten Werten, feuert bei jeder Änderung
        // ?: true --> Standardwert, solange noch nichts gespeichert ist
        dataStore.data.map { preferences -> preferences[sortNewestFirstKey] ?: true }
    override suspend fun setSortNewestFirst(newestFirst: Boolean) {
        // edit: schreibt atomar in die Datei (im Hintergrund)
        dataStore.edit { preferences -> preferences[sortNewestFirstKey] = newestFirst }
    }

    // Ohne Standardwert: null bedeutet "System-Einstellung"
    override fun getDarkMode(): Flow<Boolean?> =
        dataStore.data.map { preferences -> preferences[darkModeKey] }
    override suspend fun setDarkMode(darkMode: Boolean) {
        dataStore.edit { preferences -> preferences[darkModeKey] = darkMode }
    }
}