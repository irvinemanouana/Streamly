package fr.nocapp.streamly.features.home.data.repository

import fr.nocapp.streamly.core.model.Anime
import fr.nocapp.streamly.core.network.mapper.toAnime
import fr.nocapp.streamly.features.home.data.datasource.remote.HomeRemoteDataSource
import fr.nocapp.streamly.features.home.domain.repository.HomeRepository

class HomeRepositoryImpl(
    private val remoteDataSource: HomeRemoteDataSource,
) : HomeRepository {

    override suspend fun getTopAnime(): Result<List<Anime>> = runCatching {
        remoteDataSource.getTopAnime().map { it.toAnime() }
    }

    override suspend fun getSeasonalAnime(): Result<List<Anime>> = runCatching {
        remoteDataSource.getSeasonalAnime().map { it.toAnime() }
    }
}