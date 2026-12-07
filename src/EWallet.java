public class EWallet implements MetodeBayar {
    public String nama() { return "E-Wallet (diskon 2%)"; }
    public int totalBayar(int total) { return total * 98 / 100; }
}