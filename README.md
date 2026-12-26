# Jetpack Compose Playgrounds

Ten small, self-contained Jetpack Compose samples: mini games, animated charts, and gesture and Canvas experiments. Each one is written to be read, copied and changed.

All samples are in [`MainActivity.kt`](app/src/main/java/com/ardakazanci/jetpackcomposeplaygrounds/MainActivity.kt).

## Samples

| Tic-tac-toe | Flip card | Animated heart |
|:---:|:---:|:---:|
| <img src="https://media.giphy.com/media/rQHUN4be2HaTBP3XXc/giphy.gif" width="220" alt="Tic-tac-toe game"> | <img src="https://media.giphy.com/media/eAqWi4inh7NutlymvE/giphy.gif" width="220" alt="Card rotating in 3D as it is dragged"> | <img src="https://media.giphy.com/media/cmDDiAqJOYsZmDD3uT/giphy.gif" width="220" alt="Pulsing heart with an animated outline"> |
| `TicTacToeGame()` | `FlipCard()` | `AnimatedHeartShape()` |

| Rotary knob | Snake | Scratch card |
|:---:|:---:|:---:|
| <img src="https://media.giphy.com/media/4ePgn33N9n8dPJhqRM/giphy.gif" width="220" alt="Knob that scales a triangle as it turns"> | <img src="https://media.giphy.com/media/R8D4QbJLcQX3bojUAb/giphy.gif" width="220" alt="Snake game"> | <img src="https://media.giphy.com/media/DRc3Z5GohFUqfbUTXy/giphy.gif" width="220" alt="Scratch card"> |
| `RotatableDraggableImage()` | `SnakeGame()` | `ScratchCardView()` |

| Bar chart | Snowfall | Line graph |
|:---:|:---:|:---:|
| <img src="https://media.giphy.com/media/65odMl8zRS2nIdyCtf/giphy.gif" width="220" alt="Animated horizontal bar chart"> | <img src="https://media.giphy.com/media/jOSbdt0F0d8w6tSOjW/giphy.gif" width="220" alt="Snow falling below clouds"> | <img src="https://media.giphy.com/media/GhgidrcpnIg7xHFp7A/giphy.gif" width="220" alt="Line graph drawing itself"> |
| `CustomBarChartWithAnimation()` | `SnowFallAction()` | `LineGraphScreen()` |

| Pong |
|:---:|
| <img src="https://media.giphy.com/media/J4IaLfjew2p16lYUSg/giphy.gif" width="360" alt="Pong with a self-playing racket"> |
| `PongGame()` |

## What each sample shows

| Sample | Compose APIs |
|---|---|
| `PongGame` | `withFrameMillis`, `Canvas` |
| `SnowFallAction` | `Canvas`, `onSizeChanged`, `LaunchedEffect` |
| `LineGraphScreen` | `Animatable`, `Canvas` |
| `CustomBarChartWithAnimation` | `animateFloatAsState`, `Brush` |
| `ScratchCardView` | `detectDragGestures`, `PorterDuff.Mode.CLEAR` |
| `SnakeGame` | `detectDragGestures`, `Canvas` |
| `RotatableDraggableImage` | `graphicsLayer`, `detectDragGestures`, `Path` |
| `FlipCard` | `graphicsLayer` 3D rotation, `cameraDistance` |
| `AnimatedHeartShape` | `rememberInfiniteTransition`, `PathEffect` |
| `TicTacToeGame` | `detectTapGestures`, `DrawScope`, `AnimatedVisibility` |

## Try a sample

1. Clone the repository and open it in Android Studio.
2. In `MainActivity`, call the sample you want inside the theme:

```kotlin
setContent {
    JetpackComposePlaygroundsTheme {
        SnakeGame()
    }
}
```

3. Run the app on a device or emulator with Android 7.0 (API 24) or later.

Some samples use placeholder icons where the GIFs show custom artwork. Replace the drawables marked `your image` with your own.

## Contributing

Issues and pull requests are welcome. For a new sample, please keep it in a single composable where you can, and add a short GIF.

## License

[MIT](LICENSE)
