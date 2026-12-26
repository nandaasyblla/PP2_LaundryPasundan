package laundry.dao; 
import java.sql.SQLException; 
import laundry.model.Pengguna; 
public interface PenggunaDao { 
    /** Mengembalikan null jika username atau password salah. */ 
    Pengguna login(String username, char[] password) throws SQLException; 
}