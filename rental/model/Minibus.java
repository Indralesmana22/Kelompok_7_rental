package rental.model;

public class Minibus extends Kendaraan {
    private static final double BIAYA_SOPIR_PER_HARI = 150000;
    public Minibus(String id, String merk, String plat, double tarifDasar) {
        super(id, merk, plat, tarifDasar);
    }
    @Override
    public double hitungTarif(int hari) { return (tarifDasar + BIAYA_SOPIR_PER_HARI) * hari; }
    @Override
    public String getJenis() { return "Minibus"; }
}
