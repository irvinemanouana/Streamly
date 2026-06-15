package fr.nocapp.streamly.core.network.mapper

import fr.nocapp.streamly.core.model.Anime
import fr.nocapp.streamly.core.model.AnimeCharacter
import fr.nocapp.streamly.core.model.AnimeDetail
import fr.nocapp.streamly.core.network.dto.AnimeDto
import fr.nocapp.streamly.core.network.dto.CharacterEntryDto

fun AnimeDto.toAnime(): Anime = Anime(
    id = malId,
    title = titleEnglish?.takeIf { it.isNotBlank() } ?: title,
    imageUrl = images?.webp?.largeImageUrl
        ?: images?.jpg?.largeImageUrl
        ?: images?.jpg?.imageUrl
        ?: "",
    synopsis = synopsis?.trim() ?: "",
    score = score,
    rank = rank,
    type = type,
    episodes = episodes,
    status = status,
    genres = genres.map { it.name },
)

fun AnimeDto.toAnimeDetail(): AnimeDetail = AnimeDetail(
    id = malId,
    title = titleEnglish?.takeIf { it.isNotBlank() } ?: title,
    titleOriginal = title,
    imageUrl = images?.webp?.largeImageUrl
        ?: images?.jpg?.largeImageUrl
        ?: images?.jpg?.imageUrl
        ?: "",
    synopsis = synopsis?.trim() ?: "",
    score = score,
    rank = rank,
    popularity = popularity,
    type = type,
    episodes = episodes,
    status = status,
    season = season,
    year = year,
    genres = genres.map { it.name },
    studios = studios.map { it.name },
    trailerYoutubeId = trailer?.youtubeId,
)

fun CharacterEntryDto.toAnimeCharacter(): AnimeCharacter = AnimeCharacter(
    id = character?.malId ?: 0,
    name = character?.name ?: "",
    imageUrl = character?.images?.webp?.imageUrl
        ?: character?.images?.jpg?.imageUrl
        ?: "",
    role = role,
)