package com.example.projectakhirteoribp3

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Wisata(
    val nama: String,
    val deskripsiSingkat: String,
    val deskripsiLengkap: String,
    val gambarRes: Int
) : Parcelable