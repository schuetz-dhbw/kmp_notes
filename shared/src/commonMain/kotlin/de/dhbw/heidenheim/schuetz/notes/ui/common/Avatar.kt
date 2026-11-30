package de.dhbw.heidenheim.schuetz.notes.ui.common

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import coil3.compose.AsyncImage
import de.dhbw.heidenheim.schuetz.notes.ui.icons.person

// Rundes Profilbild aus dem Internet
@Composable
fun Avatar(
    url: String,
    size: Dp,
    modifier: Modifier = Modifier,
) {
    // Platzhalter, solange das Bild lädt oder falls es nicht geladen werden kann
    val placeholder = rememberVectorPainter(person)
    // AsyncImage: lädt das Bild im Hintergrund (Coil), cached es und zeigt es an
    AsyncImage(
        model = url,
        contentDescription = "Profilbild",
        placeholder = placeholder,
        error = placeholder,
        // Bild füllt den Kreis, Ränder werden abgeschnitten
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(CircleShape),
    )
}