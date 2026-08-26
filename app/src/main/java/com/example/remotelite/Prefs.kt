package com.example.remotelite

import android.content.Context
import android.content.SharedPreferences

class Prefs(ctx: Context) {
    private val sp: SharedPreferences = ctx.getSharedPreferences("remotelite", Context.MODE_PRIVATE)

    var targetPackage: String
        get() = sp.getString("target_package", "com.tencent.qqlivepad")
            ?: "com.tencent.qqlivepad"
        set(value) = sp.edit().putString("target_package", value.ifBlank { "com.tencent.qqlivepad" }).apply()

    var helperEnabled: Boolean
        get() = sp.getBoolean("helper_enabled", false)
        set(value) = sp.edit().putBoolean("helper_enabled", value).apply()

    var menuPlayPause: Boolean
        get() = sp.getBoolean("menu_play_pause", true)
        set(value) = sp.edit().putBoolean("menu_play_pause", value).apply()

    var volumeOnDpad: Boolean
        get() = sp.getBoolean("volume_on_dpad", false)
        set(value) = sp.edit().putBoolean("volume_on_dpad", value).apply()
}
