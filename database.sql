CREATE DATABASE IF NOT EXISTS reservationdb;
USE reservationdb;
CREATE TABLE IF NOT EXISTS Utilisateur (
                             id INT AUTO_INCREMENT PRIMARY KEY, nom VARCHAR(100) NOT NULL,
                             email VARCHAR(150) UNIQUE NOT NULL, motDePasse VARCHAR(100) NOT NULL,
                             role VARCHAR(20) NOT NULL DEFAULT 'USER'
 ) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS Salle (
                       id INT AUTO_INCREMENT PRIMARY KEY, nom VARCHAR(100) NOT NULL,
                       type VARCHAR(50), capacite INT NOT NULL, disponible BOOLEAN DEFAULT TRUE
 ) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS Reservation (
                             id INT AUTO_INCREMENT PRIMARY KEY,
                             idUtilisateur INT NOT NULL, idSalle INT NOT NULL, date DATE NOT NULL,
                             heureDebut TIME NOT NULL, heureFin TIME NOT NULL, motif VARCHAR(255), statut VARCHAR(30) DEFAULT 'CONFIRMEE',
                             FOREIGN KEY(idUtilisateur) REFERENCES Utilisateur(id),
                             FOREIGN KEY(idSalle) REFERENCES Salle(id)
 ) ENGINE=InnoDB;
INSERT IGNORE INTO Utilisateur(nom,email,motDePasse,role) VALUES
                                                               ('Admin','admin@test.com','1234','ADMIN'),('Etudiant','user@test.com','1234','USER');
INSERT INTO Salle(nom,type,capacite,disponible)
SELECT 'Salle A','Cours',30,TRUE
WHERE NOT EXISTS (SELECT 1 FROM Salle WHERE nom='Salle A');
INSERT INTO Salle(nom,type,capacite,disponible)
SELECT 'Salle B','Réunion',12,TRUE
WHERE NOT EXISTS (SELECT 1 FROM Salle WHERE nom='Salle B');
