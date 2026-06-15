package fr.nocapp.streamly.core.network.di

import fr.nocapp.streamly.core.network.JikanApiService
import fr.nocapp.streamly.core.network.createHttpClient
import org.koin.dsl.module

val coreNetworkModule = module {
    single { createHttpClient() }
    single { JikanApiService(get()) }
}