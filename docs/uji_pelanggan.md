# Dokumentasi Hasil Pengujian
## Project Laundry Pasundan

**Anggota:** Rizki Anugerah  
**Peran:** Anggota 2  
**Tanggal Pengujian:** 27 Desember 2026

## 1. Tujuan Pengujian

Pengujian dilakukan untuk memastikan fitur pengelolaan pelanggan dan layanan pada aplikasi Laundry Pasundan berjalan sesuai dengan fungsinya.

## 2. Hasil Pengujian

| No. | Skenario Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Login sebagai admin | Admin berhasil masuk ke aplikasi | Login berhasil | Berhasil |
| 2 | Membuka dashboard admin | Dashboard tampil dengan menu pengelolaan | Dashboard tampil | Berhasil |
| 3 | Membuka data pelanggan | Data pelanggan tampil pada tabel | Data Budi Santoso tampil | Berhasil |
| 4 | Membuka harga layanan | Data layanan dan harga tampil | REGULER Rp7.000 dan EKSPRESS Rp12.000 tampil | Berhasil |
| 5 | Mencari pelanggan berdasarkan nama | Data sesuai kata kunci ditampilkan | Pencarian Budi berhasil | Berhasil |
| 6 | Mencari pelanggan berdasarkan nomor telepon | Data sesuai nomor telepon ditampilkan | Pencarian 081200000001 berhasil | Berhasil |
| 7 | Memasukkan nomor telepon tidak valid | Sistem menolak nomor yang tidak sesuai format | Nomor 0812ABC ditolak | Berhasil |
| 8 | Memasukkan nomor telepon duplikat | Sistem menolak data dengan nomor telepon yang sudah digunakan | Sistem menampilkan pesan penolakan | Berhasil |
| 9 | Mengubah data pelanggan | Perubahan data berhasil disimpan | Nama dan alamat Budi berhasil diperbarui | Berhasil |
| 10 | Memasukkan harga layanan Rp0 | Sistem menolak harga yang tidak valid | Sistem menolak harga Rp0 | Berhasil |

## 3. Pemulihan Data Setelah Pengujian

Setelah pengujian validasi harga selesai, harga layanan dikembalikan ke kondisi awal:
- REGULER: Rp7.000
- EKSPRESS: Rp12.000

## 4. Kesimpulan

Berdasarkan pengujian yang telah dilakukan, fitur login admin, dashboard, pengelolaan pelanggan, pencarian pelanggan, validasi nomor telepon, deteksi data duplikat, perubahan data pelanggan, dan validasi harga layanan telah berjalan sesuai hasil yang diharapkan.
