package laundry.view;

import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import laundry.dao.DaftarProsesDAO;
import laundry.dao.ProsesDAO;

public class ProsesForm extends JFrame {
    private final int idAdmin;
    private final DaftarProsesDAO daftarDAO = new DaftarProsesDAO();
    private final ProsesDAO prosesDAO = new ProsesDAO();

    private final JTextField txtCari = new JTextField(15);
    private final DefaultTableModel modelTransaksi =
            model("ID", "No Nota", "Berat (kg)", "Total", "Status", "Tanggal Masuk");
    private final DefaultTableModel modelRiwayat = model("Status", "Waktu", "ID Admin");
    private final JTable tblTransaksi = new JTable(modelTransaksi);
    private final JButton btnLanjut = new JButton("Lanjut Status");
    private final JButton btnAmbil = new JButton("Ambil Cucian");

    public ProsesForm(int idAdmin) {
        super("Proses Pengerjaan");
        this.idAdmin = idAdmin;

        JButton btnCari = new JButton("Cari");

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atas.add(new JLabel("No Nota:"));
        atas.add(txtCari);
        atas.add(btnCari);
        atas.add(btnLanjut);
        atas.add(btnAmbil);

        JPanel tengah = new JPanel(new GridLayout(2, 1, 0, 8));
        tengah.add(new JScrollPane(tblTransaksi));
        tengah.add(new JScrollPane(new JTable(modelRiwayat)));

        add(atas, BorderLayout.NORTH);
        add(tengah, BorderLayout.CENTER);

        tblTransaksi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblTransaksi.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                muatRiwayat();
                aturTombol();
            }
        });
        btnCari.addActionListener(e -> muatTransaksi());
        txtCari.addActionListener(e -> muatTransaksi());
        btnLanjut.addActionListener(e -> ubahStatus("Lanjutkan ke status berikutnya?"));
        btnAmbil.addActionListener(e -> ubahStatus("Cucian sudah diserahkan ke pelanggan?"));

        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        muatTransaksi();
        aturTombol();
    }

    private static DefaultTableModel model(String... kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int baris, int kol) {
                return false;
            }
        };
    }

    private void aturTombol() {
        int baris = tblTransaksi.getSelectedRow();
        String status = baris < 0 ? "" : String.valueOf(modelTransaksi.getValueAt(baris, 4));
        btnAmbil.setEnabled(status.equals("SIAP"));
        btnLanjut.setEnabled(baris >= 0 && !status.equals("SIAP") && !status.equals("DIAMBIL"));
    }

    private void muatTransaksi() {
        try {
            modelTransaksi.setRowCount(0);
            modelRiwayat.setRowCount(0);
            for (Object[] baris : daftarDAO.daftarTransaksi(txtCari.getText().trim())) {
                modelTransaksi.addRow(baris);
            }
        } catch (SQLException e) {
            pesan(e.getMessage());
        }
    }

    private void muatRiwayat() {
        modelRiwayat.setRowCount(0);
        int baris = tblTransaksi.getSelectedRow();
        if (baris < 0) return;
        try {
            int id = ((Number) modelTransaksi.getValueAt(baris, 0)).intValue();
            for (Object[] data : daftarDAO.riwayat(id)) {
                modelRiwayat.addRow(data);
            }
        } catch (SQLException e) {
            pesan(e.getMessage());
        }
    }

    private void ubahStatus(String pertanyaan) {
        int baris = tblTransaksi.getSelectedRow();
        if (baris < 0) return;
        int id = ((Number) modelTransaksi.getValueAt(baris, 0)).intValue();
        int jawab = JOptionPane.showConfirmDialog(this, pertanyaan,
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) return;
        try {
            pesan("Status sekarang: " + prosesDAO.majukanStatus(id, idAdmin));
            muatTransaksi();
        } catch (SQLException e) {
            pesan(e.getMessage());
        }
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProsesForm(1).setVisible(true));
    }
}