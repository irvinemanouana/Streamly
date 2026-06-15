package fr.nocapp.streamly.features.browse.domain.usecase

import fr.nocapp.streamly.core.model.Anime
import fr.nocapp.streamly.features.browse.domain.repository.BrowseRepository

class GetAnimeByGenreUseCase(private val repository: BrowseRepository) {
    suspend operator fun invoke(genreId: Int): Result<List<Anime>> =
        repository.getAnimeByGenre(genreId)
}