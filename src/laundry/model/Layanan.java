package laundry.model;

import java.math.BigDecimal;

public abstract class Layanan {

    private final int id;
    private final BigDecimal hargaPerKg;

    protected Layanan(int id, BigDecimal hargaPerKg) {
        this.id = id;
        this.hargaPerKg = hargaPerKg;
    }

    public int getId() {
        return id;
    }

    public BigDecimal getHargaPerKg() {
        return hargaPerKg;
    }

    public BigDecimal hitungBiaya(BigDecimal berat) {
        if (berat == null || berat.signum() <= 0) {
            throw new IllegalArgumentException("Berat harus lebih dari 0.");
        }

        return hargaPerKg.multiply(berat);
    }

    public abstract String getNama();
}
