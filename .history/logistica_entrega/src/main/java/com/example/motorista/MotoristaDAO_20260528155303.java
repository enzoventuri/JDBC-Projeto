package com.example.motorista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.example.persistence.ConnectionFactory;

public class MotoristaDAO {
    public void create(Motorista motorista) {
        String sql = "INSERT INTO Motorista (nome, cnh, veiculo, cidade_base) VALUES (?, ?, ?, ?);";

        try (Connection conn = ConnectionFactory.connect(); 
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, motorista.getNome());
            stmt.setString(2, motorista.getCnh());
            stmt.setString(3, motorista.getVeiculo());
            stmt.setString(4, motorista.getCidade_base());

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deliverOrder(int pedidoId) {
        String sql = "UPDATE ";
    }
}
