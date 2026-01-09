package com.example.wisatarohilapp.ui

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.example.wisatarohilapp.R
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Wisata Rohil"
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {

            // Dari Home, menu ini membuka WisataActivity dengan mode tampilan
            R.id.action_list -> { openWisata(AdapterWisata.MODE_LIST); true }
            R.id.action_grid -> { openWisata(AdapterWisata.MODE_GRID); true }
            R.id.action_card -> { openWisata(AdapterWisata.MODE_CARD); true }

            R.id.action_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun openWisata(mode: Int) {
        val i = Intent(this, WisataActivity::class.java)
        i.putExtra(WisataActivity.EXTRA_MODE, mode)
        startActivity(i)
    }
}
