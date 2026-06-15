package fr.nocapp.streamly.features.detail.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.nocapp.streamly.core.design.StreamlyCardSurface
import fr.nocapp.streamly.core.design.StreamlyGray
import fr.nocapp.streamly.core.design.StreamlyTheme

@Composable
fun InfoBadge(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    val spacing = StreamlyTheme.spacing

    Column(
        modifier = modifier
            .background(StreamlyCardSurface, RoundedCornerShape(spacing.cardCorner))
            .padding(horizontal = spacing.medium, vertical = spacing.small),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = StreamlyGray,
        )
    }
}

@Preview
@Composable
private fun InfoBadgePreview() {
    InfoBadge(label = "Score", value = "9.0")
}