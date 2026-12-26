package laundry.model;

import java.math.BigDecimal;

public class LayananEkspres extends Layanan {

    private static final BigDecimal BIAYA_PRIORITAS =
            new BigDecimal("5000");

    public LayananEkspres(int id, BigDecimal harga) {
        super(id, harga);
    }

    @Override
    public String getNama() {
        return "Ekspress";
    }

    @Override
    public BigDecimal hitungBiaya(BigDecimal berat) {
        return super.hitungBiaya(berat).add(BIAYA_PRIORITAS);
    }
}
