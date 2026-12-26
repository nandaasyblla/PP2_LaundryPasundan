package laundry.dao;

import laundry.model.Layanan;
import laundry.model.Reguler;
import laundry.model.Express;
import laundry.util.Koneksi;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LayananKatalogDAO {

    public List<Layanan> getSemua() throws SQLException {
        List<Layanan> daftar = new ArrayList<>();

        String sql = "SELECT id_layanan, jenis, harga_per_kg, lama_hari "
                   + "FROM layanan ORDER BY id_layanan";

        try (Connection conn = Koneksi.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String jenis = rs.getString("jenis");
                int id = rs.getInt("id_layanan");
                BigDecimal harga = rs.getBigDecimal("harga_per_kg");
                int lama = rs.getInt("lama_hari");

                if ("REGULER".equals(jenis)) {
                    daftar.add(new Reguler(id, harga.doubleValue(), lama));
                } else if ("EKSPRESS".equals(jenis)) {
                    daftar.add(new Express(id, harga.doubleValue(), lama));
                }
            }
        }

        return daftar;
    }

    public boolean ubahHarga(int idLayanan, double harga) throws SQLException {
        if (!Double.isFinite(harga) || harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0.");
        }

        String sql = "UPDATE layanan SET harga_per_kg = ? WHERE id_layanan = ?";

        try (Connection conn = Koneksi.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, BigDecimal.valueOf(harga));
            ps.setInt(2, idLayanan);

            return ps.executeUpdate() > 0;
        }
    }
}
