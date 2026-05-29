package com.example.motorista;

public class MotoristaService {
    private final MotoristaDAO motoristaDAO = new MotoristaDAO();

    public void create(Motorista motorista) {
        motoristaDAO.create(motorista);
    }
}
