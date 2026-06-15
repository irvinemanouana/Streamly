package fr.nocapp.streamly.features.detail.domain.di

import fr.nocapp.streamly.features.detail.domain.usecase.GetAnimeCharactersUseCase
import fr.nocapp.streamly.features.detail.domain.usecase.GetAnimeDetailUseCase
import org.koin.dsl.module

val detailDomainModule = module {
    factory { GetAnimeDetailUseCase(get()) }
    factory { GetAnimeCharactersUseCase(get()) }
}