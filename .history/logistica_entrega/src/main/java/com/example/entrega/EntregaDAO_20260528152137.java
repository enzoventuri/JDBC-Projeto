package com.example.entrega;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.management.RuntimeErrorException;

import com.example.persistence.ConnectionFactory;

public class EntregaDAO {
    public void create(Entrega entrega) {
        String sql = "INSERT INTO Entrega (pedido_id, motorista_id, data_saida, data_entrega, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, entrega.getPedido_id());
                stmt.setInt(2, entrega.getMotorista_id());
                stmt.setObject(3, entrega.getData_saida());
                stmt.setObject(4, entrega.getData_entrega());
                stmt.setString(5, entrega.getStatusEntrega().name());

                stmt.executeUpdate();
        } catch(SQLException e) {
            throw new RuntimeException();
        }
    }

    public void alterStatus(int statusNum) {
        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, entrega.getPedido_id());
                stmt.setInt(2, entrega.getMotorista_id());
                stmt.setObject(3, entrega.getData_saida());
                stmt.setObject(4, entrega.getData_entrega());
                stmt.setString(5, entrega.getStatusEntrega().name());

                stmt.executeUpdate();
        } catch(SQLException e) {
            throw new RuntimeException();
        }
    }


}
