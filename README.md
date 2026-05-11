# Tugas 5 - Aplikasi Kelola Data Pasien (Retrofit)

Aplikasi Android berbasis Kotlin yang mengimplementasikan **RESTful API** menggunakan *library* **Retrofit**. Aplikasi ini dibuat untuk mendemonstrasikan proses autentikasi (Login) dan operasi dasar pengolahan data (Melihat dan Menambah data Pasien) dari server.

## 🚀 Fitur Utama

- **Sistem Autentikasi (Login):** Menggunakan Bearer Token yang disimpan secara aman secara lokal menggunakan `SharedPreferences`.
- **Tampil Data (Read):** Mengambil daftar pasien dari server API dan menampilkannya dalam bentuk *list* menggunakan `RecyclerView`.
- **Tambah Data (Create):** Mengirim data pasien baru (Nama, Alamat, Jenis Kelamin, No. Telepon, Tanggal Lahir) ke *database* server via HTTP POST request.
- **Auto-Refresh:** Daftar pasien akan otomatis diperbarui setiap kali pengguna selesai menambahkan data baru.
- **Logout:** Menghapus sesi/token pengguna dan mengembalikan pengguna ke halaman Login.

## 🛠️ Teknologi & Library yang Digunakan

- **Bahasa Pemrograman:** [Kotlin](https://kotlinlang.org/)
- **Arsitektur UI:** XML Layouts & View Binding / `findViewById`
- **Networking:** - [Retrofit2](https://square.github.io/retrofit/) (REST API Client)
  - [Gson Converter](https://github.com/google/gson) (JSON Parsing)
  - [OkHttp3 Logging Interceptor](https://github.com/square/okhttp/tree/master/okhttp-logging-interceptor) (Monitoring Network/Debugging)
- **Asynchronous Programming:** Kotlin Coroutines (`lifecycleScope`)
- **Komponen UI Utama:** `RecyclerView`, `CardView`, `AlertDialog`

## 📂 Struktur Endpoint API (Referensi)

Aplikasi ini terhubung ke *Base URL*: `https://api.pahrul.my.id/api/`

| HTTP Method | Endpoint | Keterangan | Autentikasi |
| :--- | :--- | :--- | :--- |
| `POST` | `/login` | Memvalidasi user dan mendapatkan Token | ❌ Tidak |
| `GET` | `/pasien` | Mengambil seluruh data list pasien | ✅ Bearer Token |
| `POST` | `/pasien` | Menyimpan data pasien baru | ✅ Bearer Token |

## 💻 Cara Menjalankan Project (Instalasi)

1. *Clone repository* ini ke komputer lokal kamu:
   ```bash
   git clone [https://github.com/LepangMbojo/Tugas5-Retrofit-Lepang.git](https://github.com/LepangMbojo/Tugas5-Retrofit-Lepang.git)
   ```
2. Buka folder project menggunakan Android Studio.
3. Tunggu hingga proses Gradle Sync selesai sepenuhnya.
4. Siapkan Emulator (AVD) atau sambungkan perangkat Android fisik via USB/Wireless Debugging.
5. Klik tombol Run (Ikon Segitiga Hijau) atau tekan Shift + F10.
6. Pastikan perangkat terhubung ke internet saat mencoba fitur Login dan sinkronisasi data pasien.

## Dokumentaai SS Hasil
<img width="303" height="502" alt="image" src="https://github.com/user-attachments/assets/4ef8a725-4eb2-465e-822b-b01dbdeeec3c" />
<img width="306" height="540" alt="image" src="https://github.com/user-attachments/assets/3120ec1c-81fa-46fa-a7c9-3be265e37d3c" />
<img width="302" height="502" alt="image" src="https://github.com/user-attachments/assets/c3691764-99a9-4267-ba97-652ec6f857e8" />
<img width="303" height="503" alt="image" src="https://github.com/user-attachments/assets/5e23285f-4fbb-4dd7-bd8a-971fe848a6b7" />
<img width="306" height="540" alt="image" src="https://github.com/user-attachments/assets/e6aabd21-4b4c-4c81-86a8-8049f0564943" />





