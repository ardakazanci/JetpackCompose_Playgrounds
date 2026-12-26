package com.ardakazanci.jetpackcomposeplaygrounds.samples

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.ardakazanci.jetpackcomposeplaygrounds.R
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun RotatableDraggableImage() {
    var rotation by remember { mutableStateOf(0f) }
    var triangleScale by remember { mutableStateOf(1f) }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val triangleSize = 100f * triangleScale

            val gradient = Brush.linearGradient(
                colors = listOf(Color.Black, Color.Gray),
                start = Offset(size.width / 2 - triangleSize, size.height / 2 + triangleSize),
                end = Offset(size.width / 2 + triangleSize, size.height / 2 + triangleSize)
            )

            val path = Path().apply {
                moveTo(size.width / 2, size.height / 2 - triangleSize)
                lineTo(size.width / 2 - triangleSize, size.height / 2 + triangleSize)
                lineTo(size.width / 2 + triangleSize, size.height / 2 + triangleSize)
                close()
            }

            drawPath(path, brush = gradient)
        }

        Image(
            painter = painterResource(id = R.drawable.sample_knob),
            contentDescription = "Rotary knob",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
                .graphicsLayer(rotationZ = rotation)
                .pointerInput(Unit) {
                    detectDragGestures { change, _ ->
                        val centerX = size.width / 2
                        val centerY = size.height / 2
                        val angle = -atan2(
                            change.position.x - centerX,
                            change.position.y - centerY
                        ) * (180f / Math.PI.toFloat())

                        rotation = (rotation + angle).roundToInt().toFloat()
                        triangleScale = abs(sin(Math.toRadians(rotation.toDouble()))).toFloat()
                    }
                }
        )
    }
}
