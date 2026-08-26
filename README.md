# 🍽️ Tugas Praktik Pemrograman Berbasis Desktop — Restoran Jinhit

Kumpulan tugas praktik mata kuliah **Pemrograman Berbasis Desktop** (Universitas Terbuka), berupa aplikasi simulasi restoran berbasis **Java (console app)** yang dikembangkan secara bertahap dari Tugas 1 hingga Tugas 3 — mengikuti progres materi kuliah: dari dasar OOP & struktur keputusan, ke struktur pengulangan & pengelolaan data dinamis, hingga konsep OOP lanjutan (inheritance, polymorphism, exception handling, file I/O).

Setiap tugas dikembangkan di project NetBeans terpisah dan disimpan dalam folder masing-masing di repo ini.

## 🎯 Progres Belajar per Tugas

| | Tugas 1 | Tugas 2 | Tugas 3 |
|---|---|---|---|
| **Fokus** | Dasar OOP & struktur keputusan | + Struktur pengulangan & data dinamis | + OOP lanjutan (inheritance, polymorphism, exception, file I/O) |
| **Struktur data menu** | Array tetap (`Menu[8]`) | `ArrayList<Menu>` | `ArrayList<MenuItem>` (polymorphic) dibungkus kelas `Menu` |
| **Jumlah pesanan** | Maksimal 4 (hardcode 4x input) | Tidak terbatas (loop sampai `"selesai"`) | Tidak terbatas, dicatat via kelas `Pesanan` |
| **Manajemen menu (admin)** | ❌ Tidak ada | ✅ Tambah / ubah / hapus menu | ✅ Tambah / ubah / hapus menu (per tipe item) |
| **Validasi input** | Minim | ✅ Exception handling (`NumberFormatException`) | ✅ Exception handling lebih menyeluruh |
| **Class hierarchy** | 1 kelas data (`Menu`) | 1 kelas data (`Menu`) | Abstract class `MenuItem` → `Makanan`, `Minuman`, `Diskon` |

---

## 📦 Tugas 1 — Dasar Class, Object, dan Struktur Keputusan

**Lokasi**: https://github.com/dzikrinajauza/RestoranApp-BackEnd/tree/main/Tugas%201

### Deskripsi
Simulasi pemesanan sederhana di **Restoran Jinhit**. Pelanggan memesan tepat **4 slot menu** (ditanya berurutan 4 kali), lalu sistem menghitung total, pajak, biaya layanan, diskon, dan penawaran BOGO, kemudian mencetak struk ke layar.

### Fitur
- Data 8 menu (4 makanan + 4 minuman) disimpan dalam **array** objek `Menu`.
- Input pesanan sebanyak 4 slot menu (nomor menu + jumlah).
- Perhitungan: pajak 10%, biaya layanan Rp 20.000, diskon 10% jika total > Rp 100.000, dan BOGO untuk minuman pertama yang dipesan jika total > Rp 50.000.
- Cetak struk pembayaran ke console.

### Struktur Kelas
| File | Deskripsi |
|---|---|
| `Menu.java` | Model data menu — atribut publik `nama`, `harga`, `kategori`, tanpa getter/setter. |
| `RestoranApp.java` | Kelas utama; seluruh logika ditulis langsung di `main()` dan beberapa method statis (`tampilkanMenu`, `getMenuFromNomor`, `cetakStruk`) — **tanpa struktur pengulangan**, sesuai batasan soal Tugas 1. |

### Konsep yang diimplementasikan
- Class & object, constructor
- Array
- Struktur keputusan: `if`, `if-else`, `switch-case`, nested `if`

---

## 📦 Tugas 2 — Struktur Pengulangan & Manajemen Menu Dinamis

**Lokasi**: https://github.com/dzikrinajauza/RestoranApp-BackEnd/tree/main/Tugas%202

### Deskripsi
Pengembangan dari Tugas 1: pemesanan kini **tidak dibatasi jumlahnya** (pelanggan input menu berulang kali sampai mengetik `"selesai"`), dan aplikasi punya **dua mode utama** — mode Pelanggan (buat pesanan) dan mode Admin (kelola menu: tambah, ubah harga, hapus), lengkap dengan konfirmasi sebelum eksekusi dan penanganan input tidak valid yang terus mengulang.

### Fitur
- **Menu utama** dengan navigasi: `1` Buat Pesanan, `2` Kelola Menu, `0` Keluar.
- **Pemesanan tanpa batas** menggunakan `while(true)` — berhenti saat input `"selesai"`.
- **Manajemen menu (mode Admin)**:
  - Tambah menu baru (validasi nama, harga, kategori)
  - Ubah harga menu (pilih dari daftar, konfirmasi `Ya/Tidak`)
  - Hapus menu (pilih dari daftar, konfirmasi `Ya/Tidak`)
- **Exception handling** — input non-angka (`NumberFormatException`) ditangani dengan pesan peringatan dan meminta input ulang, tanpa menghentikan program.
- Perhitungan total, pajak, biaya layanan, diskon 10%, dan BOGO — logika sama seperti Tugas 1, namun kini bekerja pada jumlah item pesanan berapa pun.

### Struktur Kelas
| File | Deskripsi |
|---|---|
| `Menu.java` | Model data menu dengan atribut **private** + getter (`getNama`, `getHarga`, `getKategori`) dan setter (`setHarga`) — menerapkan **encapsulation**. |
| `RestoranApp.java` | Kelas utama dengan `ArrayList<Menu>` untuk menyimpan daftar menu maupun item pesanan. Berisi method-method: `inisialisasiMenu`, `tampilkanMenuUtama`, `tampilkanDaftarMenu`, `prosesPemesanan`, `cetakStruk`, `prosesManajemenMenu`, `tambahMenu`, `ubahMenu`, `hapusMenu`. |

### Konsep yang diimplementasikan
- Semua konsep Tugas 1, ditambah:
- Encapsulation (atribut private + getter/setter)
- Struktur pengulangan: `do-while`, `while`, `for`, `for-each`
- `ArrayList` sebagai pengganti array statis
- Exception handling dasar (`try-catch` untuk `NumberFormatException`)

---

## 📦 Tugas 3 — OOP Lanjutan: Abstraction, Inheritance, Polymorphism

**Lokasi**:https://github.com/dzikrinajauza/RestoranApp-BackEnd/tree/main/Tugas%203

### Deskripsi
Pengembangan penuh menjadi aplikasi manajemen restoran berbasis **hierarki class**. Setiap item menu kini adalah objek polymorphic dari kelas abstrak `MenuItem`, dengan tiga turunan: `Makanan`, `Minuman`, dan `Diskon` — masing-masing punya tampilan dan atribut khasnya sendiri. Pesanan dicatat dalam kelas `Pesanan` yang menghitung subtotal dan menerapkan diskon secara otomatis berdasarkan aturan yang terdaftar di menu.

### Fitur
- **Mode Pelanggan**: memesan item dari daftar menu (item bertipe `Diskon` tidak bisa dipesan langsung), input jumlah tervalidasi, cetak struk otomatis.
- **Mode Admin**: menampilkan semua menu, menambah item baru (Makanan / Minuman / Diskon sesuai tipe), mengubah harga item (item `Diskon` tidak bisa diubah harganya), menghapus item — semua dengan validasi & konfirmasi.
- **Diskon otomatis berbasis aturan**, dibaca dari item bertipe `Diskon` yang terdaftar di menu:
  - *Diskon Akhir Tahun* — 10% jika subtotal ≥ Rp 150.000
  - *Promo Beli 2 Minuman* — 5% dari total harga minuman jika membeli ≥ 2 minuman
- Struk mencantumkan rincian tiap diskon yang berlaku secara terpisah, plus total diskon kumulatif.

### Struktur Kelas
| File | Deskripsi |
|---|---|
| `MenuItem.java` | **Kelas abstrak** dasar untuk semua item menu. Atribut `nama`, `harga`, `kategori` (protected), method abstrak `tampilMenu()`, serta getter/setter (encapsulation). |
| `Menu.java` | Berisi kelas turunan `Makanan`, `Minuman`, `Diskon` (masing-masing meng-*override* `tampilMenu()` — **polymorphism**), serta kelas `Menu` yang mengelola `List<MenuItem>`: tambah item, tampilkan menu terkelompok per kategori, ubah harga, hapus item. |
| `Pesanan.java` | Mencatat item & jumlah yang dipesan pelanggan (`LinkedHashMap<MenuItem, Integer>`), menghitung subtotal, menerapkan aturan diskon dari daftar menu, dan mencetak struk lengkap. |
| `RestoranApp.java` | Kelas utama — inisialisasi menu, navigasi mode Pelanggan/Admin, alur pemesanan, dan alur manajemen menu (tambah/ubah/hapus item sesuai tipe). |

### Konsep yang diimplementasikan
- Semua konsep Tugas 1 & 2, ditambah:
- **Abstraction** — `MenuItem` sebagai kelas abstrak
- **Inheritance** — `Makanan`, `Minuman`, `Diskon` mewarisi `MenuItem`
- **Polymorphism** — setiap turunan meng-*override* `tampilMenu()` dengan tampilan berbeda
- **Encapsulation** — atribut `protected`/`private` dengan akses lewat getter/setter
- **Exception handling** yang lebih menyeluruh pada setiap alur input

> Soal Tugas 3 juga meminta operasi baca/tulis file teks (menyimpan & memuat daftar menu serta struk dari file). Bagian ini belum tercermin di source code yang diunggah — tambahkan ke README jika sudah diimplementasikan di file terpisah (misalnya kelas `FileManager` atau method `simpanKeFile()` / `muatDariFile()`).

---

## 🖥️ Cara Menjalankan

Setiap folder tugas adalah kumpulan source file independen dalam package `restoranapp`. Untuk menjalankan salah satunya di NetBeans:

1. Buat project Java baru (atau buka project NetBeans yang sudah ada per tugas).
2. Salin seluruh `.java` dari folder tugas yang ingin dijalankan (misalnya `tugas-3/`) ke dalam `src/restoranapp/`.
3. Jalankan `RestoranApp.java` (Run File / `Shift + F6`).
4. Ikuti instruksi pada console.

> ⚠️ Jangan mencampur file dari folder tugas berbeda dalam satu project — setiap tugas punya versi `Menu.java` dan `RestoranApp.java` yang berbeda struktur dan tidak kompatibel satu sama lain.

## 🎓 Informasi Tugas

- **Mata Kuliah**: Pemrograman Berbasis Desktop — Universitas Terbuka
- **Bahasa Pemrograman**: Java
- **Tools**: Apache NetBeans IDE

## 👤 Author

[Dzikrina Jauza Hasna] Front-End | [dzikrinajauza@gmail.com] · 🔗 https://www.linkedin.com/in/dzikrinajauza/ ·

## 📄 Lisensi

Proyek ini dirilis di bawah lisensi MIT - Untuk keperluan pembelajaran/tugas dan dapat digunakan secara bebas dengan mencantumkan kredit kepada pembuat asli.

