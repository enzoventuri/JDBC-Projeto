package com.example.entrega;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import com.example.cliente.Cliente;
import com.example.enums.StatusEntrega;
import com.example.exceptions.CRUDErrorException;
import com.example.motorista.Motorista;
import com.example.pedido.Pedido;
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
            throw new CRUDErrorException("Erro ao CRIAR ENTREGA: " + e.getMessage());
        }
    }

    public void alterStatus(int statusNum, int idEntrega) {
        String sql = "UPDATE Entrega SET status = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, StatusEntrega.getNameFromCode(statusNum).name());
                stmt.setInt(2, idEntrega);

                stmt.executeUpdate();
        } catch(SQLException e) {
            throw new CRUDErrorException("Erro ao alterar o STATUS: " + e.getMessage());
        }
    }

    public Entrega findById(int id) {
        String sql = "SELECT * FROM Entrega WHERE id = ?";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int idEntrega = rs.getInt("id");
                int pedido_id = rs.getInt("pedido_id");
                int motorista_id = rs.getInt("motorista_id");
                LocalDateTime data_saida = rs.getObject("data_saida", LocalDateTime.class);
                LocalDateTime data_entrega = rs.getObject("data_entrega", LocalDateTime.class);
                StatusEntrega status = StatusEntrega.valueOf(rs.getString("status"));

                Entrega entrega = new Entrega(idEntrega, pedido_id, motorista_id, data_saida, data_entrega, status);

                return entrega;
            }
        } catch(SQLException e) {
            throw new CRUDErrorException("Erro ao buscar Entrega: " + e.getMessage());
        }

        return null;
    }

    public List<EntregaListDTO> findAll() {
        String sql = """
                SELECT 
                    e.id AS Entrega_ID,
                    e.status AS Status_Entrega,
                    e.data_saida,
                    c.nome AS Nome_Cliente,
                    c.cidade AS Cidade_Cliente,
                    m.nome AS Nome_Motorista,
                    m.veiculo AS Veiculo
                FROM Entrega e
                JOIN Pedido p ON e.pedido_id = p.id
                JOIN Cliente c ON p.cliente_id = c.id
                JOIN Motorista m ON e.motorista_id = m.id
                """;

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
                ResultSet rs = stmt.executeQuery();
                
                List<EntregaListDTO> entregas = new ArrayList<>();

                while (rs.next()) {
                    LocalDateTime data_saida = rs.getObject("data_saida", LocalDateTime.class);
                    
                    EntregaListDTO entrega = new EntregaListDTO(rs.getInt("Entrega_ID"), 
                    rs.getString("Status_Entrega"), data_saida, rs.getString("Nome_Cliente"), 
                    rs.getString("Cidade_Cliente"), rs.getString("Nome_Motorista"), rs.getString("Veiculo"));
                    
                    entregas.add(entrega);
                }

                return entregas;
        } catch(SQLException e) {
            throw new CRUDErrorException("Erro ao alterar o STATUS: " + e.getMessage());
        }
    }

    public void orderDeliver(int motoristaId, int id) {
        String sql = "UPDATE Entrega SET motorista_id WHERE id = ?";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, motoristaId);
            stmt.setInt(2, id);
        } catch(SQLException e) {
            throw new CRUDErrorException("Erro ao adicionar MOTORISTA à ENTREGA: " + e.getMessage());
        }
    }

    public List<EntregaListDTO> amountDeliveriesByMotorista() {
        String sql = """
                SELECT 
                    m.nome AS Nome,
                    COUNT(status) AS Status 
                FROM Entrega e
                JOIN Motorista m ON e.motorista_id = m.id
                WHERE status = 'ATRASADA'
                GROUP BY m.nome
                ORDER BY COUNT(status) DESC;
                """;

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            
            List<EntregaListDTO> entregas = new ArrayList<>();

            while (rs.next()) {
                String motoristaNome = rs.getString("Nome");
                int count = rs.getInt("Status");
                
                EntregaListDTO entregaListDTO = new EntregaListDTO(motoristaNome, count);
                entregas.add(entregaListDTO);
            }

            return entregas;
        } catch (Exception e) {
            throw new CRUDErrorException("Erro ao procurar pela quantidade de ENTREGUES por Motorista: " + e.getMessage());
        }
    }

}
