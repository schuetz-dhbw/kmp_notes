package de.dhbw.heidenheim.schuetz.notes.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import de.dhbw.heidenheim.schuetz.notes.ui.icons.delete
import de.dhbw.heidenheim.schuetz.notes.ui.icons.save
import de.dhbw.heidenheim.schuetz.notes.ui.theme.AppTheme

@Composable
fun NoteEditorScreen() {

    // State: Änderung löst Recomposition aus --> remember hält Wert über Recompositions hinweg
    var title by remember { mutableStateOf("")}
    var content by remember { mutableStateOf("")}
    var lastSavedAs by remember { mutableStateOf("")}

    // Scaffold: Grundgerüst für den Screen --> bringt Abstände zu Statusbar / Navigationsleiste mit
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "Neue Notiz",
                style = MaterialTheme.typography.headlineMedium,
            )
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Titel") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("Inhalt") },
                minLines = 5,
                modifier = Modifier.fillMaxWidth(),
            )
            // Zeichenzähler --> Neuberechnung bei Zeichenänderung in content
            Text(
                text = "${content.length} Zeichen",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.align(Alignment.End),
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.align(Alignment.End),
            ) {
                OutlinedButton(onClick = {
                    title = ""
                    content = ""
                    Logger.d("Felder geleert")
                }) {
                    Icon(
                        imageVector = delete,
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.IconSize)
                    )
                    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                    Text("Löschen")
                }
                Button(onClick = {
                    lastSavedAs = title
                    Logger.d("Speichern geklickt: $title")
                }) {
                    Icon(
                        imageVector = save,
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.IconSize)
                    )
                    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                    Text("Speichern")
                }
            }
            // Rückmeldung beim Speichern
            if (lastSavedAs.isNotEmpty()) {
                Text("Zuletzt gespeichert als: $lastSavedAs")
            }
        }
    }
}

// Vorschau in Android Studio (Split- oder Design-Ansicht) – Light und Dark nebeneinander
@Preview
@Composable
private fun NoteEditorScreenPreview() {
    AppTheme(darkTheme = false) {
        NoteEditorScreen()
    }
}

@Preview
@Composable
private fun NoteEditorScreenDarkPreview() {
    AppTheme(darkTheme = true) {
        NoteEditorScreen()
    }
}