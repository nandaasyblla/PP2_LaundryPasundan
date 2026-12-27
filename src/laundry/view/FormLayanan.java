
package laundry.view;

import laundry.dao.LayananDao;
import laundry.dao.LayananDaoImpl;
import laundry.model.Layanan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class FormLayanan extends JFrame {

    private JTable tabel;
    private DefaultTableModel model;

    private final LayananDao layananDao = new LayananDaoImpl();

    public FormLayanan() {
        setTitle("Kelola Harga Layanan - Laundry Pasundan");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        buatTampilan();
        muatData();

        setVisible(true);
    }

    private void buatTampilan() {
        JLabel judul = new JLabel("KELOLA HARGA LAYANAN");
        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setHorizontalAlignment(SwingConstants.CENTER);
        judul.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 15, 10)
        );

        add(judul, BorderLayout.NORTH);

        model = new DefaultTableModel(
            new Object[]{
                "ID",
                "Jenis Layanan",
                "Harga per Kg"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setRowHeight(30);
        tabel.setFont(new Font("Arial", Font.PLAIN, 14));
        tabel.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );
        tabel.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        add(scrollPane, BorderLayout.CENTER);

        JButton btnMuat = new JButton("Muat Ulang");
        JButton btnUbah = new JButton("Ubah Harga");

        btnMuat.addActionListener(e -> muatData());
        btnUbah.addActionListener(e -> ubahHarga());

        JPanel panelTombol = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 15)
        );

        panelTombol.add(btnMuat);
        panelTombol.add(btnUbah);

        add(panelTombol, BorderLayout.SOUTH);
    }

    private void muatData() {
        model.setRowCount(0);

        try {
            List<Layanan> daftar = layananDao.semua();

            for (Layanan layanan : daftar) {
                model.addRow(new Object[]{
                    layanan.getId(),
                    layanan.getNama(),
                    formatRupiah(layanan.getHargaPerKg())
                });
            }

            if (daftar.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Belum ada data layanan di database."
                );
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Gagal memuat data layanan:\n" + e.getMessage(),
                "Kesalahan Database",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void ubahHarga() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Pilih layanan yang ingin diubah terlebih dahulu.",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(
            model.getValueAt(baris, 0).toString()
        );

        String jenis = model.getValueAt(baris, 1).toString();

        String hargaBaru = JOptionPane.showInputDialog(
            this,
            "Masukkan harga baru untuk layanan " + jenis
                + " per kilogram:",
            "Ubah Harga Layanan",
            JOptionPane.QUESTION_MESSAGE
        );

        if (hargaBaru == null || hargaBaru.trim().isEmpty()) {
            return;
        }

        try {
            String nilai = hargaBaru.trim()
                .replace("Rp", "")
                .replace("rp", "")
                .replace(" ", "")
                .replace(".", "")
                .replace(",", "");

            BigDecimal harga = new BigDecimal(nilai);

            if (harga.signum() <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Harga harus lebih dari Rp0.",
                    "Validasi",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            layananDao.ubahHarga(id, harga);

            JOptionPane.showMessageDialog(
                this,
                "Harga layanan " + jenis
                    + " berhasil diperbarui.",
                "Berhasil",
                JOptionPane.INFORMATION_MESSAGE
            );

            muatData();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this,
                "Format harga tidak valid.\n"
                    + "Contoh input: 8000 atau 8.000",
                "Kesalahan Input",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Gagal mengubah harga:\n" + e.getMessage(),
                "Kesalahan Database",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String formatRupiah(BigDecimal nilai) {
        NumberFormat format = NumberFormat.getCurrencyInstance(
           Locale.forLanguageTag("id-ID")
        );

        return format.format(nilai);
    }
}
