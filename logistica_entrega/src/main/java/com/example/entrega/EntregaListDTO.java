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
    private int motorista_id;
    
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

    public EntregaListDTO(int entrega_id, String cidadeCliente, String statusEntrega) {
        this.entrega_id = entrega_id;
        this.statusEntrega = statusEntrega;
        this.cidadeCliente = cidadeCliente;
    }

    public EntregaListDTO(int motorista_id, String motoristaNome, int count) {
        this.motorista_id = motorista_id;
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

    public int getMotorista_id() {
        return motorista_id;
    }

}
