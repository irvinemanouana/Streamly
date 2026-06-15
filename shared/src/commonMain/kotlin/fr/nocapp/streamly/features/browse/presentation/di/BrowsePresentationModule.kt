package fr.nocapp.streamly.features.browse.presentation.di

import fr.nocapp.streamly.features.browse.presentation.screen.BrowseViewModel
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.dsl.module

val browsePresentationModule = module {
    viewModel { BrowseViewModel(get(), get()) }
}