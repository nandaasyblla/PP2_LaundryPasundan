
package laundry.view;

import laundry.dao.PelangganDAO;
import laundry.model.Pelanggan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class FormPelanggan extends JFrame {

    private JTextField txtNama;
    private JTextField txtNoTelp;
    private JTextField txtAlamat;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JTextField txtCari;

    private JTable tabel;
    private DefaultTableModel model;

    private final PelangganDAO dao = new PelangganDAO();
    private int idTerpilih = -1;

    public FormPelanggan() {
        setTitle("Data Pelanggan - Laundry Pasundan");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        buatTampilan();
        muatData();
    }

    private void buatTampilan() {
        setLayout(new BorderLayout(10, 10));

        JLabel judul = new JLabel("PENGELOLAAN DATA PELANGGAN");
        judul.setFont(new Font("Arial", Font.BOLD, 20));
        judul.setHorizontalAlignment(SwingConstants.CENTER);
        judul.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
        add(judul, BorderLayout.NORTH);

        model = new DefaultTableModel(
            new Object[]{"ID", "ID Pengguna", "Nama", "No. Telepon", "Alamat"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setRowHeight(25);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabel.getSelectedRow() >= 0) {
                isiFormDariTabel();
            }
        });

        JPanel panelTabel = new JPanel(new BorderLayout(5, 5));

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtCari = new JTextField(25);
        JButton btnCari = new JButton("Cari");
        JButton btnMuat = new JButton("Muat Ulang");

        btnCari.addActionListener(e -> cariPelanggan());
        btnMuat.addActionListener(e -> muatData());

        panelCari.add(new JLabel("Cari nama/no. telepon:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnMuat);

        panelTabel.add(panelCari, BorderLayout.NORTH);
        panelTabel.add(new JScrollPane(tabel), BorderLayout.CENTER);

        add(panelTabel, BorderLayout.CENTER);

        JPanel panelForm = new JPanel(new GridLayout(0, 2, 8, 8));
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Data Pelanggan"));

        txtNama = new JTextField();
        txtNoTelp = new JTextField();
        txtAlamat = new JTextField();
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        panelForm.add(new JLabel("Nama:"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("Nomor Telepon:"));
        panelForm.add(txtNoTelp);
        panelForm.add(new JLabel("Alamat:"));
        panelForm.add(txtAlamat);
        panelForm.add(new JLabel("Username akun:"));
        panelForm.add(txtUsername);
        panelForm.add(new JLabel("Password akun:"));
        panelForm.add(txtPassword);

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnBersih = new JButton("Bersihkan");

        btnTambah.addActionListener(e -> tambahPelanggan());
        btnUbah.addActionListener(e -> ubahPelanggan());
        btnBersih.addActionListener(e -> bersihkanForm());

        JPanel panelTombol = new JPanel();
        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnBersih);

        JPanel panelBawah = new JPanel(new BorderLayout(5, 5));
        panelBawah.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        panelBawah.add(panelForm, BorderLayout.CENTER);
        panelBawah.add(panelTombol, BorderLayout.SOUTH);

        add(panelBawah, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void muatData() {
        try {
            tampilkanData(dao.getSemua());
        } catch (SQLException e) {
            tampilkanError("Gagal memuat pelanggan", e);
        }
    }

    private void cariPelanggan() {
        try {
            tampilkanData(dao.cari(txtCari.getText().trim()));
        } catch (SQLException e) {
            tampilkanError("Gagal mencari pelanggan", e);
        }
    }

    private void tampilkanData(List<Pelanggan> daftar) {
        model.setRowCount(0);

        for (Pelanggan p : daftar) {
            model.addRow(new Object[]{
                p.getIdPelanggan(),
                p.getIdPengguna() == null ? "-" : p.getIdPengguna(),
                p.getNama(),
                p.getNoTelp(),
                p.getAlamat()
            });
        }
    }

    private void isiFormDariTabel() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) return;

        idTerpilih = Integer.parseInt(model.getValueAt(baris, 0).toString());

        txtNama.setText(model.getValueAt(baris, 2).toString());
        txtNoTelp.setText(model.getValueAt(baris, 3).toString());
        txtAlamat.setText(model.getValueAt(baris, 4).toString());

        txtUsername.setEnabled(false);
        txtPassword.setEnabled(false);
    }

    private void tambahPelanggan() {
        String nama = txtNama.getText().trim();
        String noTelp = txtNoTelp.getText().trim();
        String alamat = txtAlamat.getText().trim();
        String username = txtUsername.getText().trim();
        char[] password = txtPassword.getPassword();

        if (nama.isEmpty() || noTelp.isEmpty() || alamat.isEmpty()
                || username.isEmpty() || password.length == 0) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi.");
            return;
        }

        if (!nama.matches("[\\p{L} .'-]+")) {
            JOptionPane.showMessageDialog(this, "Nama hanya boleh berisi huruf dan spasi.");
            return;
        }

        if (!noTelp.matches("[0-9]{10,15}")) {
            JOptionPane.showMessageDialog(this, "Nomor telepon harus 10-15 digit angka.");
            return;
        }

        Pelanggan p = new Pelanggan();
        p.setNama(nama);
        p.setNoTelp(noTelp);
        p.setAlamat(alamat);

        try {
            dao.tambah(p, username, password);
            JOptionPane.showMessageDialog(this, "Pelanggan dan akun berhasil ditambahkan.");
            bersihkanForm();
            muatData();
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                JOptionPane.showMessageDialog(
                    this,
                    "Nomor telepon atau username sudah digunakan.",
                    "Data Duplikat",
                    JOptionPane.WARNING_MESSAGE
                );
            } else {
                tampilkanError("Gagal menambahkan pelanggan", e);
            }
        } finally {
            java.util.Arrays.fill(password, '\0');
        }
    }

    private void ubahPelanggan() {
        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(this, "Pilih pelanggan terlebih dahulu.");
            return;
        }

        String nama = txtNama.getText().trim();
        String noTelp = txtNoTelp.getText().trim();
        String alamat = txtAlamat.getText().trim();

        if (nama.isEmpty() || noTelp.isEmpty() || alamat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama, telepon, dan alamat wajib diisi.");
            return;
        }

        if (alamat.length() > 255) {
            JOptionPane.showMessageDialog(this, "Alamat maksimal 255 karakter.");
            return;
        }

        if (!nama.matches("[\\p{L} .'-]+")) {
            JOptionPane.showMessageDialog(this, "Nama hanya boleh berisi huruf dan spasi.");
            return;
        }

        if (!noTelp.matches("[0-9]{10,15}")) {
            JOptionPane.showMessageDialog(this, "Nomor telepon harus 10-15 digit angka.");
            return;
        }

        Pelanggan p = new Pelanggan();
        p.setIdPelanggan(idTerpilih);
        p.setNama(nama);
        p.setNoTelp(noTelp);
        p.setAlamat(alamat);

        try {
            if (dao.ubah(p)) {
                JOptionPane.showMessageDialog(this, "Data pelanggan berhasil diperbarui.");
                bersihkanForm();
                muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Data pelanggan tidak ditemukan.");
            }
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                JOptionPane.showMessageDialog(
                    this,
                    "Nomor telepon sudah digunakan pelanggan lain.",
                    "Data Duplikat",
                    JOptionPane.WARNING_MESSAGE
                );
            } else {
                tampilkanError("Gagal mengubah pelanggan", e);
            }
        }
    }

    private void bersihkanForm() {
        idTerpilih = -1;
        tabel.clearSelection();

        txtNama.setText("");
        txtNoTelp.setText("");
        txtAlamat.setText("");
        txtUsername.setText("");
        txtPassword.setText("");

        txtUsername.setEnabled(true);
        txtPassword.setEnabled(true);
    }

    private void tampilkanError(String pesan, SQLException e) {
        JOptionPane.showMessageDialog(
            this,
            pesan + ": " + e.getMessage(),
            "Kesalahan Database",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
