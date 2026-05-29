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
    
}
