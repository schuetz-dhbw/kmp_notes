package de.dhbw.heidenheim.schuetz.notes.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import notes.shared.generated.resources.Res
import notes.shared.generated.resources.abril_fatface_regular
import notes.shared.generated.resources.abyssinica_sil_regular
import org.jetbrains.compose.resources.Font

// KMP: Schriften als .ttf in composeResources/font statt GoogleFont (Android-only).
// Font(Res.font…) ist @Composable → Typography in einer Composable-Funktion erzeugen.
@Composable
fun appTypography(): Typography {
    val bodyFontFamily = FontFamily(Font(Res.font.abyssinica_sil_regular))
    val displayFontFamily = FontFamily(Font(Res.font.abril_fatface_regular))

    // Default Material 3 typography values
    val baseline = Typography()

    return Typography(
        displayLarge = baseline.displayLarge.copy(fontFamily = displayFontFamily),
        displayMedium = baseline.displayMedium.copy(fontFamily = displayFontFamily),
        displaySmall = baseline.displaySmall.copy(fontFamily = displayFontFamily),
        headlineLarge = baseline.headlineLarge.copy(fontFamily = displayFontFamily),
        headlineMedium = baseline.headlineMedium.copy(fontFamily = displayFontFamily),
        headlineSmall = baseline.headlineSmall.copy(fontFamily = displayFontFamily),
        titleLarge = baseline.titleLarge.copy(fontFamily = displayFontFamily),
        titleMedium = baseline.titleMedium.copy(fontFamily = displayFontFamily),
        titleSmall = baseline.titleSmall.copy(fontFamily = displayFontFamily),
        bodyLarge = baseline.bodyLarge.copy(fontFamily = bodyFontFamily),
        bodyMedium = baseline.bodyMedium.copy(fontFamily = bodyFontFamily),
        bodySmall = baseline.bodySmall.copy(fontFamily = bodyFontFamily),
        labelLarge = baseline.labelLarge.copy(fontFamily = bodyFontFamily),
        labelMedium = baseline.labelMedium.copy(fontFamily = bodyFontFamily),
        labelSmall = baseline.labelSmall.copy(fontFamily = bodyFontFamily),
    )
}
