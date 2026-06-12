package com.example.motorista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.exceptions.CRUDErrorException;
import com.example.persistence.ConnectionFactory;

public class MotoristaDAO {
    public void create(Motorista motorista) {
        String sql = "INSERT INTO Motorista (nome, cnh, veiculo, cidade_base) VALUES (?, ?, ?, ?);";

        try (Connection conn = ConnectionFactory.connect(); 
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, motorista.getNome());
            stmt.setString(2, motorista.getCnh());
            stmt.setString(3, motorista.getVeiculo());
            stmt.setString(4, motorista.getCidade_base());

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteMotorista(int id) {
        String sql = "DELETE FROM Motorista WHERE id = ?";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            stmt.executeUpdate();
        } catch (Exception e) {
            throw new CRUDErrorException("Erro ao excluir MOTORISTA: " + e.getMessage());
        }
    }

    public List<Motorista> findAllMotoristas() {
        String sql = "SELECT * FROM Motorista";

        try (Connection conn = ConnectionFactory.connect();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            
            List<Motorista> motoristas = new ArrayList<>();

            while(rs.next()) {
                Motorista motorista = new Motorista(rs.getInt("id"), rs.getString("nome"), 
                rs.getString("cnh"), rs.getString("veiculo"), rs.getString("cidade_base"));

                motoristas.add(motorista);
            }

            return motoristas;
        } catch (Exception e) {
            throw new CRUDErrorException("Erro ao procurar por todos MOTORISTAS: " + e.getMessage());
        }
    }

}
