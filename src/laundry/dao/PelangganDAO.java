
package laundry.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import laundry.util.PasswordUtil;

import laundry.model.Pelanggan;
import laundry.util.Koneksi;

public class PelangganDAO {

    public List<Pelanggan> getSemua() throws SQLException {
        List<Pelanggan> daftar = new ArrayList<>();

        String sql = "SELECT id_pelanggan, id_pengguna, nama, no_telp, alamat "
                   + "FROM pelanggan ORDER BY id_pelanggan";

        try (Connection conn = Koneksi.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pelanggan p = new Pelanggan();
                p.setIdPelanggan(rs.getInt("id_pelanggan"));

                int idPengguna = rs.getInt("id_pengguna");
                p.setIdPengguna(rs.wasNull() ? null : idPengguna);

                p.setNama(rs.getString("nama"));
                p.setNoTelp(rs.getString("no_telp"));
                p.setAlamat(rs.getString("alamat"));

                daftar.add(p);
            }
        }

        return daftar;
    }

    public List<Pelanggan> cari(String kataKunci) throws SQLException {
        List<Pelanggan> daftar = new ArrayList<>();

        String sql = "SELECT id_pelanggan, id_pengguna, nama, no_telp, alamat "
                   + "FROM pelanggan "
                   + "WHERE nama LIKE ? OR no_telp LIKE ? "
                   + "ORDER BY id_pelanggan";

        try (Connection conn = Koneksi.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String kunci = "%" + kataKunci + "%";
            ps.setString(1, kunci);
            ps.setString(2, kunci);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pelanggan p = new Pelanggan();
                    p.setIdPelanggan(rs.getInt("id_pelanggan"));

                    int idPengguna = rs.getInt("id_pengguna");
                    p.setIdPengguna(rs.wasNull() ? null : idPengguna);

                    p.setNama(rs.getString("nama"));
                    p.setNoTelp(rs.getString("no_telp"));
                    p.setAlamat(rs.getString("alamat"));

                    daftar.add(p);
                }
            }
        }

        return daftar;
    }

    public void tambah(Pelanggan p, String username, char[] password)
            throws SQLException {

        String sqlPengguna =
                "INSERT INTO pengguna (username, password_hash, role) "
              + "VALUES (?, ?, 'PELANGGAN')";

        String sqlPelanggan =
                "INSERT INTO pelanggan (id_pengguna, nama, no_telp, alamat) "
              + "VALUES (?, ?, ?, ?)";

        try (Connection conn = Koneksi.buka()) {
            conn.setAutoCommit(false);

            try {
                int idPengguna;

                try (PreparedStatement ps = conn.prepareStatement(
                        sqlPengguna, PreparedStatement.RETURN_GENERATED_KEYS)) {

                    ps.setString(1, username);
                    ps.setString(2, PasswordUtil.hash(password));
                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException(
                                    "ID pengguna gagal dibuat.");
                        }
                        idPengguna = rs.getInt(1);
                    }
                }

                try (PreparedStatement ps =
                        conn.prepareStatement(sqlPelanggan)) {

                    ps.setInt(1, idPengguna);
                    ps.setString(2, p.getNama());
                    ps.setString(3, p.getNoTelp());
                    ps.setString(4, p.getAlamat());
                    ps.executeUpdate();
                }

                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public boolean ubah(Pelanggan p) throws SQLException {
        String sql = "UPDATE pelanggan "
                   + "SET nama = ?, no_telp = ?, alamat = ? "
                   + "WHERE id_pelanggan = ?";

        try (Connection conn = Koneksi.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoTelp());
            ps.setString(3, p.getAlamat());
            ps.setInt(4, p.getIdPelanggan());

            return ps.executeUpdate() > 0;
        }
    }
}
