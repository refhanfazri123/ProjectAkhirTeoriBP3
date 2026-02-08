package com.example.projectakhirteoribp3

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
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ManageWisataActivity : AppCompatActivity() {

    private lateinit var rvManage: RecyclerView
    private val list = ArrayList<Wisata>()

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

        setContentView(R.layout.activity_manage_wisata)

        rvManage = findViewById(R.id.rv_manage_wisata)
        rvManage.setHasFixedSize(true)

        // Mengambil data wisata
        list.addAll(getListWisata())
        showRecyclerList()

        // REVISI: Tombol Tambah (+)
        findViewById<FloatingActionButton>(R.id.fab_add).setOnClickListener {
            Toast.makeText(this, "Fitur Tambah Wisata akan segera hadir!", Toast.LENGTH_SHORT).show()
        }

        // Navigasi Kembali ke Dashboard Admin
        findViewById<ImageView>(R.id.btnHomeManage).setOnClickListener {
            finish()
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
        rvManage.layoutManager = LinearLayoutManager(this)
        val adminAdapter = AdminWisataAdapter(list)
        rvManage.adapter = adminAdapter

        // REVISI: Notifikasi Edit dan Hapus
        adminAdapter.setOnItemClickCallback(object : AdminWisataAdapter.OnItemClickCallback {
            override fun onEditClicked(data: Wisata) {
                Toast.makeText(this@ManageWisataActivity, "Fitur Edit Wisata akan segera hadir!", Toast.LENGTH_SHORT).show()
            }

            override fun onDeleteClicked(data: Wisata) {
                Toast.makeText(this@ManageWisataActivity, "Fitur Hapus Wisata akan segera hadir!", Toast.LENGTH_SHORT).show()
            }
        })
    }
}