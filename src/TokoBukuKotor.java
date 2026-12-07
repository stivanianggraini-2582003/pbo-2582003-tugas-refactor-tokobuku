class Toko {
    Keranjang keranjang = new Keranjang();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();

    void tambah(Buku buku) {
        keranjang.tambah(buku);
    }

    String namaMetode(String metode) {
        if (metode.equals("TUNAI")) return "Tunai";
        if (metode.equals("TRANSFER")) return "Transfer (+Rp2.500)";
        if (metode.equals("EWALLET")) return "E-Wallet (diskon 2%)";
        return "?";
    }

    int totalBayar(String metode, int total) {
        if (metode.equals("TRANSFER")) return total + 2500;
        if (metode.equals("EWALLET")) return total * 98 / 100;
        return total;
    }

    void checkout(String pelanggan, String alamatEmail, String metode) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        for (Buku b : keranjang.getIsi()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + Rupiah.format(b.getHarga()));
            System.out.println("  Keterangan  : " + b.keterangan());
            System.out.println("  Harga akhir : " + Rupiah.format(b.hargaAkhir()));
        }
        int total = keranjang.totalBelanja();
        int bayar = totalBayar(metode, total);
        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + Rupiah.format(total));
        System.out.println("Metode bayar  : " + namaMetode(metode));
        System.out.println("Total bayar   : " + Rupiah.format(bayar));
        System.out.println("Berat kiriman : " + keranjang.totalBerat() + " gram");
        System.out.println("-------------- LINK UNDUH ---------------");
        for (BisaDiunduh u : keranjang.getUnduhan()) {
            System.out.println(u.linkUnduh());
        }
        System.out.println("-----------------------------------------");

        riwayat.simpan(pelanggan + ";" + keranjang.getIsi().size() + " buku;" + Rupiah.format(bayar));
        email.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + Rupiah.format(bayar));
    }
}

public class TokoBukuKotor {
    public static void main(String[] args) {
        Toko toko = new Toko();
        toko.tambah(new BukuCetak("Pemrograman Java", "John Doe", 120000, 750));
        toko.tambah(new BukuCetak("Algoritma Dasar", "Jane Smith", 95000, 400));
        toko.tambah(new BukuDigital("Belajar OOP", "Ani Wijaya", 80000, 12.5));
        toko.tambah(new BukuAudio("Kisah Programmer", "Budi Santoso", 60000, 240));
        toko.checkout("Sari", "sari@mail.com", "EWALLET");
    }
}