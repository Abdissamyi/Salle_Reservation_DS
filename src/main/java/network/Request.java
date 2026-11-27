package main.java.network;

import java.io.Serializable;

import main.java.model.Reservation;
import main.java.model.Salle;
import main.java.model.Utilisateur;

public class Request implements Serializable {
    public String action;
    public String email;
    public String password;
    public int id;
    public Utilisateur utilisateur;
    public Salle salle;
    public Reservation reservation;

    public Request(String action) {
        this.action = action;
    }
}
