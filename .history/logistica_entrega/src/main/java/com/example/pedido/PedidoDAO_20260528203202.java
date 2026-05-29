package com.example.pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.example.exceptions.CRUDErrorException;
import com.example.persistence.ConnectionFactory;

public class PedidoDAO {
    String sql = "INSERT INTO Pedido (cliente_id, data_pedido, volume_m3, peso_kg, status) VALUES (?, ?, ?, ?, ?)";

    public void create(Pedido pedido) {
        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pedido.getCliente_id());
            stmt.setObject(2, pedido.getData_pedido());
            stmt.setDouble(3, pedido.getVolume_m3());
            stmt.setDouble(4, pedido.getPeso_kg());
            stmt.setString(5, pedido.getStatusPedido().name());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new CRUDErrorException("Erro ao criar PEDIDO: " + e.getMessage());
        }
    }

    public void clientsWithHighestVolume() {
        String sql = """
                
                """;
    }


}
