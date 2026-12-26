package laundry.dao;

import java.sql.*; 
import laundry.model.*; 
import laundry.util.*; 

public class PenggunaDaoImpl implements PenggunaDao { 
    @Override 
    public Pengguna login(String username, char[] password) throws 
    SQLException { 
        String sql = "SELECT id_pengguna, username, password_hash, role " 
        + "FROM pengguna WHERE username = ?"; 
        try (Connection c = Koneksi.buka(); PreparedStatement ps = c.prepareStatement(sql)) { 
            ps.setString(1, username); 
            try (ResultSet rs = ps.executeQuery()) { 
                if (!rs.next() || !PasswordUtil.cocok(password, 
rs.getString("password_hash"))) { 
            return null; 
        } 
        int id = rs.getInt("id_pengguna"); 
        String nama = rs.getString("username"); 
        return "ADMIN".equals(rs.getString("role")) 
            ? new Admin(id, nama) : new AkunPelanggan(id, nama); 
        } 
    } 
} 
}