package com.example.pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.example.persistence.ConnectionFactory;

public class PedidoDAO {
    String sql = "INSERT INTO Pedido () VALUES ()"

    public void create(Pedido pedido) {
        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(null))
    }

}
