package br.com.ecocoleta;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class ServidorEcoColeta {

    private static final Map<Integer, PontoDeColeta> pontosDeColeta = new ConcurrentHashMap<>();
    private static final AtomicInteger idContador = new AtomicInteger(0);

    public static void main(String[] args) throws IOException {
        int port = 12345;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("✅ Servidor EcoColeta iniciado na porta " + port);

            // ATUALIZADO: Dados iniciais agora incluem horário
            cadastrarPontoInicial("Ponto Verde Centro", "Rua Principal, 100", "Seg-Sex 08:00-18:00", Set.of("Plástico", "Vidro"));
            cadastrarPontoInicial("Recicla Sul", "Avenida das Nações, 550", "Seg-Sab 09:00-17:00", Set.of("Papel", "Metal", "Orgânico"));
            cadastrarPontoInicial("Eco Ponto Norte", "Travessa dos Pinheiros, 30", "24 horas", Set.of("Baterias", "Eletrônicos"));

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Cliente conectado: " + clientSocket.getInetAddress().getHostAddress());
                new ClientHandler(clientSocket).start();
            }
        }
    }
    
    private static void cadastrarPontoInicial(String nome, String endereco, String horario, Set<String> tipos) {
        int id = idContador.incrementAndGet();
        PontoDeColeta ponto = new PontoDeColeta(id, nome, endereco, horario, tipos); // ATUALIZADO
        pontosDeColeta.put(id, ponto);
    }

    private static class ClientHandler extends Thread {
        private final Socket clientSocket;

        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }

        public void run() {
            try (
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))
            ) {
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    System.out.println("Comando recebido: " + inputLine);
                    String[] comando = inputLine.split(";", -1);
                    String acao = comando[0].toUpperCase();
                    String resposta = "";

                    switch (acao) {
                        case "LISTAR":
                            // ... (sem alterações aqui)
                            if (pontosDeColeta.isEmpty()) {
                                resposta = "Nenhum ponto de coleta cadastrado.";
                            } else {
                                resposta = pontosDeColeta.values().stream()
                                    .map(PontoDeColeta::toString)
                                    .collect(Collectors.joining("\n"));
                            }
                            break;
                        case "CADASTRAR":
                            // ATUALIZADO: Formato: CADASTRAR;Nome;Endereco;Horario;Tipo1,Tipo2
                            String nome = comando[1];
                            String endereco = comando[2];
                            String horario = comando[3]; // NOVO
                            Set<String> tipos = new HashSet<>(Arrays.asList(comando[4].split(",")));
                            int newId = idContador.incrementAndGet();
                            PontoDeColeta novoPonto = new PontoDeColeta(newId, nome, endereco, horario, tipos); // ATUALIZADO
                            pontosDeColeta.put(newId, novoPonto);
                            resposta = "SUCESSO: Ponto de coleta cadastrado com ID " + newId;
                            break;
                        case "ATUALIZAR":
                            // ATUALIZADO: Formato: ATUALIZAR;ID;NovoNome;NovoEndereco;NovoHorario;Tipo1,Tipo2
                            int idAtualizar = Integer.parseInt(comando[1]);
                            if (pontosDeColeta.containsKey(idAtualizar)) {
                                PontoDeColeta ponto = pontosDeColeta.get(idAtualizar);
                                ponto.setNome(comando[2]);
                                ponto.setEndereco(comando[3]);
                                ponto.setHorarioFuncionamento(comando[4]); // NOVO
                                ponto.setTiposResiduos(new HashSet<>(Arrays.asList(comando[5].split(","))));
                                resposta = "SUCESSO: Ponto de coleta atualizado.";
                            } else {
                                resposta = "ERRO: ID não encontrado.";
                            }
                            break;
                        // ... (outros cases sem alterações)
                        case "REMOVER":
                            int idRemover = Integer.parseInt(comando[1]);
                            if (pontosDeColeta.remove(idRemover) != null) {
                                resposta = "SUCESSO: Ponto de coleta removido.";
                            } else {
                                resposta = "ERRO: ID não encontrado.";
                            }
                            break;
                        case "BUSCAR_ID":
                            int idBuscar = Integer.parseInt(comando[1]);
                            PontoDeColeta pontoEncontrado = pontosDeColeta.get(idBuscar);
                            resposta = pontoEncontrado != null ? pontoEncontrado.toString() : "ERRO: ID não encontrado.";
                            break;
                        case "TIPOS_RESIDUOS":
                             Set<String> todosTipos = pontosDeColeta.values().stream()
                                .flatMap(p -> p.getTiposResiduos().stream())
                                .collect(Collectors.toSet());
                            if(todosTipos.isEmpty()){
                                resposta = "Nenhum tipo de resíduo cadastrado nos pontos de coleta.";
                            } else {
                                resposta = String.join(", ", todosTipos);
                            }
                            break;
                        default:
                            resposta = "ERRO: Comando desconhecido.";
                            break;
                    }
                    out.println(resposta);
                    out.println("!END!");
                }
            } catch (IOException e) {
                System.out.println("Erro no handler do cliente: " + e.getMessage());
            } finally {
                try {
                    clientSocket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("Cliente desconectado: " + clientSocket.getInetAddress().getHostAddress());
            }
        }
    }
}