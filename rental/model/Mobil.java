package rental.model;

public class Mobil extends Kendaraan {
    private static final double BIAYA_ASURANSI = 50000; // flat per sewa
    public Mobil(String id, String merk, String plat, double tarifDasar) {
        super(id, merk, plat, tarifDasar);
    }
    @Override
    public double hitungTarif(int hari) { return tarifDasar * hari + BIAYA_ASURANSI; }
    @Override
    public String getJenis() { return "Mobil"; }
}
