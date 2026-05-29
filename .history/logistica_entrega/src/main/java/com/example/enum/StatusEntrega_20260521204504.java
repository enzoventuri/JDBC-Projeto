package com.example.enum;

public enum StatusEntrega {
    PENDENTE(1, "A entrega está pendente..."),
    ENTREGUE(2, "Entregue!!!"),
    CANCELADO(3, "Entrega cancelado.")

    private int codigo;
    private String descricao;

    public StatusEntrega(int codigo, String descricao) {
        
    }
}
