Character Manager — TP14 (Java Visual SIH-6406)

TP14 menambahkan form input karakter dengan validasi pada antarmuka Swing (v0.6). Aturan data dijaga di Model, sedangkan View menampilkan pesan kesalahan di dekat form.

<<<<<<< Updated upstream
Wireframe MainWindow v0.6
text
=======
## Wireframe MainWindow v0.6

```text
>>>>>>> Stashed changes
+------------------------------------------------------------------+
| NORTH  : judul, jumlah karakter, statistik (GridLayout 2x2)      |
+-----------------------------------------------+------------------+
| CENTER : JScrollPane berisi kartu karakter    | EAST : legenda   |
+-----------------------------------------------+------------------+
| SOUTH  : CharacterFormPanel (Nama, Role, Level, Tambah, error)   |
|          bar status: pesan di kiri, versi di kanan               |
+------------------------------------------------------------------+
TP14 — Form Input, Validasi, dan MVC (v0.6)
Screenshot

<<<<<<< Updated upstream
Error nama kosong Error nama duplikat Sukses dengan kartu baru

Letak aturan validasi
Aturan	Lapisan	Alasan
Nama 3–20 karakter dan format huruf/angka	View	Membimbing pengguna saat mengetik
Tambahan 1: tidak boleh spasi ganda dalam nama	View	Hanya menyangkut kerapian hasil ketikan
Tambahan 2: daftar maksimal 20 karakter	Model (CharacterManager)	Batas koleksi harus berlaku untuk semua sumber data
MAGE maksimal level 60 (mini-challenge)	Model (Character)	Aturan permainan; CharacterFormPanel hanya menampilkan pesannya
Tabel uji

Data awal berisi 8 karakter.

No	Input	Hasil diharapkan	Hasil nyata	Penangkap
1	Nama kosong	Pesan wajib diisi	"Nama wajib diisi, contoh: Srikandi"	View
2	Nama Al	Ditolak, terlalu pendek	"Nama harus 3 sampai 20 karakter"	View
3	Nama A!ka	Ditolak, format salah	"Awali dengan huruf; hanya huruf, angka, spasi, ' atau -"	View
4	Nama Raden  Wijaya (dua spasi)	Ditolak	"Gunakan satu spasi saja di antara kata"	View
5	Nama arjuna	Ditolak, duplikat	"Nama 'arjuna' sudah dipakai, pilih nama lain"	View (bertanya ke Model)
6	Level 150	Ditolak	"Level harus angka bulat 1 sampai 99"	View
7	Level 12abc	Ditolak	"Level harus angka bulat 1 sampai 99"	View
8	MAGE, level 61	Ditolak	"MAGE tidak boleh level di atas 60"	Model
9	MAGE, level 60	Diterima	Kartu baru tampil	-
10	Nama  Srikandi , ARCHER, 10	Diterima setelah trim()	Kartu baru tampil	-
11	Karakter ke-21	Ditolak	"Daftar penuh: maksimal 20 karakter"	Model

Catatan: pada awalnya commitEdit() menerima 12abc sebagai 12, berbeda dari harapan. Perbaikannya, teks spinner diperiksa dulu dengan matches("\\d+") sebelum commitEdit().

Kompromi sementara

Pada sprint ini ActionListener di CharacterFormPanel dibuat minimal, hanya memanggil submit(). View juga masih memanggil manager.addCharacter() secara langsung, lalu meminta jendela menjalankan refreshList(). Cara ini membuat View mengurus alur penyimpanan sekaligus tampilan. Tanggung jawab tersebut sebaiknya dipindahkan ke Controller pada pertemuan berikutnya.

Analisis Bagian D (Google Docs): [ISI LINK GOOGLE DOCS]

Screenshot Versi Sebelumnya

Screenshot output terminal Character Manager Screenshot output terminal Character Manager Screenshot output terminal Character Manager Screenshot output terminal Character Manager Character Manager v0.5 dengan bar status Character Manager v0.5 dengan bar status
## Tampilan Program
=======
## TP14 — Form Input, Validasi, dan MVC (v0.6)

### Screenshot

**Error nama kosong**

![Error nama kosong](screenshots/tp14-error-kosong.png)

**Error nama duplikat**

![Error nama duplikat](screenshots/tp14-error-duplikat.png)

**Sukses dengan kartu baru**

![Sukses dengan kartu baru](screenshots/tp14-sukses.png)

### Spinner level

Level diatur dengan `JSpinner` yang memakai `SpinnerNumberModel` dengan rentang 1 sampai 99 (`Character.MIN_LEVEL` dan `Character.MAX_LEVEL`). Teks yang bukan angka bulat, atau angka di luar rentang, ditolak dengan pesan error di bawah form.

### Letak aturan validasi

| Aturan | Lapisan | Alasan |
|---|---|---|
| Nama 3–20 karakter dan format huruf/angka | View | Membimbing pengguna saat mengetik |
| Tambahan 1: tidak boleh spasi ganda dalam nama | View | Hanya menyangkut kerapian hasil ketikan |
| Tambahan 2: daftar maksimal 20 karakter | Model (`CharacterManager`) | Batas koleksi harus berlaku untuk semua sumber data |
| MAGE maksimal level 60 (mini-challenge) | Model (`Character`) | Aturan permainan; `CharacterFormPanel` hanya menampilkan pesannya |

### Tabel uji

Data awal berisi 8 karakter. Kolom "Hasil nyata" diambil dari hasil pengujian langsung pada form.

| No | Input | Hasil diharapkan | Hasil nyata | Penangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Ditolak, pesan wajib diisi | Periksa: Nama wajib diisi, contoh: Srikandi | View |
| 2 | Nama `Al` | Ditolak, terlalu pendek | Periksa: Nama harus 3 sampai 20 karakter | View |
| 3 | Nama `A!ka` | Ditolak, format salah | Periksa: Awali dengan huruf; hanya huruf, angka, spasi, ' atau - | View |
| 4 | Nama `Raden  Wijaya` (dua spasi) | Ditolak | Periksa: Gunakan satu spasi saja di antara kata | View |
| 5 | Nama `arjuna` (sudah ada) | Ditolak, duplikat | Periksa: Nama 'arjuna' sudah dipakai, pilih nama lain | View (bertanya ke Model) |
| 6 | Level `150` | Ditolak | Periksa: Level harus angka bulat 1 sampai 99 | View |
| 7 | Level `12abc` | Ditolak | Periksa: Level harus angka bulat 1 sampai 99 | View |
| 8 | MAGE, level `61` | Ditolak | Periksa: MAGE tidak boleh level di atas 60 | Model |
| 9 | MAGE, level `60` | Diterima | Kartu baru tampil | — |
| 10 | Nama `  Srikandi  ` (spasi di tepi), ARCHER, level `10` | Diterima setelah `trim()` | Kartu baru tampil | — |
| 11 | Karakter ke-21 (daftar sudah 20) | Ditolak | Periksa: Daftar penuh: maksimal 20 karakter | Model |

Catatan: pada awalnya `commitEdit()` menerima `12abc` sebagai `12`, berbeda dari harapan. Perbaikannya, teks spinner diperiksa dulu dengan `matches("\\d+")` sebelum `commitEdit()`.

### Kompromi sementara

Pada sprint ini `ActionListener` di `CharacterFormPanel` dibuat minimal, hanya memanggil `submit()`. View juga masih memanggil `manager.addCharacter()` secara langsung, lalu meminta jendela menjalankan `refreshList()`. Cara ini membuat View mengurus alur penyimpanan sekaligus tampilan. Tanggung jawab tersebut sebaiknya dipindahkan ke Controller pada pertemuan berikutnya.

### Analisis Bagian D (Google Docs)

https://docs.google.com/document/d/17GqQXSWQyl-z5BCJ7mKT-w3D4pZz0E5s/edit?usp=sharing&ouid=103863794016157285371&rtpof=true&sd=true
>>>>>>> Stashed changes


### Screenshot

![Error nama kosong](screenshots/tp14-error-kosong.png)
![Error nama duplikat](screenshots/tp14-error-duplikat.png)
![Sukses dengan kartu baru](screenshots/tp14-sukses.png)



Struktur Project
text
CharacterManager/
├── screenshots/
<<<<<<< Updated upstream
│   ├── terminal-outputTP3.png ... TP12update.png
=======
│   ├── terminal-outputTP3.png ... terminal-outputTP12update.png
>>>>>>> Stashed changes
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
<<<<<<< Updated upstream
Identitas
Nama: Bona Stiven Hutagalung
NIM: 253303621216
Link: https://1drv.ms/w/c/1d78f010e614b050/IQDp0EqCajPxR5xtBSTByi9XAQ8jsh1Ym_CfVPMTYoUD__Q?e=pcJWD8
=======
```

## Identitas

- **Nama:** Bona Stiven Hutagalung
- **NIM:** 253303621216
- **Google Docs Bagian D TP14:** https://docs.google.com/document/d/17GqQXSWQyl-z5BCJ7mKT-w3D4pZz0E5s/edit?usp=sharing&ouid=103863794016157285371&rtpof=true&sd=true
>>>>>>> Stashed changes
