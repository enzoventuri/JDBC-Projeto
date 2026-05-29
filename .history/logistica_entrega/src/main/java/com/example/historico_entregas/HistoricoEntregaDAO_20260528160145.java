package com.example.historico_entregas;

public class HistoricoEntregaDAO {
    public void registerEvent(HistoricoEntregas historicoEntregas) {
        String sql = "INSERT INTO HistoricoEntrega (entrega_id, data_evento, descricao) VALUES (?, ?, ?)";
    }
}
