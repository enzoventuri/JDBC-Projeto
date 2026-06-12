package com.example.pedido;

import java.util.List;

public class PedidoService {
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    public void create(Pedido pedido) {
        pedidoDAO.create(pedido);
    }

    public List<PedidoListDTO> clientsWithHighestVolume() {
        return pedidoDAO.clientsWithHighestVolume();
    }

    public List<Pedido> pedidosPendingByState() {
        return pedidoDAO.pedidosPendingByState();
    }

    public List<PedidoListDTO> findPedidoByCpfCnpj(String cpf_cnpj) {
        return pedidoDAO.findPedidoByCpfCnpj(cpf_cnpj);
    }

    public void cancelPedido(int id) {
        pedidoDAO.cancelPedido(id);
    }

    public List<Pedido> findAllPedidos() {
        return pedidoDAO.findAllPedidos();
    }
}
