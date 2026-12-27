package laundry.view;

import javax.swing.*;
import laundry.model.Pengguna;

public class AdminFrame extends JFrame {
    public AdminFrame(Pengguna admin) {
        super("Laundry Pasundan - Admin " + admin.getUsername());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);
    }
}