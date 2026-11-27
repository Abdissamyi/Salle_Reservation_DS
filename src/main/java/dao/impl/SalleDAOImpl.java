package main.java.dao.impl;

import main.java.dao.SalleDAO;
import main.java.model.Salle;
import main.java.util.DatabaseConnection;

import java.sql.*;
import java.util.*;

public class SalleDAOImpl implements SalleDAO {
    public List<Salle> findAll() throws SQLException {
        List<Salle> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM Salle")) {
            while (rs.next())
                list.add(new Salle(rs.getInt("id"), rs.getString("nom"), rs.getString("type"), rs.getInt("capacite"), rs.getBoolean("disponible")));
        }
        return list;
    }

    public boolean ajouter(Salle s) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement("INSERT INTO Salle(nom,type,capacite,disponible) VALUES(?,?,?,?)")) {
            ps.setString(1, s.getNom());
            ps.setString(2, s.getType());
            ps.setInt(3, s.getCapacite());
            ps.setBoolean(4, s.isDisponible());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean modifier(Salle s) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE Salle SET nom=?,type=?,capacite=?,disponible=? WHERE id=?")) {
            ps.setString(1, s.getNom());
            ps.setString(2, s.getType());
            ps.setInt(3, s.getCapacite());
            ps.setBoolean(4, s.isDisponible());
            ps.setInt(5, s.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean supprimer(int id) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM Salle WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
