package rental.gui;

import rental.model.*;
import rental.service.RentalService;

import javax.swing.*;

public class FormPengembalian {

    public static void tampil(RentalService service, Runnable setelahKembali) {

        JFrame frame = new JFrame("Form Pengembalian Kendaraan");
        frame.setSize(460, 190);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        JLabel labelReservasi = new JLabel("Reservasi:");

        JComboBox<Reservasi> cmbReservasi = new JComboBox<>();
        isiReservasi(cmbReservasi, service);

        JButton btnProses = new JButton("Proses Kembali");
        JButton btnTutup = new JButton("Tutup");

        labelReservasi.setBounds(30, 30, 110, 25);
        cmbReservasi.setBounds(150, 30, 270, 25);

        btnProses.setBounds(110, 90, 140, 30);
        btnTutup.setBounds(270, 90, 100, 30);

        btnProses.addActionListener(e -> {

            Reservasi r = (Reservasi) cmbReservasi.getSelectedItem();

            if (r == null) {
                JOptionPane.showMessageDialog(frame,
                        "Tidak ada kendaraan yang sedang disewa!");
                return;
            }

            service.kembalikan(r);

            JOptionPane.showMessageDialog(frame,
                    "Kendaraan " + r.getKendaraan().getMerk() +
                            " berhasil dikembalikan.");

            isiReservasi(cmbReservasi, service);
            setelahKembali.run();
        });

        btnTutup.addActionListener(e -> frame.dispose());

        frame.add(labelReservasi);
        frame.add(cmbReservasi);
        frame.add(btnProses);
        frame.add(btnTutup);

        frame.setVisible(true);
    }

    // Mengisi combo box hanya dengan reservasi yang belum dikembalikan
    static void isiReservasi(JComboBox<Reservasi> combo, RentalService service) {
        combo.removeAllItems();
        for (Reservasi r : service.cariAktif()) {
            combo.addItem(r);
        }
    }
}
