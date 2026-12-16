# Character Manager — TP14 (Java Visual SIH-6406)

TP12 menyempurnakan antarmuka Swing dengan wireframe yang terstruktur dan bar status. Perubahan ini berfokus pada susunan komponen menggunakan layout manager agar tampilan tetap rapi saat ukuran jendela berubah.

## Wireframe MainWindow v0.5

```text
+------------------------------------------------------------------+
| JPanel header — BorderLayout.NORTH                               |
|   JLabel judul                                                   |
+-----------------------------------------------+------------------+
| JScrollPane — BorderLayout.CENTER             | JPanel legenda   |
|   JPanel kartu karakter                       | BorderLayout.EAST|
|   GridLayout(0, 1)                             | BoxLayout Y_AXIS|
|                                               |                  |
+-----------------------------------------------+------------------+
| JPanel status — BorderLayout.SOUTH                               |
|   BorderLayout: status kiri, versi kanan                         |
+------------------------------------------------------------------+
```

## Praktik Layout dan Bar Status

- Panel utama menggunakan `BorderLayout`: header ditempatkan di utara, daftar kartu yang dapat digulir di tengah, legenda role di timur, dan bar status di selatan.
- Daftar karakter berada di dalam `JScrollPane`; kartu disusun satu kolom menggunakan `GridLayout(0, 1)`.
- Legenda role menggunakan `BoxLayout` pada sumbu Y, sehingga chip role tersusun vertikal.
- Bar status menggunakan `BorderLayout`: pesan status berada di kiri dan versi aplikasi di kanan. Saat jendela diperlebar, kedua label tetap di ujung masing-masing dan ruang tambahan mengisi bagian tengah.
- Konstanta `APP_VERSION` yang sama dipakai untuk judul jendela dan label versi agar nilainya konsisten. Bar status menggunakan `FONT_MONO` dan `TEXT_MUTED` dari `AppTheme`.

## Tampilan Program

Screenshot menunjukkan jendela Character Manager v0.5 dengan daftar karakter yang dapat digulir, legenda role, pesan status di kiri, dan versi di kanan.
![Screenshot output terminal Character Manager](screenshots/terminal-outputTP3.png)
![Screenshot output terminal Character Manager](screenshots/terminal-outputTP5.png)
![Screenshot output terminal Character Manager](screenshots/terminal-outputTP8.png)
![Screenshot output terminal Character Manager](screenshots/terminal-outputTP10.png)
![Character Manager v0.5 dengan bar status](screenshots/terminal-outputTP12.png)
![Character Manager v0.5 dengan bar status](screenshots/terminal-outputTP12update.png)

## Struktur Project

```text
CharacterManager/
├── screenshots/
│   └── terminal-output.png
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

## TP14 — Form Input, Validasi, dan MVC (v0.6)

### Screenshot

![Error nama kosong](screenshots/tp14-error-kosong.png)
![Error nama duplikat](screenshots/tp14-error-duplikat.png)
![Sukses dengan kartu baru](screenshots/tp14-sukses.png)

### Letak aturan validasi

| Aturan | Lapisan | Alasan |
| --- | --- | --- |
| Nama 3–20 karakter dan format huruf/angka | View | Membimbing pengguna saat mengetik |
| Tambahan 1: tidak boleh spasi ganda dalam nama | View | Hanya menyangkut kerapian hasil ketikan |
| Tambahan 2: daftar maksimal 20 karakter | Model (`CharacterManager`) | Batas koleksi harus berlaku untuk semua sumber data |
| MAGE maksimal level 60 (mini-challenge) | Model (`Character`) | Aturan permainan; `CharacterFormPanel` hanya menampilkan pesannya |

### Tabel uji

Data awal berisi 8 karakter.

| No | Input | Hasil diharapkan | Hasil nyata | Penangkap |
| --- | --- | --- | --- | --- |
| 1 | Nama kosong | Pesan wajib diisi | "Nama wajib diisi, contoh: Srikandi" | View |
| 2 | Nama `Al` | Ditolak, terlalu pendek | "Nama harus 3 sampai 20 karakter" | View |
| 3 | Nama `A!ka` | Ditolak, format salah | "Awali dengan huruf; hanya huruf, angka, spasi, ' atau -" | View |
| 4 | Nama `Raden  Wijaya` (dua spasi) | Ditolak | "Gunakan satu spasi saja di antara kata" | View |
| 5 | Nama `arjuna` | Ditolak, duplikat | "Nama 'arjuna' sudah dipakai, pilih nama lain" | View (bertanya ke Model) |
| 6 | Level `150` | Ditolak | "Level harus angka bulat 1 sampai 99" | View |
| 7 | Level `12abc` | Ditolak | "Level harus angka bulat 1 sampai 99" | View |
| 8 | MAGE, level 61 | Ditolak | "MAGE tidak boleh level di atas 60" | Model |
| 9 | MAGE, level 60 | Diterima | Kartu baru tampil | - |
| 10 | Nama `  Srikandi  `, ARCHER, 10 | Diterima setelah `trim()` | Kartu baru tampil | - |
| 11 | Karakter ke-21 | Ditolak | "Daftar penuh: maksimal 20 karakter" | Model |

Catatan: pada awalnya `commitEdit()` menerima `12abc` sebagai 12, berbeda dari harapan. Perbaikannya, teks spinner diperiksa dulu dengan `matches("\\d+")` sebelum `commitEdit()`.

### Kompromi sementara

Pada sprint ini `ActionListener` di `CharacterFormPanel` dibuat minimal, hanya memanggil `submit()`. View juga masih memanggil `manager.addCharacter()` secara langsung, lalu meminta jendela menjalankan `refreshList()`. Cara ini membuat View mengurus alur penyimpanan sekaligus tampilan. Tanggung jawab tersebut sebaiknya dipindahkan ke Controller pada pertemuan berikutnya.

**Analisis Bagian D (Google Docs):** [ISI LINK GOOGLE DOCS]

## Identitas

- **Nama:** Bona Stiven Hutagalung
- **NIM:** 253303621216
- **Link:** https://1drv.ms/w/c/1d78f010e614b050/IQDp0EqCajPxR5xtBSTByi9XAQ8jsh1Ym_CfVPMTYoUD__Q?e=pcJWD8
