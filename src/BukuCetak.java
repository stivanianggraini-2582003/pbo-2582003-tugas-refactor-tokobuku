public class BukuCetak extends Buku implements BisaDikirim {
    private final int beratGram;

    public BukuCetak(String judul, String penulis, int harga, int beratGram) {
        super(judul, penulis, harga);
        this.beratGram = beratGram;
    }

    public int getBeratGram() { return beratGram; }

    private int ongkir() { return (beratGram + 499) / 500 * 5000; }

    public int hargaAkhir() { return getHarga() + ongkir(); }

    public String keterangan() {
        return beratGram + " gram, ongkir " + Rupiah.format(ongkir());
    }

    @Override
    public void daftarkan(Keranjang keranjang) { keranjang.tambahKiriman(this); }
}