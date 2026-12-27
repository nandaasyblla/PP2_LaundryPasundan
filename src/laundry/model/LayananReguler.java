package laundry.model;

import java.math.BigDecimal;

public class LayananReguler extends Layanan {

    public LayananReguler(int id, BigDecimal harga) {
        super(id, harga);
    }

    @Override
    public String getNama() {
        return "Reguler";
    }
}
