package com.example.historico_entregas;

public class HistoricoEntregaController {
    public void checkInfo(HistoricoEntregas historicoEntregas) {
        if (historicoEntregas.getEntrega_id() < 0) {
            throw new 
        }
    }

    public void registerHistorico(HistoricoEntregas historicoEntregas) {
        checkInfo(historicoEntregas);


    }
}
