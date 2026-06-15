package fr.nocapp.streamly.features.home.presentation.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.nocapp.streamly.features.home.domain.usecase.GetSeasonalAnimeUseCase
import fr.nocapp.streamly.features.home.domain.usecase.GetTopAnimeUseCase
import fr.nocapp.streamly.features.home.presentation.state.HomeUiEvent
import fr.nocapp.streamly.features.home.presentation.state.HomeUiState
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getTopAnime: GetTopAnimeUseCase,
    private val getSeasonalAnime: GetSeasonalAnimeUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadContent()
    }

    fun onEvent(event: HomeUiEvent) {
        when (event) {
            is HomeUiEvent.Retry -> loadContent()
            is HomeUiEvent.AnimeClicked -> Unit
        }
    }

    private fun loadContent() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val topDeferred = async { getTopAnime() }
            val seasonalDeferred = async { getSeasonalAnime() }

            val topResult = topDeferred.await()
            val seasonalResult = seasonalDeferred.await()

            topResult.onFailure { error ->
                _uiState.update { it.copy(isLoading = false, error = error.message) }
                return@launch
            }

            _uiState.update {
                val top = topResult.getOrDefault(emptyList())
                it.copy(
                    isLoading = false,
                    featuredAnime = top.firstOrNull(),
                    topAnime = top,
                    seasonalAnime = seasonalResult.getOrDefault(emptyList()),
                    error = null,
                )
            }
        }
    }
}