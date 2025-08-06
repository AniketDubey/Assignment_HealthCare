package com.example.spotlightcompose.presentation.components

import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin
import androidx.core.graphics.withSave

@Composable
fun CurvedText(
    text: String,
    modifier: Modifier = Modifier,
    radius: Float = 300f,
    compressionFactor: Float = 2.5f
) {
    Canvas(modifier = modifier) {
        val totalAngle = 150f
        val startAngle = -90f - (totalAngle / 2f)
        val angleBetweenLetters = totalAngle / (text.length - 1).coerceAtLeast(1)

        text.forEachIndexed { index, char ->
            val angleDeg = startAngle + index * angleBetweenLetters
            val angleRad = Math.toRadians(angleDeg.toDouble())

            val x = size.width / 2 + radius * cos(angleRad).toFloat()
            val y = size.height / 2 + (radius / compressionFactor) * sin(angleRad).toFloat()
            val textSize = 24.sp.toPx()
            drawContext.canvas.nativeCanvas.apply {
                withSave {
                    translate(x, y)
                    rotate(angleDeg + 90)
                    drawText(char.toString(), 0f, 0f, Paint().apply {
                        textAlign = Paint.Align.CENTER
                        isAntiAlias = true
                        this.textSize = textSize
                        color = Color.WHITE
                        setShadowLayer(25f, 0f, 0f, Color.WHITE)
                        typeface = Typeface.create(Typeface.DEFAULT_BOLD, Typeface.BOLD)
                    })
                }
            }
        }
    }
}
