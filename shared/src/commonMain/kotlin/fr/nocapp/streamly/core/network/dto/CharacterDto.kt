package fr.nocapp.streamly.core.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterListResponse(
    val data: List<CharacterEntryDto> = emptyList()
)

@Serializable
data class CharacterEntryDto(
    val character: CharacterDto? = null,
    val role: String = "",
)

@Serializable
data class CharacterDto(
    @SerialName("mal_id") val malId: Int = 0,
    val name: String = "",
    val images: CharacterImagesDto? = null,
)

@Serializable
data class CharacterImagesDto(
    val jpg: ImageSizeDto? = null,
    val webp: ImageSizeDto? = null,
)