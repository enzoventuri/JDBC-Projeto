package com.example.view;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.example.cliente.Cliente;
import com.example.cliente.ClienteController;
import com.example.entrega.Entrega;
import com.example.entrega.EntregaController;
import com.example.entrega.EntregaListDTO;
import com.example.enums.StatusEntrega;
import com.example.enums.StatusPedido;
import com.example.historico_entregas.HistoricoEntregaController;
import com.example.historico_entregas.HistoricoEntregas;
import com.example.motorista.Motorista;
import com.example.motorista.MotoristaController;
import com.example.pedido.Pedido;
import com.example.pedido.PedidoController;
import com.example.pedido.PedidoListDTO;
import com.example.util.Util;

public class InicioView {
    private static final ClienteController clienteController = new ClienteController();
    private static final MotoristaController motoristaController = new MotoristaController();
    private static final PedidoController pedidoController = new PedidoController();
    private static final EntregaController entregaController = new EntregaController();
    private static final HistoricoEntregaController historicoEntregaController = new HistoricoEntregaController();

    public void inicio() {
        boolean continuar = true;
    
        while (continuar) {
            System.out.println("\n\n1 - Cadastrar Cliente");
            System.out.println("2 - Cadastrar Motorista");
            System.out.println("3 - Criar Pedido");
            System.out.println("4 - Atribuir Pedido a Motorista (Gerar Entrega)");
            System.out.println("5 - Registrar Evento de Entrega (Histórico)");
            System.out.println("6 - Atualizar Status da Entrega");
            System.out.println("7 - Listar Todas as Entregas com Cliente e Motorista");
            System.out.println("8 - Relatório: Total de Entregas por Motorista");
            System.out.println("9 - Relatório: Clientes com Maior Volume Entregue");
            System.out.println("10 - Relatório: Pedidos Pendentes por Estado");
            System.out.println("11 - Relatório: Entregas Atrasadas por Cidade");
            System.out.println("12 - Buscar Pedido por CPF/CNPJ do Cliente");
            System.out.println("13 - Cancelar Pedido");
            System.out.println("14 - Excluir Entrega");
            System.out.println("15 - Excluir Cliente");
            System.out.println("16 - Excluir Motorista");
            System.out.println("0 - Sair");
            int opcao = Util.lInt("Selecione uma das opções acima: ");

            Util.cls();

            switch (opcao) {
                case 1:
                    registerCliente();
                    break;
                case 2:
                    registerMotorista();
                    break;
                case 3:
                    registerPedido();
                    break;
                case 4:
                    assignPedidoToMotorista();
                    break;
                case 5:
                    registerEventHistory();
                    break;
                case 6:
                    updateStatusEntrega();
                    break;
                case 7:
                    findAllEntregas();
                    break;
                case 8:
                    amountDeliveriesByMotoristas();
                    break;
                case 9:
                    clientsWithHighestVolume();
                    break;
                case 10:
                    pedidosPendingByState();
                    break;
                case 11:
                    entregasAtrasadasCidade();
                    break;
                case 12:
                    findPedidoByCpfCnpj();
                    break;
                case 13:
                    cancelPedido();
                    break;
                case 14:
                    deleteEntrega();
                    break;
                case 15:
                    deleteCliente();
                    break;
                case 16:
                    deleteMotorista();
                    break;
                case 0:
                    Util.cls();
                    System.out.println("Saindo do sistema...");
                    continuar = false;
                    break;
                default:
                    Util.cls();
                    System.out.println("Opção inválida! Tente novamente:");
            }
        }
    }

    public void findAllMotoristas() {
        List<Motorista> motoristas = motoristaController.findAllMotoristas();

        if (motoristas.isEmpty()) {
            System.out.println("Não possui motoristas!");
            return;
        }
        
        System.out.println("MOTORISTAS:");

        for (Motorista motorista : motoristas) {
            System.out.printf("%nID: %d, Nome: %s, CNH: %s, Veículo: %s, Cidade Base: %s", 
            motorista.getId(), motorista.getNome(), motorista.getCnh(), motorista.getVeiculo(), motorista.getCidade_base());
        }
    }

    public void findAllPedidos() {
        List<Pedido> pedidos = pedidoController.findAllPedidos();

        if (pedidos.isEmpty()) {
            System.out.println("Não possui pedidos!");
            return;
        }
        
        System.out.println("PEDIDOS:");

        for (Pedido pedido : pedidos) {
            System.out.printf("%nID: %d, ID Cliente: %d, Data Pedido: %s, Volume: %.2f, Peso: %.2f, Status: %s", 
                pedido.getId(), pedido.getCliente_id(), pedido.getData_pedido(), pedido.getVolume_m3(), 
                pedido.getPeso_kg(), pedido.getStatusPedido());
        }
    }

    public void findAllClientes() {
        List<Cliente> clientes = clienteController.findAll();

        if (clientes.isEmpty()) {
            System.out.println("Não possui clientes!");
            return;
        }
        
        System.out.println("CLIENTES:");

        for (Cliente cliente : clientes) {
            System.out.printf("%nID: %d, Nome: %s, CPF/CNPJ: %s, Endereço: %s, Cidade: %s, Estado: %s", 
                cliente.getId(), cliente.getNome(), cliente.getCpf_cnpj(), 
                cliente.getEndereco(), cliente.getCidade(), cliente.getEstado()
            );
        }
    }

    public void deleteMotorista() {
        findAllMotoristas();
        int idMotorista = Util.lInt("Digite o ID da Entrega que deseja deletar: ");

        motoristaController.deleteMotorista(idMotorista);
        System.out.println("Motorista deletado com sucesso!");
    }

    public void deleteCliente() {
        findAllClientes();
        int idCliente = Util.lInt("Digite o ID da Entrega que deseja deletar: ");

        clienteController.deleteClient(idCliente);
        System.out.println("Cliente deletado com sucesso!");
    }

    public void deleteEntrega() {
        findAllEntregas();
        int idEntrega = Util.lInt("Digite o ID da Entrega que deseja deletar: ");

        entregaController.deleteEntrega(idEntrega);
        System.out.println("Entrega deletada com sucesso!");
    }

    public void cancelPedido() {
        findAllPedidos();
        int idPedido = Util.lInt("\n\nDigite o ID do Pedido que deseja cancelar: ");

        pedidoController.cancelPedido(idPedido);
        System.out.println("Pedido Cancelado com sucesso!");
    }

    public void findPedidoByCpfCnpj() {
        String cpf_cnpj = Util.lString("Digite o CPF/CNPJ que deseja procurar pelos pedidos: ");

        List<PedidoListDTO> pedidos = pedidoController.findPedidoByCpfCnpj(cpf_cnpj);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        for (PedidoListDTO pedidoListDTO : pedidos) {
            System.out.printf("%nID: %d, Nome Cliente: %s, Volume: %.2f, Peso: %.2f, Data Pedido: %s", pedidoListDTO.getIdPedido(), 
            pedidoListDTO.getNomeCliente(), pedidoListDTO.getVolume_m3(), pedidoListDTO.getPeso_kg(), 
            pedidoListDTO.getData_pedido().format(dateTimeFormatter));
        }
    }

    public void pedidosPendingByState() {
        List<Pedido> pedidos = pedidoController.pedidosPendingByState();

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("PEDIDOS PENDENTES:");

        for (Pedido pedido : pedidos) {
            System.out.printf("%nID: %d, ID Cliente: %d, Data Pedido: %s, Volume: %.2f m^3, Peso: %.2f Kg, Status: %s", 
                pedido.getId(), pedido.getCliente_id(), pedido.getData_pedido().format(dateTimeFormatter), pedido.getVolume_m3(),
                pedido.getPeso_kg(), pedido.getStatusPedido()
            );
        }
    }

    public void clientsWithHighestVolume() {
        List<PedidoListDTO> pedidos = pedidoController.clientsWithHighestVolume();

        System.out.println("3 CLIENTES COM MAIOR VOLUME NOS PEDIDOS");

        for (PedidoListDTO pedidoListDTO : pedidos) {
            System.out.printf("%nCliente: %s, Volume do Pedido: %.2f", 
            pedidoListDTO.getNomeCliente(), pedidoListDTO.getVolume_m3());
        }
    }

    public void amountDeliveriesByMotoristas() {
        List<EntregaListDTO> entregas = entregaController.amountDeliveriesByMotorista();

        if (entregas.isEmpty()) {
            System.out.println("Não possui Entregas entregues!");
            return;
        }

        System.out.println("RELATÓRIO: TOTAL DE ENTREGAS POR MOTORISTA");

        for (EntregaListDTO entregaListDTO : entregas) {
            System.out.printf("%nID Motorista: %d, Motorista: %s, Quantidade de Deliveries: %d", 
                entregaListDTO.getMotorista_id(), entregaListDTO.getMotoristaNome(), entregaListDTO.getCountDeliveries()
            );
        }
    }

    public void findAllEntregas() {
        List<EntregaListDTO> entregas = entregaController.findAll();

        if (entregas.isEmpty()) {
            System.out.println("Não possui Entregas!");
            return;
        }
       
        System.out.println("ENTREGAS:"); 

        for (EntregaListDTO entregaListDTO : entregas) {
            System.out.printf("%nID: %d, Status: %s, Data Saída: %s, Nome Cliente: %s, Cidade: %s, Motorista: %s, Veículo: %s", 
                entregaListDTO.getEntrega_id(), entregaListDTO.getStatusEntrega(), entregaListDTO.getData_saida(), 
                entregaListDTO.getNomeCliente(), entregaListDTO.getCidadeCliente(), entregaListDTO.getMotoristaNome(),
                entregaListDTO.getMotoristaVeiculo()
            );
        }
    }

    public void updateStatusEntrega() {
        findAllEntregas();
        int idEntrega = Util.lInt("Digite o ID da Entrega que deseja modificar o Status: ");

        entregaController.findById(idEntrega);

        for (StatusEntrega statusEntrega : StatusEntrega.values()) {
            System.out.printf("%nID: %d = %s", statusEntrega.getCodigo(), StatusEntrega.getNameFromCode(statusEntrega.getCodigo()));
        }

        int statusEntrega = Util.lInt("\n\nDigite o novo Status da Entrega: ");

        entregaController.alterStatus(statusEntrega, idEntrega);
    }

    public void registerEventHistory() {
        findAllEntregas();

        int idEntrega = Util.lInt("\n\nDigite o ID da Entrega que deseja adicionar um histórico: ");
        LocalDateTime dataEvento = Util.lLocalDT("Digite a Data do Ocorrido do Evento (Formato: dd/MM/yyyy HH:mm:ss): ");
        String descricao = Util.lString("Digite uma descrição ao Evento: ");

        HistoricoEntregas historicoEntregas = new HistoricoEntregas(idEntrega, dataEvento, descricao);
        historicoEntregaController.registerHistorico(historicoEntregas);

        System.out.println("Evento registrado com sucesso!");
    }

    public void assignPedidoToMotorista() {
        findAllPedidos();
        int idPedido = Util.lInt("\n\nDigite o ID do Pedido que deseja atribuir ao Motorista: ");

        Util.cls();

        findAllMotoristas();
        int idMotorista = Util.lInt("\n\nDigite o ID do Motorista que deseja atribuir ao pedido: ");

        LocalDateTime data_entrega = Util.lLocalDT("Digite a data da entrega (dd/MM/yyyy HH:mm:ss): ");

        Entrega entrega = new Entrega(idPedido, idMotorista, LocalDateTime.now(), data_entrega, StatusEntrega.EM_ROTA);

        boolean hasMotorista = entregaController.assignMotorista(entrega);

        if (hasMotorista) {
            System.out.println("Entrega escolhida já possui motorista!");
            return;
        }

        System.out.println("Entrega gerada com sucesso!");
    }

    public void registerPedido() {
        findAllClientes();
        int idCliente = Util.lInt("Digite o ID do Cliente que você deseja cadastrar o Pedido: ");
        double volume = Util.lDouble("Digite o volume do Pedido (m^3): ");
        double peso = Util.lDouble("Digite o peso do Pedido em KG: ");

        Pedido pedido = new Pedido(idCliente, LocalDateTime.now(), volume, peso, StatusPedido.PENDENTE);
        pedidoController.create(pedido);

        System.out.println("Pedido criado com sucesso!");
    }

    public void registerMotorista() {
        String nome = Util.lString("Digite o seu nome: ");
        String cnh = Util.lString("Digite o CNH: ");
        String veiculo = Util.lString("Digite o veículo: ");
        String cidade_base = Util.lString("Digite a cidade base: ");

        Motorista motorista = new Motorista(nome, cnh, veiculo, cidade_base);

        motoristaController.create(motorista);
        System.out.println("Motorista cadastrado com sucesso!");
    }

    public void registerCliente() {
        String nome = Util.lString("Digite o seu nome: ");
        String cpf_cnpj = Util.lString("Digite o seu CPF/CNPJ: ");
        String endereco = Util.lString("Digite o seu endereço de casa: ");
        String cidade = Util.lString("Digite a cidade da sua moradia: ");
        String estado = Util.lString("Digite o Estado: ");

        Cliente cliente = new Cliente(nome, cpf_cnpj, endereco, cidade, estado);
        
        clienteController.create(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    public void entregasAtrasadasCidade() {
        List<EntregaListDTO> entregasAtrasadas = entregaController.entregasAtrasadasCidade();

        System.out.println("ENTREGAS ATRASADAS POR CIDADE:");

        if (entregasAtrasadas.isEmpty()) {
            System.out.println("Não possui entregas atrasadas!");
            return;
        }

        for (EntregaListDTO entregaListDTO : entregasAtrasadas) {
            System.out.printf("%nID: %d, Cidade: %s, Status: %s", entregaListDTO.getEntrega_id(), 
            entregaListDTO.getCidadeCliente(), entregaListDTO.getStatusEntrega());
        }
    }
}
