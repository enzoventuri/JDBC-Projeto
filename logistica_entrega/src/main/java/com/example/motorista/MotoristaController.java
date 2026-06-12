package com.example.motorista;

import java.util.List;

import com.example.exceptions.InvalidInfoException;

public class MotoristaController {
    private final MotoristaService motoristaService = new MotoristaService();

    public void checkInfo(Motorista motorista) {
        String nome = motorista.getNome();
        String veiculo = motorista.getVeiculo();
        String cnh = motorista.getCnh();
        String cidade_base = motorista.getCidade_base();
        
        if (nome == null || nome.isBlank() || nome.length() < 3) {
            throw new InvalidInfoException("Nome inválido!");
        }

        if (veiculo == null || veiculo.isBlank()) {
            throw new InvalidInfoException("Veículo inválido!");
        }

        if (cnh == null || cnh.length() != 11) {
            throw new InvalidInfoException("CNH inválido!");
        }

        if (cidade_base == null || cidade_base.isBlank()) {
            throw new InvalidInfoException("Cidade base inválida!");
        }
    }

    public void create(Motorista motorista) {  
        checkInfo(motorista);

        motoristaService.create(motorista);
    }

    public void deleteMotorista(int id) {
        motoristaService.deleteMotorista(id);
    }

    public List<Motorista> findAllMotoristas() {
        return motoristaService.findAllMotoristas();
    }

}
