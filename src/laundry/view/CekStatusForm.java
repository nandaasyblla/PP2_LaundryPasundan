package laundry.view;

import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import laundry.dao.DaftarProsesDAO;

public class CekStatusForm extends JFrame {
    private final DaftarProsesDAO dao = new DaftarProsesDAO();
    private final JTextField txtNota = new JTextField(15);
    private final JLabel lblStatus = new JLabel("Masukkan nomor nota", SwingConstants.CENTER);
    private final DefaultTableModel model =
            new DefaultTableModel(new String[]{"Status", "Waktu"}, 0) {
                @Override
                public boolean isCellEditable(int baris, int kolom) {
                    return false;
                }
            };

    public CekStatusForm() {
        super("Cek Status Cucian");

        JButton btnCek = new JButton("Cek");
        JPanel input = new JPanel();
        input.add(new JLabel("No Nota:"));
        input.add(txtNota);
        input.add(btnCek);

        JPanel atas = new JPanel(new GridLayout(2, 1));
        atas.add(input);
        atas.add(lblStatus);

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);

        btnCek.addActionListener(e -> cek());
        txtNota.addActionListener(e -> cek());

        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void cek() {
        String nota = txtNota.getText().trim();
        model.setRowCount(0);
        if (nota.isEmpty()) {
            lblStatus.setText("Nomor nota belum diisi");
            return;
        }
        try {
            for (Object[] data : dao.daftarTransaksi(nota)) {
                if (nota.equalsIgnoreCase(String.valueOf(data[1]))) {
                    lblStatus.setText("Status cucian: " + data[4]);
                    int id = ((Number) data[0]).intValue();
                    for (Object[] r : dao.riwayat(id)) {
                        model.addRow(new Object[]{r[0], r[1]});
                    }
                    return;
                }
            }
            lblStatus.setText("Nota tidak ditemukan");
        } catch (SQLException e) {
            lblStatus.setText("Gagal mengambil data");
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CekStatusForm().setVisible(true));
    }
}