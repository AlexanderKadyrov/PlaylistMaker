package com.practicum.playlistmaker.features.player.data.datastore

import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import com.practicum.playlistmaker.features.player.domain.AudioPlayer
import com.practicum.playlistmaker.features.player.domain.AudioPlayerState
import java.util.concurrent.Executors

class AudioPlayerImpl : AudioPlayer {

    private var onChangeState: ((AudioPlayerState) -> Unit)? = null
    private var onChangeCurrentPosition: ((Int) -> Unit)? = null

    private val executor = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())
    private val timerTask = object : Runnable {
        override fun run() {
            onChangeCurrentPosition?.invoke(player.currentPosition)
            handler.postDelayed(this, TIMER_DELAY)
        }
    }

    private var state = AudioPlayerState.DEFAULT
    private var isReleased = false

    private var player = MediaPlayer()

    override fun configure(
        url: String,
        onChangeState: ((AudioPlayerState) -> Unit),
        onChangeCurrentPosition: ((Int) -> Unit)
    ) {
        this.onChangeState = onChangeState
        this.onChangeCurrentPosition = onChangeCurrentPosition
        if (url.isBlank()) {
            return
        }

        executor.execute {
            if (isReleased) {
                return@execute
            }
            try {
                player.setDataSource(url)
                player.setOnPreparedListener {
                    if (!isReleased) {
                        handler.post { changeState(AudioPlayerState.PREPARED) }
                    }
                }
                player.setOnCompletionListener {
                    if (!isReleased) {
                        player.seekTo(0)
                        handler.post { changeState(AudioPlayerState.END) }
                    }
                }
                player.prepareAsync()
            } catch (_: Exception) {

            }
        }
    }

    override fun playbackControl() {
        when (state) {
            AudioPlayerState.PLAYING -> pause()
            AudioPlayerState.PREPARED, AudioPlayerState.PAUSED, AudioPlayerState.END -> start()
            else -> Unit
        }
    }

    override fun onPause() {
        if (state == AudioPlayerState.PLAYING) {
            pause()
        }
    }

    override fun onDestroy() {
        isReleased = true
        handler.removeCallbacks(timerTask)
        val currentState = state
        executor.execute {
            try {
                if (currentState == AudioPlayerState.PLAYING || currentState == AudioPlayerState.PAUSED) {
                    player.stop()
                }
                player.release()
            } catch (_: Exception) {
                
            }
        }
        executor.shutdown()
    }

    private fun start() {
        player.start()
        changeState(AudioPlayerState.PLAYING)
    }

    private fun pause() {
        player.pause()
        changeState(AudioPlayerState.PAUSED)
    }

    private fun changeState(state: AudioPlayerState) {
        when (state) {
            AudioPlayerState.PLAYING -> handler.post(timerTask)
            else -> handler.removeCallbacks(timerTask)
        }
        this.state = state
        onChangeState?.invoke(state)
    }

    companion object {
        private const val TIMER_DELAY = 500L
    }
}