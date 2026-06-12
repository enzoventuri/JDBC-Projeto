package com.example.entrega;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.enums.StatusEntrega;
import com.example.exceptions.CRUDErrorException;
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
            throw new CRUDErrorException("Erro ao alterar o Status da ENTREGA: " + e.getMessage());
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

    public boolean hasMotorista(int idMotorista) {
        String sql = "SELECT EXISTS(SELECT 1 FROM Entrega WHERE motorista_id = ?) AS id_exists";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idMotorista);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                boolean existsMotorista = rs.getBoolean("id_exists");

                return existsMotorista ? true : false;
            }
        } catch (SQLException e) {
            throw new CRUDErrorException("Erro ao encontrar se existe Motorista em alguma ENTREGA: " + e.getMessage());
        }

        return false; 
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

    public List<Entrega> findAllEntregas() {
        String sql = "SELECT * FROM Entrega";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            
            List<Entrega> entregas = new ArrayList<>();

            while (rs.next()) {
                int idEntrega = rs.getInt("id");
                int pedido_id = rs.getInt("pedido_id");
                int motorista_id = rs.getInt("motorista_id");
                LocalDateTime data_saida = rs.getObject("data_saida", LocalDateTime.class);
                LocalDateTime data_entrega = rs.getObject("data_entrega", LocalDateTime.class);
                StatusEntrega status = StatusEntrega.valueOf(rs.getString("status"));

                Entrega entrega = new Entrega(idEntrega, pedido_id, motorista_id, data_saida, data_entrega, status);
                entregas.add(entrega);
            }

            return entregas;
        } catch (Exception e) {
            throw new CRUDErrorException("Erro ao procurar por todas ENTREGAS: " + e.getMessage());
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
                    m.id AS ID_Motorista,
                    m.nome AS Nome,
                    COUNT(status) AS Quantidade_Deliveries
                FROM Entrega e
                JOIN Motorista m ON e.motorista_id = m.id
                WHERE status = 'ENTREGUE'
                GROUP BY m.id
                ORDER BY COUNT(status) DESC;
                """;

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            
            List<EntregaListDTO> entregas = new ArrayList<>();

            while (rs.next()) {
                int id = rs.getInt("ID_Motorista");
                String motoristaNome = rs.getString("Nome");
                int count = rs.getInt("Quantidade_Deliveries");
                
                EntregaListDTO entregaListDTO = new EntregaListDTO(id, motoristaNome, count);
                entregas.add(entregaListDTO);
            }

            return entregas;
        } catch (Exception e) {
            throw new CRUDErrorException("Erro ao procurar pela quantidade de ENTREGUES por Motorista: " + e.getMessage());
        }
    }

    public List<EntregaListDTO> entregasAtrasadasCidade() {
        String sql = """
                SELECT
                    e.id as ID,
                    c.cidade AS Cidade,
                    e.status AS Status
                FROM Entrega e
                JOIN Pedido p ON e.pedido_id = p.id
                JOIN Cliente c ON p.cliente_id = c.id
                WHERE e.status = 'ATRASADA';
                """;

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            List<EntregaListDTO> entregasAtrasadas = new ArrayList<>();

            while(rs.next()) {
                int idEntrega = rs.getInt("ID");
                String cidade = rs.getString("Cidade");
                String status = rs.getString("Status");

                EntregaListDTO entregaListDTO = new EntregaListDTO(idEntrega, cidade, status);

                entregasAtrasadas.add(entregaListDTO);
            }

            return entregasAtrasadas;
        } catch(SQLException e) {
            throw new CRUDErrorException("Erro ao procurar por ENTREGAS Atrasadas por Cidade: " + e.getMessage());
        }
    }

    public void deleteEntrega(int id) {
        String sql = "DELETE FROM Entrega WHERE id = ?";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            stmt.executeUpdate();
        } catch (Exception e) {
            throw new CRUDErrorException("Erro ao excluir ENTREGA: " + e.getMessage());
        }
    }

}
