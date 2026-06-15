package fr.nocapp.streamly.features.browse.data.di

import fr.nocapp.streamly.features.browse.data.datasource.remote.BrowseRemoteDataSource
import fr.nocapp.streamly.features.browse.data.repository.BrowseRepositoryImpl
import fr.nocapp.streamly.features.browse.domain.repository.BrowseRepository
import org.koin.dsl.module

val browseDataModule = module {
    factory { BrowseRemoteDataSource(get()) }
    single<BrowseRepository> { BrowseRepositoryImpl(get()) }
}