package laundry.model;

import java.math.BigDecimal;

public abstract class Layanan {
    private final int id;
    private final BigDecimal hargaPerKg;
    private final int lamaHari;

    protected Layanan(int id, BigDecimal hargaPerKg) {
        this(id, hargaPerKg, 0);
    }

    // Konstruktor kompatibilitas untuk kelas Reguler dan Express lama.
    protected Layanan(int id, double hargaPerKg, int lamaHari) {
        this(id, BigDecimal.valueOf(hargaPerKg), lamaHari);
    }

    private Layanan(int id, BigDecimal hargaPerKg, int lamaHari) {
        this.id = id;
        this.hargaPerKg = hargaPerKg;
        this.lamaHari = lamaHari;
    }

    public int getId() {
        return id;
    }

    public BigDecimal getHargaPerKg() {
        return hargaPerKg;
    }

    public int getLamaHari() {
        return lamaHari;
    }

    public BigDecimal hitungBiaya(BigDecimal berat) {
        if (berat.signum() <= 0) {
            throw new IllegalArgumentException("Berat harus lebih dari 0.");
        }
        return hargaPerKg.multiply(berat);
    }

    // Kompatibilitas dengan kelas Express lama.
    public double hitungTotal(double berat) {
        return hitungBiaya(BigDecimal.valueOf(berat)).doubleValue();
    }

    public abstract String getNama();
}