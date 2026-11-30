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
public val lightMode: ImageVector
    get() {
        if (_lightMode != null) {
            return _lightMode!!
        }
        _lightMode =
            ImageVector.Builder(
                name = "lightMode",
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
                        moveTo(12f, 15f)
                        quadToRelative(1.25f, 0f, 2.125f, -0.875f)
                        reflectiveQuadToRelative(0.875f, -2.125f)
                        quadToRelative(0f, -1.25f, -0.875f, -2.125f)
                        reflectiveQuadToRelative(-2.125f, -0.875f)
                        quadToRelative(-1.25f, 0f, -2.125f, 0.875f)
                        reflectiveQuadToRelative(-0.875f, 2.125f)
                        quadToRelative(0f, 1.25f, 0.875f, 2.125f)
                        reflectiveQuadToRelative(2.125f, 0.875f)
                        close()
                        moveToRelative(0f, 2f)
                        quadToRelative(-2.075f, 0f, -3.538f, -1.463f)
                        reflectiveQuadTo(7f, 12f)
                        quadToRelative(0f, -2.075f, 1.463f, -3.538f)
                        reflectiveQuadTo(12f, 7f)
                        quadToRelative(2.075f, 0f, 3.538f, 1.463f)
                        reflectiveQuadTo(17f, 12f)
                        quadToRelative(0f, 2.075f, -1.463f, 3.538f)
                        reflectiveQuadTo(12f, 17f)
                        close()
                        moveTo(5f, 13f)
                        horizontalLineTo(1f)
                        verticalLineToRelative(-2f)
                        horizontalLineToRelative(4f)
                        verticalLineToRelative(2f)
                        close()
                        moveToRelative(18f, 0f)
                        horizontalLineTo(19f)
                        verticalLineToRelative(-2f)
                        horizontalLineToRelative(4f)
                        verticalLineToRelative(2f)
                        close()
                        moveTo(11f, 5f)
                        verticalLineToRelative(-4f)
                        horizontalLineToRelative(2f)
                        verticalLineToRelative(4f)
                        horizontalLineToRelative(-2f)
                        close()
                        moveToRelative(0f, 18f)
                        verticalLineToRelative(-4f)
                        horizontalLineToRelative(2f)
                        verticalLineToRelative(4f)
                        horizontalLineToRelative(-2f)
                        close()
                        moveTo(6.4f, 7.75f)
                        lineToRelative(-2.525f, -2.425f)
                        lineToRelative(1.425f, -1.475f)
                        lineToRelative(2.4f, 2.5f)
                        lineToRelative(-1.3f, 1.4f)
                        close()
                        moveToRelative(12.3f, 12.4f)
                        lineToRelative(-2.425f, -2.525f)
                        lineToRelative(1.325f, -1.375f)
                        lineToRelative(2.525f, 2.425f)
                        lineToRelative(-1.425f, 1.475f)
                        close()
                        moveToRelative(-2.45f, -13.75f)
                        lineToRelative(2.425f, -2.525f)
                        lineToRelative(1.475f, 1.425f)
                        lineToRelative(-2.5f, 2.4f)
                        lineToRelative(-1.4f, -1.3f)
                        close()
                        moveTo(3.85f, 18.7f)
                        lineToRelative(2.525f, -2.425f)
                        lineToRelative(1.375f, 1.325f)
                        lineToRelative(-2.425f, 2.525f)
                        lineToRelative(-1.475f, -1.425f)
                        close()
                        moveToRelative(8.15f, -6.7f)
                        close()
                    }
                }
                .build()
        return _lightMode!!
    }

private var _lightMode: ImageVector? = null
