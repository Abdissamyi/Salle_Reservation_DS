package main.java.util;

import java.sql.*;

public class DatabaseConnection {
    private static final String URL = System.getProperty("reservation.db.url", "jdbc:mysql://localhost:3306/reservationdb?serverTimezone=UTC");
    private static final String USER = System.getProperty("reservation.db.user", "root");
    private static final String PASSWORD = System.getProperty("reservation.db.password", "");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
