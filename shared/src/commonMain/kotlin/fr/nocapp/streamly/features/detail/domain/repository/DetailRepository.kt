package fr.nocapp.streamly.features.detail.domain.repository

import fr.nocapp.streamly.core.model.AnimeCharacter
import fr.nocapp.streamly.core.model.AnimeDetail

interface DetailRepository {
    suspend fun getAnimeDetail(malId: Int): Result<AnimeDetail>
    suspend fun getAnimeCharacters(malId: Int): Result<List<AnimeCharacter>>
}