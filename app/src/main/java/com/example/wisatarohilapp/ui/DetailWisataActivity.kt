package com.example.wisatarohilapp.ui

import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.wisatarohilapp.R
import com.example.wisatarohilapp.Wisata
import com.google.android.material.appbar.MaterialToolbar
import java.text.NumberFormat
import java.util.Locale

class DetailWisataActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_WISATA = "extra_wisata"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_wisata)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val wisata = intent.getSerializableExtra(EXTRA_WISATA) as? Wisata
        if (wisata == null) {
            finish()
            return
        }

        supportActionBar?.title = wisata.nama

        val img = findViewById<ImageView>(R.id.imgWisata)
        val tvNama = findViewById<TextView>(R.id.tvNamaWisata)
        val tvLokasi = findViewById<TextView>(R.id.tvLokasiWisata)
        val tvRating = findViewById<TextView>(R.id.tvRatingWisata)
        val tvDetail = findViewById<TextView>(R.id.tvDetailWisata)

        img.setImageResource(wisata.gambar)
        tvNama.text = wisata.nama
        tvLokasi.text = wisata.lokasi

        val numberId = NumberFormat.getNumberInstance(Locale("in", "ID"))
        tvRating.text = "${wisata.rating} • ${numberId.format(wisata.ulasan)} ulasan"

        tvDetail.text = wisata.detail
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> { onBackPressedDispatcher.onBackPressed(); true }
            else -> super.onOptionsItemSelected(item)
        }
    }
}


//1. listview, gridview, dan cardview
//- ListView: menampilkan data dalam bentuk daftar vertikal (baris per baris). Cocok untuk data panjang seperti kontak, chat, daftar produk.
//- GridView: menampilkan data dalam bentuk grid (baris–kolom). Cocok untuk galeri foto, katalog ikon/produk.
//- CardView: tampilan “kartu” (card) untuk satu item data agar terlihat rapi dan modern (ada radius/rounded, elevation/ bayangan). Biasanya dipakai untuk list/grid yang lebih informatif.
//
//2. sensor lokasi gps
//GPS/lokasi adalah fitur yang membuat aplikasi bisa mengetahui posisi perangkat sehingga pengalaman menjadi kontekstual (mis. navigasi, cek lokasi, tracking). Di Android, akses lokasi dipermudah melalui Location API di Google Play services (mis. Fused Location Provider).
//
//3. arsitetur MVVM
//MVVM (Model–View–ViewModel) adalah pola arsitektur yang memisahkan UI logic dari business logic supaya kode lebih rapi, mudah dirawat, dan lebih aman dari Activity/Fragment terlalu gemuk.
//- live Data (inti dari MVVM)
//LiveData adalah “observable data holder”: View bisa mengamati perubahan data, dan UI akan update saat data berubah tanpa coupling yang berlebihan.