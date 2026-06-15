package fr.nocapp.streamly.features.detail.presentation.state

import fr.nocapp.streamly.core.model.AnimeCharacter
import fr.nocapp.streamly.core.model.AnimeDetail

data class DetailUiState(
    val isLoading: Boolean = false,
    val anime: AnimeDetail? = null,
    val characters: List<AnimeCharacter> = emptyList(),
    val error: String? = null,
)