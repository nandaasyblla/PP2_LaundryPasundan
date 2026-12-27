package laundry.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import laundry.model.Layanan;
import laundry.model.LayananReguler;
import laundry.model.LayananEkspres;
import laundry.util.Koneksi;

public class LayananDaoImpl implements LayananDao {

    @Override
    public List<Layanan> semua() throws SQLException {
        List<Layanan> hasil = new ArrayList<>();

        String sql = "SELECT id_layanan, jenis, harga_per_kg FROM layanan ORDER BY id_layanan";

        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id_layanan");
                String jenis = rs.getString("jenis");
                BigDecimal harga = rs.getBigDecimal("harga_per_kg");

                if ("EKSPRESS".equals(jenis)) {
                    hasil.add(new LayananEkspres(id, harga));
                } else {
                    hasil.add(new LayananReguler(id, harga));
                }
            }
        }

        return hasil;
    }

    @Override
    public void ubahHarga(int id, BigDecimal harga) throws SQLException {
        String sql = "UPDATE layanan SET harga_per_kg = ? WHERE id_layanan = ?";

        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBigDecimal(1, harga);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
}
