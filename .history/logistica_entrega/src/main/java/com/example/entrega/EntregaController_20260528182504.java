package com.example.entrega;

public class EntregaController {
    private final EntregaService entregaService = new EntregaService();

    public void checkInfo() {
        
    }

    public void assignMotorista(Entrega entrega) {


        entregaService.assignMotorista(entrega);
    }
}
