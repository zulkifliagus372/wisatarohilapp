package com.example.wisatarohilapp.ui

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.wisatarohilapp.R
import com.example.wisatarohilapp.WisataData
import com.google.android.material.appbar.MaterialToolbar

class WisataActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_MODE = "extra_mode"
    }

    private lateinit var rvWisata: RecyclerView
    private lateinit var adapter: AdapterWisata

    private var currentMode = AdapterWisata.MODE_CARD

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wisata)

        // Toolbar
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // RecyclerView
        rvWisata = findViewById(R.id.rvWisata)

        val data = WisataData.listDataWisata

        adapter = AdapterWisata(data) { wisata ->
            val i = Intent(this, DetailWisataActivity::class.java)
            i.putExtra(DetailWisataActivity.EXTRA_WISATA, wisata) // Serializable
            startActivity(i)
        }

        rvWisata.adapter = adapter

        // Mode awal dari Home (MainActivity)
        currentMode = intent.getIntExtra(EXTRA_MODE, AdapterWisata.MODE_CARD)
        applyMode(currentMode)
    }

    // Pakai menu yang sama agar bisa switch mode juga dari halaman daftar
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {

            // Tombol back di toolbar
            android.R.id.home -> {
                finish()
                true
            }

            // Switch mode tampilan
            R.id.action_list -> { applyMode(AdapterWisata.MODE_LIST); true }
            R.id.action_grid -> { applyMode(AdapterWisata.MODE_GRID); true }
            R.id.action_card -> { applyMode(AdapterWisata.MODE_CARD); true }

            // Profile
            R.id.action_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun applyMode(mode: Int) {
        currentMode = mode
        adapter.setMode(mode)

        when (mode) {
            AdapterWisata.MODE_GRID -> {
                supportActionBar?.title = "Daftar Wisata (Grid)"
                rvWisata.layoutManager = GridLayoutManager(this, 2)
            }
            AdapterWisata.MODE_LIST -> {
                supportActionBar?.title = "Daftar Wisata (List)"
                rvWisata.layoutManager = LinearLayoutManager(this)
            }
            else -> {
                supportActionBar?.title = "Daftar Wisata (Card)"
                rvWisata.layoutManager = LinearLayoutManager(this)
            }
        }
    }
}
