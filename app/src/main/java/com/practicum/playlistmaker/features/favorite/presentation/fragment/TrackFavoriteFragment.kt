package com.practicum.playlistmaker.features.favorite.presentation.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.databinding.FragmentTrackFavoriteBinding
import com.practicum.playlistmaker.features.favorite.presentation.vm.TrackFavoriteViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class TrackFavoriteFragment : Fragment() {

    private val viewModel by viewModel<TrackFavoriteViewModel>()

    private var binding: FragmentTrackFavoriteBinding? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return FragmentTrackFavoriteBinding.inflate(inflater, container, false)
            .also { binding = it }
            .root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        showEmptyState()
    }

    private fun showEmptyState() {
        binding?.trackMediaPlaceholder?.apply {
            textView.setText(R.string.track_favorite_empty)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    companion object {
        fun newInstance() = TrackFavoriteFragment()
    }
}