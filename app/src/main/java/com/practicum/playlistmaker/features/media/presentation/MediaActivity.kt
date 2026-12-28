package com.practicum.playlistmaker.features.media.presentation

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayoutMediator
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.core.extensions.configureToolbar
import com.practicum.playlistmaker.databinding.ActivityMediaBinding
import com.practicum.playlistmaker.features.media.presentation.adapter.TrackMediaPagerAdapter

class MediaActivity : AppCompatActivity() {

    private val binding by lazy { ActivityMediaBinding.inflate(layoutInflater) }

    private val tabMediator by lazy {
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            when (position) {
                0 -> tab.text = getString(R.string.track_favorite)
                1 -> tab.text = getString(R.string.track_playlist)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        configureToolbar()
        configureUI()
    }

    private fun configureUI() = with(binding) {
        binding.viewPager.adapter = TrackMediaPagerAdapter(
            fragmentManager = supportFragmentManager,
            lifecycle = lifecycle
        )
        tabMediator.attach()
    }

    override fun onDestroy() {
        super.onDestroy()
        tabMediator.detach()
    }
}