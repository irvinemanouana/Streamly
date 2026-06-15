package fr.nocapp.streamly.features.detail.presentation.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.nocapp.streamly.features.detail.domain.usecase.GetAnimeCharactersUseCase
import fr.nocapp.streamly.features.detail.domain.usecase.GetAnimeDetailUseCase
import fr.nocapp.streamly.features.detail.presentation.state.DetailUiEvent
import fr.nocapp.streamly.features.detail.presentation.state.DetailUiState
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetailViewModel(
    private val getAnimeDetail: GetAnimeDetailUseCase,
    private val getAnimeCharacters: GetAnimeCharactersUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun load(animeId: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val detailDeferred = async { getAnimeDetail(animeId) }
            val charactersDeferred = async { getAnimeCharacters(animeId) }

            val detailResult = detailDeferred.await()

            detailResult.onFailure { error ->
                _uiState.update { it.copy(isLoading = false, error = error.message) }
                return@launch
            }

            _uiState.update {
                it.copy(
                    isLoading = false,
                    anime = detailResult.getOrNull(),
                    characters = charactersDeferred.await().getOrDefault(emptyList()),
                )
            }
        }
    }

    fun onEvent(event: DetailUiEvent) {
        when (event) {
            is DetailUiEvent.Retry -> _uiState.value.anime?.let { load(it.id) }
            is DetailUiEvent.AddToList -> Unit
        }
    }
}