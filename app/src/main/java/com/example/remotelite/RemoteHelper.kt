package com.example.remotelite

import android.accessibilityservice.AccessibilityService
import android.media.AudioManager
import android.view.KeyEvent

class RemoteHelper : AccessibilityService() {

    private val audio by lazy { getSystemService(AUDIO_SERVICE) as AudioManager }

    override fun onKeyEvent(event: KeyEvent): Boolean {
        if (event.action != KeyEvent.ACTION_DOWN) return false

        val prefs = Prefs(this)
        if (!prefs.helperEnabled) return false

        return when (event.keyCode) {
            KeyEvent.KEYCODE_MENU -> {
                if (prefs.menuPlayPause) {
                    dispatchMedia(KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE)
                    true
                } else {
                    false
                }
            }
            KeyEvent.KEYCODE_DPAD_UP -> {
                if (prefs.volumeOnDpad) {
                    audio.adjustStreamVolume(
                        AudioManager.STREAM_MUSIC,
                        AudioManager.ADJUST_RAISE,
                        AudioManager.FLAG_SHOW_UI
                    )
                    true
                } else {
                    false
                }
            }
            KeyEvent.KEYCODE_DPAD_DOWN -> {
                if (prefs.volumeOnDpad) {
                    audio.adjustStreamVolume(
                        AudioManager.STREAM_MUSIC,
                        AudioManager.ADJUST_LOWER,
                        AudioManager.FLAG_SHOW_UI
                    )
                    true
                } else {
                    false
                }
            }
            else -> false
        }
    }

    private fun dispatchMedia(keyCode: Int) {
        audio.dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, keyCode))
        audio.dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_UP, keyCode))
    }

    override fun onAccessibilityEvent(event: android.view.accessibility.AccessibilityEvent?) {}

    override fun onInterrupt() {}
}
