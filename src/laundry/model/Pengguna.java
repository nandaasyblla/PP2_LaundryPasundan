package laundry.model;

public abstract class Pengguna { 
    private final int id; 
    private final String username; 
    protected Pengguna(int id, String username) { 
        this.id = id; 
        this.username = username; 
} 
public int getId() { return id; } 
public String getUsername() { return username; } 
public abstract boolean bolehMengelolaData(); 
}