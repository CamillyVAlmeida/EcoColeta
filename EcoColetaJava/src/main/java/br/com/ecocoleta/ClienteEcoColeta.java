package br.com.ecocoleta;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClienteEcoColeta {

    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 12345;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== MENU PRINCIPAL - ECOCOLETA ===");
                System.out.println("1. Acessar como Administrador");
                System.out.println("2. Acessar como Cidadão");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");
                String opcao = scanner.nextLine();

                if ("1".equals(opcao)) {
                    menuAdministrador(scanner);
                } else if ("2".equals(opcao)) {
                    menuCidadao(scanner);
                } else if ("0".equals(opcao)) {
                    System.out.println("Saindo do sistema. Até logo!");
                    break;
                } else {
                    System.out.println("Opção inválida. Tente novamente.");
                }
            }
        }
    }
    
    // ... (menuCidadao sem alterações)
    private static void menuCidadao(Scanner scanner) {
        while (true) {
            System.out.println("\n=== MENU CIDADÃO ===");
            System.out.println("1. Listar todos os pontos de coleta");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Ver tipos de resíduos disponíveis");
            System.out.println("4. Voltar ao menu principal");
            System.out.print("________________________________\nEscolha uma opção: ");

            String opcao = scanner.nextLine();

            if ("4".equals(opcao)) {
                break;
            }

            String comando = null;
            switch (opcao) {
                case "1":
                    comando = "LISTAR";
                    break;
                case "2":
                    System.out.print("Digite o ID do ponto a ser buscado: ");
                    String idBusca = scanner.nextLine();
                    comando = "BUSCAR_ID;" + idBusca;
                    break;
                case "3":
                    comando = "TIPOS_RESIDUOS";
                    break;
                default:
                    System.out.println("Opção inválida.");
                    continue; 
            }

            if (comando != null) {
                enviarComandoEImprimirResposta(comando);
            }
        }
    }


    private static void menuAdministrador(Scanner scanner) {
        while (true) {
            System.out.println("\n=== MENU ADMINISTRADOR ===");
            System.out.println("1. Listar todos os pontos de coleta");
            System.out.println("2. Cadastrar novo ponto");
            System.out.println("3. Atualizar ponto existente");
            System.out.println("4. Remover ponto");
            System.out.println("5. Buscar por ID");
            System.out.println("6. Ver tipos de resíduos disponíveis");
            System.out.println("7. Voltar ao menu principal");
            System.out.print("________________________________\nEscolha uma opção: ");
            String opcao = scanner.nextLine();

            if ("7".equals(opcao)) {
                break;
            }

            String comando = null;
            switch (opcao) {
                case "1":
                    comando = "LISTAR";
                    break;
                case "2":
                    System.out.print("Digite o nome do ponto: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite o endereço: ");
                    String endereco = scanner.nextLine();
                    System.out.print("Digite o horário de funcionamento (ex: Seg-Sex 08:00-18:00): "); // NOVO
                    String horario = scanner.nextLine();
                    System.out.print("Digite os tipos de resíduos (separados por vírgula): ");
                    String tipos = scanner.nextLine();
                    // ATUALIZADO: comando com o novo campo
                    comando = String.format("CADASTRAR;%s;%s;%s;%s", nome, endereco, horario, tipos);
                    break;
                case "3":
                    System.out.print("Digite o ID do ponto a ser atualizado: ");
                    String idUpdate = scanner.nextLine();
                    System.out.print("Digite o NOVO nome do ponto: ");
                    String novoNome = scanner.nextLine();
                    System.out.print("Digite o NOVO endereço: ");
                    String novoEndereco = scanner.nextLine();
                    System.out.print("Digite o NOVO horário de funcionamento: "); // NOVO
                    String novoHorario = scanner.nextLine();
                    System.out.print("Digite os NOVOS tipos de resíduos (separados por vírgula): ");
                    String novosTipos = scanner.nextLine();
                    // ATUALIZADO: comando com o novo campo
                    comando = String.format("ATUALIZAR;%s;%s;%s;%s;%s", idUpdate, novoNome, novoEndereco, novoHorario, novosTipos);
                    break;
                // ... (outros cases sem alterações)
                case "4":
                    System.out.print("Digite o ID do ponto a ser removido: ");
                    String idRemove = scanner.nextLine();
                    comando = "REMOVER;" + idRemove;
                    break;
                case "5":
                    System.out.print("Digite o ID do ponto a ser buscado: ");
                    String idBusca = scanner.nextLine();
                    comando = "BUSCAR_ID;" + idBusca;
                    break;
                case "6":
                    comando = "TIPOS_RESIDUOS";
                    break;
                default:
                    System.out.println("Opção inválida.");
                    continue;
            }

            if (comando != null) {
                enviarComandoEImprimirResposta(comando);
            }
        }
    }

    private static void enviarComandoEImprimirResposta(String comando) {
        try (
            Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
        ) {
            out.println(comando);

            System.out.println("\n--- Resposta do Servidor ---");
            String serverResponse;
            while ((serverResponse = in.readLine()) != null) {
                if (serverResponse.equals("!END!")) {
                    break;
                }
                System.out.println(serverResponse);
            }
            System.out.println("----------------------------");

        } catch (UnknownHostException e) {
            System.err.println("Host desconhecido: " + SERVER_ADDRESS);
        } catch (IOException e) {
            System.err.println("Não foi possível conectar ao servidor: " + e.getMessage());
        }
    }
}