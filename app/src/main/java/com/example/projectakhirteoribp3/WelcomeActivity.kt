package com.example.projectakhirteoribp3

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Menghilangkan ActionBar agar tidak ada warna ungu di atas
        supportActionBar?.hide()

        // 2. Membuat tampilan fullscreen agar background hitam merata
        window.setFlags(
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )

        setContentView(R.layout.activity_welcome)

        val btnMulai: Button = findViewById(R.id.btnMulai)

        btnMulai.setOnClickListener {
            // Pastikan LoginActivity sudah dibuat di folder yang sama
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}