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
public val refresh: ImageVector
    get() {
        if (_refresh != null) {
            return _refresh!!
        }
        _refresh =
            ImageVector.Builder(
                name = "refresh",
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
                        moveTo(12f, 20f)
                        quadToRelative(-3.35f, 0f, -5.675f, -2.325f)
                        reflectiveQuadToRelative(-2.325f, -5.675f)
                        quadToRelative(0f, -3.35f, 2.325f, -5.675f)
                        reflectiveQuadToRelative(5.675f, -2.325f)
                        quadToRelative(1.725f, 0f, 3.3f, 0.713f)
                        reflectiveQuadTo(18f, 6.75f)
                        verticalLineToRelative(-2.75f)
                        horizontalLineToRelative(2f)
                        verticalLineToRelative(7f)
                        horizontalLineTo(13f)
                        verticalLineToRelative(-2f)
                        horizontalLineToRelative(4.2f)
                        quadToRelative(-0.8f, -1.4f, -2.188f, -2.2f)
                        reflectiveQuadTo(12f, 6f)
                        quadToRelative(-2.5f, 0f, -4.25f, 1.75f)
                        reflectiveQuadToRelative(-1.75f, 4.25f)
                        quadToRelative(0f, 2.5f, 1.75f, 4.25f)
                        reflectiveQuadToRelative(4.25f, 1.75f)
                        quadToRelative(1.925f, 0f, 3.475f, -1.1f)
                        reflectiveQuadToRelative(2.175f, -2.9f)
                        horizontalLineToRelative(2.1f)
                        quadToRelative(-0.7f, 2.65f, -2.85f, 4.325f)
                        reflectiveQuadToRelative(-4.9f, 1.675f)
                        close()
                    }
                }
                .build()
        return _refresh!!
    }

private var _refresh: ImageVector? = null
