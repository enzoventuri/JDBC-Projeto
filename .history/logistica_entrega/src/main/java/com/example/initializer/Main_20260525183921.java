package com.example.initializer;

import com.example.cliente.Cliente;
import com.example.cliente.ClienteController;
import com.example.util.Util;
import com.example.view.InicioView;

public class Main {
    public static void main(String[] args) {
        ClienteController clienteController = new ClienteController();

        InicioView inicioView = new InicioView(clienteController);

        inicioView.inicio();

    }
}