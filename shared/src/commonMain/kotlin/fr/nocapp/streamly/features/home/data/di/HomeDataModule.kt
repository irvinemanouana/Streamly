package fr.nocapp.streamly.features.home.data.di

import fr.nocapp.streamly.features.home.data.datasource.remote.HomeRemoteDataSource
import fr.nocapp.streamly.features.home.data.repository.HomeRepositoryImpl
import fr.nocapp.streamly.features.home.domain.repository.HomeRepository
import org.koin.dsl.module

val homeDataModule = module {
    factory { HomeRemoteDataSource(get()) }
    single<HomeRepository> { HomeRepositoryImpl(get()) }
}