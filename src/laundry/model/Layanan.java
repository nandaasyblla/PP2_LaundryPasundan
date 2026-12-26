package laundry.model;

public abstract class Layanan {

    private int idLayanan;
    private double hargaPerKg;
    private int lamaHari;

    public Layanan(int idLayanan, double hargaPerKg, int lamaHari) {
        this.idLayanan = idLayanan;
        this.hargaPerKg = hargaPerKg;
        this.lamaHari = lamaHari;
    }

    public int getIdLayanan() {
        return idLayanan;
    }

    public void setIdLayanan(int idLayanan) {
        this.idLayanan = idLayanan;
    }

    public double getHargaPerKg() {
        return hargaPerKg;
    }

    public void setHargaPerKg(double hargaPerKg) {
        this.hargaPerKg = hargaPerKg;
    }

    public int getLamaHari() {
        return lamaHari;
    }

    public void setLamaHari(int lamaHari) {
        this.lamaHari = lamaHari;
    }

    public abstract String getJenis();

    public double hitungTotal(double berat) {
        return hargaPerKg * berat;
    }
}

