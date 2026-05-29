package com.example.persistence;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {
    public static Connection connect() {
        Properties properties = new Properties();

        try (InputStream inputStream = ConnectionFactory.class.getClassLoader().getResourceAsStream("application.properties")) {
            properties.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adquirir as propriedades do BD: " + e.getMessage());
        }

        String url = properties.getProperty("db.url");
        String password = properties.getProperty("db.password");
        String user = properties.getProperty("db.user");

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao BD: " + e.getMessage());
        }
    }
}
