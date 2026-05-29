package com.example.entrega;

public class EntregaController {
    private final EntregaService entregaService = new EntregaService();

    public void assignMotorista(int idMotorista, int idPedido) {
        entregaService.assignMotorista(idMotorista, idPedido);
    }
}
