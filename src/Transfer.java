public class Transfer implements MetodeBayar {
    public String nama() { return "Transfer (+Rp2.500)"; }
    public int totalBayar(int total) { return total + 2500; }
}