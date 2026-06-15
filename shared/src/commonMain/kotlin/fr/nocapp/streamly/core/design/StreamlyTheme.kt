package fr.nocapp.streamly.core.design

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

private val StreamlyColorScheme = darkColorScheme(
    primary = StreamlyOrange,
    onPrimary = StreamlyWhite,
    primaryContainer = StreamlyOrange,
    onPrimaryContainer = StreamlyWhite,
    secondary = StreamlyOrangeLight,
    onSecondary = StreamlyWhite,
    background = StreamlyMidnightBlue,
    onBackground = StreamlyWhite,
    surface = StreamlyNavyBlue,
    onSurface = StreamlyWhite,
    surfaceVariant = StreamlyCardSurface,
    onSurfaceVariant = StreamlyWhiteAlpha70,
    error = StreamlyError,
    onError = StreamlyWhite,
    outline = StreamlyDivider,
    outlineVariant = StreamlyGlassOverlay,
)

@Composable
fun StreamlyTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalStreamlySpacing provides StreamlySpacing()
    ) {
        MaterialTheme(
            colorScheme = StreamlyColorScheme,
            content = content
        )
    }
}

object StreamlyTheme {
    val spacing: StreamlySpacing
        @Composable get() = LocalStreamlySpacing.current

    val colors: ColorScheme
        @Composable get() = MaterialTheme.colorScheme

    val typography: Typography
        @Composable get() = MaterialTheme.typography
}