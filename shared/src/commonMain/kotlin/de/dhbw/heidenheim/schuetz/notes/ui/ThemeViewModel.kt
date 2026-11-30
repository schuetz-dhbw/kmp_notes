package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.dhbw.heidenheim.schuetz.notes.data.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Eigenes ViewModel für das Theme: gilt für die ganze App, nicht nur für einen Screen
// --> wird in App.kt außerhalb von NavDisplay erzeugt
class ThemeViewModel(
    private val settings: SettingsRepository,
) : ViewModel() {

    // null = nichts gespeichert --> System-Einstellung verwenden
    private val _darkMode = MutableStateFlow<Boolean?>(null)
    val darkMode: StateFlow<Boolean?> = _darkMode.asStateFlow()

    init {
        viewModelScope.launch {
            settings.getDarkMode().collect { darkMode ->
                _darkMode.update { darkMode }
            }
        }
    }

    fun setDarkMode(darkMode: Boolean) {
        viewModelScope.launch {
            settings.setDarkMode(darkMode)
        }
    }
}