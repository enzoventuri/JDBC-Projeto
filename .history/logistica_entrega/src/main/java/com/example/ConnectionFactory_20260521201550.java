package com.example;

import java.io.InputStream;
import java.util.Properties;

public class ConnectionFactory {
    public static void connect() {
        Properties properties = new Properties();

        try (InputStream inputStream = ConnectionFactory.class.getClassLoader().getResourceAsStream("application.properties")) {
            properties.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adquirir as propriedades do BD: " + e.getMessage());
        }

        String url = properties.getProperty("db.url");
        String password = properties.getProperty("db.password");
        String user = properties.getProperty("db.user");

        try (Connection conn = ConnectionFactory.connect();) {
            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
