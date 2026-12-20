package rental.model;

public class Motor extends Kendaraan {
    public Motor(String id, String merk, String plat, double tarifDasar) {
        super(id, merk, plat, tarifDasar);
    }
    @Override
    public double hitungTarif(int hari) { return tarifDasar * hari; }
    @Override
    public String getJenis() { return "Motor"; }
}
