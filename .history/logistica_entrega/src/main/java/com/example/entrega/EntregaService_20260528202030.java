package com.example.entrega;

import java.util.List;

public class EntregaService {
    private final EntregaDAO entregaDAO = new EntregaDAO();

    public void assignMotorista(Entrega entrega) {
        entregaDAO.create(entrega);
    }

    public void findById(int id) {
        entregaDAO.findById(id);
    }

    public void alterStatus(int id, int status) {
        entregaDAO.alterStatus(status, id);
    }

    public List<EntregaListDTO> findAll() {
        return entregaDAO.findAll();
    }

    public List<EntregaListDTO> amountDeliveriesByMotorista() {
        return entregaDAO.amountDeliveriesByMotorista();
    }
}
