package com.example.entrega;

public class EntregaController {
    private final EntregaService entregaService = new EntregaService();

    public void assignMotorista(Entrega entrega) {
        entregaService.assignMotorista(idMotorista, idPedido);
    }
}
