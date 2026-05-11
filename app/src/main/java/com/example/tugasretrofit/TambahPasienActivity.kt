package com.example.tugasretrofit

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.tugasretrofit.R
import com.example.tugasretrofit.model.PasienRequest
import com.example.tugasretrofit.network.RetrofitClient
import kotlinx.coroutines.launch

class TambahPasienActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_pasien)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etTanggalLahir = findViewById<EditText>(R.id.etTanggalLahir)
        val etJenisKelamin = findViewById<EditText>(R.id.etJenisKelamin)
        val etAlamat = findViewById<EditText>(R.id.etAlamat)
        val etNoTelepon = findViewById<EditText>(R.id.etNoTelepon)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val tanggalLahir = etTanggalLahir.text.toString().trim()
            val jenisKelamin = etJenisKelamin.text.toString().trim()
            val alamat = etAlamat.text.toString().trim()
            val noTelepon = etNoTelepon.text.toString().trim()

            if (nama.isNotEmpty() && tanggalLahir.isNotEmpty() && jenisKelamin.isNotEmpty() &&
                alamat.isNotEmpty() && noTelepon.isNotEmpty()) {
                simpanDataKeApi(nama, tanggalLahir, jenisKelamin, alamat, noTelepon)
            } else {
                Toast.makeText(this, "Form tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun simpanDataKeApi(nama: String, tanggalLahir: String, jenisKelamin: String, alamat: String, noTelepon: String) {
        lifecycleScope.launch {
            try {
                // 1. Ambil token dari SharedPreferences
                val prefs = getSharedPreferences("auth", MODE_PRIVATE)
                val token = prefs.getString("token", "") ?: ""

                // 2. Siapkan data yang mau dikirim
                val requestData = PasienRequest(nama, tanggalLahir, jenisKelamin, alamat, noTelepon)

                // 3. Eksekusi API
                val response = RetrofitClient.apiService.tambahPasien("Bearer $token", requestData)

                if (response.isSuccessful) {
                    Toast.makeText(this@TambahPasienActivity, "Data berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                    finish() // Tutup activity ini dan kembali ke halaman sebelumnya (HomeActivity)
                } else {
                    Toast.makeText(this@TambahPasienActivity, "Gagal: ${response.message()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@TambahPasienActivity, "Error koneksi", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
