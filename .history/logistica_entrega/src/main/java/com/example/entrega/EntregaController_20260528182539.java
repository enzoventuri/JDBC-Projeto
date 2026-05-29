package com.example.entrega;

public class EntregaController {
    private final EntregaService entregaService = new EntregaService();

    public void checkInfo(Entrega entrega) {
        if (entrega.getPedido_id() < 0) {
            throw new 
        }
    }

    public void assignMotorista(Entrega entrega) {
        checkInfo(entrega);

        entregaService.assignMotorista(entrega);
    }
}
