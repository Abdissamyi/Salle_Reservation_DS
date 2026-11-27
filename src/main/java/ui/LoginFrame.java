package main.java.ui;

import javax.swing.*;
import java.awt.*;

import main.java.network.*;
import main.java.model.*;

public class LoginFrame extends JFrame {
    JTextField email = new JTextField(15);
    JPasswordField pass = new JPasswordField(15);
    private JButton loginButton;

    public LoginFrame() {
        setTitle("Authentification");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        add(new JLabel("Email"));
        add(email);
        add(new JLabel("Mot de passe"));
        add(pass);
        loginButton = new JButton("Se connecter");
        add(loginButton);
        loginButton.addActionListener(e -> login());
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void login() {
        loginButton.setEnabled(false);
        new SwingWorker<Response, Void>() {
            protected Response doInBackground() throws Exception {
                try (ReservationClient c = new ReservationClient()) {
                    Request q = new Request("LOGIN");
                    q.email = email.getText();
                    q.password = new String(pass.getPassword());
                    return c.send(q);
                }
            }

            protected void done() {
                loginButton.setEnabled(true);
                try {
                    Response r = get();
                    if (r.success) {
                        new DashboardFrame((Utilisateur) r.data);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(LoginFrame.this, r.message);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(LoginFrame.this,
                            "Impossible de contacter le serveur sur localhost:5000. Vérifiez qu'il est démarré.");
                }
            }
        }.execute();
    }

    public static void main(String[] a) {
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
