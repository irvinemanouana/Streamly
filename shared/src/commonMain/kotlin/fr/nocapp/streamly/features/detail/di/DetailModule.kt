package fr.nocapp.streamly.features.detail.di

import fr.nocapp.streamly.features.detail.data.di.detailDataModule
import fr.nocapp.streamly.features.detail.domain.di.detailDomainModule
import fr.nocapp.streamly.features.detail.presentation.di.detailPresentationModule

val detailModule = detailDataModule + detailDomainModule + detailPresentationModule