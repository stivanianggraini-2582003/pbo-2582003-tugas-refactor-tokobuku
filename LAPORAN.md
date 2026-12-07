# Laporan Refactor Toko Buku

## S - Single Responsibility
(a) Kode awal:
```java
class Toko { ... void checkout(...) { ... } String formatRupiah(int angka) { ... } }
```
(b) Masalah: Class Toko mengerjakan terlalu banyak hal, dari menyimpan keranjang, menghitung harga, mencetak struk, sampai format rupiah. Kalau salah satu berubah, class yang sama harus dibongkar.

(c) Perbaikan: Keranjang, StrukPrinter, CheckoutService, Rupiah

## O - Open/Closed
(a) Kode awal:
```java
switch (b.jenis) { case "CETAK": ... }
if (metode.equals("TUNAI")) { ... }
```
(b) Masalah: Setiap ada jenis buku atau metode bayar baru, switch dan if yang sudah jalan harus diedit lagi, jadi rawan merusak yang lama.

(c) Perbaikan: Buku dan turunannya, MetodeBayar (Tunai, Transfer, EWallet)

## L - Liskov Substitution
(a) Kode awal:
```java
throw new UnsupportedOperationException(judul + " tidak punya berat");
```
(b) Masalah: Buku dianggap punya semua method Produk, padahal kalau buku digital diminta beratnya, program malah error. Jadi objeknya tidak bisa dipakai dengan aman.

(c) Perbaikan: BukuCetak, BukuDigital, BukuAudio

## I - Interface Segregation
(a) Kode awal:
```java
interface Produk { ... int getBeratGram(); String linkUnduh(); int getDurasiMenit(); }
```
(b) Masalah: Interface Produk terlalu gemuk. Buku cetak dipaksa punya link unduh dan durasi, buku digital dipaksa punya berat.

(c) Perbaikan: BisaDikirim, BisaDiunduh

## D - Dependency Inversion
(a) Kode awal:
```java
EmailSender email = new EmailSender();
FileRiwayat riwayat = new FileRiwayat();
```
(b) Masalah: Toko membuat sendiri pengirim email dan penyimpan riwayat, jadi terikat ke class itu. Mau ganti ke WhatsApp atau database harus mengubah Toko.

(c) Perbaikan: Notifikasi, PenyimpanRiwayat, constructor CheckoutService

## YAGNI / KISS
Menurut saya Rupiah dan StrukPrinter belum perlu dibuatkan interface. Formatnya cuma satu dan belum ada kebutuhan struk jenis lain, jadi menambah abstraksi hanya membuat kode lebih rumit.