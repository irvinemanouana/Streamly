package fr.nocapp.streamly.features.browse.data.repository

import fr.nocapp.streamly.core.model.Anime
import fr.nocapp.streamly.core.network.mapper.toAnime
import fr.nocapp.streamly.features.browse.data.datasource.remote.BrowseRemoteDataSource
import fr.nocapp.streamly.features.browse.domain.repository.BrowseRepository

class BrowseRepositoryImpl(
    private val remoteDataSource: BrowseRemoteDataSource,
) : BrowseRepository {

    override suspend fun searchAnime(query: String): Result<List<Anime>> = runCatching {
        remoteDataSource.searchAnime(query).map { it.toAnime() }
    }

    override suspend fun getAnimeByGenre(genreId: Int): Result<List<Anime>> = runCatching {
        remoteDataSource.getAnimeByGenre(genreId).map { it.toAnime() }
    }
}