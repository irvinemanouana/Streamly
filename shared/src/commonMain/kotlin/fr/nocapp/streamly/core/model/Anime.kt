package fr.nocapp.streamly.core.model

data class Anime(
    val id: Int,
    val title: String,
    val imageUrl: String,
    val synopsis: String,
    val score: Double?,
    val rank: Int?,
    val type: String?,
    val episodes: Int?,
    val status: String?,
    val genres: List<String>,
)