package com.example.tugasretrofit.model

data class Pasien(
    val id: Int,
    val nama: String,
    val tanggal_lahir: String,
    val jenis_kelamin: String,
    val alamat: String,
    val no_telepon: String,
    val createdAt: String,
    val updatedAt: String
)