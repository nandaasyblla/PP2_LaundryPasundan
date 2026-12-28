package laundry.dao;

import java.security.SecureRandom;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import laundry.model.*;
import laundry.util.*;

public class PelangganDaoImpl implements PelangganDao {

    @Override
    public AkunBaru tambahDenganAkun(Pelanggan p) throws SQLException {
        try (Connection c = Koneksi.buka()) {
            c.setAutoCommit(false);
            try {
                int idPelanggan = insert(c,
                        "INSERT INTO pelanggan (nama, no_telp, alamat) VALUES (?, ?, ?)",
                        p.getNama(), p.getNoTelp(), p.getAlamat());

                String depan = p.getNama().split("\\s+")[0]
                        .toLowerCase().replaceAll("[^a-z]", "");
                if (depan.isEmpty()) depan = "plg";
                if (depan.length() > 20) depan = depan.substring(0, 20);
                String username = depan + idPelanggan;
                String password = String.format("%06d",
                        new SecureRandom().nextInt(1_000_000));

                int idPengguna = insert(c,
                        "INSERT INTO pengguna (username, password_hash, role) VALUES (?, ?, 'PELANGGAN')",
                        username, PasswordUtil.hash(password.toCharArray()));

                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE pelanggan SET id_pengguna = ? WHERE id_pelanggan = ?")) {
                    ps.setInt(1, idPengguna);
                    ps.setInt(2, idPelanggan);
                    ps.executeUpdate();
                }

                c.commit();
                return new AkunBaru(username, password);

            } catch (SQLException | RuntimeException e) {
                c.rollback();
                throw e;
            }
        }
    }

    @Override
    public List<Object[]> daftar(String kunci) throws SQLException {
        String sql = "SELECT id_pelanggan, nama, no_telp, alamat FROM pelanggan "
                + "WHERE nama LIKE ? OR no_telp LIKE ? ORDER BY nama";

        List<Object[]> hasil = new ArrayList<>();

        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, "%" + kunci + "%");
            ps.setString(2, "%" + kunci + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4)
                    });
                }
            }
        }

        return hasil;
    }

    private int insert(Connection c, String sql, String... nilai)
            throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            for (int i = 0; i < nilai.length; i++) {
                ps.setString(i + 1, nilai[i]);
            }

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (!rs.next()) {
                    throw new SQLException("ID gagal dibuat.");
                }
                return rs.getInt(1);
            }
        }
    }
}
