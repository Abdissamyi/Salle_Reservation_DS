package main.java.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Time;

public class Reservation implements Serializable {
    private int id, idUtilisateur, idSalle;
    private Date date;
    private Time heureDebut, heureFin;
    private String motif, statut;

    public Reservation() {
    }

    public Reservation(int id, int idUtilisateur, int idSalle, Date date, Time debut, Time fin, String motif, String statut) {
        this.id = id;
        this.idUtilisateur = idUtilisateur;
        this.idSalle = idSalle;
        this.date = date;
        this.heureDebut = debut;
        this.heureFin = fin;
        this.motif = motif;
        this.statut = statut;
    }

    public int getId() {
        return id;
    }

    public void setId(int v) {
        id = v;
    }

    public int getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(int v) {
        idUtilisateur = v;
    }

    public int getIdSalle() {
        return idSalle;
    }

    public void setIdSalle(int v) {
        idSalle = v;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date v) {
        date = v;
    }

    public Time getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(Time v) {
        heureDebut = v;
    }

    public Time getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(Time v) {
        heureFin = v;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String v) {
        motif = v;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String v) {
        statut = v;
    }
}
