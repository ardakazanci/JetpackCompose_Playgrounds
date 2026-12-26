package com.ardakazanci.jetpackcomposeplaygrounds.samples

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.ardakazanci.jetpackcomposeplaygrounds.R

@Composable
fun FlipCard() {
    var rotationXDegrees by remember { mutableStateOf(0f) }
    var rotationYDegrees by remember { mutableStateOf(0f) }
    val rotationX by animateFloatAsState(
        targetValue = rotationXDegrees,
        animationSpec = tween(durationMillis = 1000),
        label = "Rotation X"
    )
    val rotationY by animateFloatAsState(
        targetValue = rotationYDegrees,
        animationSpec = tween(durationMillis = 1000),
        label = "Rotation Y"
    )

    val dragGestureModifier = Modifier.pointerInput(Unit) {
        detectDragGestures { _, dragAmount ->
            rotationXDegrees += dragAmount.y * 0.1f
            rotationYDegrees -= dragAmount.x * 0.1f
        }
    }

    Card(
        modifier = Modifier
            .padding(top = 200.dp)
            .fillMaxWidth()
            .graphicsLayer {
                this.rotationX = rotationX
                this.rotationY = rotationY
                cameraDistance = 12 * density
            }
            .then(dragGestureModifier),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(id = R.drawable.sample_card),
                contentDescription = "Sample card",
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
