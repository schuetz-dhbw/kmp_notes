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
public val person: ImageVector
    get() {
        if (_person != null) {
            return _person!!
        }
        _person =
            ImageVector.Builder(
                name = "person",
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
                        moveTo(12f, 12f)
                        quadToRelative(-1.65f, 0f, -2.825f, -1.175f)
                        reflectiveQuadToRelative(-1.175f, -2.825f)
                        quadToRelative(0f, -1.65f, 1.175f, -2.825f)
                        reflectiveQuadToRelative(2.825f, -1.175f)
                        quadToRelative(1.65f, 0f, 2.825f, 1.175f)
                        reflectiveQuadToRelative(1.175f, 2.825f)
                        quadToRelative(0f, 1.65f, -1.175f, 2.825f)
                        reflectiveQuadToRelative(-2.825f, 1.175f)
                        close()
                        moveTo(4f, 20f)
                        verticalLineToRelative(-2.8f)
                        quadToRelative(0f, -0.85f, 0.438f, -1.562f)
                        reflectiveQuadTo(5.6f, 14.55f)
                        quadToRelative(1.55f, -0.775f, 3.15f, -1.163f)
                        reflectiveQuadTo(12f, 13f)
                        quadToRelative(1.65f, 0f, 3.25f, 0.388f)
                        reflectiveQuadTo(18.4f, 14.55f)
                        quadToRelative(0.725f, 0.375f, 1.163f, 1.088f)
                        reflectiveQuadTo(20f, 17.2f)
                        verticalLineToRelative(2.8f)
                        horizontalLineTo(4f)
                        close()
                        moveToRelative(2f, -2f)
                        horizontalLineToRelative(12f)
                        verticalLineToRelative(-0.8f)
                        quadToRelative(0f, -0.275f, -0.138f, -0.5f)
                        reflectiveQuadTo(17.5f, 16.35f)
                        quadToRelative(-1.35f, -0.675f, -2.725f, -1.012f)
                        reflectiveQuadTo(12f, 15f)
                        quadToRelative(-1.4f, 0f, -2.775f, 0.338f)
                        reflectiveQuadTo(6.5f, 16.35f)
                        quadToRelative(-0.225f, 0.125f, -0.363f, 0.35f)
                        reflectiveQuadToRelative(-0.138f, 0.5f)
                        verticalLineToRelative(0.8f)
                        close()
                        moveToRelative(6f, -8f)
                        quadToRelative(0.825f, 0f, 1.413f, -0.588f)
                        reflectiveQuadTo(14f, 8f)
                        quadToRelative(0f, -0.825f, -0.588f, -1.413f)
                        reflectiveQuadTo(12f, 6f)
                        quadToRelative(-0.825f, 0f, -1.413f, 0.588f)
                        reflectiveQuadTo(10f, 8f)
                        quadToRelative(0f, 0.825f, 0.588f, 1.413f)
                        reflectiveQuadTo(12f, 10f)
                        close()
                        moveToRelative(0f, -2f)
                        close()
                        moveToRelative(0f, 10f)
                        close()
                    }
                }
                .build()
        return _person!!
    }

private var _person: ImageVector? = null
