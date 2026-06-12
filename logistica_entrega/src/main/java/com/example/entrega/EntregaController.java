package com.example.entrega;

import java.util.List;

import com.example.exceptions.InvalidInfoException;

public class EntregaController {
    private final EntregaService entregaService = new EntregaService();

    public void checkInfo(Entrega entrega) {
        if (entrega.getPedido_id() < 0) {
            throw new InvalidInfoException("ID do Pedido inválido!");
        }

        if (entrega.getMotorista_id() < 0) {
            throw new InvalidInfoException("ID do Motorista inválido!");
        }
    }

    public void checkId(int id) {
        if (id < 0) {
            throw new InvalidInfoException("ID da Entrega inválida!");
        }
    }

    public boolean assignMotorista(Entrega entrega) {
        checkInfo(entrega);

        boolean hasMotorista = entregaService.assignMotorista(entrega);

        return hasMotorista;
    }

    public void findById(int id) {
        checkId(id);

        entregaService.findById(id);
    }

    public void alterStatus(int status, int id) {
        if (status < 1 || status > 3) {
            throw new InvalidInfoException("Status digitado é inválido!");
        }

        entregaService.alterStatus(id, status);
    }

    public List<EntregaListDTO> findAll() {
        return entregaService.findAll();
    }

    public List<EntregaListDTO> amountDeliveriesByMotorista() {
        return entregaService.amountDeliveriesByMotorista();
    }

    public List<EntregaListDTO> entregasAtrasadasCidade() {
        return entregaService.entregasAtrasadasCidade();
    }

    public void deleteEntrega(int id) {
        checkId(id);

        entregaService.deleteEntrega(id);
    }

    public List<Entrega> findAllEntregas() {
        return entregaService.findAllEntregas();
    }

}
