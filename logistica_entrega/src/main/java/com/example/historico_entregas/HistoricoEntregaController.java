package com.example.historico_entregas;

import java.time.LocalDateTime;

import com.example.exceptions.InvalidInfoException;

public class HistoricoEntregaController {
    private final HistoricoEntregaService historicoEntregaService = new HistoricoEntregaService();

    public void checkInfo(HistoricoEntregas historicoEntregas) {
        if (historicoEntregas.getEntrega_id() < 0) {
            throw new InvalidInfoException("ID da Entrega inválido!");
        }

        LocalDateTime today = LocalDateTime.now();

        if (historicoEntregas.getData_evento() == null || historicoEntregas.getData_evento().isAfter(today)) {
            throw new InvalidInfoException("Data do Evento inválido!");
        }

        if (historicoEntregas.getDescricao() == null || historicoEntregas.getDescricao().length() < 20) {
            throw new InvalidInfoException("Descrição Inválida!");
        }
    }

    public void registerHistorico(HistoricoEntregas historicoEntregas) {
        checkInfo(historicoEntregas);

        historicoEntregaService.registerHistorico(historicoEntregas);
    }
}
