interface customer{
    void pesan();
    void makan();
    void bayar();
}
interface server{
    void ambilPesanan();
    void ambilMakanan();
    void sajikanMakanan();
    void ambilPembayaran();
    void bersihkanMeja();
}
interface cheft{
    void menyiapkanMakanan();
    void makananSiap();
}
class Pelanggan1 implements customer{
    public void pesan() {
        System.out.println("Pelanggan: Saya memesan makanan");
    }
    public void makan() {
        System.out.println("Pelanggan: Saya sedang makan");
    }
    public void bayar() {
        System.out.println("Pelanggan: Saya membayar makanan");
    }
}
class server1 implements server {

    public void ambilPesanan() {
        System.out.println("Server: Saya ambil Pesanan.");
    }
    public void ambilMakanan() {
        System.out.println("Server: Saya ambil Makanan.");
    }
    public void sajikanMakanan() {
        System.out.println("Server: Saya sajikan Makanan.");
    }
    public void ambilPembayaran() {
        System.out.println("Server: Saya ambil Pembayaran.");
    }
    public void bersihkanMeja() {
        System.out.println("Server: Saya bersihkan Meja.");
    }
}
class cheft1 implements cheft {
    public void menyiapkanMakanan() {
        System.out.println("cheft: Saya meyiapkan makanan");
    }
    public  void makananSiap() {
        System.out.println("cheft: Saya infokan makanan siap");
    }
}
// Main class to test the interface
public class Main {
    public static void main(String[] args) {
        customer pelangganA = new Pelanggan1();
        server serverA = new server1();
        cheft cheftA = new cheft1();
        pelangganA.pesan();
        serverA.ambilPesanan();
        cheftA.menyiapkanMakanan();
        cheftA.makananSiap();
        serverA.sajikanMakanan();
        pelangganA.bayar();
        serverA.ambilPembayaran();
        serverA.bersihkanMeja();

    }

}