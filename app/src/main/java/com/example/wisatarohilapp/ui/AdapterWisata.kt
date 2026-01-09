package com.example.wisatarohilapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.wisatarohilapp.R
import com.example.wisatarohilapp.Wisata
import java.text.NumberFormat
import java.util.Locale

class AdapterWisata(
    private var items: List<Wisata>,
    private val onClick: (Wisata) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val MODE_LIST = 0
        const val MODE_GRID = 1
        const val MODE_CARD = 2
    }

    private var mode: Int = MODE_CARD

    private val numberId = NumberFormat.getNumberInstance(Locale("in", "ID"))

    fun setMode(newMode: Int) {
        mode = newMode
        notifyDataSetChanged()
    }

    fun submit(newItems: List<Wisata>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int = mode

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inf = LayoutInflater.from(parent.context)
        return when (viewType) {
            MODE_LIST -> WisataVH(inf.inflate(R.layout.item_wisata_list, parent, false))
            MODE_GRID -> WisataVH(inf.inflate(R.layout.item_wisata_grid, parent, false))
            else -> WisataVH(inf.inflate(R.layout.item_wisata_card, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = items[position]
        val vh = holder as WisataVH

        vh.img.setImageResource(item.gambar)
        vh.nama.text = item.nama
        vh.lokasi.text = item.lokasi

        // Contoh: "4,7 • 1.034 ulasan"
        val ulasanFormatted = numberId.format(item.ulasan)
        vh.rating.text = "${item.rating} • $ulasanFormatted ulasan"

        vh.root.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size

    class WisataVH(view: View) : RecyclerView.ViewHolder(view) {
        val root: View = view
        val img: ImageView = view.findViewById(R.id.imgWisata)
        val nama: TextView = view.findViewById(R.id.tvNamaWisata)
        val lokasi: TextView = view.findViewById(R.id.tvLokasiWisata)
        val rating: TextView = view.findViewById(R.id.tvRatingWisata)
    }
}
