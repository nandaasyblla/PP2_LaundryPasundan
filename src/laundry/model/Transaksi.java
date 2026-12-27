// Transaksi.java
package laundry.model;

import java.math.BigDecimal;

public class Transaksi {
    private final String noNota;
    private final int idPelanggan;
    private final int idAdmin;
    private final Layanan layanan;
    private final BigDecimal berat;
    private final BigDecimal dibayar;

    public Transaksi(String noNota, int idPelanggan, int idAdmin,
            Layanan layanan, BigDecimal berat, BigDecimal dibayar) {
        if (dibayar.compareTo(layanan.hitungBiaya(berat)) < 0) {
            throw new IllegalArgumentException("Pembayaran harus lunas di muka.");
        }
        this.noNota = noNota;
        this.idPelanggan = idPelanggan;
        this.idAdmin = idAdmin;
        this.layanan = layanan;
        this.berat = berat;
        this.dibayar = dibayar;
    }
    public String getNoNota() { return noNota; }
    public int getIdPelanggan() { return idPelanggan; }
    public int getIdAdmin() { return idAdmin; }
    public Layanan getLayanan() { return layanan; }
    public BigDecimal getBerat() { return berat; }
    public BigDecimal getDibayar() { return dibayar; }
    public BigDecimal getTotal() { return layanan.hitungBiaya(berat); }
    public BigDecimal getKembalian() { return dibayar.subtract(getTotal()); }
}