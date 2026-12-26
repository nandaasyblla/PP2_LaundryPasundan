package laundry.dao;

import java.sql.*;
import laundry.model.StatusCucian;
import laundry.util.Koneksi;

public class ProsesDAO {

    public StatusCucian majukanStatus(int idTransaksi, int idAdmin) throws SQLException {
        try (Connection c = Koneksi.buka()) {
            c.setAutoCommit(false);
            try {
                StatusCucian sekarang;
                try (PreparedStatement ps = c.prepareStatement(
                        "SELECT status FROM transaksi WHERE id_transaksi=? FOR UPDATE")) {
                    ps.setInt(1, idTransaksi);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) throw new SQLException("Transaksi tidak ditemukan");
                        sekarang = StatusCucian.valueOf(rs.getString("status"));
                    }
                }

                StatusCucian baru = sekarang.berikutnya();
                if (baru == null) throw new SQLException("Cucian sudah diambil");

                String sql = baru == StatusCucian.DIAMBIL
                        ? "UPDATE transaksi SET status=?, tgl_ambil=NOW() WHERE id_transaksi=?"
                        : "UPDATE transaksi SET status=? WHERE id_transaksi=?";
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    ps.setString(1, baru.name());
                    ps.setInt(2, idTransaksi);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO riwayat_status (id_transaksi, status, id_admin) VALUES (?,?,?)")) {
                    ps.setInt(1, idTransaksi);
                    ps.setString(2, baru.name());
                    ps.setInt(3, idAdmin);
                    ps.executeUpdate();
                }

                c.commit();
                return baru;
            } catch (SQLException | IllegalArgumentException e) {
                c.rollback();
                throw e;
            }
        }
    }
}