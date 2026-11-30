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
public val swapVert: ImageVector
    get() {
        if (_swapVert != null) {
            return _swapVert!!
        }
        _swapVert =
            ImageVector.Builder(
                name = "swapVert",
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
                        moveTo(8f, 13f)
                        verticalLineToRelative(-7.175f)
                        lineTo(5.425f, 8.4f)
                        lineToRelative(-1.425f, -1.4f)
                        lineToRelative(5f, -5f)
                        lineToRelative(5f, 5f)
                        lineToRelative(-1.425f, 1.4f)
                        lineToRelative(-2.575f, -2.575f)
                        verticalLineToRelative(7.175f)
                        horizontalLineToRelative(-2f)
                        close()
                        moveTo(15f, 22f)
                        lineTo(10f, 17f)
                        lineToRelative(1.425f, -1.4f)
                        lineToRelative(2.575f, 2.575f)
                        verticalLineToRelative(-7.175f)
                        horizontalLineToRelative(2f)
                        verticalLineToRelative(7.175f)
                        lineToRelative(2.575f, -2.575f)
                        lineToRelative(1.425f, 1.4f)
                        lineTo(15f, 22f)
                        close()
                    }
                }
                .build()
        return _swapVert!!
    }

private var _swapVert: ImageVector? = null
