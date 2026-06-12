package com.example.cliente;

import java.util.List;

public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAO();

    public void create(Cliente cliente) {
        clienteDAO.create(cliente);
    }

    public void deleteClient(int id) {
        clienteDAO.deleteClient(id);
    }

    public List<Cliente> findAll() {
        return clienteDAO.findAll();
    }

}
