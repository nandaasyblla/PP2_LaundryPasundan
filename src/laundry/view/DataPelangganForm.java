package laundry.view;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import laundry.dao.*;
import laundry.model.Pelanggan;

public class DataPelangganForm extends JDialog {
    private final DefaultTableModel model = Tugas.tabel("ID", "Nama",
            "Telepon", "Alamat");
    private final JTable tabel = new JTable(model);
    private final PelangganDao dao = new PelangganDaoImpl();

    public DataPelangganForm(JFrame induk) {
        super(induk, "Data Pelanggan", true);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        setSize(700, 350);
        setLocationRelativeTo(induk);
        pasangPencarian();
        muat("");
    }

    private void muat(String kunci) {
        Tugas.jalankan(this, () -> dao.daftar(kunci), (List<Object[]> data) -> {
            model.setRowCount(0);
            for (Object[] b : data) model.addRow(b);
        });
    }

    private void pasangPencarian() {
        JTextField txtCari = new JTextField(20);
        JButton btnCari = new JButton("Cari");
        btnCari.addActionListener(e -> muat(txtCari.getText().trim()));
        JPanel atas = new JPanel();
        atas.add(txtCari);
        atas.add(btnCari);
        add(atas, BorderLayout.NORTH);
    }
}
