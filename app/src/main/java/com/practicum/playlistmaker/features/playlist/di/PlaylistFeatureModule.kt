package com.practicum.playlistmaker.features.playlist.di

import com.practicum.playlistmaker.features.playlist.presentation.vm.TrackPlaylistViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val playlistFeatureModule = module {

    viewModel {
        TrackPlaylistViewModel()
    }
}