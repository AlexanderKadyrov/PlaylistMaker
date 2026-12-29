package com.practicum.playlistmaker.features.media.presentation.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.core.delegates.viewBinding
import com.practicum.playlistmaker.databinding.FragmentMediaBinding
import com.practicum.playlistmaker.features.media.presentation.adapter.TrackMediaPagerAdapter

class MediaFragment : Fragment(R.layout.fragment_media) {

    private val binding by viewBinding(FragmentMediaBinding::bind)

    private var tabMediator: TabLayoutMediator? = null

    override fun onDestroyView() {
        tabMediator?.detach()
        tabMediator = null
        super.onDestroyView()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureUI()
    }

    private fun configureUI() = with(binding) {
        viewPager.adapter = TrackMediaPagerAdapter(
            fragmentManager = childFragmentManager,
            lifecycle = viewLifecycleOwner.lifecycle
        )

        tabMediator = TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            when (position) {
                0 -> tab.text = getString(R.string.track_favorite)
                1 -> tab.text = getString(R.string.track_playlist)
            }
        }.also { it.attach() }
    }
}