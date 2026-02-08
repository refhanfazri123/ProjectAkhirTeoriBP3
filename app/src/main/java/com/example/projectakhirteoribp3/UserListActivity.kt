package com.example.projectakhirteoribp3

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class UserListActivity : AppCompatActivity() {

    private lateinit var rvUser: RecyclerView
    private val list = ArrayList<User>()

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

        setContentView(R.layout.activity_user_list)

        // Inisialisasi RecyclerView
        rvUser = findViewById(R.id.rvUserList)
        rvUser.setHasFixedSize(true)
        rvUser.layoutManager = LinearLayoutManager(this)

        // Tambahkan Data User Statis
        list.add(User("admin@gmail.com", "Admin"))
        list.add(User("user@gmail.com", "User"))

        // Set Adapter
        val adapter = UserAdapter(list)
        rvUser.adapter = adapter

        // Navigasi Kembali ke Dashboard Admin
        findViewById<ImageView>(R.id.btnHomeUserList).setOnClickListener {
            finish()
        }
    }
}