package main.java.network;

import java.net.*;
import java.io.*;

public class ReservationServer {
    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(5000)) {
            System.out.println("Serveur démarré sur le port 5000");
            while (true) {
                Socket s = server.accept();
                new Thread(new ClientHandler(s)).start();
            }
        } catch (BindException e) {
            System.err.println("Le port 5000 est déjà utilisé. Arrêtez l'autre serveur avant de relancer celui-ci.");
        } catch (IOException e) {
            System.err.println("Impossible de démarrer le serveur : " + e.getMessage());
        }
    }
}
