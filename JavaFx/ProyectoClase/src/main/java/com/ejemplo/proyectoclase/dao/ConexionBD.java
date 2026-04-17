package com.ejemplo.proyectoclase.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/thepower?serverTimezone=UTC&useSSL=false";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        try {
            // Registrar driver manualmente
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Error: no se encontró el driver de MySQL.");
            e.printStackTrace();
        }

        return DriverManager.getConnection(URL, USER, PASS);
    }
}