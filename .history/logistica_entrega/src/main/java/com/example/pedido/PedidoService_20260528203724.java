package com.example.pedido;

public class PedidoService {
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    public void create(Pedido pedido) {
        pedidoDAO.create(pedido);
    }

    public void clientsWithHighestVolume() {
        return pedidoDAO.clientsWithHighestVolume();
    }
}
