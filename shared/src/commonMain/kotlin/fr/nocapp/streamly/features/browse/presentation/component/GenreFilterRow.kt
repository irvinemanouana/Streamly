package fr.nocapp.streamly.features.browse.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import fr.nocapp.streamly.core.design.StreamlyCardSurface
import fr.nocapp.streamly.core.design.StreamlyTheme
import fr.nocapp.streamly.core.model.AnimeGenre

@Composable
fun GenreFilterRow(
    genres: List<AnimeGenre>,
    selectedGenre: AnimeGenre,
    onGenreSelected: (AnimeGenre) -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = StreamlyTheme.spacing

    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(spacing.small),
        contentPadding = PaddingValues(horizontal = spacing.medium),
    ) {
        items(genres, key = { it.id }) { genre ->
            val selected = genre == selectedGenre
            FilterChip(
                selected = selected,
                onClick = { onGenreSelected(genre) },
                label = { Text(genre.displayName) },
                shape = RoundedCornerShape(spacing.cardCornerLarge),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                    containerColor = StreamlyCardSurface,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
            )
        }
    }
}

@Preview
@Composable
private fun GenreFilterRowPreview() {
    GenreFilterRow(
        genres = AnimeGenre.entries,
        selectedGenre = AnimeGenre.ACTION,
        onGenreSelected = {},
    )
}