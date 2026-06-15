package fr.nocapp.streamly.features.browse.domain.usecase

import fr.nocapp.streamly.core.model.Anime
import fr.nocapp.streamly.features.browse.domain.repository.BrowseRepository

class SearchAnimeUseCase(private val repository: BrowseRepository) {
    suspend operator fun invoke(query: String): Result<List<Anime>> =
        repository.searchAnime(query)
}