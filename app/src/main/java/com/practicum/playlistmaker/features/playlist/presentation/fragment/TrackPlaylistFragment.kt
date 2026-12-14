package com.practicum.playlistmaker.features.playlist.presentation.fragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.bundle.Bundle
import androidx.fragment.app.Fragment
import com.practicum.playlistmaker.databinding.FragmentTrackPlaylistBinding

class TrackPlaylistFragment : Fragment() {

    private lateinit var binding: FragmentTrackPlaylistBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding = FragmentTrackPlaylistBinding.inflate(inflater, container, false)
        return binding.root
    }

    companion object {
        fun newInstance() = TrackPlaylistFragment()
    }
}