package de.dhbw.heidenheim.schuetz.notes.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath

// Dateiname muss auf .preferences_pb enden
const val DATASTORE_FILE_NAME = "settings.preferences_pb"
// Gemeinsamer Code: erzeugt den DataStore für einen Dateipfad
// Den Pfad liefert jede Plattform selbst (platformModule)
// Wichtig: pro Datei nur EINE Instanz --> in Koin als single
fun createDataStore(path: String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        produceFile = { path.toPath() },
    )