package rental.model;

public abstract class Kendaraan {
    private String id;
    private String merk;
    private String plat;
    protected double tarifDasar; // tarif per hari
    private boolean tersedia = true;

    public Kendaraan(String id, String merk, String plat, double tarifDasar) {
        this.id = id;
        this.merk = merk;
        this.plat = plat;
        this.tarifDasar = tarifDasar;
    }

    // Polymorphism: tiap jenis kendaraan menghitung tarif dengan cara sendiri
    public abstract double hitungTarif(int hari);
    public abstract String getJenis();

    public String getId() { return id; }
    public String getMerk() { return merk; }
    public String getPlat() { return plat; }
    public double getTarifDasar() { return tarifDasar; }
    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }

    @Override
    public String toString() {
        return String.format("[%s] %s %s (%s) - Rp%,.0f/hari - %s",
                getJenis(), merk, id, plat, tarifDasar, tersedia ? "Tersedia" : "Disewa");
    }
}
