# Aplikasi Kamus Multi-Bahasa (Tugas HashMap + GUI)

Aplikasi desktop penerjemah sederhana berbasis **Java Swing** yang dibuat untuk mengimplementasikan struktur data **HashMap** dalam pencarian kosakata secara *real-time*.

## Konsep Struktur Data
Aplikasi ini menggunakan `java.util.HashMap<String, String[]>` untuk menyimpan dan mencari data kosakata:
* **Key (`String`):** Kata dalam huruf kecil (*lowercase*) dari salah satu bahasa (Indonesia, Inggris, atau Hanzi Mandarin).
* **Value (`String[]`):** Array berisi terjemahan kata tersebut dalam ketiga bahasa `[Indonesia, Inggris, Mandarin + Pinyin]`.

## Fitur Utama
* **Pencarian Real-Time:** Terjemahan otomatis muncul saat teks diketik.
* **3 Pilihan Bahasa:** Indonesia, Inggris, dan Tionghoa (Mandarin Sederhana + Pinyin).
* **Tukar Bahasa (Swap):** Tombol `⇅` untuk menukar bahasa sumber dan target dengan cepat.
* **100 Kosakata Dasar:** Mencakup kata ganti, sapaan, kata kerja, kata benda, kata sifat, dan waktu.
* **Kekurangan:** Hanya bisa datu kata tidak bisa dua kata atau satu kalimat
* **Method yang digunakan:**
  1. **PUT:** Yang berfungsi untuk menambahkan Key dan Value ke dalam data hashmap 
  2. **ContainsKey:** Untuk mengecek apakah kata yang di inputkan pengguna ada dalam data atau tidak
  3. **GET:** Berfungsi untuk mengambil Value dari inputan user

## Cara Penggunaan
1. Pilih bahasa asal pada *dropdown* bagian atas dan bahasa tujuan pada *dropdown* bagian bawah.
2. Ketik kata pada kolom **"Masukkan teks"** (contoh: `Halo`, `Makan`, `Buku`).
3. Hasil terjemahan akan langsung tampil di kolom bagian bawah.