package com.example.entrega;

public class EntregaController {
    private final EntregaService entregaService = new EntregaService();

    public void checkInfo(Entrega entrega) {
        
    }

    public void assignMotorista(Entrega entrega) {
        checkInfo(entrega);

        entregaService.assignMotorista(entrega);
    }
}
