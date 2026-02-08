package com.example.projectakhirteoribp3

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TentangAplikasiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()

        // Set Status Bar Hitam
        window.apply {
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            statusBarColor = Color.BLACK
            decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE
        }

        setContentView(R.layout.activity_tentang_aplikasi)

        // Tombol Edit Konten
        val btnEdit: Button = findViewById(R.id.btnEditTentang)
        btnEdit.setOnClickListener {
            Toast.makeText(this, "Fitur Edit Tentang Aplikasi akan segera hadir!", Toast.LENGTH_SHORT).show()
        }

        // Tombol Home Navigasi Bawah
        val btnHome: ImageView = findViewById(R.id.btnHomeTentang)
        btnHome.setOnClickListener {
            finish() // Kembali ke Dashboard Admin
        }
    }
}