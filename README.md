# Jetpack Compose Playgrounds

<p>
  <a href="https://kotlinlang.org"><img src="https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&amp;logoColor=white" alt="Kotlin"></a>
  <a href="https://developer.android.com/compose"><img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?logo=jetpackcompose&amp;logoColor=white" alt="Jetpack Compose"></a>
  <img src="https://img.shields.io/badge/min_SDK-24-3DDC84?logo=android&amp;logoColor=white" alt="Minimum SDK 24">
  <a href="LICENSE"><img src="https://img.shields.io/github/license/ardakazanci/JetpackCompose_Playgrounds?color=blue" alt="License"></a>
  <a href="https://github.com/sponsors/ardakazanci"><img src="https://img.shields.io/badge/Sponsor-EA4AAA?logo=githubsponsors&amp;logoColor=white" alt="Sponsor on GitHub"></a>
  <a href="https://buymeacoffee.com/ardakazanci"><img src="https://img.shields.io/badge/Buy_Me_a_Coffee-Support-FFDD00?logo=buymeacoffee&amp;logoColor=000000" alt="Support on Buy Me a Coffee"></a>
</p>

Ten small, self-contained Jetpack Compose samples: mini games, animated charts, and gesture and Canvas experiments. Each one is written to be read, copied and changed.

Each sample has its own file in [`samples`](app/src/main/java/com/ardakazanci/jetpackcomposeplaygrounds/samples). Run the app to open them from a list.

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
| `ScratchCardView` | `BlendMode.Clear`, `CompositingStrategy.Offscreen` |
| `SnakeGame` | `detectDragGestures`, `Canvas` |
| `RotatableDraggableImage` | `graphicsLayer`, `detectDragGestures`, `Path` |
| `FlipCard` | `graphicsLayer` 3D rotation, `cameraDistance` |
| `AnimatedHeartShape` | `rememberInfiniteTransition`, `PathEffect` |
| `TicTacToeGame` | `detectTapGestures`, `DrawScope`, `AnimatedVisibility` |

## Try a sample

1. Clone the repository and open it in Android Studio.
2. Run the app on a device or emulator with Android 7.0 (API 24) or later.
3. Pick a sample from the list.

Some samples use simple placeholder drawings where the GIFs show custom artwork. Replace the `sample_*` drawables with your own.

## Contributing

Issues and pull requests are welcome. For a new sample, add a file to `samples`, list it in [`SampleGallery.kt`](app/src/main/java/com/ardakazanci/jetpackcomposeplaygrounds/SampleGallery.kt), and include a short GIF.

## License

[MIT](LICENSE)
