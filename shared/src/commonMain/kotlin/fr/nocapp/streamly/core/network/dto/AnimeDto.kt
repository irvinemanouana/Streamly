package fr.nocapp.streamly.core.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AnimeListResponse(
    val data: List<AnimeDto> = emptyList()
)

@Serializable
data class AnimeDetailResponse(
    val data: AnimeDto
)

@Serializable
data class AnimeDto(
    @SerialName("mal_id") val malId: Int,
    val title: String = "",
    @SerialName("title_english") val titleEnglish: String? = null,
    val images: ImagesDto? = null,
    val synopsis: String? = null,
    val score: Double? = null,
    val rank: Int? = null,
    val popularity: Int? = null,
    val type: String? = null,
    val episodes: Int? = null,
    val status: String? = null,
    val season: String? = null,
    val year: Int? = null,
    val genres: List<GenreDto> = emptyList(),
    val studios: List<StudioDto> = emptyList(),
    val trailer: TrailerDto? = null,
    val members: Int? = null,
    val favorites: Int? = null,
)

@Serializable
data class ImagesDto(
    val jpg: ImageSizeDto? = null,
    val webp: ImageSizeDto? = null,
)

@Serializable
data class ImageSizeDto(
    @SerialName("image_url") val imageUrl: String? = null,
    @SerialName("large_image_url") val largeImageUrl: String? = null,
    @SerialName("small_image_url") val smallImageUrl: String? = null,
)

@Serializable
data class GenreDto(
    @SerialName("mal_id") val malId: Int = 0,
    val name: String = "",
)

@Serializable
data class StudioDto(
    @SerialName("mal_id") val malId: Int = 0,
    val name: String = "",
)

@Serializable
data class TrailerDto(
    @SerialName("youtube_id") val youtubeId: String? = null,
    val url: String? = null,
    @SerialName("embed_url") val embedUrl: String? = null,
)