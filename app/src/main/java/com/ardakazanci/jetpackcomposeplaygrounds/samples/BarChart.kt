package com.ardakazanci.jetpackcomposeplaygrounds.samples

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CustomBarChartWithAnimation() {
    val maxValue = 5
    val values = listOf(1, 2, 3, 4, 5)
    var startAnimation by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        // Button to start the animation.
        Button(
            onClick = { startAnimation = true },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Show Level")
        }

        // Iterate through the values to create each bar.
        values.forEach { value ->

            val currentPercentage = if (startAnimation) value.toFloat() / maxValue else 0f

            val animatedPercentage = animateFloatAsState(
                targetValue = currentPercentage,
                animationSpec = tween(durationMillis = 1000),
                label = "Sample Animation"
            )


            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {

                Text(
                    text = "$value",
                    fontSize = 18.sp,
                    modifier = Modifier.width(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                // Background of the bar - gray
                Box(
                    modifier = Modifier
                        .height(24.dp)
                        .weight(1f)
                        .background(Color.LightGray, shape = RoundedCornerShape(12.dp))
                ) {
                    // Animated fill of the bar - green
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(animatedPercentage.value) // Width is animated.
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(Color(0xFF00885F), Color(0xFF00885F))
                                ),
                                shape = RoundedCornerShape(12.dp) // Rounded corners for the filled part.
                            )
                    )
                }
            }
        }
    }
}
