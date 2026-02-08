package com.example.projectakhirteoribp3

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetailWisataActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.hide()

        window.apply {
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            statusBarColor = Color.BLACK
            decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE
        }

        setContentView(R.layout.activity_detail_wisata)

        val wisata = intent.getParcelableExtra<Wisata>("EXTRA_WISATA")
        if (wisata != null) {
            findViewById<ImageView>(R.id.imgDetail).setImageResource(wisata.gambarRes)
            findViewById<TextView>(R.id.tvNamaDetail).text = wisata.nama
            findViewById<TextView>(R.id.tvDescDetail).text = wisata.deskripsiLengkap
        }

        setupBottomNav()
    }

    private fun setupBottomNav() {
        // Klik Home: Kembali ke halaman utama
        findViewById<ImageView>(R.id.btnHome).setOnClickListener {
            finish()
        }

        // Klik Info: Buka AboutActivity
        findViewById<ImageView>(R.id.btnInfo).setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }

        // Klik Profile: Buka ProfilActivity
        findViewById<ImageView>(R.id.btnProfile).setOnClickListener {
            val intent = Intent(this, ProfilActivity::class.java)
            startActivity(intent)
        }
    }
}