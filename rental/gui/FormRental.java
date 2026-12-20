package rental.gui;

import rental.model.*;
import rental.service.RentalService;

import javax.swing.*;
import java.time.LocalDate;

public class FormRental {

    static RentalService service = new RentalService();

    public static void main(String[] args) {

        service.tambahKendaraan(new Motor("M01", "Honda Beat", "A 1234 BC", 80000));
        service.tambahKendaraan(new Motor("M02", "Yamaha NMAX", "A 2345 CD", 120000));
        service.tambahKendaraan(new Mobil("C01", "Toyota Avanza", "A 5678 DE", 300000));
        service.tambahKendaraan(new Minibus("B01", "Toyota Hiace", "A 9012 FG", 700000));

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Form Rental Kendaraan");
            frame.setSize(460, 390);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null);
            frame.setLocationRelativeTo(null);

            JLabel labelNama = new JLabel("Nama Pelanggan:");
            JLabel labelHp = new JLabel("No. HP:");
            JLabel labelKendaraan = new JLabel("Kendaraan:");
            JLabel labelHari = new JLabel("Lama Sewa (hari):");
            JLabel labelBayar = new JLabel("Pembayaran:");

            JTextField txtNama = new JTextField();
            JTextField txtHp = new JTextField();
            JTextField txtHari = new JTextField();

            JComboBox<Kendaraan> cmbKendaraan = new JComboBox<>();
            isiKendaraan(cmbKendaraan);

            String[] metode = {"Tunai", "Transfer BCA", "GoPay"};
            JComboBox<String> cmbBayar = new JComboBox<>(metode);

            JButton btnHitung = new JButton("Hitung Tarif");
            JButton btnSewa = new JButton("Sewa");
            JButton btnLihat = new JButton("Lihat Kendaraan");
            JButton btnKembali = new JButton("Pengembalian Kendaraan");

            labelNama.setBounds(30, 30, 110, 25);
            txtNama.setBounds(150, 30, 270, 25);

            labelHp.setBounds(30, 70, 110, 25);
            txtHp.setBounds(150, 70, 270, 25);

            labelKendaraan.setBounds(30, 110, 110, 25);
            cmbKendaraan.setBounds(150, 110, 270, 25);

            labelHari.setBounds(30, 150, 110, 25);
            txtHari.setBounds(150, 150, 270, 25);

            labelBayar.setBounds(30, 190, 110, 25);
            cmbBayar.setBounds(150, 190, 270, 25);

            btnHitung.setBounds(30, 245, 120, 30);
            btnSewa.setBounds(165, 245, 120, 30);
            btnLihat.setBounds(300, 245, 120, 30);
            btnKembali.setBounds(30, 290, 390, 30);

            // Polymorphism: hitungTarif() berbeda untuk Motor, Mobil, Minibus
            btnHitung.addActionListener(e -> {

                Kendaraan k = (Kendaraan) cmbKendaraan.getSelectedItem();

                if (k == null) {
                    JOptionPane.showMessageDialog(frame,
                            "Tidak ada kendaraan yang tersedia!");
                    return;
                }

                try {
                    int hari = Integer.parseInt(txtHari.getText().trim());

                    if (hari <= 0) {
                        throw new NumberFormatException();
                    }

                    JOptionPane.showMessageDialog(frame,
                            "Jenis: " + k.getJenis() +
                                    "\nLama sewa: " + hari + " hari" +
                                    "\nTotal tarif: " +
                                    String.format("Rp%,.0f", k.hitungTarif(hari)));

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Lama sewa harus berupa angka lebih dari 0!",
                            "Input Salah",
                            JOptionPane.ERROR_MESSAGE);
                }
            });

            btnSewa.addActionListener(e -> {

                String nama = txtNama.getText().trim();
                String noHp = txtHp.getText().trim();
                Kendaraan k = (Kendaraan) cmbKendaraan.getSelectedItem();

                if (nama.isEmpty() || noHp.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Nama dan No. HP wajib diisi!",
                            "Input Salah",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (k == null) {
                    JOptionPane.showMessageDialog(frame,
                            "Tidak ada kendaraan yang tersedia!");
                    return;
                }

                try {
                    int hari = Integer.parseInt(txtHari.getText().trim());

                    if (hari <= 0) {
                        throw new NumberFormatException();
                    }

                    Pelanggan p = new Pelanggan(
                            "P" + (service.getDaftarReservasi().size() + 1), nama, noHp);

                    Pembayaran pembayaran = buatPembayaran(
                            cmbBayar.getSelectedItem().toString());

                    LocalDate mulai = LocalDate.now();
                    Reservasi r = service.buatReservasi(
                            p, k, mulai, mulai.plusDays(hari), pembayaran);

                    String struk = pembayaran.bayar(r.getTotalBiaya());

                    JOptionPane.showMessageDialog(frame,
                            "Reservasi berhasil!" +
                                    "\nPelanggan: " + nama +
                                    "\nKendaraan: " + k.getMerk() + " (" + k.getPlat() + ")" +
                                    "\nLama sewa: " + hari + " hari" +
                                    "\nTotal: " + String.format("Rp%,.0f", r.getTotalBiaya()) +
                                    "\n" + struk);

                    isiKendaraan(cmbKendaraan);
                    txtNama.setText("");
                    txtHp.setText("");
                    txtHari.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Lama sewa harus berupa angka lebih dari 0!",
                            "Input Salah",
                            JOptionPane.ERROR_MESSAGE);
                }
            });

            btnLihat.addActionListener(e -> {

                StringBuilder daftar = new StringBuilder();

                for (Kendaraan k : service.getDaftarKendaraan()) {
                    daftar.append(k).append("\n");
                }

                JOptionPane.showMessageDialog(frame,
                        daftar.toString(),
                        "Daftar Kendaraan",
                        JOptionPane.INFORMATION_MESSAGE);
            });

            btnKembali.addActionListener(e ->
                    FormPengembalian.tampil(service, () -> isiKendaraan(cmbKendaraan))
            );

            frame.add(labelNama);
            frame.add(txtNama);
            frame.add(labelHp);
            frame.add(txtHp);
            frame.add(labelKendaraan);
            frame.add(cmbKendaraan);
            frame.add(labelHari);
            frame.add(txtHari);
            frame.add(labelBayar);
            frame.add(cmbBayar);
            frame.add(btnHitung);
            frame.add(btnSewa);
            frame.add(btnLihat);
            frame.add(btnKembali);

            frame.setVisible(true);
        });
    }

    // Mengisi combo box hanya dengan kendaraan yang masih tersedia
    static void isiKendaraan(JComboBox<Kendaraan> combo) {
        combo.removeAllItems();
        for (Kendaraan k : service.cariTersedia()) {
            combo.addItem(k);
        }
    }

    // Interface Pembayaran: objek yang dibuat tergantung pilihan pengguna
    static Pembayaran buatPembayaran(String pilihan) {
        if (pilihan.equals("Tunai")) {
            return new Tunai();
        } else if (pilihan.equals("Transfer BCA")) {
            return new Transfer("BCA");
        } else {
            return new EWallet("GoPay");
        }
    }
}
