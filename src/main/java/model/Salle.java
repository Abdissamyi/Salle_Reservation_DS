package main.java.model;

import java.io.Serializable;

public class Salle implements Serializable {
    private int id, capacite;
    private String nom, type;
    private boolean disponible;

    public Salle() {
    }

    public Salle(int id, String nom, String type, int capacite, boolean disponible) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.capacite = capacite;
        this.disponible = disponible;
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

    public String getType() {
        return type;
    }

    public void setType(String v) {
        type = v;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int v) {
        capacite = v;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean v) {
        disponible = v;
    }
}
