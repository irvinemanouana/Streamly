package fr.nocapp.streamly.features.home.di

import fr.nocapp.streamly.features.home.data.di.homeDataModule
import fr.nocapp.streamly.features.home.domain.di.homeDomainModule
import fr.nocapp.streamly.features.home.presentation.di.homePresentationModule

val homeModule = homeDataModule + homeDomainModule + homePresentationModule