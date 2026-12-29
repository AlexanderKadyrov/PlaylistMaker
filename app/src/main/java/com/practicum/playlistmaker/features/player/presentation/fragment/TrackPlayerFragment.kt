package com.practicum.playlistmaker.features.player.presentation.fragment

import android.os.Bundle
import android.view.View
import androidx.core.os.BundleCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.core.delegates.viewBinding
import com.practicum.playlistmaker.core.domain.model.Track
import com.practicum.playlistmaker.databinding.FragmentTrackPlayerBinding
import com.practicum.playlistmaker.features.player.presentation.vm.TrackPlayerState
import com.practicum.playlistmaker.features.player.presentation.vm.TrackPlayerViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf

class TrackPlayerFragment : Fragment(R.layout.fragment_track_player) {

    private val viewModel by viewModel<TrackPlayerViewModel> {
        val track = BundleCompat.getParcelable(
            requireArguments(),
            Track.TRACK_INTENT_EXTRA,
            Track::class.java
        ) ?: error("Track must be passed to TrackPlayerFragment")
        parametersOf(track)
    }

    private val binding by viewBinding(FragmentTrackPlayerBinding::bind)

    override fun onPause() {
        viewModel.onPause()
        super.onPause()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureUI()
        observeViewModel()
    }

    private fun configureUI() = with(binding) {
        toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        playPauseButton.setOnClickListener {
            viewModel.playbackControl()
        }
    }

    private fun observeViewModel() {
        viewModel.trackModelState.observe(viewLifecycleOwner) { track ->
            render(track)
        }
        viewModel.trackPlayerState.observe(viewLifecycleOwner) { state ->
            render(state)
        }
    }

    private fun render(track: Track) = with(binding) {
        trackNameTextView.text = track.trackName
        trackArtistNameTextView.text = track.artistName

        trackDurationValueTextView.text = track.convertTrackTimeString()

        val collectionName = track.collectionName.orEmpty()
        trackAlbumValueTextView.text = collectionName
        trackAlbumValueTextView.isVisible = collectionName.isNotEmpty()
        trackAlbumNameTextView.isVisible = collectionName.isNotEmpty()

        val trackYear = track.convertTrackYearString().orEmpty()
        trackYearValueTextView.text = trackYear
        trackYearValueTextView.isVisible = trackYear.isNotEmpty()
        trackYearNameTextView.isVisible = trackYear.isNotEmpty()

        trackGenreValueTextView.text = track.primaryGenreName
        trackCountryValueTextView.text = track.country

        Glide.with(this@TrackPlayerFragment)
            .load(track.artworkUrl())
            .placeholder(R.drawable.ic_track_placeholder)
            .transform(RoundedCorners(10))
            .into(trackCoverImageView)
    }

    private fun render(state: TrackPlayerState) = with(binding) {
        trackTimeValueTextView.text = state.currentPosition ?: getString(R.string.track_time_zero)
        playPauseButton.isEnabled = state.isPlayButtonEnabled
        playPauseButton.isChecked = state.isPlaying
    }
}