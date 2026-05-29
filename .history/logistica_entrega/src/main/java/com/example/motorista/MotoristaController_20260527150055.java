package com.example.motorista;

public class MotoristaController {
    public void checkInfo(Motorista motorista) {
        String nome = motorista.getNome();
        String veiculo = motorista.getVeiculo();
        String cnh = motorista.getCnh();
        String c = motorista.getCidade_base()
    }

    public void create(Motorista motorista) {  
        checkInfo(motorista);
    }

}
