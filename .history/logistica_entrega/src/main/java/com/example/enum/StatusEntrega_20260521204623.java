package com.example.enum;

public enum StatusEntrega {
    PENDENTE(1, "A entrega está pendente..."),
    ENTREGUE(2, "Entregue!!!"),
    CANCELADO(3, "Entrega cancelado.");

    private int codigo;
    private String descricao;

    StatusEntrega(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    

}
