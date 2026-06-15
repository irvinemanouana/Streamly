package fr.nocapp.streamly.features.browse.domain.di

import fr.nocapp.streamly.features.browse.domain.usecase.GetAnimeByGenreUseCase
import fr.nocapp.streamly.features.browse.domain.usecase.SearchAnimeUseCase
import org.koin.dsl.module

val browseDomainModule = module {
    factory { SearchAnimeUseCase(get()) }
    factory { GetAnimeByGenreUseCase(get()) }
}