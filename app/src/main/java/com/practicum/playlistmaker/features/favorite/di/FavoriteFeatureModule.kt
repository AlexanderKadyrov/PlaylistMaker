package com.practicum.playlistmaker.features.favorite.di

import com.practicum.playlistmaker.features.favorite.presentation.vm.TrackFavoriteViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val favoriteFeatureModule = module {

    viewModel {
        TrackFavoriteViewModel()
    }
}