# Pendidikan_2410010146

Proyek tugas praktikum **Pemrograman Berorientasi Objek 2 (PBO2)** berupa aplikasi Java sederhana untuk mengelola data pendidikan (guru, mata pelajaran, siswa, jadwal, dan nilai) menggunakan database MySQL melalui JDBC.

## Identitas

| | |
|---|---|
| Nama | Dicky Nugraha Febriano |
| NPM | 2410010146 |
| Kelas | 5E |
| Program Studi | Teknik Informatika |
| Universitas | Universitas Islam Kalimantan Muhammad Arsyad Al Banjari (UNISKA) |
| Mata Kuliah | Pemrograman Berorientasi Objek 2 (PBO2) |

## Deskripsi Tugas

Tugas ini meminta mahasiswa membuat aplikasi Java yang terhubung ke database MySQL dan dapat melakukan operasi **CRUD** (Create, Read, Update, Delete) pada beberapa tabel yang saling berhubungan. Tema yang dipilih adalah **sistem data pendidikan**, yang mencakup data guru, mata pelajaran, siswa, jadwal pelajaran, dan nilai siswa.

Tujuan tugas:

- Memahami penerapan konsep pemrograman berorientasi objek (class, object, method) pada aplikasi nyata.
- Menghubungkan aplikasi Java dengan database MySQL menggunakan JDBC.
- Mengimplementasikan operasi CRUD pada beberapa tabel.
- Membangun antarmuka grafis (GUI) menggunakan Java Swing (JFrame) di NetBeans.

## Teknologi yang Digunakan

- Java (JDK)
- NetBeans IDE
- Java Swing (JFrame) untuk antarmuka
- MySQL sebagai database
- JDBC (MySQL Connector/J) untuk koneksi database

## Database

Nama database: `pendidikan_2410010146`

Tabel yang digunakan:

| Tabel | Keterangan |
|---|---|
| `guru` | Data guru pengajar |
| `mata_pelajaran` | Data mata pelajaran |
| `siswa` | Data siswa |
| `jadwal` | Jadwal pelajaran |
| `nilai` | Nilai siswa |

## Struktur Proyek

Package utama: `pendidikan`

| File | Fungsi |
|---|---|
| `crud.java` | Class yang berisi koneksi database dan method CRUD |
| `Pendidikan.java` | Class utama (entry point) aplikasi |

Antarmuka dibuat dengan satu JFrame untuk setiap tabel, sehingga setiap data (guru, mata pelajaran, siswa, jadwal, nilai) punya halaman pengelolaannya sendiri.

## Fitur

- Tambah data (Create)
- Tampilkan data (Read)
- Ubah data (Update)
- Hapus data (Delete)
- Pengelolaan data untuk lima tabel pendidikan

## Cara Menjalankan

1. Pastikan **JDK**, **NetBeans**, dan **MySQL** (misalnya lewat XAMPP) sudah terpasang.
2. Buat database `pendidikan_2410010146` di MySQL, lalu buat kelima tabel di atas (atau import file `.sql` jika tersedia).
3. Clone repository ini:
   ```bash
   git clone https://github.com/NugrahaFebriano/pendidikan_2410010146.git
   ```
4. Buka proyek di NetBeans (`File > Open Project`).
5. Tambahkan library **MySQL Connector/J** ke proyek (`Libraries > Add JAR/Folder`).
6. Sesuaikan konfigurasi koneksi (URL, username, password) di `crud.java` dengan pengaturan MySQL kamu.
7. Jalankan proyek dengan `Run Project` (F6).

