public class BukuDigital extends Buku implements BisaDiunduh {
    private final double ukuranMB;

    public BukuDigital(String judul, String penulis, int harga, double ukuranMB) {
        super(judul, penulis, harga);
        this.ukuranMB = ukuranMB;
    }

    public int hargaAkhir() { return getHarga() * 80 / 100; }
    public String keterangan() { return ukuranMB + " MB, diskon 20%"; }
    public String linkUnduh() { return "https://toko.buku/ebook/" + slug(); }

    @Override
    public void daftarkan(Keranjang keranjang) { keranjang.tambahUnduhan(this); }
}