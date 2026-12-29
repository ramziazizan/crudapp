# AppTokoRamzi — Aplikasi CRUD Produk (Spring Boot + JDBC + Thymeleaf)

Aplikasi web sederhana untuk mengelola data produk toko menggunakan **Spring Boot**, **Spring JDBC (`JdbcTemplate`)**, **MySQL**, dan **Thymeleaf**. Dibuat sebagai tugas pemrograman web/basis data untuk mengimplementasikan operasi **CRUD** (Create, Read, Update, Delete).

---

## Teknologi yang Digunakan

- **Java**: JDK 27
- **Framework**: Spring Boot 4.2.0 (Spring Web MVC, Spring JDBC, Thymeleaf)
- **Database**: MySQL (`mysql-connector-j`)
- **Build Tool**: Maven Wrapper (`mvnw` / `mvnw.cmd`)
- **View Engine**: Thymeleaf (HTML + CSS)

---

## Struktur Project

```text
src/main/
├── java/Demo/AppTokoRamzi/
│   ├── AppTokoRamziApplication.java   # Entry point aplikasi Spring Boot
│   ├── controller/
│   │   └── ProdukController.java      # Routing & handling request HTTP CRUD
│   ├── service/
│   │   └── ProdukService.java         # Layer layanan bisnis produk
│   ├── dao/
│   │   └── ProdukDao.java             # Akses database dengan JdbcTemplate & RowMapper
│   └── model/
│       └── Produk.java                # Model/POJO entitas produk
└── resources/
    ├── application.properties         # Konfigurasi aplikasi & koneksi MySQL
    ├── static/
    │   └── style.css                  # Stylesheet (opsional, belum ter-link ke HTML)
    └── templates/
        ├── daftar-produk.html         # Halaman daftar semua produk
        └── form-produk.html           # Halaman form tambah & edit produk
```

---

## Fitur & Endpoint

| Operasi | Method | URL | Keterangan |
| :--- | :--- | :--- | :--- |
| **Read** | `GET` | `/produk` | Menampilkan seluruh daftar produk |
| **Create (Form)** | `GET` | `/produk/baru` | Menampilkan form tambah produk baru |
| **Create (Save)** | `POST` | `/produk/simpan` | Menyimpan data produk baru ke database |
| **Update (Form)** | `GET` | `/produk/edit/{kdProduk}` | Menampilkan form edit produk berdasarkan kode |
| **Update (Save)** | `POST` | `/produk/update` | Memperbarui data produk di database |
| **Delete** | `GET` | `/produk/hapus/{kdProduk}` | Menghapus produk berdasarkan kode |

> **Catatan:** Root path `/` belum memiliki mapping, jadi buka langsung `http://localhost:8080/produk` setelah aplikasi dijalankan.

---

## Prasyarat

1. **JDK 27** terpasang dan terdaftar di `PATH` / `JAVA_HOME`.
2. **MySQL Server** aktif di `localhost:3306` (misalnya via XAMPP, Laragon, atau MySQL Service).
3. Database dan tabel sudah dibuat (lihat langkah di bawah).

---

## Setup Database MySQL

Jalankan query SQL berikut di MySQL (phpMyAdmin / MySQL Workbench / CLI):

```sql
CREATE DATABASE IF NOT EXISTS toko;
USE toko;

CREATE TABLE IF NOT EXISTS produk (
    kd_produk INT AUTO_INCREMENT PRIMARY KEY,
    jns_produk VARCHAR(100) NOT NULL,
    nm_produk VARCHAR(150) NOT NULL
);
```

---

## Konfigurasi Koneksi Database

Konfigurasi default berada di `src/main/resources/application.properties`:

```properties
spring.application.name=AppTokoRamzi

# Konfigurasi DataSource untuk MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/toko
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

> **Keamanan:** Jangan commit password database asli, API key, atau credential sensitif ke repository publik. Untuk konfigurasi pribadi/lokal dengan password, gunakan `application-local.properties` atau file `.env` (keduanya sudah di-ignore oleh `.gitignore`).

---

## Cara Menjalankan Aplikasi

1. Pastikan MySQL sudah menyala dan tabel `toko.produk` sudah dibuat.
2. Masuk ke folder project, lalu jalankan:

   **Windows (PowerShell / CMD):**
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   **macOS / Linux:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. Buka browser dan akses:
   ```text
   http://localhost:8080/produk
   ```

---

## Author

- **Ramzi Azizan** — [@ramziazizan](https://github.com/ramziazizan)
