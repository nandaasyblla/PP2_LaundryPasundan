// dao/TransaksiDao.java
package laundry.dao;

import java.sql.SQLException;
import laundry.model.Transaksi;

public interface TransaksiDao {
    void simpan(Transaksi t) throws SQLException;
}