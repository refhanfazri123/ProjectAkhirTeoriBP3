package com.example.projectakhirteoribp3

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Menghilangkan ActionBar
        supportActionBar?.hide()

        // 2. Fullscreen agar Status Bar mengikuti background (Hilangkan ungu)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )

        setContentView(R.layout.activity_register)

        val btnRegister: Button = findViewById(R.id.btnRegister)
        val tvToLogin: TextView = findViewById(R.id.tvToLogin)

        btnRegister.setOnClickListener {
            // Sini kamu bisa tambahkan logika simpan data jika perlu
            finish() // Menutup halaman register dan kembali ke login
        }

        tvToLogin.setOnClickListener {
            // Langsung finish karena biasanya Register dibuka dari Login
            finish()
        }
    }
}