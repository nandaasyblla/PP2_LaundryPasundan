package laundry.model;

public class AkunPelanggan extends Pengguna { 
    public AkunPelanggan(int id, String username) { super(id, username); } 
    @Override public boolean bolehMengelolaData() { return false; } 
}