package fr.nocapp.streamly.features.browse.domain.repository

import fr.nocapp.streamly.core.model.Anime

interface BrowseRepository {
    suspend fun searchAnime(query: String): Result<List<Anime>>
    suspend fun getAnimeByGenre(genreId: Int): Result<List<Anime>>
}