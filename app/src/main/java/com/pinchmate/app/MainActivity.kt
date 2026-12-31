package com.pinchmate.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 64)
        }

        val title = TextView(this).apply {
            text = "PinchMate"
            textSize = 26f
        }

        val desc = TextView(this).apply {
            text = "Aktifkan izin Overlay dan Aksesibilitas agar layanan dapat berjalan."
            setPadding(0, 24, 0, 48)
        }

        val overlayBtn = Button(this).apply {
            text = "Buka Izin Overlay"
            setOnClickListener {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            }
        }

        val accessibilityBtn = Button(this).apply {
            text = "Buka Pengaturan Aksesibilitas"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        root.addView(title)
        root.addView(desc)
        root.addView(overlayBtn)
        root.addView(accessibilityBtn)

        setContentView(root)
    }
}
