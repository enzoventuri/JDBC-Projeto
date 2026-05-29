package com.example.enums;

import com.example.enums.exceptions.EnumNotFoundException;

public enum StatusPedido {
    PENDENTE(1, "O pedido está pendente..."),
    ENTREGUE(2, "Pedido pronto!!!"),
    CANCELADO(3, "Pedido foi cancelado.");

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

    public static StatusPedido getNameFromCode(int code) throws EnumNotFoundException {
        for (StatusPedido statusPedido : StatusPedido.values()) {
            if (statusPedido.getCodigo() == code) {
                return statusPedido;
            }
        }

        throw new EnumNotFoundException("Status do pedido não encontrado!");
    }

}
