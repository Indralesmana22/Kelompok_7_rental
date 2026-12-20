package rental.model;

public class EWallet implements Pembayaran {

    private String namaWallet;

    public EWallet(String namaWallet) {
        this.namaWallet = namaWallet;
    }

    @Override
    public String bayar(double jumlah) {
        return String.format("Pembayaran %s Rp%,.0f berhasil.", namaWallet, jumlah);
    }

    @Override
    public String getMetode() {
        return "E-Wallet " + namaWallet;
    }
}
