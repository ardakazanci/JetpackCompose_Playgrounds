package com.ardakazanci.jetpackcomposeplaygrounds

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.ardakazanci.jetpackcomposeplaygrounds.samples.AnimatedHeartShape
import com.ardakazanci.jetpackcomposeplaygrounds.samples.CustomBarChartWithAnimation
import com.ardakazanci.jetpackcomposeplaygrounds.samples.FlipCard
import com.ardakazanci.jetpackcomposeplaygrounds.samples.LineGraphScreen
import com.ardakazanci.jetpackcomposeplaygrounds.samples.PongGame
import com.ardakazanci.jetpackcomposeplaygrounds.samples.RotatableDraggableImage
import com.ardakazanci.jetpackcomposeplaygrounds.samples.ScratchCardView
import com.ardakazanci.jetpackcomposeplaygrounds.samples.SnakeGame
import com.ardakazanci.jetpackcomposeplaygrounds.samples.SnowFallAction
import com.ardakazanci.jetpackcomposeplaygrounds.samples.TicTacToeGame

data class Sample(
    val title: String,
    val description: String,
    val content: @Composable () -> Unit
)

/** Add new samples here to show them in the gallery. */
val samples = listOf(
    Sample("Pong", "Frame-driven game loop on a Canvas") { PongGame() },
    Sample("Snowfall", "Particles moving behind an image") { SnowFallAction() },
    Sample("Line graph", "A graph that draws itself") { LineGraphScreen() },
    Sample("Bar chart", "Animated horizontal bars") { CustomBarChartWithAnimation() },
    Sample("Scratch card", "Erase a cover to reveal the prize") { ScratchCardView() },
    Sample("Snake", "Swipe to steer") { SnakeGame() },
    Sample("Rotary knob", "Turn the knob to scale the triangle") { RotatableDraggableImage() },
    Sample("Flip card", "Drag to rotate the card in 3D") { FlipCard() },
    Sample("Animated heart", "Tap to make it disappear") { AnimatedHeartShape() },
    Sample("Tic-tac-toe", "Two players, one screen") { TicTacToeGame() }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SampleGallery() {
    var selectedIndex by rememberSaveable { mutableStateOf<Int?>(null) }
    val selected = selectedIndex?.let { samples.getOrNull(it) }

    BackHandler(enabled = selected != null) { selectedIndex = null }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(selected?.title ?: "Compose Playgrounds") },
                navigationIcon = {
                    if (selected != null) {
                        IconButton(onClick = { selectedIndex = null }) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_back),
                                contentDescription = "Back"
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (selected != null) {
                selected.content()
            } else {
                SampleList(onSampleClick = { selectedIndex = it })
            }
        }
    }
}

@Composable
private fun SampleList(onSampleClick: (Int) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        itemsIndexed(samples) { index, sample ->
            ListItem(
                headlineContent = { Text(sample.title) },
                supportingContent = { Text(sample.description) },
                modifier = Modifier.clickable { onSampleClick(index) }
            )
            HorizontalDivider()
        }
    }
}
