package fr.nocapp.streamly.features.home.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import fr.nocapp.streamly.core.design.StreamlyTheme
import fr.nocapp.streamly.core.model.Anime

@Composable
fun AnimeCarousel(
    title: String,
    animeList: List<Anime>,
    onAnimeClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = StreamlyTheme.spacing

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(spacing.small),
            contentPadding = PaddingValues(vertical = spacing.small),
        ) {
            items(animeList, key = { it.id }) { anime ->
                AnimeCard(
                    title = anime.title,
                    imageUrl = anime.imageUrl,
                    onClick = { onAnimeClick(anime.id) },
                )
            }
        }
    }
}

@Preview
@Composable
private fun AnimeCarouselPreview() {
    AnimeCarousel(
        title = "Trending Now",
        animeList = emptyList(),
        onAnimeClick = {},
    )
}