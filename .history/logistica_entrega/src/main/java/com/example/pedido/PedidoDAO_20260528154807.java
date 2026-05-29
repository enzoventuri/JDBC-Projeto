package com.example.pedido;

import java.sql.Connection;

import com.example.persistence.ConnectionFactory;

public class PedidoDAO {
    public void create(Pedido pedido) {
        try (Connection conn = ConnectionFactory.connect())
    }

}
