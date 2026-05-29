package com.example.historico_entregas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.example.exceptions.CRUDErrorException;
import com.example.persistence.ConnectionFactory;

public class HistoricoEntregaDAO {
    public void registerEvent(HistoricoEntregas historicoEntregas) {
        String sql = "INSERT INTO HistoricoEntrega (entrega_id, data_evento, descricao) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, historicoEntregas.getEntrega_id());
            stmt.setObject(2, historicoEntregas.getData_evento());
            stmt.setString(3, historicoEntregas.getDescricao());

            stmt.executeUpdate();
            } catch(SQLException e) {
                throw new CRUDErrorException("Erro ao registrar HISTÓRICO: " + e.getMessage());
            }
    }
}
