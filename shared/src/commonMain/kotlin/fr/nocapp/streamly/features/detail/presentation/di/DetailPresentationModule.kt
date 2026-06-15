package fr.nocapp.streamly.features.detail.presentation.di

import fr.nocapp.streamly.features.detail.presentation.screen.DetailViewModel
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.dsl.module

val detailPresentationModule = module {
    viewModel { DetailViewModel(get(), get()) }
}