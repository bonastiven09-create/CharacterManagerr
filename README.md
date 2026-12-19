# Character Manager — TP8 (Java Visual SIH-6406)

Project Java untuk mengelola dan menampilkan karakter melalui antarmuka grafis. TP8 berfokus pada daftar karakter dinamis, statistik rata-rata level, dan pemisahan peran Model-View.

## Bukti Output Program

**Sebelum data diubah** (5 karakter, Rata-rata Level 4.0):

![MainWindow sebelum data diubah](screenshots/gui-sebelumTP8.png)

**Sesudah data diubah** (level Raka diubah dari 2 menjadi 10, Rata-rata Level menjadi 5.6; perubahan sementara untuk pengujian):

![MainWindow sesudah data diubah](screenshots/gui-sesudahTP8.png)

## Aliran Data dan MVC

`Main` menyiapkan data karakter melalui `CharacterManager`, yang bertindak sebagai bagian Model untuk mengelola koleksi. `Main` lalu mengambil salinan koleksi dengan `getAllCharacters()` dan meneruskannya ke constructor `MainWindow`. `MainWindow` berperan sebagai View: ia mengiterasi data tersebut untuk menampilkan lima karakter dan menghitung rata-rata level. Dengan demikian, pengelolaan data berada di Model, sedangkan penyajian antarmuka berada di View dan `Main` mengoordinasikan keduanya.

## Karakter Tambahan

- **Brisa** — HEALER, level 6: dipilih sebagai karakter pendukung dengan level lebih tinggi agar variasi tipe dan statistik di daftar lebih terlihat.
- **Raka** — WARRIOR, level 2: dipilih sebagai petarung pemula; levelnya yang rendah memberi kontras dengan karakter level tinggi seperti Brisa.

## Struktur Project

```text
CharacterManager/
├── screenshots/
│   └── terminal-outputTP8.png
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
│                   └── MainWindow.java
└── README.md
```

## Identitas

- **Nama:** Bona Stiven Hutagalung
- **NIM:** 253303621216
- **Google Docs Bagian D TP8:** [Analisis GUI Swing dan MVC — TP8](https://docs.google.com/document/d/1CFZutZbmo20R1xyMzvzOTYwbzUvZViX0/edit?usp=sharing)