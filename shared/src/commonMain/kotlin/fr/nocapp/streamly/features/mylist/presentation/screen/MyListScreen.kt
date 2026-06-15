package fr.nocapp.streamly.features.mylist.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import fr.nocapp.streamly.core.design.StreamlyTheme
import org.jetbrains.compose.resources.stringResource
import streamly.shared.generated.resources.Res
import streamly.shared.generated.resources.mylist_empty
import streamly.shared.generated.resources.mylist_empty_subtitle
import streamly.shared.generated.resources.mylist_title

@Composable
fun MyListScreen() {
    MyListContent(
        title = stringResource(Res.string.mylist_title),
        emptyMessage = stringResource(Res.string.mylist_empty),
        emptySubtitle = stringResource(Res.string.mylist_empty_subtitle),
    )
}

@Composable
private fun MyListContent(
    title: String,
    emptyMessage: String,
    emptySubtitle: String,
) {
    val spacing = StreamlyTheme.spacing

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.align(Alignment.TopStart).also {
                // positioned inside the content, not a floating element
            },
        )

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = emptyMessage,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(Modifier.height(spacing.small))
            Text(
                text = emptySubtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview
@Composable
private fun MyListScreenPreview() {
    MyListContent(
        title = "My List",
        emptyMessage = "Your list is empty",
        emptySubtitle = "Add anime to your list to watch them later",
    )
}