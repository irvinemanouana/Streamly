package fr.nocapp.streamly.features.home.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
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
import fr.nocapp.streamly.features.home.presentation.component.AnimeCarousel
import fr.nocapp.streamly.features.home.presentation.component.FeaturedBanner
import fr.nocapp.streamly.features.home.presentation.state.HomeUiEvent
import fr.nocapp.streamly.features.home.presentation.state.HomeUiState
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import streamly.shared.generated.resources.Res
import streamly.shared.generated.resources.home_error_retry
import streamly.shared.generated.resources.home_featured_add
import streamly.shared.generated.resources.home_featured_play
import streamly.shared.generated.resources.home_seasonal
import streamly.shared.generated.resources.home_trending

@Composable
fun HomeScreen(
    onAnimeClick: (Int) -> Unit,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    HomeContent(
        state = state,
        trendingLabel = stringResource(Res.string.home_trending),
        seasonalLabel = stringResource(Res.string.home_seasonal),
        playLabel = stringResource(Res.string.home_featured_play),
        addToListLabel = stringResource(Res.string.home_featured_add),
        retryLabel = stringResource(Res.string.home_error_retry),
        onEvent = viewModel::onEvent,
        onAnimeClick = onAnimeClick,
    )
}

@Composable
private fun HomeContent(
    state: HomeUiState,
    trendingLabel: String,
    seasonalLabel: String,
    playLabel: String,
    addToListLabel: String,
    retryLabel: String,
    onEvent: (HomeUiEvent) -> Unit,
    onAnimeClick: (Int) -> Unit,
) {
    val spacing = StreamlyTheme.spacing

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        when {
            state.isLoading -> CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.primary,
            )

            state.error != null -> Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = state.error,
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.bodyMedium,
                )
                Spacer(Modifier.height(spacing.small))
                Button(onClick = { onEvent(HomeUiEvent.Retry) }) {
                    Text(retryLabel)
                }
            }

            else -> Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                state.featuredAnime?.let { featured ->
                    FeaturedBanner(
                        anime = featured,
                        playLabel = playLabel,
                        addToListLabel = addToListLabel,
                        onPlayClick = { onAnimeClick(featured.id) },
                        onAddToListClick = {},
                    )
                }

                Column(modifier = Modifier.padding(horizontal = spacing.medium)) {
                    Spacer(Modifier.height(spacing.medium))
                    if (state.topAnime.isNotEmpty()) {
                        AnimeCarousel(
                            title = trendingLabel,
                            animeList = state.topAnime,
                            onAnimeClick = onAnimeClick,
                        )
                        Spacer(Modifier.height(spacing.large))
                    }
                    if (state.seasonalAnime.isNotEmpty()) {
                        AnimeCarousel(
                            title = seasonalLabel,
                            animeList = state.seasonalAnime,
                            onAnimeClick = onAnimeClick,
                        )
                        Spacer(Modifier.height(spacing.large))
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    HomeContent(
        state = HomeUiState(isLoading = true),
        trendingLabel = "Trending Now",
        seasonalLabel = "This Season",
        playLabel = "Play",
        addToListLabel = "My List",
        retryLabel = "Retry",
        onEvent = {},
        onAnimeClick = {},
    )
}