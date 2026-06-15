package fr.nocapp.streamly.features.detail.data.di

import fr.nocapp.streamly.features.detail.data.datasource.remote.DetailRemoteDataSource
import fr.nocapp.streamly.features.detail.data.repository.DetailRepositoryImpl
import fr.nocapp.streamly.features.detail.domain.repository.DetailRepository
import org.koin.dsl.module

val detailDataModule = module {
    factory { DetailRemoteDataSource(get()) }
    single<DetailRepository> { DetailRepositoryImpl(get()) }
}