package fr.nocapp.streamly.features.home.domain.di

import fr.nocapp.streamly.features.home.domain.usecase.GetSeasonalAnimeUseCase
import fr.nocapp.streamly.features.home.domain.usecase.GetTopAnimeUseCase
import org.koin.dsl.module

val homeDomainModule = module {
    factory { GetTopAnimeUseCase(get()) }
    factory { GetSeasonalAnimeUseCase(get()) }
}