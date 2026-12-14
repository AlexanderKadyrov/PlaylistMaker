package com.practicum.playlistmaker.features.favorite.presentation.fragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.bundle.Bundle
import androidx.fragment.app.Fragment
import com.practicum.playlistmaker.databinding.FragmentTrackFavoriteBinding
import com.practicum.playlistmaker.features.playlist.presentation.fragment.TrackPlaylistFragment

class TrackFavoriteFragment : Fragment() {

    private lateinit var binding: FragmentTrackFavoriteBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding = FragmentTrackFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    companion object {
        fun newInstance() = TrackPlaylistFragment()
    }
}