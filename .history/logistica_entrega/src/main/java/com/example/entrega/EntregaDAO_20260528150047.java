package com.example.entrega;

public class EntregaDAO {
    public void create(Entrega entrega) {
        String sql = "INSERT INTO Entrega (pedido_id, motorista_id, data_saida, data_entrega, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Connec)
    }
}
