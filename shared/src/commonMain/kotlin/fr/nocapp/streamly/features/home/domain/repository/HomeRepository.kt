package fr.nocapp.streamly.features.home.domain.repository

import fr.nocapp.streamly.core.model.Anime

interface HomeRepository {
    suspend fun getTopAnime(): Result<List<Anime>>
    suspend fun getSeasonalAnime(): Result<List<Anime>>
}