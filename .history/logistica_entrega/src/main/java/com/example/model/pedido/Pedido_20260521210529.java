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
        this.data_pedido = LocalDateTime.now();
        this.volume_m3 = volume_m3;
        this.peso_kg = peso_kg;
        this.statusPedido = statusPedido;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(int cliente_id) {
        this.cliente_id = cliente_id;
    }

    public LocalDateTime getData_pedido() {
        return data_pedido;
    }

    public void setData_pedido(LocalDateTime data_pedido) {
        this.data_pedido = data_pedido;
    }

    public double getVolume_m3() {
        return volume_m3;
    }

    public void setVolume_m3(double volume_m3) {
        this.volume_m3 = volume_m3;
    }

    public double getPeso_kg() {
        return peso_kg;
    }

    public void setPeso_kg(double peso_kg) {
        this.peso_kg = peso_kg;
    }

    public StatusPedido getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(StatusPedido statusPedido) {
        this.statusPedido = statusPedido;
    }

    
}
