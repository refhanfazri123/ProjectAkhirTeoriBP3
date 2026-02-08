package com.example.projectakhirteoribp3

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WisataAdapter(private val listWisata: ArrayList<Wisata>) :
    RecyclerView.Adapter<WisataAdapter.ListViewHolder>() {

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.imgWisata)
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaWisata)
        val tvDesc: TextView = itemView.findViewById(R.id.tvDescSingkat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_wisata, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (nama, descSingkat, descLengkap, gambar) = listWisata[position]
        holder.imgPhoto.setImageResource(gambar)
        holder.tvNama.text = nama
        holder.tvDesc.text = descSingkat

        // Event Klik untuk pindah ke Detail
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailWisataActivity::class.java)
            intent.putExtra("EXTRA_WISATA", listWisata[position])
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = listWisata.size
}