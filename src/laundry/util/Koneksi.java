package laundry.util;

import java.io.*;
import java.sql.*;
import java.util.Properties;

public final class Koneksi {
    private Koneksi() { }

    public static Connection buka() throws SQLException {
        Properties p = new Properties();
        try (InputStream in = new FileInputStream("db.properties")) {
            p.load(in);
        } catch (IOException e) {
            throw new SQLException("db.properties tidak ditemukan", e);
        }
        return DriverManager.getConnection(p.getProperty("db.url"),
                p.getProperty("db.user"), p.getProperty("db.password", ""));
    }
}