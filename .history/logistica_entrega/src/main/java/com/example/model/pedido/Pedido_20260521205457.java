package com.example.model.pedido;

import java.time.LocalDateTime;

import com.example.enums.StatusPedido;

public class Pedido {
    private int id;
    private int cliente_id;
    private LocalDateTime data_pedido;
    private double volume_m3;
    private double peso_kg;
    private StatusPedido statusPedido;

    
}
