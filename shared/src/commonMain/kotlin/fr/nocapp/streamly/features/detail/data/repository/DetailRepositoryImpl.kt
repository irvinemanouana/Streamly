package fr.nocapp.streamly.features.detail.data.repository

import fr.nocapp.streamly.core.model.AnimeCharacter
import fr.nocapp.streamly.core.model.AnimeDetail
import fr.nocapp.streamly.core.network.mapper.toAnimeCharacter
import fr.nocapp.streamly.core.network.mapper.toAnimeDetail
import fr.nocapp.streamly.features.detail.data.datasource.remote.DetailRemoteDataSource
import fr.nocapp.streamly.features.detail.domain.repository.DetailRepository

class DetailRepositoryImpl(
    private val remoteDataSource: DetailRemoteDataSource,
) : DetailRepository {

    override suspend fun getAnimeDetail(malId: Int): Result<AnimeDetail> = runCatching {
        remoteDataSource.getAnimeDetail(malId).toAnimeDetail()
    }

    override suspend fun getAnimeCharacters(malId: Int): Result<List<AnimeCharacter>> =
        runCatching {
            remoteDataSource.getAnimeCharacters(malId)
                .take(20)
                .map { it.toAnimeCharacter() }
        }
}