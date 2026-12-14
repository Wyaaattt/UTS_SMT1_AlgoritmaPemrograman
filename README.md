# Program Menu Pilihan — UTS Algoritma Pemrograman

Program aplikasi konsol (CLI) berbasis Java untuk Ujian Tengah Semester mata kuliah **Algoritma Pemrograman** (Kelas **TIF RP 26D** — Universitas Teknologi Bandung).

## Fitur Program

Program menampilkan menu interaktif dengan 5 pilihan operasi:

1. **Nilai Faktorial dari sebuah bilangan**
   - Menghitung faktorial ($n!$) dari bilangan bulat non-negatif.
   - Menolak bilangan negatif dan menghentikan perhitungan jika hasil melebihi batas tipe data `long` (maksimal `20!`).
2. **Positif dan Negatif dari sebuah bilangan**
   - Menentukan apakah bilangan yang dimasukkan bernilai positif, negatif, atau nol (bukan positif ataupun negatif).
3. **Hasil Pangkat**
   - Menampilkan hasil perpangkatan dari pangkat `1` hingga `10` untuk bilangan yang dimasukkan, dan berhenti jika hasil melebihi batas `long`.
4. **Tabel Genap dan Ganjil**
   - Menampilkan daftar bilangan genap (mulai dari `2`) dan bilangan ganjil (mulai dari `1`) hingga batas angka yang dimasukkan.
5. **Keluar**
   - Mengakhiri program.

Selain itu, program menyediakan validasi input agar pilihan dan nilai bilangan hanya menerima angka bulat, serta konfirmasi `Ingin mencoba lagi? [Y/N]` setelah setiap operasi (kecuali saat memilih keluar).

## Struktur File

- `App.java` — Kode sumber utama program Java.
- `Algoritma.txt` — Pseudocode algoritma untuk seluruh prosedur dan fungsi pada program.
- `Soal_Uts_AIgo_TIFRP26D.pdf` — Dokumen soal UTS Algoritma Pemrograman.
- `README.md` — Dokumentasi project.

## Prasyarat

- **Java Development Kit (JDK) 14 atau lebih baru** (kode menggunakan *arrow syntax* pada `switch` dan `String.repeat`).

## Cara Menjalankan

1. Kompilasi kode sumber:
   ```bash
   javac App.java
   ```
2. Jalankan program:
   ```bash
   java App
   ```

## Contoh Output

```text
============================================
Menu Pilihan
============================================
1. Nilai Faktorial dari sebuah bilangan
2. Positif dan Negatif dari sebuah bilangan
3. Hasil Pangkat
4. Tabel Genap dan Ganjil
5. Keluar
============================================
Pilihan Anda No (1-5): 1
Masukkan bilangan: 5
Nilai Faktorial 5 adalah 120

Ingin mencoba lagi? [Y/N]: N
```
