
package com.himasti.himasticore.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.himasti.himasticore.R
import com.himasti.himasticore.model.Pengurus

class PengurusAdapter(
    private val daftarPengurus: ArrayList<Pengurus>,
    private val onItemClick: (Pengurus) -> Unit
) : RecyclerView.Adapter<PengurusAdapter.PengurusViewHolder>() {

    class PengurusViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val tvInisial: TextView = itemView.findViewById(R.id.tvInisial)
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvJabatan: TextView = itemView.findViewById(R.id.tvJabatan)
        val tvNim: TextView = itemView.findViewById(R.id.tvNim)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PengurusViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pengurus, parent, false)

        return PengurusViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PengurusViewHolder,
        position: Int
    ) {
        val pengurus = daftarPengurus[position]

        holder.tvNama.text = pengurus.nama
        holder.tvJabatan.text = pengurus.jabatan
        holder.tvNim.text = pengurus.nim

        // Membuat inisial dari nama
        holder.tvInisial.text = pengurus.nama
            .split(" ")
            .take(2)
            .mapNotNull { it.firstOrNull()?.toString() }
            .joinToString("")
            .uppercase()

        // Klik item anggota
        holder.itemView.setOnClickListener {
            onItemClick(pengurus)
        }
    }

    override fun getItemCount(): Int {
        return daftarPengurus.size
    }
}
