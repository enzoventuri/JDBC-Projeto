package com.example.pedido;

import java.time.LocalDateTime;

public class PedidoListDTO {
    private int idPedido;
    private String nomeCliente;
    private double volume_m3;
    private double peso_kg;
    private LocalDateTime data_pedido;

    
    public PedidoListDTO(String nomeCliente, double volume_m3) {
        this.nomeCliente = nomeCliente;
        this.volume_m3 = volume_m3;
    }

    public PedidoListDTO(int idPedido, String nomeCliente, double volume_m3, double peso_kg,
            LocalDateTime data_pedido) {
        this.idPedido = idPedido;
        this.nomeCliente = nomeCliente;
        this.volume_m3 = volume_m3;
        this.peso_kg = peso_kg;
        this.data_pedido = data_pedido;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public double getVolume_m3() {
        return volume_m3;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public double getPeso_kg() {
        return peso_kg;
    }

    public LocalDateTime getData_pedido() {
        return data_pedido;
    }

}
