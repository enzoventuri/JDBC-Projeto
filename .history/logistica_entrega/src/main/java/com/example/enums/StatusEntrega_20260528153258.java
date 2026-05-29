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

    public static StatusEntrega getNameFromCode(int code) throws EnumNotFoundException {
        for (StatusEntrega statusEntrega : StatusEntrega.values()) {
            if (statusEntrega.getCodigo() == code) {
                return statusEntrega;
            }
        }

        throw new EnumNotFoundException("Status da entrega não encontrado!");
    }
}
