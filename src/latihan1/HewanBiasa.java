package latihan1;

// Tanpa abstraction — bisa dibuat langsung (contoh kasus yang salah)
public class HewanBiasa {
    private String nama;

    public HewanBiasa(String nama) {
        this.nama = nama;
    }

    public void bersuara() {
        System.out.println(nama + " bersuara tidak jelas...");
    }
}
