package laundry.view;

import javax.swing.*;
import laundry.model.Pengguna;

public class PelangganFrame extends JFrame {
    public PelangganFrame(Pengguna pengguna) {
        super("Status Cucian - " + pengguna.getUsername());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);
    }
}