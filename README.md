# Character Manager — TP5

> **Mata kuliah:** Java Visual SIH-6406  
> **Bahasa:** Java

Aplikasi sederhana untuk mengelola karakter permainan. Project ini menggunakan class, enum, dan package untuk menerapkan encapsulation, operasi CRUD, serta analisis koleksi karakter.

## Daftar Isi

- [Gambaran Umum](#gambaran-umum)
- [Fitur TP5](#fitur-tp5)
- [Analisis Pengujian TP5](#analisis-pengujian-tp5)
- [Menjalankan Program](#menjalankan-program)
- [Struktur Project](#struktur-project)
- [Identitas](#identitas)

## Gambaran Umum

Karakter memiliki nama, tipe, level, HP, attack, dan mana. Tipe karakter didefinisikan menggunakan enum `CharacterType`, sedangkan `CharacterManager` bertanggung jawab mengelola kumpulan karakter.

## Fitur TP5

### A. Kesetaraan Karakter dan Pencegahan Duplikat

- `Character.equals()` membandingkan karakter berdasarkan nama secara case-sensitive.
- `hashCode()` menggunakan atribut nama agar konsisten dengan `equals()`.
- `CharacterManager.addCharacter()` menolak karakter dengan nama yang sudah terdaftar.

### B. Operasi CRUD dan Statistik

- Menambahkan karakter, mencari berdasarkan nama, dan menghapus berdasarkan nama.
- Menghitung jumlah karakter melalui `getTotalCharacters()`.
- Menghitung rata-rata level melalui `getAverageLevel()`.
- Manager kosong menghasilkan rata-rata `0`, sehingga tidak terjadi pembagian dengan nol.

### C. Pencarian dan Perhitungan Berdasarkan Tipe

- `findByType(CharacterType type)` mengembalikan list baru berisi karakter dengan tipe yang cocok.
- `countByType(CharacterType type)` hanya mengembalikan jumlah (`int`), bukan list internal. Dengan begitu, pemanggil dapat memperoleh ringkasan tanpa akses langsung ke koleksi manager.

### D. Salinan List dan Object Reference

- `getAllCharacters()` membuat defensive copy dari list internal. Menambahkan atau menghapus elemen pada list salinan tidak mengubah jumlah karakter di manager.
- Salinan tersebut bersifat **shallow copy**: elemen karakter di dalamnya masih merujuk ke object yang sama. Karena itu, perubahan field sebuah karakter melalui reference lain tetap terlihat pada object yang dikelola manager.
- Pengujian di `Main` membandingkan dua reference ke karakter Arjuna. Hasil `asli == duplikatReferensi` bernilai `true`; perubahan level melalui salah satunya terlihat melalui reference lainnya.

## Analisis Pengujian TP5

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

## Menjalankan Program

Pastikan JDK sudah terpasang, lalu jalankan perintah berikut di PowerShell dari direktori utama project:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/Main.java src/com/unpri/charactermanager/model/Character.java src/com/unpri/charactermanager/model/CharacterManager.java src/com/unpri/charactermanager/model/CharacterType.java
java -cp out Main
```

Program mencetak hasil uji TP5 langsung ke terminal.

## Struktur Project

```text
CharacterManager/
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               └── model/
│                   ├── Character.java
│                   ├── CharacterManager.java
│                   └── CharacterType.java
└── README.md
```

## Identitas

- **Nama:** Bona Stiven Hutagalung
- **NIM:** 253303621216
- **Google Docs Bagian D:** [Analisis GUI dan MVC — TP5](https://docs.google.com/document/d/1PZDh0kzprqxOiSTvXFKerSKKpELEuF33/edit?usp=sharing)