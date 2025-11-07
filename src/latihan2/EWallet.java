package latihan2;

public class EWallet implements Pembayaran {
    private String nomorHP;

    public EWallet(String nomorHP) {
        this.nomorHP = nomorHP;
    }

    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Processing E-Wallet payment: Rp " + jumlah);
    }

    @Override
    public void konfirmasiPembayaran() {
        System.out.println("Payment successful via E-Wallet");
    }
}
