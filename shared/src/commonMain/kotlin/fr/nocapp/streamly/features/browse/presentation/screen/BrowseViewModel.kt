package fr.nocapp.streamly.features.browse.presentation.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.nocapp.streamly.core.model.AnimeGenre
import fr.nocapp.streamly.features.browse.domain.usecase.GetAnimeByGenreUseCase
import fr.nocapp.streamly.features.browse.domain.usecase.SearchAnimeUseCase
import fr.nocapp.streamly.features.browse.presentation.state.BrowseUiEvent
import fr.nocapp.streamly.features.browse.presentation.state.BrowseUiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BrowseViewModel(
    private val searchAnime: SearchAnimeUseCase,
    private val getAnimeByGenre: GetAnimeByGenreUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(BrowseUiState())
    val uiState: StateFlow<BrowseUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    fun onEvent(event: BrowseUiEvent) {
        when (event) {
            is BrowseUiEvent.QueryChanged -> {
                _uiState.update { it.copy(query = event.query) }
                if (event.query.length >= 3) search()
            }

            is BrowseUiEvent.GenreSelected -> {
                _uiState.update { it.copy(selectedGenre = event.genre) }
                loadByGenre(event.genre)
            }

            is BrowseUiEvent.Search -> search()
            is BrowseUiEvent.AnimeClicked -> Unit
        }
    }

    private fun search() {
        val query = _uiState.value.query.trim()
        if (query.isBlank()) return

        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            searchAnime(query)
                .onSuccess { list -> _uiState.update { it.copy(isLoading = false, results = list) } }
                .onFailure { err -> _uiState.update { it.copy(isLoading = false, error = err.message) } }
        }
    }

    private fun loadByGenre(genre: AnimeGenre) {
        if (genre == AnimeGenre.ALL) {
            _uiState.update { it.copy(results = emptyList()) }
            return
        }

        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            getAnimeByGenre(genre.id)
                .onSuccess { list -> _uiState.update { it.copy(isLoading = false, results = list) } }
                .onFailure { err -> _uiState.update { it.copy(isLoading = false, error = err.message) } }
        }
    }
}