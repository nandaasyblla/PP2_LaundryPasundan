package laundry.view;

import java.awt.BorderLayout;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import laundry.dao.*;
import laundry.model.Layanan;

public class LayananForm extends JDialog {
    private final DefaultTableModel model = Tugas.tabel("ID", "Layanan", "Harga/kg");
    private final JTable tabel = new JTable(model);
    private final LayananDao dao = new LayananDaoImpl();

    public LayananForm(JFrame induk) {
        super(induk, "Harga Layanan", true);
        JButton btnUbah = new JButton("Ubah Harga");
        btnUbah.addActionListener(e -> ubah());
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(btnUbah, BorderLayout.SOUTH);
        setSize(450, 220);
        setLocationRelativeTo(induk);
        muat();
    }

    private void muat() {
        Tugas.jalankan(this, () -> dao.semua(), (List<Layanan> data) -> {
            model.setRowCount(0);
            for (Layanan l : data) {
                model.addRow(new Object[]{l.getId(), l.getNama(), l.getHargaPerKg()});
            }
        });
    }

    private void ubah() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih layanan dulu.");
            return;
        }
        String input = JOptionPane.showInputDialog(this, "Harga baru per kg:");
        if (input == null) return;
        if (!input.matches("[1-9]\\d{0,6}")) {
            JOptionPane.showMessageDialog(this, "Harga harus angka bulat lebih dari 0.");
            return;
        }
        int id = (int) model.getValueAt(baris, 0);
        Tugas.jalankan(this, () -> {
            dao.ubahHarga(id, new BigDecimal(input));
            return null;
        }, x -> muat());
    }
}