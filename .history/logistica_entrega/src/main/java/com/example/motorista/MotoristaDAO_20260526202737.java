package com.example.motorista;

import com.example.persistence.ConnectionFactory;

public class MotoristaDAO {
    public void create(Motorista motorista) {
        String sql = "INSERT INTO motoristas (nome, cnh, veiculo, cidade_base) VALUES (?, ?, ?, ?, ?);";

        try (Connection conn = ConnectionFactory.connect())
    }
}
