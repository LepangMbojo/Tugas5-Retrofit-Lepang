package com.example.tugasretrofit.network

import com.example.tugasretrofit.model.LoginRequest
import com.example.tugasretrofit.model.LoginResponse
import com.example.tugasretrofit.model.User
import com.example.tugasretrofit.model.ApiResponse
import com.example.tugasretrofit.model.Pasien
import com.example.tugasretrofit.model.PasienRequest

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.GET
import retrofit2.http.Header



interface ApiService {
    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @GET("pasien")
    suspend fun getPasien(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Pasien>>>

    @POST("pasien")
    suspend fun tambahPasien(
        @Header("Authorization") token: String,
        @Body request: PasienRequest
    ): Response<ApiResponse<Pasien>> // Return type sesuaikan dengan struktur JSON balasan dari server

}