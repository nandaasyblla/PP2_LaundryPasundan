package laundry.model;

public class AkunBaru {
    private final String username;
    private final String password;

    public AkunBaru(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
