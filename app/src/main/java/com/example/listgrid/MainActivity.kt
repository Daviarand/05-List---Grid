package com.example.listgrid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.listgrid.ui.theme.ListGridTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListGridTheme {
                HalamanUtama()
            }
        }
    }
}

// Kelas data untuk menyimpan informasi makanan
data class Makanan(
    val nama: String,
    val kategori: String,
    val harga: String,
    val warna: Color
)

// List makanan (data tetap/statis)
val listMakanan = listOf(
    Makanan("Nasi Goreng", "Makanan Utama", "Rp 15.000", Color(0xFFFF6B6B)),
    Makanan("Mie Ayam", "Makanan Utama", "Rp 12.000", Color(0xFFFFD93D)),
    Makanan("Sate Ayam", "Makanan Utama", "Rp 20.000", Color(0xFF4ECDC4)),
    Makanan("Bakso", "Makanan Utama", "Rp 13.000", Color(0xFF95E1D3)),
    Makanan("Gado-Gado", "Sayuran", "Rp 10.000", Color(0xFF6BCB77)),
    Makanan("Rendang", "Makanan Utama", "Rp 25.000", Color(0xFFFF8787)),
    Makanan("Es Teh Manis", "Minuman", "Rp 5.000", Color(0xFFA8E6CF)),
    Makanan("Es Jeruk", "Minuman", "Rp 6.000", Color(0xFFFFDAB9)),
    Makanan("Kopi", "Minuman", "Rp 8.000", Color(0xFF8D6E63)),
    Makanan("Pisang Goreng", "Snack", "Rp 7.000", Color(0xFFFFF4A3)),
    Makanan("Martabak Manis", "Snack", "Rp 18.000", Color(0xFFFFAB91)),
    Makanan("Soto Ayam", "Makanan Utama", "Rp 14.000", Color(0xFFFFCC80))
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanUtama() {
    // Variable untuk menyimpan mode tampilan (false = List, true = Grid)
    var tampilkanGrid by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Daftar Makanan",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFF6B6B),
                    titleContentColor = Color.White
                ),
                actions = {
                    // Tombol untuk ganti tampilan
                    TextButton(onClick = { tampilkanGrid = !tampilkanGrid }) {
                        Text(
                            text = if (tampilkanGrid) "LIST" else "GRID",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            )
        }
    ) { padding ->
        // Cek mode tampilan, kalau grid tampilkan grid, kalau tidak tampilkan list
        if (tampilkanGrid) {
            TampilkanGrid(listMakanan, padding)
        } else {
            TampilkanList(listMakanan, padding)
        }
    }
}

// Fungsi untuk menampilkan dalam bentuk List (ke bawah)
@Composable
fun TampilkanList(makananList: List<Makanan>, padding: PaddingValues) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(makananList) { makanan ->
            ItemMakananList(makanan)
        }
    }
}

// Fungsi untuk menampilkan dalam bentuk Grid (kotak-kotak)
@Composable
fun TampilkanGrid(makananList: List<Makanan>, padding: PaddingValues) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2), // 2 kolom
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(makananList) { makanan ->
            ItemMakananGrid(makanan)
        }
    }
}

// Tampilan item makanan untuk mode List
@Composable
fun ItemMakananList(makanan: Makanan) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Kotak warna sebagai penanda
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .background(makanan.warna, shape = MaterialTheme.shapes.medium)
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Informasi makanan (nama, kategori, harga)
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = makanan.nama,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = makanan.kategori,
                    fontSize = 14.sp,
                    color = Color(0xFF666666)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = makanan.harga,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFFF6B6B)
                )
            }
        }
    }
}

// Tampilan item makanan untuk mode Grid
@Composable
fun ItemMakananGrid(makanan: Makanan) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Kotak warna sebagai penanda
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(makanan.warna, shape = MaterialTheme.shapes.medium)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Informasi makanan (nama, kategori, harga)
            Text(
                text = makanan.nama,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = makanan.kategori,
                fontSize = 12.sp,
                color = Color(0xFF666666)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = makanan.harga,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFFF6B6B)
            )
        }
    }
}