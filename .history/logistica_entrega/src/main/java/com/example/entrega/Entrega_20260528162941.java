package com.example.entrega;

import java.time.LocalDateTime;

import com.example.enums.StatusEntrega;
import com.example.motorista.Motorista;
import com.example.pedido.Pedido;

public class Entrega {
    private int id;
    private Pedido pedido;
    private Motorista motorista;
    private LocalDateTime data_saida;
    private LocalDateTime data_entrega;
    private StatusEntrega statusEntrega;
    
    public Entrega(int id, Pedido pedido, int motorista_id, LocalDateTime data_saida, LocalDateTime data_entrega,
            StatusEntrega statusEntrega) {
        this.id = id;
        this.pedido = pedido;
        this.motorista_id = motorista_id;
        this.data_saida = LocalDateTime.now();
        this.data_entrega = data_entrega;
        this.statusEntrega = statusEntrega;
    }

    public Entrega(Pedido pedido, int motorista_id, LocalDateTime data_saida, LocalDateTime data_entrega,
            StatusEntrega statusEntrega) {
        this.pedido = pedido;
        this.motorista_id = motorista_id;
        this.data_saida = data_saida;
        this.data_entrega = data_entrega;
        this.statusEntrega = statusEntrega;
    }

    public Entrega() { }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public int getMotorista_id() {
        return motorista_id;
    }

    public void setMotorista_id(int motorista_id) {
        this.motorista_id = motorista_id;
    }

    public LocalDateTime getData_saida() {
        return data_saida;
    }

    public void setData_saida(LocalDateTime data_saida) {
        this.data_saida = data_saida;
    }

    public LocalDateTime getData_entrega() {
        return data_entrega;
    }

    public void setData_entrega(LocalDateTime data_entrega) {
        this.data_entrega = data_entrega;
    }

    public StatusEntrega getStatusEntrega() {
        return statusEntrega;
    }

    public void setStatusEntrega(StatusEntrega statusEntrega) {
        this.statusEntrega = statusEntrega;
    }
    
}
