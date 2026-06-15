package fr.nocapp.streamly.features.browse.presentation.state

import fr.nocapp.streamly.core.model.AnimeGenre

sealed class BrowseUiEvent {
    data class QueryChanged(val query: String) : BrowseUiEvent()
    data class GenreSelected(val genre: AnimeGenre) : BrowseUiEvent()
    data object Search : BrowseUiEvent()
    data class AnimeClicked(val animeId: Int) : BrowseUiEvent()
}