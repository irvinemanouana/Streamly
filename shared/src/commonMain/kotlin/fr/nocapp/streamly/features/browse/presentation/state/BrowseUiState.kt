package fr.nocapp.streamly.features.browse.presentation.state

import fr.nocapp.streamly.core.model.Anime
import fr.nocapp.streamly.core.model.AnimeGenre

data class BrowseUiState(
    val query: String = "",
    val selectedGenre: AnimeGenre = AnimeGenre.ALL,
    val results: List<Anime> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)