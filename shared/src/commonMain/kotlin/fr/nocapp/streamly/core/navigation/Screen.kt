package fr.nocapp.streamly.core.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {

    @Serializable
    data object Home : Screen()

    @Serializable
    data object Browse : Screen()

    @Serializable
    data object MyList : Screen()

    @Serializable
    data object Profile : Screen()

    @Serializable
    data class Detail(val animeId: Int) : Screen()
}