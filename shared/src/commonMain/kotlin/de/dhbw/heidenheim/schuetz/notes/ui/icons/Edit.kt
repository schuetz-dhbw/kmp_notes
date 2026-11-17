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
public val edit: ImageVector
    get() {
        if (_edit != null) {
            return _edit!!
        }
        _edit =
            ImageVector.Builder(
                name = "edit",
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
                        moveTo(5f, 19f)
                        horizontalLineToRelative(1.425f)
                        lineToRelative(9.775f, -9.775f)
                        lineToRelative(-1.425f, -1.425f)
                        lineToRelative(-9.775f, 9.775f)
                        verticalLineToRelative(1.425f)
                        close()
                        moveToRelative(-2f, 2f)
                        verticalLineToRelative(-4.25f)
                        lineToRelative(13.2f, -13.175f)
                        quadToRelative(0.3f, -0.275f, 0.662f, -0.425f)
                        reflectiveQuadToRelative(0.762f, -0.15f)
                        quadToRelative(0.4f, 0f, 0.775f, 0.15f)
                        reflectiveQuadToRelative(0.65f, 0.45f)
                        lineToRelative(1.375f, 1.4f)
                        quadToRelative(0.3f, 0.275f, 0.438f, 0.65f)
                        reflectiveQuadToRelative(0.138f, 0.75f)
                        quadToRelative(0f, 0.4f, -0.138f, 0.762f)
                        reflectiveQuadTo(20.425f, 7.825f)
                        lineTo(7.25f, 21f)
                        horizontalLineTo(3f)
                        close()
                        moveToRelative(16f, -14.6f)
                        lineToRelative(-1.4f, -1.4f)
                        lineToRelative(1.4f, 1.4f)
                        close()
                        moveToRelative(-3.525f, 2.125f)
                        lineToRelative(-0.7f, -0.725f)
                        lineToRelative(1.425f, 1.425f)
                        lineToRelative(-0.725f, -0.7f)
                        close()
                    }
                }
                .build()
        return _edit!!
    }

private var _edit: ImageVector? = null