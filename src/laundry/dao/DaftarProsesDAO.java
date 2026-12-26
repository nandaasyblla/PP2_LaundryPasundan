package laundry.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import laundry.util.Koneksi;

public class DaftarProsesDAO {

    public List<Object[]> daftarTransaksi(String cari) throws SQLException {
        return ambil("SELECT id_transaksi, no_nota, berat, total, status, tgl_masuk "
                + "FROM transaksi WHERE no_nota LIKE ? ORDER BY tgl_masuk DESC",
                "%" + cari + "%");
    }

    public List<Object[]> riwayat(int idTransaksi) throws SQLException {
        return ambil("SELECT status, waktu, id_admin FROM riwayat_status "
                + "WHERE id_transaksi = ? ORDER BY waktu, id_riwayat", idTransaksi);
    }

    private List<Object[]> ambil(String sql, Object parameter) throws SQLException {
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setObject(1, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                List<Object[]> hasil = new ArrayList<>();
                int jumlahKolom = rs.getMetaData().getColumnCount();
                while (rs.next()) {
                    Object[] baris = new Object[jumlahKolom];
                    for (int i = 0; i < jumlahKolom; i++) {
                        baris[i] = rs.getObject(i + 1);
                    }
                    hasil.add(baris);
                }
                return hasil;
            }
        }
    }
}