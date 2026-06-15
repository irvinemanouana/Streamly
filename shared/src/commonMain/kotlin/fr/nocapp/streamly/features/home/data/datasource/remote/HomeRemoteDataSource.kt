package fr.nocapp.streamly.features.home.data.datasource.remote

import fr.nocapp.streamly.core.network.JikanApiService
import fr.nocapp.streamly.core.network.dto.AnimeDto

class HomeRemoteDataSource(private val api: JikanApiService) {

    suspend fun getTopAnime(): List<AnimeDto> = api.getTopAnime(filter = "bypopularity").data

    suspend fun getSeasonalAnime(): List<AnimeDto> = api.getSeasonalAnime().data
}