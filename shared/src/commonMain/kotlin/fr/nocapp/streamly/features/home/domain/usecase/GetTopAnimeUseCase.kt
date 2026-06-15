package fr.nocapp.streamly.features.home.domain.usecase

import fr.nocapp.streamly.core.model.Anime
import fr.nocapp.streamly.features.home.domain.repository.HomeRepository

class GetTopAnimeUseCase(private val repository: HomeRepository) {
    suspend operator fun invoke(): Result<List<Anime>> = repository.getTopAnime()
}