package com.example.entrega;

import java.util.List;

public class EntregaService {
    private final EntregaDAO entregaDAO = new EntregaDAO();

    public boolean assignMotorista(Entrega entrega) {
        boolean hasMotorista = entregaDAO.hasMotorista(entrega.getMotorista_id());

        if (hasMotorista) {
            return true;
        }

        entregaDAO.create(entrega);

        return false;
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

    List<EntregaListDTO> entregasAtrasadasCidade() {
        return entregaDAO.entregasAtrasadasCidade();
    }

    public void deleteEntrega(int id) {
        entregaDAO.deleteEntrega(id);
    }

    public List<Entrega> findAllEntregas() {
        return entregaDAO.findAllEntregas();
    }

}
