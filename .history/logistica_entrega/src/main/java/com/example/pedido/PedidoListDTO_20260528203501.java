package com.example.pedido;

public class PedidoListDTO {
    private String nomeCliente;
    private double volume_m3;
    
    public PedidoListDTO(String nomeCliente, double volume_m3) {
        this.nomeCliente = nomeCliente;
        this.volume_m3 = volume_m3;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public double getVolume_m3() {
        return volume_m3;
    }

    
}
