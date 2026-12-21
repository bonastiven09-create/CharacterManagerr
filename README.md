# Character Manager — TP14 (Java Visual SIH-6406)

TP14 menambahkan form input karakter dengan validasi pada antarmuka Swing (v0.6). Aturan data dijaga di Model, sedangkan View menampilkan pesan kesalahan di dekat form.

## Wireframe MainWindow v0.6

```text
+------------------------------------------------------------------+
| NORTH  : judul, jumlah karakter, statistik (GridLayout 2x2)      |
+-----------------------------------------------+------------------+
| CENTER : JScrollPane berisi kartu karakter    | EAST : legenda   |
+-----------------------------------------------+------------------+
| SOUTH  : CharacterFormPanel (Nama, Role, Level, Tambah, error)   |
|          bar status: pesan di kiri, versi di kanan               |
+------------------------------------------------------------------+
```

## TP14 — Form Input, Validasi, dan MVC (v0.6)

### Screenshot Pengujian

**1. Error nama kosong**

![Error nama kosong](screenshots/tp14-error-kosong.png)

**2. Error nama duplikat**

![Error nama duplikat](screenshots/tp14-error-duplikat.png)

**3. Berhasil menambahkan karakter baru**

![Sukses dengan kartu baru](screenshots/tp14-sukses.png)

<<<<<<< HEAD
### Bukti Conventional Commits
=======

![bukti](Conventional Commits.png)

### Spinner level
>>>>>>> 95a1550 (docs: tambah screenshot dan perbarui README TP14)

![Bukti Conventional Commits](Conventional%20Commits.png)

### Spinner Level

Level diatur menggunakan `JSpinner` yang memakai `SpinnerNumberModel` dengan rentang 1 sampai 99 (`Character.MIN_LEVEL` dan `Character.MAX_LEVEL`).

Teks yang bukan angka bulat atau angka di luar rentang akan ditolak dan menampilkan pesan kesalahan di bawah form.

### Letak Aturan Validasi

| Aturan | Lapisan | Alasan |
|---|---|---|
| Nama 3–20 karakter dan format huruf/angka | View | Membimbing pengguna saat mengetik |
| Tidak boleh spasi ganda dalam nama | View | Menjaga kerapian hasil ketikan |
| Daftar maksimal 20 karakter | Model (`CharacterManager`) | Batas koleksi harus berlaku untuk semua sumber data |
| MAGE maksimal level 60 | Model (`Character`) | Aturan permainan; `CharacterFormPanel` hanya menampilkan pesannya |

### Tabel Pengujian

Data awal berisi 8 karakter. Kolom hasil nyata diambil dari hasil pengujian langsung pada form.

| No. | Input | Hasil yang Diharapkan | Hasil Nyata | Penangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Ditolak, pesan wajib diisi | Periksa: Nama wajib diisi, contoh: Srikandi | View |
| 2 | Nama Al | Ditolak, terlalu pendek | Periksa: Nama harus 3 sampai 20 karakter | View |
| 3 | Nama A!ka | Ditolak, format salah | Periksa: Awali dengan huruf; hanya huruf, angka, spasi, ' atau - | View |
| 4 | Nama Raden Wijaya (dua spasi) | Ditolak | Periksa: Gunakan satu spasi saja di antara kata | View |
| 5 | Nama arjuna (sudah ada) | Ditolak, duplikat | Periksa: Nama 'arjuna' sudah dipakai, pilih nama lain | View (bertanya ke Model) |
| 6 | Level 150 | Ditolak | Periksa: Level harus angka bulat 1 sampai 99 | View |
| 7 | Level 12abc | Ditolak | Periksa: Level harus angka bulat 1 sampai 99 | View |
| 8 | MAGE, level 61 | Ditolak | Periksa: MAGE tidak boleh level di atas 60 | Model |
| 9 | MAGE, level 60 | Diterima | Kartu baru tampil | — |
| 10 | Nama Srikandi (spasi di tepi), ARCHER, level 10 | Diterima setelah `trim()` | Kartu baru tampil | — |
| 11 | Karakter ke-21 (daftar sudah 20) | Ditolak | Periksa: Daftar penuh: maksimal 20 karakter | Model |

**Catatan pengujian:** Pada awalnya, `commitEdit()` menerima input `12abc` sebagai `12`, berbeda dari hasil yang diharapkan. Perbaikannya, teks spinner diperiksa terlebih dahulu menggunakan `matches("\\d+")` sebelum `commitEdit()` dijalankan.

### Kompromi Sementara

Pada sprint ini, `ActionListener` di `CharacterFormPanel` dibuat minimal dan hanya memanggil `submit()`.

View juga masih memanggil `manager.addCharacter()` secara langsung, lalu meminta jendela menjalankan `refreshList()`. Cara ini membuat View mengurus alur penyimpanan sekaligus tampilan. Tanggung jawab tersebut sebaiknya dipindahkan ke Controller pada pertemuan berikutnya.

## Analisis Bagian D (Google Docs)

[Dokumentasi Analisis Bagian D — TP14](https://docs.google.com/document/d/17GqQXSWQyl-z5BCJ7mKT-w3D4pZz0E5s/edit?usp=sharing&ouid=103863794016157285371&rtpof=true&sd=true)

## Struktur Project

```text
CharacterManager/
├── screenshots/
│   ├── terminal-outputTP3.png
│   ├── terminal-outputTP12update.png
│   ├── tp14-error-kosong.png
│   ├── tp14-error-duplikat.png
│   └── tp14-sukses.png
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterManager.java
│               │   └── CharacterType.java
│               └── view/
│                   ├── AppTheme.java
│                   ├── CharacterFormPanel.java
│                   └── MainWindow.java
└── README.md
```

## Identitas

- **Nama:** Bona Stiven Hutagalung
- **NIM:** 253303621216
- **Mata Kuliah:** Java Visual
- **Tugas:** TP14 — Form Input, Validasi, dan MVC
- **Versi:** v0.6

**Google Docs Bagian D TP14:**  
https://docs.google.com/document/d/17GqQXSWQyl-z5BCJ7mKT-w3D4pZz0E5s/edit?usp=sharing&ouid=103863794016157285371&rtpof=true&sd=true
