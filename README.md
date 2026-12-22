# Character Manager — TP10 (Java Visual SIH-6406)

Project Java untuk menampilkan karakter dalam antarmuka grafis Swing dengan tema dan kartu karakter yang konsisten.

## TP10 — Tema dan Kartu Karakter

### Screenshot GUI
![Screenshot GUI Character Manager TP10](screenshots/terminal-outputTP8.png)
![Screenshot GUI Character Manager TP10](screenshots/gui-character-manager-tp10.png)

### Pemisahan Tema

Warna disimpan di `AppTheme` agar seluruh tampilan memakai palet yang konsisten dan perubahan tema dapat dilakukan di satu tempat. `Character` adalah bagian Model yang menyimpan data serta aturan karakter, bukan detail presentasi seperti warna layar. Pemisahan ini menjaga Model tetap dapat digunakan tanpa Swing dan mencegah logika tampilan tersebar ke dalam data domain.

### Properti tambahan

- **Tooltip berisi deskripsi role, HP, dan ATK:** memberi detail tambahan saat pengguna mengarahkan kursor tanpa membuat kartu utama lebih padat.
- **Kartu level 1 dinonaktifkan:** menandai karakter pemula yang belum aktif dan membedakannya secara visual dari karakter siap pakai.

## Struktur Project

```text
CharacterManager/
├── screenshots/
│   ├── gui-character-manager-tp10.png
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

Nama: Bona Stiven Hutagalung
NIM: 253303621216

- **Google Docs Bagian D TP10:** [Analisis TP10: Character Manager v0.4](https://docs.google.com/document/d/1QkIhMVO9QOiMmxDzNUyWoZNTA980LMjB/edit?)usp=sharing&ouid=103863794016157285371&rtpof=true&sd=true
