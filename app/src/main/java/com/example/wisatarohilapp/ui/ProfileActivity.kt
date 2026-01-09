package com.example.wisatarohilapp.ui

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.example.wisatarohilapp.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Profile Developer"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Isi biodata (silakan ganti sesuai data Anda)
        binding.tvNama.text = "Nama: Zulkifli Agus"
        binding.tvTtl.text = "Tempat/Tanggal Lahir: Batu Panjang, 12-08-2005"
        binding.tvEmail.text = "Email: zulkifliagus372@gmail.com"
        binding.tvHp.text = "Nomor HP: 082390694731"
        binding.tvAlamat.text = "Alamat: Gang Abdul Muluk, Jalan Antara, Bengkalis"
        binding.tvKelas.text = "Kelas: RPL 5A"
        binding.tvProdi.text = "Prodi: Rekayasa Perangkat Lunak"
        binding.tvJurusan.text = "Jurusan: Teknik Informatika"
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
