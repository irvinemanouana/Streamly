package fr.nocapp.streamly

import androidx.compose.runtime.Composable
import fr.nocapp.streamly.core.design.StreamlyTheme
import fr.nocapp.streamly.core.navigation.AppNavigation

@Composable
fun App() {
    StreamlyTheme {
        AppNavigation()
    }
}