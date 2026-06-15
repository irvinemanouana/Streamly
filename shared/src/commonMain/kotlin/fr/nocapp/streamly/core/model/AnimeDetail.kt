package fr.nocapp.streamly.core.model

data class AnimeDetail(
    val id: Int,
    val title: String,
    val titleOriginal: String,
    val imageUrl: String,
    val synopsis: String,
    val score: Double?,
    val rank: Int?,
    val popularity: Int?,
    val type: String?,
    val episodes: Int?,
    val status: String?,
    val season: String?,
    val year: Int?,
    val genres: List<String>,
    val studios: List<String>,
    val trailerYoutubeId: String?,
)