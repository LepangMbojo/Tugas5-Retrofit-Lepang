package com.example.tugasretrofit

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tugasretrofit.adapter.PasienAdapter
import com.example.tugasretrofit.network.RetrofitClient
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {

    private lateinit var rvPasien: RecyclerView

    companion object {
        const val EXTRA_NAME = "extra_name"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // 1. Tampilkan nama user
        val name = intent.getStringExtra(EXTRA_NAME).orEmpty()
        val tvName = findViewById<TextView>(R.id.tvName)
        tvName.text = if (name.isNotEmpty()) "Halo, $name!" else "Halo!"

        // 2. Setup tombol tambah data
        val btnTambah = findViewById<Button>(R.id.btnTambah)
        btnTambah.setOnClickListener {
            // Berpindah ke halaman TambahPasienActivity
            val intent = Intent(this, TambahPasienActivity::class.java)
            startActivity(intent)
        }

        // 3. Setup tombol logout
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            showLogoutConfirmation()
        }

        // 4. Setup RecyclerView
        rvPasien = findViewById(R.id.rvPasien)
        rvPasien.layoutManager = LinearLayoutManager(this)

        // Panggilan API pertama (Bisa dihapus jika sudah ada di onResume)
        // fetchDataPasien()
    }

    private fun fetchDataPasien() {
        lifecycleScope.launch {
            try {
                // Ambil token dari SharedPreferences
                val prefs = getSharedPreferences("auth", MODE_PRIVATE)
                val token = prefs.getString("token", "").orEmpty()

                // Masukkan token ke parameter getPasien
                val response = RetrofitClient.apiService.getPasien("Bearer $token")

                if (response.isSuccessful) {
                    val listPasien = response.body()?.data

                    if (listPasien != null) {
                        val adapter = PasienAdapter(listPasien)
                        rvPasien.adapter = adapter
                    } else {
                        Toast.makeText(this@HomeActivity, "Data pasien kosong", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@HomeActivity, "Gagal memuat data: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("HomeActivity", "Error: ${e.message}")
                Toast.makeText(this@HomeActivity, "Periksa koneksi internet Anda", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showLogoutConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Logout")
            .setMessage("Apakah Anda yakin ingin keluar?")
            .setPositiveButton("Logout") { dialog, _ ->
                logout()
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun logout() {
        // Hapus token dari SharedPreferences
        val prefs = getSharedPreferences("auth", MODE_PRIVATE)
        prefs.edit().remove("token").apply()

        // Kembali ke MainActivity dan tutup semua Activity di atasnya
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    // Refresh data otomatis setiap kali kembali ke halaman ini
    override fun onResume() {
        super.onResume()
        fetchDataPasien()
    }
}