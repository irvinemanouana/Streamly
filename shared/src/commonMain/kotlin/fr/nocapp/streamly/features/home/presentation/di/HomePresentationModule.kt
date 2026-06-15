package fr.nocapp.streamly.features.home.presentation.di

import fr.nocapp.streamly.features.home.presentation.screen.HomeViewModel
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.dsl.module

val homePresentationModule = module {
    viewModel { HomeViewModel(get(), get()) }
}