package main.java.ui;

import javax.swing.*;
import java.awt.*;

import main.java.model.*;

public class DashboardFrame extends JFrame {
    public DashboardFrame(Utilisateur u) {
        setTitle("Gestion des réservations");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        add(new JLabel("Bienvenue " + u.getNom()));
        JButton r = new JButton("Réservations"),
                s = new JButton("Gestion des salles");
        add(r);
        if ("ADMIN".equalsIgnoreCase(u.getRole())) add(s);
        r.addActionListener(e -> new ReservationFrame(u));
        s.addActionListener(e -> new SalleFrame());
        setSize(350, 150);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
