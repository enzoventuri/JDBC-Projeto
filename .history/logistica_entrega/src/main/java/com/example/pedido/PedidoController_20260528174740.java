package com.example.pedido;

public class PedidoController {
    public void checkInfo(Pedido pedido) {
        int idCliente = pedido.getCliente_id();
        LocalDateTime dataPedido = pedido.getData_pedido();
        
    }
}
