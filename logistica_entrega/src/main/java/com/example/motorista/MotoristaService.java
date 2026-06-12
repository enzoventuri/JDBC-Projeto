package com.example.motorista;

import java.util.List;

public class MotoristaService {
    private final MotoristaDAO motoristaDAO = new MotoristaDAO();

    public void create(Motorista motorista) {
        motoristaDAO.create(motorista);
    }

    public void deleteMotorista(int id) {
        motoristaDAO.deleteMotorista(id);
    }

    public List<Motorista> findAllMotoristas() {
        return motoristaDAO.findAllMotoristas();
    }
}
