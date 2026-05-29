package com.example.cliente;

public class ClienteDAO {
    public void create(Cliente cliente) {
        String sql = "INSERT INTO cliente (nome, cpf_cnpj, endereco, cidade, estado) VALUES (?, ?, ?, ?, ?);";

        try (Connection conn = Conecti) {
            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
