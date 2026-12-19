# Aplikasi Portofolio Web Berbasis Spring Boot

Aplikasi web portofolio pribadi yang dibangun menggunakan **Java 21**, **Spring Boot**, dan **Thymeleaf** untuk menampilkan halaman web HTML sekaligus menyediakan **REST API** (JSON) yang diuji menggunakan **HTTPie**.

## Identitas Mahasiswa
* **Nama:** Nursheila Majid
* **NIM:** 202515041
* **Program Studi:** D4 Teknologi Rekayasa Perangkat Lunak (TRPL)
* **Institusi:** Politeknik Kelapa Sawit Citra Widya Edukasi
* **Repositori:** https://github.com/Sheilamajid/portofolio-springboot

## Fitur & Endpoint
* `GET /` — Menampilkan halaman HTML portofolio (Thymeleaf), status `200`
* `GET /api/profile` — Mengambil data profil (JSON), status `200`
* `GET /api/skills` — Mengambil daftar keahlian (JSON), status `200`
* `GET /api/projects` — Mengambil seluruh daftar proyek (JSON), status `200`
* `GET /api/projects/{id}` — Mengambil detail proyek berdasarkan ID, status `200` / `404`
* `POST /api/projects` — Menambah proyek baru, status `201` / `400`
* `PUT /api/projects/{id}` — Mengubah data proyek berdasarkan ID, status `200` / `404`
* `DELETE /api/projects/{id}` — Menghapus proyek berdasarkan ID, status `204` / `404`
* `POST /api/contact` — Mengirim pesan kontak dengan validasi, status `201` / `400`

## Cara Menjalankan Aplikasi
1. Pastikan **Java 21** sudah terpasang di komputer.
2. Buka folder proyek di terminal atau VS Code.
3. Jalankan aplikasi dengan Maven Wrapper:
   * **Windows:** `./mvnw.cmd spring-boot:run`
   * **Linux/macOS:** `./mvnw spring-boot:run`
4. Buka browser dan akses `http://localhost:8080`.

## Pengujian Endpoint
Pengujian seluruh endpoint dilakukan menggunakan **HTTPie** (`https://httpie.io/app`) saat aplikasi berjalan di port `8080`.

## Keterangan & Referensi
* Dokumentasi resmi Spring Boot & Thymeleaf (`https://spring.io/projects/spring-boot`)
* Dokumentasi resmi HTTPie Desktop (`https://httpie.io/app`)
* Bantuan AI digunakan dalam penyusunan struktur kode, pemecahan masalah teknis, dan penyusunan dokumentasi.
