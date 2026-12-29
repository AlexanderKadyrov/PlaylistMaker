package com.practicum.playlistmaker.features.search.presentation.fragment

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.core.view.isVisible
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.core.delegates.viewBinding
import com.practicum.playlistmaker.core.domain.model.Track
import com.practicum.playlistmaker.core.extensions.hideKeyboard
import com.practicum.playlistmaker.databinding.FragmentTrackSearchBinding
import com.practicum.playlistmaker.features.search.presentation.adapters.TrackSearchConcatAdapter
import com.practicum.playlistmaker.features.search.presentation.vm.TrackSearchState
import com.practicum.playlistmaker.features.search.presentation.vm.TrackSearchViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class TrackSearchFragment : Fragment(R.layout.fragment_track_search) {

    private val viewModel by viewModel<TrackSearchViewModel>()

    private val binding by viewBinding(FragmentTrackSearchBinding::bind)

    private val handler = Handler(Looper.getMainLooper())

    private var isAllowedClick = true

    private val trackSearchConcatAdapter = TrackSearchConcatAdapter(
        onItemClick = { track ->
            if (clickDebounce()) {
                openTrackPlayer(track)
            }
        }
    )

    override fun onDestroyView() = with(binding) {
        handler.removeCallbacksAndMessages(null)
        recyclerView.adapter = null
        isAllowedClick = true
        super.onDestroyView()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureUI()
        observeViewModel()
    }

    private fun configureUI() = with(binding) {
        trackSearchConcatAdapter.connect(recyclerView)

        searchEditText.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus && searchEditText.text.isEmpty()) {
                viewModel.fetchHistoryTrackList()
            }
        }

        searchEditText.doOnTextChanged { charSequence, _, _, _ ->
            val text = charSequence?.toString().orEmpty()
            clearImageView.isVisible = text.isNotEmpty()
            if (text.isNotEmpty()) {
                viewModel.fetchDelayedTrackList(text)
            } else {
                viewModel.clearTrackList()
            }
        }

        clearImageView.setOnClickListener {
            viewModel.clearTrackList()
            searchEditText.text.clear()
            searchEditText.hideKeyboard()
        }
    }

    private fun observeViewModel() {
        viewModel.state.observe(viewLifecycleOwner) { state ->
            render(state)
        }
    }

    private fun render(state: TrackSearchState) = with(binding) {
        recyclerView.isVisible = state !is TrackSearchState.Loading
        progressBar.isVisible = state is TrackSearchState.Loading

        when (state) {
            is TrackSearchState.Loading -> Unit

            is TrackSearchState.Content -> {
                trackSearchConcatAdapter.showTrackList(state.tracks)
            }

            is TrackSearchState.History -> {
                trackSearchConcatAdapter.showStoredTrackList(
                    trackList = state.tracks,
                    onClearHistoryClick = {
                        viewModel.clearStoredTrackList()
                    }
                )
            }

            is TrackSearchState.Empty -> {
                trackSearchConcatAdapter.showTrackListEmptyPlaceholder()
            }

            is TrackSearchState.Error -> {
                val text = searchEditText.text.toString()
                trackSearchConcatAdapter.showTrackListErrorPlaceholder {
                    viewModel.fetchImmediatelyTrackList(text)
                }
            }
        }
    }

    private fun openTrackPlayer(track: Track) {
        viewModel.store(track)
        val args = Bundle().apply {
            putParcelable(Track.TRACK_INTENT_EXTRA, track)
        }
        findNavController().navigate(
            R.id.action_trackSearchFragment_to_trackPlayerFragment,
            args
        )
    }

    private fun clickDebounce(): Boolean {
        val current = isAllowedClick
        if (isAllowedClick) {
            isAllowedClick = false
            handler.postDelayed({ isAllowedClick = true }, CLICK_DEBOUNCE_DELAY)
        }
        return current
    }

    companion object {
        private const val CLICK_DEBOUNCE_DELAY = 1000L
    }
}