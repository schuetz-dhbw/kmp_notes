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
public val download: ImageVector
    get() {
        if (_download != null) {
            return _download!!
        }
        _download =
            ImageVector.Builder(
                name = "download",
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
                        moveTo(12f, 16f)
                        lineTo(7f, 11f)
                        lineToRelative(1.4f, -1.45f)
                        lineToRelative(2.6f, 2.6f)
                        verticalLineToRelative(-8.15f)
                        horizontalLineToRelative(2f)
                        verticalLineToRelative(8.15f)
                        lineToRelative(2.6f, -2.6f)
                        lineToRelative(1.4f, 1.45f)
                        lineToRelative(-5f, 5f)
                        close()
                        moveTo(6f, 20f)
                        quadToRelative(-0.825f, 0f, -1.413f, -0.588f)
                        reflectiveQuadTo(4f, 18f)
                        verticalLineToRelative(-3f)
                        horizontalLineToRelative(2f)
                        verticalLineToRelative(3f)
                        horizontalLineToRelative(12f)
                        verticalLineToRelative(-3f)
                        horizontalLineToRelative(2f)
                        verticalLineToRelative(3f)
                        quadToRelative(0f, 0.825f, -0.588f, 1.413f)
                        reflectiveQuadTo(18f, 20f)
                        horizontalLineTo(6f)
                        close()
                    }
                }
                .build()
        return _download!!
    }
private var _download: ImageVector? = null