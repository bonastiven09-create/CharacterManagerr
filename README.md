# Character Manager — TP12 (Java Visual SIH-6406)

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
![Character Manager v0.5 dengan bar status](screenshots/sebelumTP12.png)
![Character Manager v0.5 dengan bar status](screenshots/sesudahTP12update.png)

## Struktur Project

```text
CharacterManager/
├── screenshots/
│   └── sebelum/sesudahTP12.png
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
│                   └── MainWindow.java
└── README.md
```

## Identitas

- **Nama:** Bona Stiven Hutagalung
- **NIM:** 253303621216
- **Google Docs Bagian D TP12:** https://docs.google.com/document/d/1DyGZ8TZFmy08HuXUjdJaQ7cUMa7XRZzZ/edit?usp=sharing&ouid=103863794016157285371&rtpof=true&sd=true