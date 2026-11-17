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
public val star: ImageVector
    get() {
        if (_star != null) {
            return _star!!
        }
        _star =
            ImageVector.Builder(
                name = "star",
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
                        moveTo(8.85f, 16.825f)
                        lineToRelative(3.15f, -1.9f)
                        lineToRelative(3.15f, 1.925f)
                        lineToRelative(-0.825f, -3.6f)
                        lineToRelative(2.775f, -2.4f)
                        lineToRelative(-3.65f, -0.325f)
                        lineToRelative(-1.45f, -3.4f)
                        lineToRelative(-1.45f, 3.375f)
                        lineToRelative(-3.65f, 0.325f)
                        lineToRelative(2.775f, 2.425f)
                        lineToRelative(-0.825f, 3.575f)
                        close()
                        moveTo(5.825f, 21f)
                        lineToRelative(1.625f, -7.025f)
                        lineTo(2f, 9.25f)
                        lineToRelative(7.2f, -0.625f)
                        lineToRelative(2.8f, -6.625f)
                        lineToRelative(2.8f, 6.625f)
                        lineToRelative(7.2f, 0.625f)
                        lineToRelative(-5.45f, 4.725f)
                        lineToRelative(1.625f, 7.025f)
                        lineToRelative(-6.175f, -3.725f)
                        lineToRelative(-6.175f, 3.725f)
                        close()
                        moveToRelative(6.175f, -8.75f)
                        close()
                    }
                }
                .build()
        return _star!!
    }

private var _star: ImageVector? = null
