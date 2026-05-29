package com.example.view;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.example.cliente.Cliente;
import com.example.cliente.ClienteController;
import com.example.entrega.Entrega;
import com.example.entrega.EntregaController;
import com.example.entrega.EntregaDAO;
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
                case 0:
                    Util.cls();
                    System.out.println("Saindo do sistema...");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente:");
                    Util.cls();
            }
        }
    }

    public void pedidosPendingByState() {
        List<Pedido> pedidos = pedidoController.pedidosPendingByState();

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("PEDIDOS PENDENTES:");

        for (Pedido pedido : pedidos) {
            System.out.printf("%nID: %d, ID Cliente: %d, Data Pedido: %s, Volume (m^3): %.2f, Peso (Kg): %.2f, Status: %s", 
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

        System.out.println("RELATÓRIO: TOTAL DE ENTREGAS POR MOTORISTA");

        for (EntregaListDTO entregaListDTO : entregas) {
            System.out.printf("%nMotorista: %s, Quantidade de Deliveries: %d", 
                entregaListDTO.getMotoristaNome(), entregaListDTO.getCountDeliveries()
            );
        }
    }

    public void findAllEntregas() {
        List<EntregaListDTO> entregas = entregaController.findAll();

        System.out.println("ENTREGAS:");

        for (EntregaListDTO entregaListDTO : entregas) {
            System.out.printf("%nID: %d, Status: %s, Data Saída: %s, Nome Cliente: %s, Cidade: %s, Motorista: %s, Veículo: %s", 
                entregaListDTO.getEntrega_id(), entregaListDTO.getStatusEntrega(), entregaListDTO.getData_saida(), 
                entregaListDTO.getNomeCliente(), entregaListDTO.getNomeCliente(), entregaListDTO.getCidadeCliente(),
                entregaListDTO.getMotoristaNome(), entregaListDTO.getMotoristaVeiculo()
            );
        }
    }

    public void updateStatusEntrega() {
        int idEntrega = Util.lInt("Digite o ID da Entrega que deseja modificar o Status: ");

        entregaController.findById(idEntrega);

        for (StatusEntrega statusEntrega : StatusEntrega.values()) {
            System.out.printf("%nID: %d = %s", statusEntrega.getCodigo(), StatusEntrega.getNameFromCode(statusEntrega.getCodigo()));
        }

        int statusEntrega = Util.lInt("\n\nDigite o novo Status da Entrega: ");

        entregaController.alterStatus(statusEntrega, idEntrega);
    }

    public void registerEventHistory() {
        int idEntrega = Util.lInt("Digite o ID da Entrega que deseja adicionar um histórico: ");
        LocalDateTime dataEvento = Util.lLocalDT("Digite a Data do Ocorrido do Evento (Formato: dd/MM/yyyy HH:mm:ss): ");
        String descricao = Util.lString("Digite uma descrição ao Evento: ");

        HistoricoEntregas historicoEntregas = new HistoricoEntregas(idEntrega, dataEvento, descricao);
        historicoEntregaController.registerHistorico(historicoEntregas);

        System.out.println("Evento registrado com sucesso!");
    }

    public void assignPedidoToMotorista() {
        int idPedido = Util.lInt("Digite o ID do Pedido que deseja atribuir ao Motorista: ");
        int idMotorista = Util.lInt("Digite o ID do Motorista que deseja atribuir ao pedido: ");

        Entrega entrega = new Entrega(idPedido, idMotorista, LocalDateTime.now(), null, StatusEntrega.EM_ROTA);

        entregaController.assignMotorista(entrega);

        System.out.println("Entrega gerada com sucesso!");
    }

    public void registerPedido() {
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
}
