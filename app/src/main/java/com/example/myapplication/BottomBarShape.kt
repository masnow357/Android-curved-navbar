package com.example.myapplication

import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

class BottomBarShape (private val notchDepth: Float) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {

        val rectPath = Path().apply {
            addRect(Rect(0f, 0f, size.width, size.height))
        }

        val base = size.width/6
        val x2 = base * 2
        val x3 = base * 3
        val x4 = base * 4
        val x5 = base * 5
        val x6 = size.width

        val circlePath = Path().apply {
            moveTo(0f, 0f)
            quadraticTo(base, 0f, x2, base*notchDepth)
            quadraticTo(x3, x2*notchDepth, x4, base*notchDepth)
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

@Preview
@Composable
fun shape1(){
    CustomBottomBar()
}