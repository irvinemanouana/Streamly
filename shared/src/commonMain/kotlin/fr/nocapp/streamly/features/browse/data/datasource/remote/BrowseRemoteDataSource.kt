package fr.nocapp.streamly.features.browse.data.datasource.remote

import fr.nocapp.streamly.core.network.JikanApiService
import fr.nocapp.streamly.core.network.dto.AnimeDto

class BrowseRemoteDataSource(private val api: JikanApiService) {

    suspend fun searchAnime(query: String): List<AnimeDto> = api.searchAnime(query).data

    suspend fun getAnimeByGenre(genreId: Int): List<AnimeDto> = api.getAnimeByGenre(genreId).data
}