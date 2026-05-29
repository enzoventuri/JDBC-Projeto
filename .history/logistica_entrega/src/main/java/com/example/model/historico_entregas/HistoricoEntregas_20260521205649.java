package com.example.model.historico_entregas;

import java.time.LocalDateTime;

public class HistoricoEntregas {
    private int id;
    private int entrega_id;
    private LocalDateTime data_evento;
    private String descricao;
    
    public HistoricoEntregas(int id, int entrega_id, LocalDateTime data_evento, String descricao) {
        this.id = id;
        this.entrega_id = entrega_id;
        this.data_evento = data_evento;
        this.descricao = descricao;
    }

    public HistoricoEntregas(int entrega_id, LocalDateTime data_evento, String descricao) {
        this.entrega_id = entrega_id;
        this.data_evento = data_evento;
        this.descricao = descricao;
    }

    
}
