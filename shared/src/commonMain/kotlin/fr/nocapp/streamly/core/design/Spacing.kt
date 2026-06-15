package fr.nocapp.streamly.core.design

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class StreamlySpacing(
    val xs: Dp = 4.dp,
    val small: Dp = 8.dp,
    val medium: Dp = 16.dp,
    val large: Dp = 24.dp,
    val xl: Dp = 32.dp,
    val xxl: Dp = 48.dp,
    val cardCorner: Dp = 8.dp,
    val cardCornerLarge: Dp = 12.dp,
    val bottomBarHeight: Dp = 64.dp,
)

val LocalStreamlySpacing = compositionLocalOf { StreamlySpacing() }