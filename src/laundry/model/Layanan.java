package laundry.model;

import java.math.BigDecimal;

public abstract class Layanan {

    private final int id;
    private final BigDecimal hargaPerKg;
    private final int lamaHari;

    protected Layanan(int id, BigDecimal hargaPerKg) {
        this(id, hargaPerKg, 0);
    }

    protected Layanan(int id, BigDecimal hargaPerKg, int lamaHari) {
        if (hargaPerKg == null || hargaPerKg.signum() < 0) {
            throw new IllegalArgumentException("Harga per kg tidak valid.");
        }

        if (lamaHari < 0) {
            throw new IllegalArgumentException("Lama hari tidak valid.");
        }

        this.id = id;
        this.hargaPerKg = hargaPerKg;
        this.lamaHari = lamaHari;
    }

    protected Layanan(int id, double hargaPerKg, int lamaHari) {
        this(id, BigDecimal.valueOf(hargaPerKg), lamaHari);
    }

    public int getId() {
        return id;
    }

    public int getIdLayanan() {
        return id;
    }

    public BigDecimal getHargaPerKg() {
        return hargaPerKg;
    }

    public int getLamaHari() {
        return lamaHari;
    }

    public BigDecimal hitungBiaya(BigDecimal berat) {
        if (berat == null || berat.signum() <= 0) {
            throw new IllegalArgumentException("Berat harus lebih dari 0.");
        }

        return hargaPerKg.multiply(berat);
    }

    public double hitungTotal(double berat) {
        if (!Double.isFinite(berat) || berat <= 0) {
            throw new IllegalArgumentException("Berat harus lebih dari 0.");
        }

        return hitungBiaya(BigDecimal.valueOf(berat)).doubleValue();
    }

    public abstract String getNama();

    public String getJenis() {
        return getNama().toUpperCase();
    }
}