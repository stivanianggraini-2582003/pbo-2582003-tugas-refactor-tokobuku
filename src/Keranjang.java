import java.util.ArrayList;

public class Keranjang {
    private final ArrayList<Buku> isi = new ArrayList<>();
    private final ArrayList<BisaDikirim> kiriman = new ArrayList<>();
    private final ArrayList<BisaDiunduh> unduhan = new ArrayList<>();

    public void tambah(Buku buku) {
        isi.add(buku);
        buku.daftarkan(this);
    }

    public void tambahKiriman(BisaDikirim item) { kiriman.add(item); }
    public void tambahUnduhan(BisaDiunduh item) { unduhan.add(item); }

    public ArrayList<Buku> getIsi() { return isi; }
    public ArrayList<BisaDiunduh> getUnduhan() { return unduhan; }

    public int totalBelanja() {
        int total = 0;
        for (Buku b : isi) total += b.hargaAkhir();
        return total;
    }

    public int totalBerat() {
        int total = 0;
        for (BisaDikirim k : kiriman) total += k.getBeratGram();
        return total;
    }
}