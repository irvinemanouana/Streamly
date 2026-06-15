package fr.nocapp.streamly

import fr.nocapp.streamly.di.appModule
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(appDeclaration: KoinAppDeclaration = {}): KoinApplication = startKoin {
    appDeclaration()
    modules(appModule)
}

fun initKoin() {
    stopKoin()
    initKoin {}
}