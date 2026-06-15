package fr.nocapp.streamly.features.browse.presentation.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Search
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import fr.nocapp.streamly.core.design.StreamlyCardSurface
import fr.nocapp.streamly.core.design.StreamlyGray
import fr.nocapp.streamly.core.design.StreamlyTheme

@Composable
fun BrowseSearchBar(
    query: String,
    hint: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = StreamlyTheme.spacing

    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(hint, color = StreamlyGray) },
        leadingIcon = {
            Icon(
                Lucide.Search,
                contentDescription = null,
                tint = StreamlyGray,
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(spacing.cardCornerLarge),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = StreamlyCardSurface,
            unfocusedContainerColor = StreamlyCardSurface,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = MaterialTheme.colorScheme.primary,
            focusedTextColor = MaterialTheme.colorScheme.onSurface,
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
        ),
    )
}

@Preview
@Composable
private fun BrowseSearchBarPreview() {
    BrowseSearchBar(
        query = "",
        hint = "Search anime…",
        onQueryChange = {},
        onSearch = {},
    )
}