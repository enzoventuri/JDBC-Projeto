package com.example.cliente;

public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAO();

    public void create(Cliente cliente) {
        clienteDAO.create(cliente);
    }
}
