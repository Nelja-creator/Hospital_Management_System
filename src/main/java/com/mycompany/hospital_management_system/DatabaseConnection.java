package com.mycompany.hospital_management_system;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class DatabaseConnection {

    private static final Logger LOGGER = Logger.getLogger(DatabaseConnection.class.getName());
    private static final Properties CONFIG = new Properties();

    static {
        try (FileInputStream in = new FileInputStream("config.properties")) {
            CONFIG.load(in);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Could not read config.properties", e);
        }
    }

    public static Connection getConnection() {
        String url = CONFIG.getProperty("db.url");
        String user = CONFIG.getProperty("db.user");
        String password = CONFIG.getProperty("db.password");

        if (url == null || user == null || password == null) {
            JOptionPane.showMessageDialog(null,
                    "Database settings are missing. Copy config.example.properties "
                    + "to config.properties and fill in your details.");
            return null;
        }
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Database connection failed", e);
            JOptionPane.showMessageDialog(null, "Could not connect to the database.");
            return null;
        }
    }
}
