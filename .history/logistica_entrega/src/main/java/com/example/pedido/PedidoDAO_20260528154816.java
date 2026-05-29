package com.example.pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.example.persistence.ConnectionFactory;
import com.mysql.cj.x.protobuf.MysqlxPrepare.Prepare;

public class PedidoDAO {
    public void create(Pedido pedido) {
        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(null))
    }

}
