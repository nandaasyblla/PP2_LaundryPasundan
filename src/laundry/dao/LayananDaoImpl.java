package laundry.dao;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import laundry.model.*;
import laundry.util.Koneksi;

public class LayananDaoImpl implements LayananDao {
    @Override
    public List<Layanan> semua() throws SQLException {
        List<Layanan> hasil = new ArrayList<>();
        String sql = "SELECT id_layanan, jenis, harga_per_kg FROM layanan ORDER BY id_layanan";
        try (Connection c = Koneksi.buka(); PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt(1);
                BigDecimal harga = rs.getBigDecimal(3);
                hasil.add("EKSPRESS".equals(rs.getString(2))
                         ? new LayananEkspres(id, harga) : new LayananReguler(id, harga));
            }
        }
        return hasil;
    }

    @Override
    public void ubahHarga(int id, BigDecimal harga) throws SQLException {
        try (Connection c = Koneksi.buka(); PreparedStatement ps = c.prepareStatement(
                "UPDATE layanan SET harga_per_kg = ? WHERE id_layanan = ?")) {
            ps.setBigDecimal(1, harga);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
}