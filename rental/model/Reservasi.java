package rental.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservasi {
    private Pelanggan pelanggan;
    private Kendaraan kendaraan;
    private LocalDate tanggalMulai;
    private LocalDate tanggalSelesai;
    private Pembayaran pembayaran;
    private boolean selesai = false;

    public Reservasi(Pelanggan pelanggan, Kendaraan kendaraan,
                     LocalDate mulai, LocalDate selesai, Pembayaran pembayaran) {
        this.pelanggan = pelanggan;
        this.kendaraan = kendaraan;
        this.tanggalMulai = mulai;
        this.tanggalSelesai = selesai;
        this.pembayaran = pembayaran;
    }

    public int getDurasi() {
        return (int) ChronoUnit.DAYS.between(tanggalMulai, tanggalSelesai);
    }
    public double getTotalBiaya() { return kendaraan.hitungTarif(getDurasi()); }

    public Pelanggan getPelanggan() { return pelanggan; }
    public Kendaraan getKendaraan() { return kendaraan; }
    public LocalDate getTanggalSelesai() { return tanggalSelesai; }
    public Pembayaran getPembayaran() { return pembayaran; }
    public boolean isSelesai() { return selesai; }
    public void setSelesai(boolean selesai) { this.selesai = selesai; }

    @Override
    public String toString() {
        return pelanggan.getNama() + " - " + kendaraan.getMerk() +
                " (batas kembali: " + tanggalSelesai + ")";
    }
}
