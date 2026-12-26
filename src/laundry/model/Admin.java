package laundry.model;

public class Admin extends Pengguna { 
    public Admin(int id, String username) { super(id, username); } 
    @Override public boolean bolehMengelolaData() { return true; } 
}
