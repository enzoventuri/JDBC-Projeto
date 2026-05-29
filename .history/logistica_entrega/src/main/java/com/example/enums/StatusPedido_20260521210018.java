package com.example.enums;

public enum StatusPedido {
    PENDENTE(1, "O pedido está pendente..."),
    ENTREGUE(2, "Pedido pronto!!!"),
    CANCELADO(3, "Entrega cancelado.");

    private int codigo;
    private String descricao;

    StatusPedido(int codigo, String descricao) {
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
