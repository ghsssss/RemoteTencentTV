package com.example.remotelite

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    private lateinit var prefs: Prefs

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        prefs = Prefs(this)

        val etPkg = findViewById<EditText>(R.id.et_package)
        val swHelper = findViewById<CheckBox>(R.id.sw_helper)
        val swMenu = findViewById<CheckBox>(R.id.sw_menu)
        val swVolume = findViewById<CheckBox>(R.id.sw_volume)
        val btnSave = findViewById<Button>(R.id.btn_save)

        etPkg.setText(prefs.targetPackage)
        swHelper.isChecked = prefs.helperEnabled
        swMenu.isChecked = prefs.menuPlayPause
        swVolume.isChecked = prefs.volumeOnDpad

        btnSave.setOnClickListener {
            prefs.targetPackage = etPkg.text.toString().trim()
            prefs.helperEnabled = swHelper.isChecked
            prefs.menuPlayPause = swMenu.isChecked
            prefs.volumeOnDpad = swVolume.isChecked

            // 跳转到系统无障碍设置，让用户手动开启本服务
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            finish()
        }
    }
}
