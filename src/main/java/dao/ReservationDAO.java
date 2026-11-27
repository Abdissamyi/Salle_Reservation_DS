package main.java.dao;

import main.java.model.Reservation;

import java.util.List;
import java.sql.SQLException;

public interface ReservationDAO {
    List<Reservation> findAll() throws SQLException;

    boolean ajouter(Reservation r) throws SQLException;

    boolean modifier(Reservation r) throws SQLException;

    boolean supprimer(int id) throws SQLException;

    boolean salleDisponible(Reservation r) throws SQLException;
}
