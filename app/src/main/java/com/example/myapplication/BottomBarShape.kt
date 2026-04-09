package com.example.myapplication

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

class BottomBarShape (private val isActive: Boolean) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {

        val rectPath = Path().apply {
            addRect(Rect(0f, 0f, size.width, size.height))
        }

        if (!isActive) {
            return Outline.Generic(rectPath)
        }

        val base = size.width/6
        val x2 = base * 2
        val x3 = base * 3
        val x4 = base * 4
        val x5 = base * 5
        val x6 = base * 6

        val circlePath = Path().apply {
            moveTo(0f, 0f)
            quadraticTo(base, 0f, x2, base)
            quadraticTo(x3, x2, x4, base)
            quadraticTo(x5, 0f, x6, 0f)
            close()
        }

        val result = Path.combine(
            PathOperation.Difference,
            rectPath,
            circlePath
        )

        return Outline.Generic(result)
    }

}