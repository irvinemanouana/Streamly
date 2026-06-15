package fr.nocapp.streamly.features.home.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import fr.nocapp.streamly.core.design.StreamlyMidnightBlue
import fr.nocapp.streamly.core.design.StreamlyTheme
import fr.nocapp.streamly.core.design.StreamlyWhiteAlpha40
import fr.nocapp.streamly.core.model.Anime

@Composable
fun FeaturedBanner(
    anime: Anime,
    playLabel: String,
    addToListLabel: String,
    onPlayClick: () -> Unit,
    onAddToListClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = StreamlyTheme.spacing

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(480.dp)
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
                        colors = listOf(
                            Color.Transparent,
                            StreamlyMidnightBlue.copy(alpha = 0.7f),
                            StreamlyMidnightBlue,
                        ),
                        startY = 200f,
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
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(spacing.xs))
            Text(
                text = anime.synopsis.take(120) + if (anime.synopsis.length > 120) "…" else "",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(spacing.small))
            Row(horizontalArrangement = Arrangement.spacedBy(spacing.small)) {
                Button(
                    onClick = onPlayClick,
                    shape = RoundedCornerShape(spacing.cardCorner),
                ) {
                    Text(playLabel, fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = onAddToListClick,
                    shape = RoundedCornerShape(spacing.cardCorner),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.onBackground
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        width = 1.dp,
                        color = StreamlyWhiteAlpha40,
                    )
                ) {
                    Text(addToListLabel)
                }
            }
        }
    }
}

@Preview
@Composable
private fun FeaturedBannerPreview() {
    FeaturedBanner(
        anime = Anime(
            id = 1,
            title = "Attack on Titan",
            imageUrl = "",
            synopsis = "In a world where humanity lives within enormous walled cities.",
            score = 9.0,
            rank = 1,
            type = "TV",
            episodes = 25,
            status = "Finished Airing",
            genres = listOf("Action", "Drama"),
        ),
        playLabel = "Play",
        addToListLabel = "My List",
        onPlayClick = {},
        onAddToListClick = {},
    )
}