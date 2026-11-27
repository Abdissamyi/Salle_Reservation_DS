package main.java.model;

import java.io.Serializable;

public class Utilisateur implements Serializable {
    private int id;
    private String nom, email, motDePasse, role;

    public Utilisateur() {
    }

    public Utilisateur(int id, String nom, String email, String motDePasse, String role) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int v) {
        id = v;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String v) {
        nom = v;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String v) {
        email = v;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String v) {
        motDePasse = v;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String v) {
        role = v;
    }
}
