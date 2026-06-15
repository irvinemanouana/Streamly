package fr.nocapp.streamly.features.browse.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fr.nocapp.streamly.core.design.StreamlyTheme
import fr.nocapp.streamly.core.model.AnimeGenre
import fr.nocapp.streamly.features.browse.presentation.component.AnimeGrid
import fr.nocapp.streamly.features.browse.presentation.component.BrowseSearchBar
import fr.nocapp.streamly.features.browse.presentation.component.GenreFilterRow
import fr.nocapp.streamly.features.browse.presentation.state.BrowseUiEvent
import fr.nocapp.streamly.features.browse.presentation.state.BrowseUiState
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import streamly.shared.generated.resources.Res
import streamly.shared.generated.resources.browse_results_empty
import streamly.shared.generated.resources.browse_search_hint

@Composable
fun BrowseScreen(
    onAnimeClick: (Int) -> Unit,
    viewModel: BrowseViewModel = koinViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    BrowseContent(
        state = state,
        searchHint = stringResource(Res.string.browse_search_hint),
        emptyLabel = stringResource(Res.string.browse_results_empty),
        genres = AnimeGenre.entries,
        onEvent = viewModel::onEvent,
        onAnimeClick = onAnimeClick,
    )
}

@Composable
private fun BrowseContent(
    state: BrowseUiState,
    searchHint: String,
    emptyLabel: String,
    genres: List<AnimeGenre>,
    onEvent: (BrowseUiEvent) -> Unit,
    onAnimeClick: (Int) -> Unit,
) {
    val spacing = StreamlyTheme.spacing

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Spacer(Modifier.height(spacing.medium))

        BrowseSearchBar(
            query = state.query,
            hint = searchHint,
            onQueryChange = { onEvent(BrowseUiEvent.QueryChanged(it)) },
            onSearch = { onEvent(BrowseUiEvent.Search) },
            modifier = Modifier.padding(horizontal = spacing.medium),
        )

        Spacer(Modifier.height(spacing.small))

        GenreFilterRow(
            genres = genres,
            selectedGenre = state.selectedGenre,
            onGenreSelected = { onEvent(BrowseUiEvent.GenreSelected(it)) },
        )

        Spacer(Modifier.height(spacing.small))

        Box(modifier = Modifier.weight(1f)) {
            when {
                state.isLoading -> CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.primary,
                )

                state.results.isEmpty() && !state.isLoading -> Text(
                    text = emptyLabel,
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )

                else -> AnimeGrid(
                    animeList = state.results,
                    onAnimeClick = onAnimeClick,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = spacing.small),
                )
            }
        }
    }
}

@Preview
@Composable
private fun BrowseScreenPreview() {
    BrowseContent(
        state = BrowseUiState(),
        searchHint = "Search anime…",
        emptyLabel = "No results found",
        genres = AnimeGenre.entries,
        onEvent = {},
        onAnimeClick = {},
    )
}