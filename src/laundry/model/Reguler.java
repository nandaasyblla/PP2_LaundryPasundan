package laundry.model;

public class Reguler extends Layanan {

    public Reguler(int idLayanan, double hargaPerKg, int lamaHari) {
        super(idLayanan, hargaPerKg, lamaHari);
    }

    @Override
    public String getJenis() {
        return "REGULER";
    }
}