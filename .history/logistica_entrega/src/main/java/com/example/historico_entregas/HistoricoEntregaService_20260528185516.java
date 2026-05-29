package com.example.historico_entregas;

public class HistoricoEntregaService {
    private final HistoricoEntregaDAO historicoEntregaDAO = new HistoricoEntregaDAO();

    public void registerHistorico(HistoricoEntregas historicoEntregas) {
        historicoEntregaDAO.registerEvent(historicoEntregas);
    }
}
