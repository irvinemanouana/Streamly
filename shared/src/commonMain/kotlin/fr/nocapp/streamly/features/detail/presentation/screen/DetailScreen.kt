package fr.nocapp.streamly.features.detail.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import com.composables.icons.lucide.ArrowLeft
import com.composables.icons.lucide.Lucide
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import fr.nocapp.streamly.core.design.StreamlyCardSurface
import fr.nocapp.streamly.core.design.StreamlyMidnightBlue
import fr.nocapp.streamly.core.design.StreamlyTheme
import fr.nocapp.streamly.core.model.AnimeCharacter
import fr.nocapp.streamly.core.model.AnimeDetail
import fr.nocapp.streamly.features.detail.presentation.component.CharacterCard
import fr.nocapp.streamly.features.detail.presentation.component.InfoBadge
import fr.nocapp.streamly.features.detail.presentation.state.DetailUiEvent
import fr.nocapp.streamly.features.detail.presentation.state.DetailUiState
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import streamly.shared.generated.resources.Res
import streamly.shared.generated.resources.content_description_back
import streamly.shared.generated.resources.detail_add_to_list
import streamly.shared.generated.resources.detail_characters
import streamly.shared.generated.resources.detail_episodes
import streamly.shared.generated.resources.detail_play
import streamly.shared.generated.resources.detail_rank
import streamly.shared.generated.resources.detail_score
import streamly.shared.generated.resources.detail_synopsis

@Composable
fun DetailScreen(
    animeId: Int,
    onBack: () -> Unit,
    viewModel: DetailViewModel = koinViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(animeId) {
        viewModel.load(animeId)
    }

    DetailContent(
        state = state,
        scoreLabel = stringResource(Res.string.detail_score),
        rankLabel = stringResource(Res.string.detail_rank),
        episodesLabel = stringResource(Res.string.detail_episodes),
        synopsisLabel = stringResource(Res.string.detail_synopsis),
        charactersLabel = stringResource(Res.string.detail_characters),
        playLabel = stringResource(Res.string.detail_play),
        addToListLabel = stringResource(Res.string.detail_add_to_list),
        backContentDescription = stringResource(Res.string.content_description_back),
        onEvent = viewModel::onEvent,
        onBack = onBack,
    )
}

@Composable
private fun DetailContent(
    state: DetailUiState,
    scoreLabel: String,
    rankLabel: String,
    episodesLabel: String,
    synopsisLabel: String,
    charactersLabel: String,
    playLabel: String,
    addToListLabel: String,
    backContentDescription: String,
    onEvent: (DetailUiEvent) -> Unit,
    onBack: () -> Unit,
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
                )
                Spacer(Modifier.height(spacing.small))
                Button(onClick = { onEvent(DetailUiEvent.Retry) }) {
                    Text("Retry")
                }
            }

            state.anime != null -> AnimeDetailBody(
                anime = state.anime,
                characters = state.characters,
                scoreLabel = scoreLabel,
                rankLabel = rankLabel,
                episodesLabel = episodesLabel,
                synopsisLabel = synopsisLabel,
                charactersLabel = charactersLabel,
                playLabel = playLabel,
                addToListLabel = addToListLabel,
                onAddToList = { onEvent(DetailUiEvent.AddToList) },
            )
        }

        IconButton(
            onClick = onBack,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(spacing.small)
        ) {
            Icon(
                Lucide.ArrowLeft,
                contentDescription = backContentDescription,
                tint = MaterialTheme.colorScheme.onBackground,
            )
        }
    }
}

@Composable
private fun AnimeDetailBody(
    anime: AnimeDetail,
    characters: List<AnimeCharacter>,
    scoreLabel: String,
    rankLabel: String,
    episodesLabel: String,
    synopsisLabel: String,
    charactersLabel: String,
    playLabel: String,
    addToListLabel: String,
    onAddToList: () -> Unit,
) {
    val spacing = StreamlyTheme.spacing

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
        ) {
            AsyncImage(
                model = anime.imageUrl,
                contentDescription = anime.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, StreamlyMidnightBlue),
                            startY = 150f,
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(spacing.medium)
            ) {
                Text(
                    text = anime.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                anime.studios.firstOrNull()?.let { studio ->
                    Text(
                        text = studio,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        Column(modifier = Modifier.padding(spacing.medium)) {
            Row(horizontalArrangement = Arrangement.spacedBy(spacing.small)) {
                anime.score?.let { score ->
                    val formatted = (kotlin.math.round(score * 10) / 10.0).toString()
                        .let { s -> if ('.' in s) s.substring(0, s.indexOf('.') + 2) else "$s.0" }
                    InfoBadge(scoreLabel, formatted)
                }
                anime.rank?.let { InfoBadge(rankLabel, "#$it") }
                anime.episodes?.let { InfoBadge(episodesLabel, it.toString()) }
            }

            Spacer(Modifier.height(spacing.medium))

            Row(horizontalArrangement = Arrangement.spacedBy(spacing.small)) {
                Button(
                    onClick = {},
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(spacing.cardCorner),
                ) {
                    Text(playLabel, fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = onAddToList,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(spacing.cardCorner),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = StreamlyCardSurface,
                        contentColor = MaterialTheme.colorScheme.onBackground,
                    )
                ) {
                    Text(addToListLabel)
                }
            }

            if (anime.genres.isNotEmpty()) {
                Spacer(Modifier.height(spacing.medium))
                Row(horizontalArrangement = Arrangement.spacedBy(spacing.xs)) {
                    anime.genres.take(5).forEach { genre ->
                        FilterChip(
                            selected = false,
                            onClick = {},
                            label = { Text(genre, style = MaterialTheme.typography.labelSmall) },
                            shape = RoundedCornerShape(spacing.cardCorner),
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = StreamlyCardSurface,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        )
                    }
                }
            }

            if (anime.synopsis.isNotBlank()) {
                Spacer(Modifier.height(spacing.medium))
                Text(
                    text = synopsisLabel,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(Modifier.height(spacing.xs))
                Text(
                    text = anime.synopsis,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            if (characters.isNotEmpty()) {
                Spacer(Modifier.height(spacing.large))
                Text(
                    text = charactersLabel,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(Modifier.height(spacing.small))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(spacing.medium),
                    contentPadding = PaddingValues(vertical = spacing.xs),
                ) {
                    items(characters, key = { it.id }) { character ->
                        CharacterCard(character = character)
                    }
                }
            }

            Spacer(Modifier.height(spacing.xl))
        }
    }
}

@Preview
@Composable
private fun DetailScreenPreview() {
    DetailContent(
        state = DetailUiState(isLoading = true),
        scoreLabel = "Score",
        rankLabel = "Rank",
        episodesLabel = "Episodes",
        synopsisLabel = "Synopsis",
        charactersLabel = "Characters",
        playLabel = "Play",
        addToListLabel = "Add to My List",
        backContentDescription = "Back",
        onEvent = {},
        onBack = {},
    )
}