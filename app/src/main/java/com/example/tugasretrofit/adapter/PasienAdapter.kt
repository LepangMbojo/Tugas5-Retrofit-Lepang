package com.example.tugasretrofit.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tugasretrofit.R
import com.example.tugasretrofit.model.Pasien

class PasienAdapter(private val listPasien: List<Pasien>) :
    RecyclerView.Adapter<PasienAdapter.PasienViewHolder>() {

    class PasienViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // Sesuaikan id ini dengan yang ada di item_pasien.xml
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaPasien)
        val tvAlamat: TextView = itemView.findViewById(R.id.tvAlamatPasien)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PasienViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pasien, parent, false)
        return PasienViewHolder(view)
    }

    override fun onBindViewHolder(holder: PasienViewHolder, position: Int) {
        val pasien = listPasien[position]
        // Sesuaikan property 'nama' dan 'alamat' dengan yang ada di data class Pasien kamu
        holder.tvNama.text = pasien.nama
        holder.tvAlamat.text = pasien.alamat
    }

    override fun getItemCount(): Int = listPasien.size
}