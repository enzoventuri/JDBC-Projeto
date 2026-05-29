package com.example.pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.enums.StatusPedido;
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
            throw new CRUDErrorException("Erro ao criar PEDIDO");
        }
    }

    public List<PedidoListDTO> clientsWithHighestVolume() {
        String sql = """
                SELECT 
                    c.nome AS Cliente,
                    p.volume_m3 AS Volume_Pedido
                FROM Pedido p
                JOIN Cliente c ON p.cliente_id = c.id
                ORDER BY p.volume_m3 DESC LIMIT 3;
                """;

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
                ResultSet rs = stmt.executeQuery();
                
                List<PedidoListDTO> pedidos = new ArrayList<>();

                while (rs.next()) {
                    PedidoListDTO pedidoListDTO = new PedidoListDTO(rs.getString("Cliente"), rs.getDouble("Volume_Pedido"));
            
                    pedidos.add(pedidoListDTO);
                }

                return pedidos;
        } catch(SQLException e) {
            throw new CRUDErrorException("Erro ao tentar obter Cliente com maior volume nos Pedidos.");
        }
    }

    public List<Pedido> pedidosPendingByState() {
        String sql = "SELECT * FROM Pedido WHERE status = 'PENDENTE'";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            
            List<Pedido> pedidos = new ArrayList<>();

            while (rs.next()) {
                int id = rs.getInt("id");
                int cliente_id = rs.getInt("cliente_id");
                LocalDateTime data_pedido = rs.getObject("data_pedido", LocalDateTime.class);
                double volume_m3 = rs.getDouble("volume_m3");
                double peso_kg = rs.getDouble("peso_kg");
                StatusPedido status = StatusPedido.valueOf(rs.getString("status")); 

                Pedido pedido = new Pedido(cliente_id, data_pedido, volume_m3, peso_kg, status);

                pedidos.add(pedido);
            }

            return pedidos;
        } catch(SQLException e) {
            throw new CRUDErrorException("Erro ao buscar Pedidos Pendentes.");
        }
    }


}
