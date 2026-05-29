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
   
    public Pedido(int id, int cliente_id, LocalDateTime data_pedido, double volume_m3, double peso_kg,
            StatusPedido statusPedido) {
        this.id = id;
        this.cliente_id = cliente_id;
        this.data_pedido = data_pedido;
        this.volume_m3 = volume_m3;
        this.peso_kg = peso_kg;
        this.statusPedido = statusPedido;
    }

    public Pedido(int cliente_id, LocalDateTime data_pedido, double volume_m3, double peso_kg,
            StatusPedido statusPedido) {
        this.cliente_id = cliente_id;
        this.data_pedido = data_pedido;
        this.volume_m3 = volume_m3;
        this.peso_kg = peso_kg;
        this.statusPedido = statusPedido;
    }

    
}
