package de.dhbw.heidenheim.schuetz.notes.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val darkMode: ImageVector
    get() {
        if (_darkMode != null) {
            return _darkMode!!
        }
        _darkMode =
            ImageVector.Builder(
                name = "darkMode",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(12f, 21f)
                        quadToRelative(-3.75f, 0f, -6.375f, -2.625f)
                        reflectiveQuadTo(3f, 12f)
                        quadToRelative(0f, -3.75f, 2.625f, -6.375f)
                        reflectiveQuadToRelative(6.375f, -2.625f)
                        quadToRelative(0.35f, 0f, 0.688f, 0.025f)
                        reflectiveQuadToRelative(0.663f, 0.075f)
                        quadToRelative(-1.025f, 0.725f, -1.638f, 1.888f)
                        reflectiveQuadTo(11.1f, 7.5f)
                        quadToRelative(0f, 2.25f, 1.575f, 3.825f)
                        reflectiveQuadToRelative(3.825f, 1.575f)
                        quadToRelative(1.375f, 0f, 2.525f, -0.613f)
                        reflectiveQuadToRelative(1.875f, -1.638f)
                        quadToRelative(0.05f, 0.325f, 0.075f, 0.663f)
                        reflectiveQuadToRelative(0.025f, 0.688f)
                        quadToRelative(0f, 3.75f, -2.625f, 6.375f)
                        reflectiveQuadTo(12f, 21f)
                        close()
                        moveToRelative(0f, -2f)
                        quadToRelative(2.2f, 0f, 3.95f, -1.213f)
                        reflectiveQuadTo(18.5f, 14.625f)
                        quadToRelative(-0.5f, 0.125f, -1f, 0.2f)
                        reflectiveQuadToRelative(-1f, 0.075f)
                        quadToRelative(-3.075f, 0f, -5.238f, -2.163f)
                        reflectiveQuadTo(9.1f, 7.5f)
                        quadToRelative(0f, -0.5f, 0.075f, -1f)
                        reflectiveQuadToRelative(0.2f, -1f)
                        quadToRelative(-1.95f, 0.8f, -3.163f, 2.55f)
                        reflectiveQuadTo(5f, 12f)
                        quadToRelative(0f, 2.9f, 2.05f, 4.95f)
                        reflectiveQuadToRelative(4.95f, 2.05f)
                        close()
                        moveToRelative(-0.25f, -6.75f)
                        close()
                    }
                }
                .build()
        return _darkMode!!
    }

private var _darkMode: ImageVector? = null
