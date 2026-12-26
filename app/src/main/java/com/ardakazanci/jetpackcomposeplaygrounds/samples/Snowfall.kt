package com.ardakazanci.jetpackcomposeplaygrounds.samples

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntSize
import com.ardakazanci.jetpackcomposeplaygrounds.R
import kotlin.random.Random
import kotlinx.coroutines.delay

@Composable
fun SnowFallAction() {
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFF494949))) {
        SnowfallScreen()  // Snowflake Background

        Image(
            painter = painterResource(id = R.drawable.sample_clouds),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
        )
    }
}

@Composable
fun SnowfallScreen() {
    var canvasSize by remember { mutableStateOf(IntSize.Zero) }
    // Created again when the size is known, so the flakes start spread across the canvas.
    val snowflakes = remember(canvasSize) {
        List(100) {
            Snowflake(
                canvasSize.width.toFloat(),
                canvasSize.height.toFloat()
            )
        }
    }

    LaunchedEffect(canvasSize) {
        while (true) {
            snowflakes.forEach {
                it.updatePosition(
                    canvasSize.width.toFloat(),
                    canvasSize.height.toFloat()
                )
            }
            delay(16)
        }
    }

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .onSizeChanged { newSize ->
                canvasSize = newSize
            }
    ) {
        snowflakes.forEach { snowflake ->
            drawCircle(
                color = Color.White,
                radius = snowflake.radius,
                center = Offset(snowflake.x.value, snowflake.y.value)
            )
        }
    }
}

class Snowflake(private val screenWidth: Float, private val screenHeight: Float) {
    var x = mutableStateOf(Random.nextFloat() * screenWidth)
    var y = mutableStateOf(Random.nextFloat() * screenHeight - screenHeight)
    var radius = Random.nextFloat() * 4f + 1f
    private var speedY = Random.nextFloat() * 3f + 1f

    fun updatePosition(screenWidth: Float, screenHeight: Float) {
        y.value += speedY

        // Reset snowflake
        if (y.value > screenHeight) {
            y.value = 0f
            x.value = Random.nextFloat() * screenWidth
        }
    }
}
