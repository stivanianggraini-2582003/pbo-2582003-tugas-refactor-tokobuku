public class CheckoutService {
    private final StrukPrinter printer;
    private final PenyimpanRiwayat riwayat;
    private final Notifikasi notifikasi;

    public CheckoutService(StrukPrinter printer, PenyimpanRiwayat riwayat, Notifikasi notifikasi) {
        this.printer = printer;
        this.riwayat = riwayat;
        this.notifikasi = notifikasi;
    }

    public void checkout(Keranjang keranjang, String pelanggan, String email, MetodeBayar metode) {
        printer.cetak(pelanggan, keranjang, metode);
        String bayar = Rupiah.format(metode.totalBayar(keranjang.totalBelanja()));
        riwayat.simpan(pelanggan + ";" + keranjang.getIsi().size() + " buku;" + bayar);
        notifikasi.kirim(email, "Terima kasih " + pelanggan + ", total bayar " + bayar);
    }
}