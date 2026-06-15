package fr.nocapp.streamly.features.browse.di

import fr.nocapp.streamly.features.browse.data.di.browseDataModule
import fr.nocapp.streamly.features.browse.domain.di.browseDomainModule
import fr.nocapp.streamly.features.browse.presentation.di.browsePresentationModule

val browseModule = browseDataModule + browseDomainModule + browsePresentationModule