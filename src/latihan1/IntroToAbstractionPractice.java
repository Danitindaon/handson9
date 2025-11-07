package latihan1;

// ===== CLASS UTAMA =====
public class IntroToAbstractionPractice {
    public static void main(String[] args) {
        System.out.println("=== TANPA ABSTRACTION ===");

        // Contoh tanpa abstraction
        HewanBiasa hewan = new HewanBiasa("Hewan Umum");
        hewan.bersuara(); // Tidak spesifik jenis hewannya

        System.out.println("\n=== DENGAN ABSTRACTION ===");

        // Buat object Kucing
        Kucing kucing = new Kucing("Kitty");
        kucing.bersuara();
        kucing.makan();
        kucing.tidur();

        // Buat object Anjing
        Anjing anjing = new Anjing("Bobby");
        anjing.bersuara();
        anjing.makan();
        anjing.tidur();

        // Buat object Burung
        Burung burung = new Burung("Tweety");
        burung.bersuara();
        burung.makan();
        burung.tidur();

        System.out.println("\n=== DEMONSTRASI ABSTRACTION ===");

        Hewan[] hewanArray = new Hewan[3];
        hewanArray[0] = new Kucing("Kitty");
        hewanArray[1] = new Anjing("Bobby");
        hewanArray[2] = new Burung("Tweety");

        for (Hewan h : hewanArray) {
            h.bersuara();
        }

        System.out.println("\n=== KEUNTUNGAN ABSTRACTION ===");

        /*
         * 1. Menghindari pembuatan objek dari class yang terlalu umum.
         * 2. Mempermudah pengelompokan perilaku yang wajib dimiliki subclass.
         * 3. Membuat kode lebih terstruktur dan mudah dikembangkan.
         * 4. Mendukung konsep polymorphism.
         * 5. Menyembunyikan detail implementasi dari pengguna class.
         */
    }
}
