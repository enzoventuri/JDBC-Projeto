package com.example.enums;

public enum StatusEntrega {
    EM_ROTA(1, "Entrega está em caminho"),
    ENTREGUE(2, "Entregue!!!"),
    CANCELADO(3, "Entrega está atrasado.");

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
