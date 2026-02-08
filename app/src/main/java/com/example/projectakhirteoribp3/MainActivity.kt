package com.example.projectakhirteoribp3

import android.content.Intent
import android.content.res.TypedArray
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvWisata: RecyclerView
    private val list = ArrayList<Wisata>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.hide()

        window.apply {
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            statusBarColor = Color.BLACK

            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                decorView.systemUiVisibility = 0
            }
        }

        setContentView(R.layout.activity_main)

        rvWisata = findViewById(R.id.rv_wisata)
        rvWisata.setHasFixedSize(true)

        list.addAll(getListWisata())
        showRecyclerList()
        setupBottomNav()
    }

    private fun setupBottomNav() {
        // Klik Home: Tetap di sini (hanya refresh/scroll ke atas)
        findViewById<ImageView>(R.id.btnHome).setOnClickListener {
            rvWisata.smoothScrollToPosition(0)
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

    private fun getListWisata(): ArrayList<Wisata> {
        val dataName = resources.getStringArray(R.array.nama_wisata)
        val dataDescription = resources.getStringArray(R.array.deskripsi_singkat_wisata)
        val dataPhoto: TypedArray = resources.obtainTypedArray(R.array.gambar_wisata)
        val dataFullDesc = resources.getStringArray(R.array.deskripsi_lengkap_wisata)

        val listWisata = ArrayList<Wisata>()
        for (i in dataName.indices) {
            val wisata = Wisata(
                dataName[i],
                dataDescription[i],
                dataFullDesc[i],
                dataPhoto.getResourceId(i, -1)
            )
            listWisata.add(wisata)
        }
        dataPhoto.recycle()
        return listWisata
    }

    private fun showRecyclerList() {
        rvWisata.layoutManager = LinearLayoutManager(this)
        rvWisata.adapter = WisataAdapter(list)
    }
}