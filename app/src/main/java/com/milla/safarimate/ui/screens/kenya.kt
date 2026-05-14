package com.milla.safarimate.ui.screens

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.Density

class KenyaShape : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {

        val path = Path().apply {
            // ⚠️ Simplified Kenya-like shape
            moveTo(size.width * 0.3f, size.height * 0.1f)
            lineTo(size.width * 0.7f, size.height * 0.15f)
            lineTo(size.width * 0.9f, size.height * 0.4f)
            lineTo(size.width * 0.8f, size.height * 0.8f)
            lineTo(size.width * 0.5f, size.height * 0.95f)
            lineTo(size.width * 0.2f, size.height * 0.7f)
            lineTo(size.width * 0.1f, size.height * 0.4f)
            close()
        }

        return Outline.Generic(path)
    }
}