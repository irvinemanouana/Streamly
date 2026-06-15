package fr.nocapp.streamly.features.detail.data.datasource.remote

import fr.nocapp.streamly.core.network.JikanApiService
import fr.nocapp.streamly.core.network.dto.AnimeDto
import fr.nocapp.streamly.core.network.dto.CharacterEntryDto

class DetailRemoteDataSource(private val api: JikanApiService) {

    suspend fun getAnimeDetail(malId: Int): AnimeDto = api.getAnimeDetail(malId).data

    suspend fun getAnimeCharacters(malId: Int): List<CharacterEntryDto> =
        api.getAnimeCharacters(malId).data
}