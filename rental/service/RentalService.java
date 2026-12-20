package rental.service;

import rental.model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RentalService {

    private List<Kendaraan> daftarKendaraan = new ArrayList<>();
    private List<Reservasi> daftarReservasi = new ArrayList<>();

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
    }

    public List<Kendaraan> getDaftarKendaraan() {
        return daftarKendaraan;
    }

    public List<Reservasi> getDaftarReservasi() {
        return daftarReservasi;
    }

    public List<Kendaraan> cariTersedia() {
        List<Kendaraan> hasil = new ArrayList<>();
        for (Kendaraan k : daftarKendaraan) {
            if (k.isTersedia()) {
                hasil.add(k);
            }
        }
        return hasil;
    }

    public List<Reservasi> cariAktif() {
        List<Reservasi> hasil = new ArrayList<>();
        for (Reservasi r : daftarReservasi) {
            if (!r.isSelesai()) {
                hasil.add(r);
            }
        }
        return hasil;
    }

    public Reservasi buatReservasi(Pelanggan p, Kendaraan k, LocalDate mulai,
                                   LocalDate selesai, Pembayaran metode) {
        if (!k.isTersedia()) {
            throw new IllegalStateException(k.getMerk() + " sedang disewa.");
        }
        Reservasi r = new Reservasi(p, k, mulai, selesai, metode);
        k.setTersedia(false);
        daftarReservasi.add(r);
        return r;
    }

    public void kembalikan(Reservasi r) {
        r.getKendaraan().setTersedia(true);
        r.setSelesai(true);
    }
}
