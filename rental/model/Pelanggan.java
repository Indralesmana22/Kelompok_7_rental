package rental.model;

public class Pelanggan {
    private String id;
    private String nama;
    private String noHp;

    public Pelanggan(String id, String nama, String noHp) {
        this.id = id;
        this.nama = nama;
        this.noHp = noHp;
    }
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getNoHp() { return noHp; }
}
