package com.example.listgrid.data

import androidx.annotation.DrawableRes
import com.example.listgrid.R

data class Food(
    val name: String,
    val category: String,
    val price: String,
    @DrawableRes val img: Int,
)

val listFood = listOf(

    Food("Bakso Sapi", "Makanan Kuah", "Rp.20,000.00",  R.drawable.baksosapi),
    Food("Ketoprak", "Makanan Kacang", "Rp.15,000.00",  R.drawable.ketoprak),
    Food("Nasi Goreng", "Makanan Nasi", "Rp.20,000.00",  R.drawable.nasigoreng),
    Food("Sate Ayam", "Makanan Kuah", "Rp.10,000.00",  R.drawable.sateayam),
    Food("Soto Ayam", "Makanan Kuah", "Rp.15,000.00",  R.drawable.sotoayam),
    Food("Soto Sapi", "Makanan Kuah", "Rp.20,000.00",  R.drawable.sotosapi),
    Food("Rawon", "Makanan Kuah", "Rp.20,000.00",  R.drawable.rawon),
    Food("Nasi Telur", "Makanan Nasi", "Rp.15,000.00",  R.drawable.nasitelur),
    Food("Lotek", "Makanan Nasi", "Rp.10,000.00",  R.drawable.lotek),
    Food("Mie Ayam", "Makanan Mie", "Rp.15,000.00",R.drawable.mieayam)
)

