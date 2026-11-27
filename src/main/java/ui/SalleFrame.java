package main.java.ui;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

import main.java.model.*;
import main.java.network.*;

public class SalleFrame extends JFrame {
    DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Nom", "Type", "Capacité", "Disponible"}, 0);
    JTable table = new JTable(model);

    public SalleFrame() {
        setTitle("Gestion des salles - Admin");
        setLayout(new BorderLayout());
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel p = new JPanel();
        JButton add = new JButton("Ajouter"), del = new JButton("Supprimer"), refresh = new JButton("Actualiser");
        p.add(add);
        p.add(del);
        p.add(refresh);
        add(p, BorderLayout.SOUTH);
        add.addActionListener(e -> addSalle());
        del.addActionListener(e -> delete());
        refresh.addActionListener(e -> load());
        load();
        setSize(600, 350);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    void load() {
        new SwingWorker<Response, Void>() {
            protected Response doInBackground() throws Exception {
                try (ReservationClient c = new ReservationClient()) {
                    return c.send(new Request("SALLE_LIST"));
                }
            }

            protected void done() {
                try {
                    Response r = get();
                    model.setRowCount(0);
                    if (!r.success) {
                        JOptionPane.showMessageDialog(SalleFrame.this, r.message);
                        return;
                    }
                    for (Salle s : (java.util.List<Salle>) r.data)
                        model.addRow(new Object[]{s.getId(), s.getNom(), s.getType(), s.getCapacite(), s.isDisponible()});
                } catch (Exception e) {
                    showConnectionError();
                }
            }
        }.execute();
    }

    void addSalle() {
        try {
            String n = JOptionPane.showInputDialog("Nom salle");
            String t = JOptionPane.showInputDialog("Type");
            int cap = Integer.parseInt(JOptionPane.showInputDialog("Capacité"));
            Salle s = new Salle(0, n, t, cap, true);
            new SwingWorker<Response, Void>() {
                protected Response doInBackground() throws Exception {
                    try (ReservationClient c = new ReservationClient()) {
                        Request q = new Request("SALLE_ADD");
                        q.salle = s;
                        return c.send(q);
                    }
                }

                protected void done() {
                    try {
                        Response r = get();
                        JOptionPane.showMessageDialog(SalleFrame.this, r.message);
                        if (r.success) load();
                    } catch (Exception e) {
                        showConnectionError();
                    }
                }
            }.execute();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Valeurs incorrectes");
        }
    }

    void delete() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        int id = (int) model.getValueAt(row, 0);
        new SwingWorker<Response, Void>() {
            protected Response doInBackground() throws Exception {
                try (ReservationClient c = new ReservationClient()) {
                    Request q = new Request("SALLE_DELETE");
                    q.id = id;
                    return c.send(q);
                }
            }

            protected void done() {
                try {
                    Response r = get();
                    JOptionPane.showMessageDialog(SalleFrame.this, r.message);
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
}
