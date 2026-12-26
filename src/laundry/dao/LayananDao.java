package laundry.dao;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import laundry.model.Layanan;

public interface LayananDao {

    List<Layanan> semua() throws SQLException;

    void ubahHarga(int id, BigDecimal harga) throws SQLException;
}