package com.example.model.entrega;

import java.time.LocalDateTime;

import com.example.enums.StatusEntrega;

public class Entrega {
    private int id;
    private int pedido_id;
    private int motorista_id;
    private LocalDateTime data_saida;
    private LocalDateTime data_entrega;
    private StatusEntrega statusEntrega;
    
    public Entrega(int id, int pedido_id, int motorista_id, LocalDateTime data_saida, LocalDateTime data_entrega,
            StatusEntrega statusEntrega) {
        this.id = id;
        this.pedido_id = pedido_id;
        this.motorista_id = motorista_id;
        this.data_saida = data_saida;
        this.data_entrega = data_entrega;
        this.statusEntrega = statusEntrega;
    }

    public Entrega(int pedido_id, int motorista_id, LocalDateTime data_saida, LocalDateTime data_entrega,
            StatusEntrega statusEntrega) {
        this.pedido_id = pedido_id;
        this.motorista_id = motorista_id;
        this.data_saida = data_saida;
        this.data_entrega = data_entrega;
        this.statusEntrega = statusEntrega;
    }
    
}
