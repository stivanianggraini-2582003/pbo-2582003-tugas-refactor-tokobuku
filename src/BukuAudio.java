public class BukuAudio extends Buku implements BisaDiunduh {
    private final int durasiMenit;

    public BukuAudio(String judul, String penulis, int harga, int durasiMenit) {
        super(judul, penulis, harga);
        this.durasiMenit = durasiMenit;
    }

    public int hargaAkhir() { return getHarga() * 90 / 100; }
    public String keterangan() { return durasiMenit + " menit, diskon 10%"; }
    public String linkUnduh() { return "https://toko.buku/audio/" + slug(); }

    @Override
    public void daftarkan(Keranjang keranjang) { keranjang.tambahUnduhan(this); }
}