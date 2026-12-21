package com.practicum.playlistmaker.features.playlist.presentation.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.databinding.FragmentTrackPlaylistBinding
import com.practicum.playlistmaker.features.playlist.presentation.vm.TrackPlaylistViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class TrackPlaylistFragment : Fragment() {

    private val viewModel by viewModel<TrackPlaylistViewModel>()

    private var binding: FragmentTrackPlaylistBinding? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return FragmentTrackPlaylistBinding.inflate(inflater, container, false)
            .also { binding = it }
            .root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        showEmptyState()
    }

    private fun showEmptyState() {
        binding?.trackMediaPlaceholder?.apply {
            textView.setText(R.string.track_playlist_empty)
            addButton.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    companion object {
        fun newInstance() = TrackPlaylistFragment()
    }
}