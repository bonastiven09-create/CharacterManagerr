# Character Manager — Java Visual SIH-6406

Aplikasi desktop Java Swing untuk mengelola karakter permainan. Proyek dikerjakan bertahap dari TP3 sampai TP14, dan branch `main` berisi gabungan seluruh sprint (versi **v0.6**).

## Fitur Versi Akhir

- Daftar karakter berbentuk kartu berwarna sesuai role, dengan tooltip dan legenda.
- Statistik total karakter, rata-rata level, level tertinggi, dan variasi role.
- Form tambah karakter (nama, role, level) dengan validasi dan pesan kesalahan.
- Maksimal 20 karakter, nama unik, dan level MAGE maksimal 60.

## Daftar Isi

- [Menjalankan Program](#menjalankan-program)
- [Link Google Docs Bagian D](#link-google-docs-bagian-d)
- [Riwayat Sprint](#riwayat-sprint)
- [TP3 — Enkapsulasi dan Statistik Karakter](#tp3--enkapsulasi-dan-statistik-karakter)
- [TP5 — Kesetaraan, CRUD, dan Analisis Koleksi](#tp5--kesetaraan-crud-dan-analisis-koleksi)
- [TP8 — GUI Swing dan MVC](#tp8--gui-swing-dan-mvc)
- [TP10 — Tema dan Kartu Karakter](#tp10--tema-dan-kartu-karakter)
- [TP12 — Layout Manager dan Bar Status](#tp12--layout-manager-dan-bar-status)
- [TP14 — Form Input, Validasi, dan MVC (v0.6)](#tp14--form-input-validasi-dan-mvc-v06)
- [Arsip Screenshot](#arsip-screenshot)
- [Struktur Project](#struktur-project)
- [Identitas](#identitas)

## Menjalankan Program

Pastikan JDK sudah terpasang, lalu jalankan dari folder utama project:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/Main.java
java -cp out Main
```

## Link Google Docs Bagian D

| TP | Link |
|---|---|
| TP3 | https://docs.google.com/document/d/1xquHrk4-DgPOZqcNf4GbQGBOAJI3JGWp/edit?usp=sharing |
| TP5 | https://docs.google.com/document/d/1PZDh0kzprqxOiSTvXFKerSKKpELEuF33/edit?usp=sharing |
| TP8 | https://docs.google.com/document/d/1CFZutZbmo20R1xyMzvzOTYwbzUvZViX0/edit?usp=sharing |
| TP10 | https://docs.google.com/document/d/1QkIhMVO9QOiMmxDzNUyWoZNTA980LMjB/edit?usp=sharing&ouid=103863794016157285371&rtpof=true&sd=true |
| TP12 | https://docs.google.com/document/d/1DyGZ8TZFmy08HuXUjdJaQ7cUMa7XRZzZ/edit?usp=sharing&ouid=103863794016157285371&rtpof=true&sd=true |
| TP14 | https://docs.google.com/document/d/17GqQXSWQyl-z5BCJ7mKT-w3D4pZz0E5s/edit?usp=sharing&ouid=103863794016157285371&rtpof=true&sd=true |

## Riwayat Sprint

| Sprint | TP | Isi utama | Branch |
|---|---|---|---|
| 1 | TP3 | Model karakter, enum, enkapsulasi | [`sprint-1-theming`](https://github.com/bonastiven09-create/CharacterManagerr/tree/sprint-1-theming) |
| 2 | TP5 | CRUD, `equals()`/`hashCode()`, analisis koleksi | [`sprint-2-theming`](https://github.com/bonastiven09-create/CharacterManagerr/tree/sprint-2-theming) |
| 3 | TP8 | GUI Swing pertama dan Model-View | [`sprint-3-theming`](https://github.com/bonastiven09-create/CharacterManagerr/tree/sprint-3-theming) |
| 4 | TP10 | `AppTheme` dan kartu karakter | [`sprint-4-theming`](https://github.com/bonastiven09-create/CharacterManagerr/tree/sprint-4-theming) |
| 5 | TP12 | Layout manager, legenda, bar status | [`sprint-5-theming`](https://github.com/bonastiven09-create/CharacterManagerr/tree/sprint-5-theming) |
| 6 | TP14 | Form input dan validasi | [`sprint-6-theming`](https://github.com/bonastiven09-create/CharacterManagerr/tree/sprint-6-theming) |

## TP3 — Enkapsulasi dan Statistik Karakter

Project Java sederhana untuk mengelola karakter menggunakan class dan enum dalam package modular. Program mendemonstrasikan encapsulation, perhitungan statistik berdasarkan level, serta fitur mana dan status hidup karakter.

### Bukti Output Program

Screenshot berikut menunjukkan output program di terminal, termasuk hasil pemeriksaan `isAlive()`:

![Screenshot output terminal Character Manager](screenshots/terminal-outputTP3.png)

## TP5 — Kesetaraan, CRUD, dan Analisis Koleksi

Karakter memiliki nama, tipe, level, HP, attack, dan mana. Tipe karakter didefinisikan menggunakan enum `CharacterType`, sedangkan `CharacterManager` bertanggung jawab mengelola kumpulan karakter.

### Fitur TP5

**A. Kesetaraan Karakter dan Pencegahan Duplikat**

- `Character.equals()` membandingkan karakter berdasarkan nama secara case-sensitive.
- `hashCode()` menggunakan atribut nama agar konsisten dengan `equals()`.
- `CharacterManager.addCharacter()` menolak karakter dengan nama yang sudah terdaftar.

**B. Operasi CRUD dan Statistik**

- Menambahkan karakter, mencari berdasarkan nama, dan menghapus berdasarkan nama.
- Menghitung jumlah karakter melalui `getTotalCharacters()`.
- Menghitung rata-rata level melalui `getAverageLevel()`.
- Manager kosong menghasilkan rata-rata `0`, sehingga tidak terjadi pembagian dengan nol.

**C. Pencarian dan Perhitungan Berdasarkan Tipe**

- `findByType(CharacterType type)` mengembalikan list baru berisi karakter dengan tipe yang cocok.
- `countByType(CharacterType type)` hanya mengembalikan jumlah (`int`), bukan list internal. Dengan begitu, pemanggil dapat memperoleh ringkasan tanpa akses langsung ke koleksi manager.

**D. Salinan List dan Object Reference**

- `getAllCharacters()` membuat defensive copy dari list internal. Menambahkan atau menghapus elemen pada list salinan tidak mengubah jumlah karakter di manager.
- Salinan tersebut bersifat **shallow copy**: elemen karakter di dalamnya masih merujuk ke object yang sama. Karena itu, perubahan field sebuah karakter melalui reference lain tetap terlihat pada object yang dikelola manager.
- Pengujian di `Main` membandingkan dua reference ke karakter Arjuna. Hasil `asli == duplikatReferensi` bernilai `true`; perubahan level melalui salah satunya terlihat melalui reference lainnya.

### Analisis Pengujian TP5

Screenshot berikut menunjukkan output pengujian TP5 di terminal:

![Screenshot output terminal Character Manager TP5](screenshots/terminal-outputTP5.png)

| Pengujian | Hasil yang ditunjukkan |
| --- | --- |
| Menambahkan nama yang sudah terdaftar | Penambahan ditolak dan total karakter tetap 3. |
| Mencari karakter yang ada dan tidak ada | Merlin ditemukan; pencarian Zeus menghasilkan `null`. |
| Menghitung rata-rata level | Rata-rata tiga karakter adalah `4.0`; manager kosong menghasilkan `0.0`. |
| Mencari dan menghitung tipe `WARRIOR` | Arjuna ditemukan dan `countByType()` menghasilkan `1`. |
| Menghapus Athena | Penghapusan berhasil; total karakter menjadi 2. |
| Mengubah list hasil `getAllCharacters()` | Ukuran list salinan menjadi 3, sementara total manager tetap 2. |
| Membandingkan object reference | Kedua reference menunjuk object yang sama; perubahan level terlihat dari keduanya. |

### Menjalankan Pengujian TP5

`Main` di branch `main` sudah membuka GUI. Untuk melihat output pengujian TP5 di terminal, pindah ke branch sprint 2:

```bash
git checkout sprint-2-theming
javac -encoding UTF-8 -d out-tp5 -sourcepath src src/Main.java
java -cp out-tp5 Main
git checkout main
```

> Sejak TP14, `addCharacter()` memeriksa duplikat lewat `isNameTaken()` yang tidak membedakan huruf besar/kecil.

## TP8 — GUI Swing dan MVC

Project Java untuk mengelola dan menampilkan karakter melalui antarmuka grafis. TP8 berfokus pada daftar karakter dinamis, statistik rata-rata level, dan pemisahan peran Model-View.

### Bukti Output Program

**Sebelum data diubah** (5 karakter, Rata-rata Level 4.0):

![MainWindow sebelum data diubah](screenshots/gui-sebelumTP8.png)

**Sesudah data diubah** (level Raka diubah dari 2 menjadi 10, Rata-rata Level menjadi 5.6; perubahan sementara untuk pengujian):

![MainWindow sesudah data diubah](screenshots/gui-sesudahTP8.png)

### Aliran Data dan MVC

`Main` menyiapkan data karakter melalui `CharacterManager`, yang bertindak sebagai bagian Model untuk mengelola koleksi. `Main` lalu mengambil salinan koleksi dengan `getAllCharacters()` dan meneruskannya ke constructor `MainWindow`. `MainWindow` berperan sebagai View: ia mengiterasi data tersebut untuk menampilkan lima karakter dan menghitung rata-rata level. Dengan demikian, pengelolaan data berada di Model, sedangkan penyajian antarmuka berada di View dan `Main` mengoordinasikan keduanya.

### Karakter Tambahan

- **Brisa** — HEALER, level 6: dipilih sebagai karakter pendukung dengan level lebih tinggi agar variasi tipe dan statistik di daftar lebih terlihat.
- **Raka** — WARRIOR, level 2: dipilih sebagai petarung pemula; levelnya yang rendah memberi kontras dengan karakter level tinggi seperti Brisa.

## TP10 — Tema dan Kartu Karakter

Project Java untuk menampilkan karakter dalam antarmuka grafis Swing dengan tema dan kartu karakter yang konsisten.

### Screenshot GUI

![Screenshot GUI Character Manager TP10](screenshots/gui-character-manager-tp10.png)

### Pemisahan Tema

Warna disimpan di `AppTheme` agar seluruh tampilan memakai palet yang konsisten dan perubahan tema dapat dilakukan di satu tempat. `Character` adalah bagian Model yang menyimpan data serta aturan karakter, bukan detail presentasi seperti warna layar. Pemisahan ini menjaga Model tetap dapat digunakan tanpa Swing dan mencegah logika tampilan tersebar ke dalam data domain.

### Properti Tambahan

- **Tooltip berisi deskripsi role, HP, dan ATK:** memberi detail tambahan saat pengguna mengarahkan kursor tanpa membuat kartu utama lebih padat.
- **Kartu level 1 dinonaktifkan:** menandai karakter pemula yang belum aktif dan membedakannya secara visual dari karakter siap pakai.

## TP12 — Layout Manager dan Bar Status

TP12 menyempurnakan antarmuka Swing dengan wireframe yang terstruktur dan bar status. Perubahan ini berfokus pada susunan komponen menggunakan layout manager agar tampilan tetap rapi saat ukuran jendela berubah.

### Wireframe MainWindow v0.5

```text
+------------------------------------------------------------------+
| JPanel header — BorderLayout.NORTH                               |
|   JLabel judul                                                   |
+-----------------------------------------------+------------------+
| JScrollPane — BorderLayout.CENTER             | JPanel legenda   |
|   JPanel kartu karakter                       | BorderLayout.EAST|
|   GridLayout(0, 1)                            | BoxLayout Y_AXIS |
|                                               |                  |
+-----------------------------------------------+------------------+
| JPanel status — BorderLayout.SOUTH                               |
|   BorderLayout: status kiri, versi kanan                         |
+------------------------------------------------------------------+
```

### Praktik Layout dan Bar Status

- Panel utama menggunakan `BorderLayout`: header ditempatkan di utara, daftar kartu yang dapat digulir di tengah, legenda role di timur, dan bar status di selatan.
- Daftar karakter berada di dalam `JScrollPane`; kartu disusun satu kolom menggunakan `GridLayout(0, 1)`.
- Legenda role menggunakan `BoxLayout` pada sumbu Y, sehingga chip role tersusun vertikal.
- Bar status menggunakan `BorderLayout`: pesan status berada di kiri dan versi aplikasi di kanan. Saat jendela diperlebar, kedua label tetap di ujung masing-masing dan ruang tambahan mengisi bagian tengah.
- Konstanta `APP_VERSION` yang sama dipakai untuk judul jendela dan label versi agar nilainya konsisten. Bar status menggunakan `FONT_MONO` dan `TEXT_MUTED` dari `AppTheme`.

### Tampilan Program

Screenshot menunjukkan Character Manager v0.5 dengan daftar karakter yang dapat digulir, legenda role, pesan status di kiri, dan versi di kanan.

**Tampilan awal dengan bar status**

![Character Manager v0.5 dengan bar status](screenshots/sebelumTP12.png)

**Setelah ditambah panel statistik**

![Character Manager v0.5 dengan panel statistik](screenshots/sesudahTP12update.png)

**Jendela diperbesar** (kartu melebar, status dan versi tetap di ujung)

![Character Manager v0.5 saat jendela diperbesar](screenshots/sesudahTP12perbesar.png)

## TP14 — Form Input, Validasi, dan MVC (v0.6)

TP14 menambahkan form input karakter dengan validasi pada antarmuka Swing (v0.6). Aturan data dijaga di Model, sedangkan View menampilkan pesan kesalahan di dekat form.

### Wireframe MainWindow v0.6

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

### Screenshot Pengujian

**1. Error nama kosong**

![Error nama kosong](screenshots/tp14-error-kosong.png)

**2. Error nama duplikat**

![Error nama duplikat](screenshots/tp14-error-duplikat.png)

**3. Berhasil menambahkan karakter baru**

![Sukses dengan kartu baru](screenshots/tp14-sukses.png)

### Bukti Conventional Commits

![Riwayat Git dengan format Conventional Commits](screenshots/conventional-commits.png)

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

## Arsip Screenshot

File berikut adalah salinan dari gambar yang sudah tampil di atas, disimpan dengan nama lama dari sprint sebelumnya.

| File | Sama dengan |
|---|---|
| [terminal-outputTP8.png](screenshots/terminal-outputTP8.png) | GUI TP8 sebelum data diubah |
| [terminal-outputTP10.png](screenshots/terminal-outputTP10.png) | GUI TP10 |
| [terminal-outputTP12.png](screenshots/terminal-outputTP12.png) | GUI TP12 tampilan awal |
| [terminal-outputTP12update.png](screenshots/terminal-outputTP12update.png) | GUI TP12 dengan panel statistik |

## Struktur Project

```text
CharacterManagerr/
├── screenshots/
│   ├── conventional-commits.png
│   ├── gui-character-manager-tp10.png
│   ├── gui-sebelumTP8.png
│   ├── gui-sesudahTP8.png
│   ├── sebelumTP12.png
│   ├── sesudahTP12perbesar.png
│   ├── sesudahTP12update.png
│   ├── terminal-outputTP3.png
│   ├── terminal-outputTP5.png
│   ├── terminal-outputTP8.png
│   ├── terminal-outputTP10.png
│   ├── terminal-outputTP12.png
│   ├── terminal-outputTP12update.png
│   ├── tp14-error-duplikat.png
│   ├── tp14-error-kosong.png
│   └── tp14-sukses.png
├── src/
│   ├── Main.java
│   └── com/unpri/charactermanager/
│       ├── model/
│       │   ├── Character.java
│       │   ├── CharacterManager.java
│       │   └── CharacterType.java
│       └── view/
│           ├── AppTheme.java
│           ├── CharacterFormPanel.java
│           └── MainWindow.java
├── .classpath
└── README.md
```

## Identitas

- **Nama:** Bona Stiven Hutagalung
- **NIM:** 253303621216
- **Mata Kuliah:** Java Visual SIH-6406