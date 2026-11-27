package main.java.dao.impl;

import main.java.dao.UtilisateurDAO;
import main.java.model.Utilisateur;
import main.java.util.DatabaseConnection;

import java.sql.*;

public class UtilisateurDAOImpl implements UtilisateurDAO {
    public Utilisateur login(String email, String password) throws SQLException {
        String sql = "SELECT * FROM Utilisateur WHERE email=? AND motDePasse=?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return new Utilisateur(rs.getInt("id"), rs.getString("nom"), rs.getString("email"), rs.getString("motDePasse"), rs.getString("role"));
            }
        }
        return null;
    }

    public boolean ajouter(Utilisateur u) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement("INSERT INTO Utilisateur(nom,email,motDePasse,role) VALUES(?,?,?,?)")) {
            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getMotDePasse());
            ps.setString(4, u.getRole());
            return ps.executeUpdate() > 0;
        }
    }
}
