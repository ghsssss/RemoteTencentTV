package com.example.remotelite

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class TvActivity : AppCompatActivity() {

    private val prefs by lazy { Prefs(this) }

    private val installLauncher = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@registerForActivityResult
        val intent = Intent(Intent.ACTION_INSTALL_PACKAGE, uri).apply {
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivity(intent)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tv)

        val status = findViewById<TextView>(R.id.status)
        val btnOpen = findViewById<Button>(R.id.btn_open)
        val btnSettings = findViewById<Button>(R.id.btn_settings)

        val pkg = prefs.targetPackage
        val installed = isInstalled(pkg)

        status.text = if (installed) {
            "已安装：$pkg\n按 OK 直接打开"
        } else {
            "未安装：$pkg\n请点击按钮，从 U 盘/存储选择\n腾讯视频HD(车机版) APK 进行安装"
        }
        btnOpen.setText(if (installed) R.string.open_app else R.string.install_apk)

        btnOpen.setOnClickListener {
            if (isInstalled(prefs.targetPackage)) {
                launchApp(prefs.targetPackage)
            } else {
                pickAndInstall()
            }
        }
        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    private fun isInstalled(pkg: String): Boolean =
        packageManager.getLaunchIntentForPackage(pkg) != null

    private fun launchApp(pkg: String) {
        val intent = packageManager.getLaunchIntentForPackage(pkg)
        if (intent != null) {
            startActivity(intent)
        }
    }

    private fun pickAndInstall() {
        installLauncher.launch(arrayOf("application/vnd.android.package-archive"))
    }
}
