package com.example.historico_entregas;

import com.example.exceptions.InvalidInfoException;

public class HistoricoEntregaController {
    public void checkInfo(HistoricoEntregas historicoEntregas) {
        if (historicoEntregas.getEntrega_id() < 0) {
            throw new InvalidInfoException("")
        }
    }

    public void registerHistorico(HistoricoEntregas historicoEntregas) {
        checkInfo(historicoEntregas);


    }
}
