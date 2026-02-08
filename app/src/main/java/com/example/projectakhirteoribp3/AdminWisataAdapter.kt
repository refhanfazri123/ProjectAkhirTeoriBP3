package com.example.projectakhirteoribp3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdminWisataAdapter(private val listWisata: ArrayList<Wisata>) :
    RecyclerView.Adapter<AdminWisataAdapter.ListViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onEditClicked(data: Wisata)
        fun onDeleteClicked(data: Wisata)
    }

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.img_item_photo)
        val tvName: TextView = itemView.findViewById(R.id.tv_item_name)
        val btnEdit: Button = itemView.findViewById(R.id.btn_edit)
        val btnDelete: Button = itemView.findViewById(R.id.btn_delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wisata_admin, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (nama, _, _, gambar) = listWisata[position]
        holder.imgPhoto.setImageResource(gambar)
        holder.tvName.text = nama

        // Event Klik tombol Edit
        holder.btnEdit.setOnClickListener {
            onItemClickCallback.onEditClicked(listWisata[holder.adapterPosition])
        }

        // Event Klik tombol Hapus
        holder.btnDelete.setOnClickListener {
            onItemClickCallback.onDeleteClicked(listWisata[holder.adapterPosition])
        }
    }

    override fun getItemCount(): Int = listWisata.size
}