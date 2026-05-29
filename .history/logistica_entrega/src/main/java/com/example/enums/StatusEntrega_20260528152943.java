package com.example.enums;

import com.example.enums.exceptions.EnumNotFoundException;

public enum StatusEntrega {
    EM_ROTA(1, "Entrega está em caminho"),
    ENTREGUE(2, "Entregue!!!"),
    ATRASADA(3, "Entrega está atrasado.");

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

    public StatusPedido getNameFromCode(int code) {
        for (StatusEntrega statusPedido : StatusEntrega.values()) {
            if (statusPedido.getCodigo() == code) {
                return statusPedido;
            }
        }

        throw new EnumNotFoundException("Status do pedido não encontrado!")
    }
}
