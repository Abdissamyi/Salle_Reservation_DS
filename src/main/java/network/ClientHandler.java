package main.java.network;

import java.net.*;
import java.io.*;
import java.sql.*;

import main.java.dao.impl.*;
import main.java.model.*;

public class ClientHandler implements Runnable {
    private Socket socket;
    private static final Object LOCK = new Object();

    public ClientHandler(Socket s) {
        socket = s;
    }

    public void run() {
        try (ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream()); ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {
            while (true) {
                Request q = (Request) in.readObject();
                Response r = execute(q);
                out.writeObject(r);
                out.flush();
            }
        } catch (Exception e) {
            System.out.println("Client déconnecté");
        } finally {
            try {
                socket.close();
            } catch (Exception ignored) {
            }
        }
    }

    private Response execute(Request q) {
        try {
            if (q == null || q.action == null) return new Response(false, "Requête invalide", null);
            switch (q.action) {
                case "LOGIN":
                    Utilisateur u = new UtilisateurDAOImpl().login(q.email, q.password);
                    return new Response(u != null, u != null ? "Connexion réussie" : "Identifiants incorrects", u);
                case "RES_LIST":
                    return new Response(true, "OK", new ReservationDAOImpl().findAll());
                case "RES_ADD":
                    synchronized (LOCK) {
                        boolean ok = new ReservationDAOImpl().ajouter(q.reservation);
                        return new Response(ok, ok ? "Réservation ajoutée" : "Salle déjà réservée à cet horaire", null);
                    }
                case "RES_UPDATE":
                    return new Response(new ReservationDAOImpl().modifier(q.reservation), "Modification", null);
                case "RES_DELETE":
                    return new Response(new ReservationDAOImpl().supprimer(q.id), "Suppression", null);
                case "SALLE_LIST":
                    return new Response(true, "OK", new SalleDAOImpl().findAll());
                case "SALLE_ADD":
                    return new Response(new SalleDAOImpl().ajouter(q.salle), "Salle ajoutée", null);
                case "SALLE_UPDATE":
                    return new Response(new SalleDAOImpl().modifier(q.salle), "Salle modifiée", null);
                case "SALLE_DELETE":
                    return new Response(new SalleDAOImpl().supprimer(q.id), "Salle supprimée", null);
                default:
                    return new Response(false, "Action inconnue", null);
            }
        } catch (SQLException e) {
            return new Response(false, databaseErrorMessage(e), null);
        } catch (Exception e) {
            System.err.println("Erreur pendant le traitement d'une requête : " + e.getMessage());
            return new Response(false, "Une erreur est survenue pendant le traitement de la demande", null);
        }
    }

    private String databaseErrorMessage(SQLException e) {
        if (e.getErrorCode() == 1146 || "42S02".equals(e.getSQLState())) {
            return "Une table nécessaire est absente. Exécutez database.sql dans MySQL pour créer les tables.";
        }
        if (e.getErrorCode() == 1049) {
            return "La base reservationdb n'existe pas. Exécutez database.sql dans MySQL.";
        }
        if (e.getErrorCode() == 1045) {
            return "Accès MySQL refusé. Vérifiez reservation.db.user et reservation.db.password.";
        }
        if (e.getSQLState() != null && e.getSQLState().startsWith("08")) {
            return "MySQL est inaccessible. Vérifiez que le service est démarré et que la configuration JDBC est correcte.";
        }
        return "Erreur de base de données : " + e.getMessage();
    }
}
