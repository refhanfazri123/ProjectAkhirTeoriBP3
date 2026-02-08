package com.example.projectakhirteoribp3

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class AdminActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()

        window.apply {
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            statusBarColor = Color.BLACK
            decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE
        }

        setContentView(R.layout.activity_admin)

        // Hubungkan Variabel dengan ID dari XML
        val menuManageWisata: CardView = findViewById(R.id.cardManageWisata)
        val menuUserList: CardView = findViewById(R.id.cardUserList)
        val menuTentang: CardView = findViewById(R.id.cardTentangAplikasi)
        val btnLogout: ImageView = findViewById(R.id.btnLogoutAdmin)
        val btnHome: ImageView = findViewById(R.id.btnHomeAdmin)

        // Navigasi Menu
        menuManageWisata.setOnClickListener {
            startActivity(Intent(this, ManageWisataActivity::class.java))
        }

        menuUserList.setOnClickListener {
            startActivity(Intent(this, UserListActivity::class.java))
        }

        menuTentang.setOnClickListener {
            startActivity(Intent(this, TentangAplikasiActivity::class.java))
        }

        btnLogout.setOnClickListener {
            showLogoutDialog()
        }

        btnHome.setOnClickListener {
            Toast.makeText(this, "Anda sudah di Beranda Admin", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showLogoutDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Logout")
        builder.setMessage("Apakah Anda yakin ingin keluar dari Dashboard Admin?")
        builder.setPositiveButton("Ya") { _, _ ->
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
        builder.setNegativeButton("Batal") { dialog, _ -> dialog.dismiss() }
        builder.show()
    }
}