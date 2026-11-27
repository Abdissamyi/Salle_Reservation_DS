package main.java.dao;

import main.java.model.Utilisateur;

import java.sql.SQLException;

public interface UtilisateurDAO {
    Utilisateur login(String email, String password) throws SQLException;

    boolean ajouter(Utilisateur u) throws SQLException;
}
