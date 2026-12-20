package rental.model;

public class Tunai implements Pembayaran {

    @Override
    public String bayar(double jumlah) {
        return String.format("Pembayaran TUNAI Rp%,.0f diterima.", jumlah);
    }

    @Override
    public String getMetode() {
        return "Tunai";
    }
}
