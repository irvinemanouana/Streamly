package fr.nocapp.streamly.features.detail.domain.usecase

import fr.nocapp.streamly.core.model.AnimeCharacter
import fr.nocapp.streamly.features.detail.domain.repository.DetailRepository

class GetAnimeCharactersUseCase(private val repository: DetailRepository) {
    suspend operator fun invoke(malId: Int): Result<List<AnimeCharacter>> =
        repository.getAnimeCharacters(malId)
}