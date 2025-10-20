package com.example.listgrid.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.listgrid.R

data class Food(
    @StringRes val name: Int,
    @StringRes val category: Int,
    @StringRes val price: Int,
    @DrawableRes val img: Int,
)

val listFood = listOf(
    Food(R.string.bakso_sapi, R.string.makanan_kuah, R.string.price_20k, R.drawable.baksosapi),
    Food(R.string.ketoprak, R.string.makanan_kacang, R.string.price_15k, R.drawable.ketoprak),
    Food(R.string.nasi_goreng, R.string.makanan_nasi, R.string.price_20k, R.drawable.nasigoreng),
    Food(R.string.sate_ayam, R.string.makanan_kuah, R.string.price_10k, R.drawable.sateayam),
    Food(R.string.soto_ayam, R.string.makanan_kuah, R.string.price_15k, R.drawable.sotoayam),
    Food(R.string.soto_sapi, R.string.makanan_kuah, R.string.price_20k, R.drawable.sotosapi),
    Food(R.string.rawon, R.string.makanan_kuah, R.string.price_20k, R.drawable.rawon),
    Food(R.string.nasi_telur, R.string.makanan_nasi, R.string.price_15k, R.drawable.nasitelur),
    Food(R.string.lotek, R.string.makanan_nasi, R.string.price_10k, R.drawable.lotek),
    Food(R.string.mie_ayam, R.string.makanan_mie, R.string.price_15k, R.drawable.mieayam)
)

