package com.example.cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.example.persistence.ConnectionFactory;

public class ClienteDAO {
    public boolean create(Cliente cliente) {
        String sql = "INSERT INTO clientes (nome, cpf_cnpj, endereco, cidade, estado) VALUES (?, ?, ?, ?, ?);";

        try (Connection conn = ConnectionFactory.connect(); 
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf_cnpj());
            stmt.setString(3, cliente.getEndereco());
            stmt.setString(4, cliente.getCidade());
            stmt.setString(5, cliente.getEstado());

            stmt.executeUpdate();

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<Cliente> findAll() {
        String sql = "SELECT * FROM clientes;";

        try (Connection conn = ConnectionFactory.connect(); 
    PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            List<Cliente> clientes = new ArrayList<>();

            while (rs.next()) {
                Cliente cliente = new Cliente(rs.getString("nome"), rs.getString("cpf_cnpj"), 
                rs.getString("endereco"), rs.getString("cidade"), rs.getString("estado"));

                clientes.add(cliente);
            }

            return clientes;
        } catch (Exception e) {
            throw new RuntimeException();
        }
        
        return null;
    }


}
