public class StrukPrinter {
    public void cetak(String pelanggan, Keranjang keranjang, MetodeBayar metode) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        for (Buku b : keranjang.getIsi()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + Rupiah.format(b.getHarga()));
            System.out.println("  Keterangan  : " + b.keterangan());
            System.out.println("  Harga akhir : " + Rupiah.format(b.hargaAkhir()));
        }
        int total = keranjang.totalBelanja();
        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + Rupiah.format(total));
        System.out.println("Metode bayar  : " + metode.nama());
        System.out.println("Total bayar   : " + Rupiah.format(metode.totalBayar(total)));
        System.out.println("Berat kiriman : " + keranjang.totalBerat() + " gram");
        System.out.println("-------------- LINK UNDUH ---------------");
        for (BisaDiunduh u : keranjang.getUnduhan()) {
            System.out.println(u.linkUnduh());
        }
        System.out.println("-----------------------------------------");
    }
}