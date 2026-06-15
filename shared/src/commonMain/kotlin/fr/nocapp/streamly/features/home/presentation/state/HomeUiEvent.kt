package fr.nocapp.streamly.features.home.presentation.state

sealed class HomeUiEvent {
    data object Retry : HomeUiEvent()
    data class AnimeClicked(val animeId: Int) : HomeUiEvent()
}