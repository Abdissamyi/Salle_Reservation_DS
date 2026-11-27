package main.java.dao;

import main.java.model.Salle;

import java.util.List;
import java.sql.SQLException;

public interface SalleDAO {
    List<Salle> findAll() throws SQLException;

    boolean ajouter(Salle s) throws SQLException;

    boolean modifier(Salle s) throws SQLException;

    boolean supprimer(int id) throws SQLException;
}
