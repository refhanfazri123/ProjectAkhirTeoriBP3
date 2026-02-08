package com.example.projectakhirteoribp3

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class ProfilActivity : AppCompatActivity() {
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

        setContentView(R.layout.activity_profil)

        // Fungsionalitas Tombol Edit
        findViewById<Button>(R.id.btnEditProfil).setOnClickListener {
            Toast.makeText(this, "Fitur Edit Profil akan segera hadir!", Toast.LENGTH_SHORT).show()
        }

        // Fungsionalitas Tombol Logout dengan Dialog Konfirmasi
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            showLogoutDialog()
        }

        // Navigasi Bawah
        setupBottomNav()
    }

    private fun showLogoutDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Logout")
        builder.setMessage("Apakah Anda yakin ingin keluar dari Dashboard User?")
        builder.setPositiveButton("Ya") { _, _ ->
            // Menampilkan feedback kepada pengguna
            Toast.makeText(this, "Berhasil Keluar", Toast.LENGTH_SHORT).show()

            // PERBAIKAN: Mengarahkan ke LoginActivity dan membersihkan stack activity
            val intent = Intent(this, LoginActivity::class.java)
            // FLAG_ACTIVITY_NEW_TASK dan CLEAR_TASK memastikan user tidak bisa kembali ke profil via tombol back
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
        builder.setNegativeButton("Batal") { dialog, _ ->
            dialog.dismiss()
        }
        builder.show()
    }

    private fun setupBottomNav() {
        // Navigasi ke Halaman Utama (Home)
        findViewById<ImageView>(R.id.btnHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // Navigasi ke Halaman Informasi (About)
        findViewById<ImageView>(R.id.btnInfo).setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
            // Kita tidak memanggil finish() di sini agar user bisa kembali ke profil jika diinginkan
        }

        // Tombol Profile saat ini sudah di ProfilActivity, jadi bisa dikosongkan atau diberi feedback
        findViewById<ImageView>(R.id.btnProfile).setOnClickListener {
            // Sudah di halaman profil
        }
    }
}