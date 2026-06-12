package com.example.cliente;

import java.util.List;

import com.example.exceptions.InvalidInfoException;

public class ClienteController {
    private ClienteService clienteService = new ClienteService();

    public void checkInfo(Cliente cliente) {
        String nome = cliente.getNome();
        String cidade = cliente.getCidade();
        String estado = cliente.getEstado();
        String endereco = cliente.getEndereco();
        String cpf_cnpj = cliente.getCpf_cnpj();

        if (nome == null || nome.isBlank() || nome.length() < 3) {
            throw new InvalidInfoException("Nome inválido! (Menor do que 3 carácteres)");
        }

        if (cidade == null || cidade.isBlank()) {
            throw new InvalidInfoException("Cidade inválido!");
        }

        if (estado == null || estado.isBlank()) {
            throw new InvalidInfoException("Estado inválido!");
        }

        if (endereco == null || endereco.isBlank()) {
            throw new InvalidInfoException("Endereço inválido!");
        }

        if (cpf_cnpj == null || cpf_cnpj.isBlank() || cpf_cnpj.length() < 11) {
            throw new InvalidInfoException("CPF/CNPJ inválido! (Menor do que 11 carácteres)");
        }
    }

    public void create(Cliente cliente) {
        checkInfo(cliente);

        clienteService.create(cliente);
    }

    public void deleteClient(int id) {
        if (id <= 0) {
            throw new InvalidInfoException("ID do Cliente inválido!");
        }

        clienteService.deleteClient(id);
    }

    public List<Cliente> findAll() {
        return clienteService.findAll();
    }

}
