package com.example.motorista;

public class MotoristaController {
    public void checkInfo(Motorista motorista) {
        String nome = motorista.getNome();
        String veiculo = motorista.getVeiculo();
        String cnh = motorista.getCnh();
        String cidade_base = motorista.getCidade_base();
        
        if (nome == null || nome.isBlank()) {
            
        }
    }

    public void create(Motorista motorista) {  
        checkInfo(motorista);
    }

}
