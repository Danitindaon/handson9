package latihan1;

// Abstract class
public abstract class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    // Abstract method — wajib diimplementasikan di subclass
    public abstract void bersuara();

    // Concrete method — bisa langsung digunakan oleh subclass
    public void makan() {
        System.out.println(nama + " sedang makan");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur");
    }
}
