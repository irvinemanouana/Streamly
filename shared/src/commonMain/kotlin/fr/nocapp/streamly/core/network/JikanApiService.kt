package fr.nocapp.streamly.core.network

import fr.nocapp.streamly.core.network.dto.AnimeDetailResponse
import fr.nocapp.streamly.core.network.dto.AnimeListResponse
import fr.nocapp.streamly.core.network.dto.CharacterListResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class JikanApiService(private val client: HttpClient) {

    suspend fun getTopAnime(
        filter: String = "bypopularity",
        limit: Int = 20,
        page: Int = 1,
    ): AnimeListResponse = client.get("top/anime") {
        parameter("filter", filter)
        parameter("limit", limit)
        parameter("page", page)
    }.body()

    suspend fun getSeasonalAnime(
        limit: Int = 20,
        page: Int = 1,
    ): AnimeListResponse = client.get("seasons/now") {
        parameter("limit", limit)
        parameter("page", page)
    }.body()

    suspend fun searchAnime(
        query: String,
        genreIds: String? = null,
        limit: Int = 20,
        page: Int = 1,
    ): AnimeListResponse = client.get("anime") {
        parameter("q", query)
        genreIds?.let { parameter("genres", it) }
        parameter("limit", limit)
        parameter("page", page)
        parameter("sfw", true)
    }.body()

    suspend fun getAnimeByGenre(
        genreId: Int,
        limit: Int = 20,
        page: Int = 1,
    ): AnimeListResponse = client.get("anime") {
        parameter("genres", genreId)
        parameter("limit", limit)
        parameter("page", page)
        parameter("sfw", true)
    }.body()

    suspend fun getAnimeDetail(malId: Int): AnimeDetailResponse =
        client.get("anime/$malId").body()

    suspend fun getAnimeCharacters(malId: Int): CharacterListResponse =
        client.get("anime/$malId/characters").body()
}