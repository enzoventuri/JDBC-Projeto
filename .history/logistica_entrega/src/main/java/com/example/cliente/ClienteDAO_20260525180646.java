package com.example.cliente;

import com.example.persistence.ConnectionFactory;

public class ClienteDAO {
    public void create(Cliente cliente) {
        String sql = "INSERT INTO cliente (nome, cpf_cnpj, endereco, cidade, estado) VALUES (?, ?, ?, ?, ?);";

        try (Connection conn = ConnectionFactory.connect()) {
            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
