package fr.nocapp.streamly.features.home.presentation.state

import fr.nocapp.streamly.core.model.Anime

data class HomeUiState(
    val isLoading: Boolean = false,
    val featuredAnime: Anime? = null,
    val topAnime: List<Anime> = emptyList(),
    val seasonalAnime: List<Anime> = emptyList(),
    val error: String? = null,
)