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
public val cloud: ImageVector
    get() {
        if (_cloud != null) {
            return _cloud!!
        }
        _cloud =
            ImageVector.Builder(
                name = "cloud",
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
                        moveTo(6.5f, 20f)
                        quadToRelative(-2.275f, 0f, -3.888f, -1.575f)
                        reflectiveQuadTo(1f, 14.575f)
                        quadToRelative(0f, -1.95f, 1.175f, -3.475f)
                        reflectiveQuadToRelative(3.075f, -1.95f)
                        quadToRelative(0.625f, -2.3f, 2.5f, -3.725f)
                        reflectiveQuadToRelative(4.25f, -1.425f)
                        quadToRelative(2.925f, 0f, 4.963f, 2.038f)
                        reflectiveQuadTo(19f, 11f)
                        quadToRelative(1.725f, 0.2f, 2.863f, 1.488f)
                        reflectiveQuadTo(23f, 15.5f)
                        quadToRelative(0f, 1.875f, -1.312f, 3.188f)
                        reflectiveQuadTo(18.5f, 20f)
                        horizontalLineTo(6.5f)
                        close()
                        moveToRelative(0f, -2f)
                        horizontalLineToRelative(12f)
                        quadToRelative(1.05f, 0f, 1.775f, -0.725f)
                        reflectiveQuadToRelative(0.725f, -1.775f)
                        quadToRelative(0f, -1.05f, -0.725f, -1.775f)
                        reflectiveQuadToRelative(-1.775f, -0.725f)
                        horizontalLineToRelative(-1.5f)
                        verticalLineToRelative(-2f)
                        quadToRelative(0f, -2.075f, -1.463f, -3.538f)
                        reflectiveQuadTo(12f, 6f)
                        quadToRelative(-2.075f, 0f, -3.538f, 1.463f)
                        reflectiveQuadTo(7f, 11f)
                        horizontalLineToRelative(-0.5f)
                        quadToRelative(-1.45f, 0f, -2.475f, 1.025f)
                        reflectiveQuadToRelative(-1.025f, 2.475f)
                        quadToRelative(0f, 1.45f, 1.025f, 2.475f)
                        reflectiveQuadToRelative(2.475f, 1.025f)
                        close()
                        moveToRelative(5.5f, -6f)
                        close()
                    }
                }
                .build()
        return _cloud!!
    }
private var _cloud: ImageVector? = null