package fr.nocapp.streamly.features.detail.domain.usecase

import fr.nocapp.streamly.core.model.AnimeDetail
import fr.nocapp.streamly.features.detail.domain.repository.DetailRepository

class GetAnimeDetailUseCase(private val repository: DetailRepository) {
    suspend operator fun invoke(malId: Int): Result<AnimeDetail> =
        repository.getAnimeDetail(malId)
}