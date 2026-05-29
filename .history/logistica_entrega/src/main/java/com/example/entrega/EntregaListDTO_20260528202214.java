package com.example.entrega;

import java.time.LocalDateTime;

public class EntregaListDTO {
    private int entrega_id;
    private String statusEntrega;
    private LocalDateTime data_saida;

    private String nomeCliente;
    private String cidadeCliente;
    
    private String motoristaNome;
    private String motoristaVeiculo;

    private int countDeliveries;
    
    public EntregaListDTO(int entrega_id, String statusEntrega, LocalDateTime data_saida, String nomeCliente,
            String cidadeCliente, String motoristaNome, String motoristaVeiculo) {
        this.entrega_id = entrega_id;
        this.statusEntrega = statusEntrega;
        this.data_saida = data_saida;
        this.nomeCliente = nomeCliente;
        this.cidadeCliente = cidadeCliente;
        this.motoristaNome = motoristaNome;
        this.motoristaVeiculo = motoristaVeiculo;
    }


    public EntregaListDTO(String motoristaNome, int count) {
        this.motoristaNome = motoristaNome;
        this.countDeliveries = count;
    }

    

    public int getEntrega_id() {
        return entrega_id;
    }

    public String getStatusEntrega() {
        return statusEntrega;
    }

    public LocalDateTime getData_saida() {
        return data_saida;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getCidadeCliente() {
        return cidadeCliente;
    }

    public String getMotoristaNome() {
        return motoristaNome;
    }

    public String getMotoristaVeiculo() {
        return motoristaVeiculo;
    }


    public int getCountDeliveries() {
        return countDeliveries;
    }

    
}
