package com.ardakazanci.jetpackcomposeplaygrounds.samples

import android.text.TextPaint
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.TweenSpec
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

data class DataPoint(val x: Float, val y: Float)

val staticDataPoints = listOf(
    DataPoint(0f, 100f), DataPoint(1f, 150f), DataPoint(2f, 130f), DataPoint(3f, 170f),
    DataPoint(4f, 160f), DataPoint(5f, 180f), DataPoint(6f, 190f), DataPoint(7f, 200f),
    DataPoint(8f, 170f), DataPoint(9f, 160f), DataPoint(10f, 140f), DataPoint(11f, 150f),
    DataPoint(12f, 130f), DataPoint(13f, 120f), DataPoint(14f, 110f), DataPoint(15f, 130f),
    DataPoint(16f, 140f), DataPoint(17f, 150f), DataPoint(18f, 160f), DataPoint(19f, 180f)
)

@Composable
fun LineGraphScreen() {
    val animatableProgress = remember { Animatable(0f) }
    val coroutineScope = rememberCoroutineScope()

    Column {
        Button(onClick = {
            coroutineScope.launch {
                animatableProgress.snapTo(0f)
                animatableProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = TweenSpec(durationMillis = 2000)
                )
            }
        }) {
            Text("Start Anim")
        }
        LineGraph(dataPoints = staticDataPoints, animationProgress = animatableProgress.value)
    }
}

@Composable
fun LineGraph(
    dataPoints: List<DataPoint>,
    animationProgress: Float,
    strokeWidth: Float = 5f,
    pointRadius: Float = 8f
) {
    val gridColor = Color.Gray.copy(alpha = 0.3f)
    val gridStrokeWidth = 1f
    val contentColor = MaterialTheme.colorScheme.onSurface
    val textPaint = TextPaint().apply {
        color = contentColor.toArgb()
        textSize = 30f
    }

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        val graphWidth = size.width
        val graphHeight = size.height

        // Grid & Text Drawing
        val horizontalLineCount = 4
        val verticalLineCount = dataPoints.size

        for (i in 1 until horizontalLineCount) {
            val y = graphHeight / horizontalLineCount * i
            drawLine(gridColor, Offset(0f, y), Offset(graphWidth, y), gridStrokeWidth)
        }

        for (i in 0 until verticalLineCount) {
            val x = (graphWidth / (dataPoints.size - 1)) * i
            drawLine(gridColor, Offset(x, 0f), Offset(x, graphHeight), gridStrokeWidth)
            drawIntoCanvas { canvas ->
                canvas.nativeCanvas.drawText(
                    dataPoints[i].x.toString(),
                    x,
                    graphHeight - 10f, // padding text
                    textPaint
                )
            }
        }

        // Graph draw
        val path = Path()
        val maxIndex = (dataPoints.size - 1) * animationProgress

        for (i in 0..maxIndex.toInt()) {
            val point = dataPoints[i]
            val scaledX = (point.x / (dataPoints.size - 1)) * graphWidth
            val scaledY = graphHeight - (point.y / 200f) * graphHeight

            if (i == 0) {
                path.moveTo(scaledX, scaledY)
            } else {
                path.lineTo(scaledX, scaledY)
            }

            drawCircle(
                color = contentColor,
                radius = pointRadius,
                center = Offset(scaledX, scaledY)
            )
        }

        val gradient = Brush.horizontalGradient(
            colors = listOf(Color.Blue, Color.Red),
            startX = 0f,
            endX = graphWidth
        )

        drawPath(
            path = path,
            brush = gradient,
            style = Stroke(width = strokeWidth)
        )
    }
}
