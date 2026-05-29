package com.example.entrega;

import java.time.LocalDateTime;

public class EntregaListaDTO {
    private int entrega_id;
    private String statusEntrega;
    private LocalDateTime data_saida;

    private String nomeCliente;
    private String cidadeCliente;
    
    private String motoristaNome;
    private String motoristaVeiculo;
    
    public EntregaListaDTO(int entrega_id, String statusEntrega, LocalDateTime data_saida, String nomeCliente,
            String cidadeCliente, String motoristaNome, String motoristaVeiculo) {
        this.entrega_id = entrega_id;
        this.statusEntrega = statusEntrega;
        this.data_saida = data_saida;
        this.nomeCliente = nomeCliente;
        this.cidadeCliente = cidadeCliente;
        this.motoristaNome = motoristaNome;
        this.motoristaVeiculo = motoristaVeiculo;
    }

    
}
