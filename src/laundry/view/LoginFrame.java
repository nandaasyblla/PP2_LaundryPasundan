package laundry.view;

import java.awt.*;
import java.util.concurrent.ExecutionException;
import javax.swing.*;
import laundry.dao.*;
import laundry.model.Pengguna;

public class LoginFrame extends JFrame {
    private final JTextField txtUser = new JTextField(15);
    private final JPasswordField txtPass = new JPasswordField(15);
    private final JButton btnLogin = new JButton("Login");
    private final PenggunaDao dao = new PenggunaDaoImpl();

    public LoginFrame() {
        super("Laundry Pasundan - Login");
        JPanel p = new JPanel(new GridLayout(3, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        p.add(new JLabel("Username"));
        p.add(txtUser);
        p.add(new JLabel("Password"));
        p.add(txtPass);
        p.add(new JLabel());
        p.add(btnLogin);
        add(p);
        btnLogin.addActionListener(e -> prosesLogin());
        getRootPane().setDefaultButton(btnLogin);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void prosesLogin() {
        String user = txtUser.getText().trim();
        char[] pass = txtPass.getPassword();
        if (user.isEmpty() || pass.length == 0) {
            JOptionPane.showMessageDialog(this, "Username dan password wajib diisi.");
            return;
        }
        btnLogin.setEnabled(false);
        new SwingWorker<Pengguna, Void>() {
            @Override protected Pengguna doInBackground() throws Exception {
                return dao.login(user, pass);
            }
            @Override protected void done() {
                btnLogin.setEnabled(true);
                try {
                    Pengguna u = get();
                    if (u == null) {
                        JOptionPane.showMessageDialog(LoginFrame.this, "Username atau password salah.");
                        return;
                    }
                    JFrame tujuan = u.bolehMengelolaData()
                            ? new AdminFrame(u) : new PelangganFrame(u);
                    tujuan.setVisible(true);
                    dispose();
                } catch (InterruptedException | ExecutionException ex) {
                    JOptionPane.showMessageDialog(LoginFrame.this,
                            "Gagal terhubung ke database. Pastikan Laragon berjalan.");
                }
            }
        }.execute();
    }
}