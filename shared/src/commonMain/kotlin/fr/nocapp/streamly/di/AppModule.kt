package fr.nocapp.streamly.di

import fr.nocapp.streamly.core.network.di.coreNetworkModule
import fr.nocapp.streamly.features.browse.di.browseModule
import fr.nocapp.streamly.features.detail.di.detailModule
import fr.nocapp.streamly.features.home.di.homeModule
import org.koin.dsl.module

val appModule = coreNetworkModule + homeModule + browseModule + detailModule