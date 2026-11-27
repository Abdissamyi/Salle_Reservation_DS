package main.java.dao.impl;

import main.java.dao.ReservationDAO;
import main.java.model.Reservation;
import main.java.util.DatabaseConnection;

import java.sql.*;
import java.util.*;

public class ReservationDAOImpl implements ReservationDAO {
    public List<Reservation> findAll() throws SQLException {
        List<Reservation> list = new ArrayList<>();
        String sql = "SELECT * FROM Reservation ORDER BY date,heureDebut";
        try (Connection c = DatabaseConnection.getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(read(rs));
        }
        return list;
    }

    private Reservation read(ResultSet rs) throws SQLException {
        return new Reservation(rs.getInt("id"), rs.getInt("idUtilisateur"), rs.getInt("idSalle"), rs.getDate("date"), rs.getTime("heureDebut"), rs.getTime("heureFin"), rs.getString("motif"), rs.getString("statut"));
    }

    public boolean salleDisponible(Reservation r) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Reservation WHERE idSalle=? AND date=? AND statut<>'ANNULEE' AND heureDebut<? AND heureFin>?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, r.getIdSalle());
            ps.setDate(2, r.getDate());
            ps.setTime(3, r.getHeureFin());
            ps.setTime(4, r.getHeureDebut());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) == 0;
            }
        }
    }

    public boolean ajouter(Reservation r) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                if (!salleDisponible(r)) {
                    c.rollback();
                    return false;
                }
                String sql = "INSERT INTO Reservation(idUtilisateur,idSalle,date,heureDebut,heureFin,motif,statut) VALUES(?,?,?,?,?,?,?)";
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    ps.setInt(1, r.getIdUtilisateur());
                    ps.setInt(2, r.getIdSalle());
                    ps.setDate(3, r.getDate());
                    ps.setTime(4, r.getHeureDebut());
                    ps.setTime(5, r.getHeureFin());
                    ps.setString(6, r.getMotif());
                    ps.setString(7, r.getStatut());
                    ps.executeUpdate();
                }
                c.commit();
                return true;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    public boolean modifier(Reservation r) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE Reservation SET idSalle=?,date=?,heureDebut=?,heureFin=?,motif=?,statut=? WHERE id=?")) {
            ps.setInt(1, r.getIdSalle());
            ps.setDate(2, r.getDate());
            ps.setTime(3, r.getHeureDebut());
            ps.setTime(4, r.getHeureFin());
            ps.setString(5, r.getMotif());
            ps.setString(6, r.getStatut());
            ps.setInt(7, r.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean supprimer(int id) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM Reservation WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
