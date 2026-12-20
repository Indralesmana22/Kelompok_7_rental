package rental.model;

public class Transfer implements Pembayaran {

    private String bank;

    public Transfer(String bank) {
        this.bank = bank;
    }

    @Override
    public String bayar(double jumlah) {
        return String.format("Transfer via %s Rp%,.0f berhasil.", bank, jumlah);
    }

    @Override
    public String getMetode() {
        return "Transfer " + bank;
    }
}
