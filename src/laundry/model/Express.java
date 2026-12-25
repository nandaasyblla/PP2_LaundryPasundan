package laundry.model;

public class Express extends Layanan {

    private static final double BIAYA_PRIORITAS = 5000;

    public Express(int idLayanan, double hargaPerKg, int lamaHari) {
        super(idLayanan, hargaPerKg, lamaHari);
    }

    @Override
    public String getJenis() {
        return "EXPRESS";
    }

    public double getBiayaPrioritas() {
        return BIAYA_PRIORITAS;
    }

    @Override
    public double hitungTotal(double berat) {
        return super.hitungTotal(berat) + BIAYA_PRIORITAS;
    }
}