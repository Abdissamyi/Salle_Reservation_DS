package main.java.ui;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;
import java.util.*;
import java.io.*;

import main.java.model.*;
import main.java.network.*;

public class ReservationFrame extends JFrame {
    private Utilisateur user;
    private DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Utilisateur", "Salle", "Date", "Début", "Fin", "Motif", "Statut"}, 0);
    private JTable table = new JTable(model);

    public ReservationFrame(Utilisateur u) {
        user = u;
        setTitle("Réservations");
        setLayout(new BorderLayout());
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel p = new JPanel();
        JButton refresh = new JButton("Actualiser"), add = new JButton("Ajouter"), del = new JButton("Supprimer"), csv = new JButton("Exporter CSV"), bin = new JButton("Sauvegarder");
        p.add(refresh);
        p.add(add);
        p.add(del);
        p.add(csv);
        p.add(bin);
        add(p, BorderLayout.SOUTH);
        refresh.addActionListener(e -> load());
        add.addActionListener(e -> addReservation());
        del.addActionListener(e -> delete());
        csv.addActionListener(e -> exportCsv());
        bin.addActionListener(e -> saveBinary());
        load();
        setSize(850, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void load() {
        new SwingWorker<Response, Void>() {
            protected Response doInBackground() throws Exception {
                try (ReservationClient c = new ReservationClient()) {
                    return c.send(new Request("RES_LIST"));
                }
            }

            protected void done() {
                try {
                    Response r = get();
                    model.setRowCount(0);
                    if (!r.success) {
                        JOptionPane.showMessageDialog(ReservationFrame.this, r.message);
                        return;
                    }
                    for (Reservation x : (java.util.List<Reservation>) r.data)
                        model.addRow(new Object[]{x.getId(), x.getIdUtilisateur(), x.getIdSalle(), x.getDate(), x.getHeureDebut(), x.getHeureFin(), x.getMotif(), x.getStatut()});
                } catch (Exception e) {
                    showConnectionError();
                }
            }
        }.execute();
    }

    private void addReservation() {
        try {
            String salle = JOptionPane.showInputDialog(this, "ID salle:");
            String date = JOptionPane.showInputDialog(this, "Date (yyyy-mm-dd):");
            String debut = JOptionPane.showInputDialog(this, "Heure début (hh:mm:ss):");
            String fin = JOptionPane.showInputDialog(this, "Heure fin (hh:mm:ss):");
            String motif = JOptionPane.showInputDialog(this, "Motif:");
            Reservation x = new Reservation(0, user.getId(), Integer.parseInt(salle), java.sql.Date.valueOf(date), Time.valueOf(debut), Time.valueOf(fin), motif, "CONFIRMEE");
            new SwingWorker<Response, Void>() {
                protected Response doInBackground() throws Exception {
                    try (ReservationClient c = new ReservationClient()) {
                        Request q = new Request("RES_ADD");
                        q.reservation = x;
                        return c.send(q);
                    }
                }

                protected void done() {
                    try {
                        JOptionPane.showMessageDialog(ReservationFrame.this, get().message);
                        load();
                    } catch (Exception e) {
                        showConnectionError();
                    }
                }
            }.execute();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Vérifiez les valeurs saisies");
        }
    }

    private void delete() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        int id = (int) model.getValueAt(row, 0);
        new SwingWorker<Response, Void>() {
            protected Response doInBackground() throws Exception {
                try (ReservationClient c = new ReservationClient()) {
                    Request q = new Request("RES_DELETE");
                    q.id = id;
                    return c.send(q);
                }
            }

            protected void done() {
                try {
                    Response r = get();
                    JOptionPane.showMessageDialog(ReservationFrame.this, r.message);
                    if (r.success) load();
                } catch (Exception e) {
                    showConnectionError();
                }
            }
        }.execute();
    }

    private void showConnectionError() {
        JOptionPane.showMessageDialog(this,
                "Impossible de communiquer avec le serveur sur localhost:5000. Vérifiez qu'il est démarré.");
    }

    private java.util.List<Reservation> getReservations() {
        java.util.List<Reservation> l = new ArrayList<>();
        for (int i = 0; i < model.getRowCount(); i++) {
            l.add(new Reservation((int) model.getValueAt(i, 0), (int) model.getValueAt(i, 1), (int) model.getValueAt(i, 2), java.sql.Date.valueOf(model.getValueAt(i, 3).toString()), Time.valueOf(model.getValueAt(i, 4).toString()), Time.valueOf(model.getValueAt(i, 5).toString()), String.valueOf(model.getValueAt(i, 6)), String.valueOf(model.getValueAt(i, 7))));
        }
        return l;
    }

    private void exportCsv() {
        try (PrintWriter w = new PrintWriter("reservations.csv")) {
            for (int i = 0; i < model.getColumnCount(); i++) {
                if (i > 0) w.print(';');
                w.print(model.getColumnName(i));
            }
            w.println();
            for (int r = 0; r < model.getRowCount(); r++) {
                for (int c = 0; c < model.getColumnCount(); c++) {
                    if (c > 0) w.print(';');
                    w.print(model.getValueAt(r, c));
                }
                w.println();
            }
            JOptionPane.showMessageDialog(this, "CSV créé");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur fichier");
        }
    }

    private void saveBinary() {
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("reservations.dat"))) {
            o.writeObject(getReservations());
            JOptionPane.showMessageDialog(this, "Sauvegarde créée");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur fichier");
        }
    }
}
