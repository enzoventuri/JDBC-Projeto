package com.example.entrega;

public class EntregaController {
    private final EntregaService entregaService = new EntregaService();

    public void checkInfo(Entrega entrega) {
        if (entrega.get)
    }

    public void assignMotorista(Entrega entrega) {
        checkInfo(entrega);

        entregaService.assignMotorista(entrega);
    }
}
