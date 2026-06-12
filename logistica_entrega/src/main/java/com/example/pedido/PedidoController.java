package com.example.pedido;

import java.util.List;

import com.example.exceptions.InvalidInfoException;

public class PedidoController {
    private final PedidoService pedidoService = new PedidoService();

    public void checkInfo(Pedido pedido) {
        int idCliente = pedido.getCliente_id();
        double volume = pedido.getVolume_m3();
        double peso = pedido.getPeso_kg();

        if (idCliente <= 0) {
            throw new InvalidInfoException("ID do Cliente inválido!");
        }

        if (volume <= 0) {
            throw new InvalidInfoException("Volume do Pedido inválido!");
        }
        
        if (peso <= 0) {
            throw new InvalidInfoException("Peso do Pedido inválido!");
        }
    }

    public void create(Pedido pedido) {
        checkInfo(pedido);

        pedidoService.create(pedido);
    }

    public List<PedidoListDTO> clientsWithHighestVolume() {
        return pedidoService.clientsWithHighestVolume();
    }

    public List<Pedido> pedidosPendingByState() {
        return pedidoService.pedidosPendingByState();
    }

    public List<PedidoListDTO> findPedidoByCpfCnpj(String cpf_cnpj) {
        return pedidoService.findPedidoByCpfCnpj(cpf_cnpj);
    }

    public void cancelPedido(int id) {
        if (id <= 0) {
            throw new InvalidInfoException("ID do PEDIDO inválido!");
        }

        pedidoService.cancelPedido(id);
    }

    public List<Pedido> findAllPedidos() {
        return pedidoService.findAllPedidos();
    }
}
