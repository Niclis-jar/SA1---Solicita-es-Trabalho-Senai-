package br.senai.solicitacoes.app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        GerenciadorSolicitacoes gerenciador = new GerenciadorSolicitacoes();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== SISTEMA DE SOLICITACOES INTERNAS ===");
            System.out.println("1. Abrir novo chamado");
            System.out.println("2. Atualizar status de um chamado");
            System.out.println("3. Listar todos os chamados");
            System.out.println("4. Ver historico de um chamado");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());

                switch (opcao) {
                    case 1:
                        System.out.print("Titulo do problema: ");
                        String titulo = scanner.nextLine();
                        System.out.print("Nome do solicitante: ");
                        String solicitante = scanner.nextLine();
                        System.out.print("Equipamento afetado: ");
                        String equipamento = scanner.nextLine();

                        Solicitacao criada = gerenciador.registrarNovaTI(titulo, solicitante, equipamento);
                        System.out.println("Chamado registrado com sucesso: " + criada);
                        break;

                    case 2:
                        System.out.print("Informe o ID do chamado: ");
                        int idStatus = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Novo status (1 = EM_ANDAMENTO, 2 = CONCLUIDA): ");
                        int tipoStatus = Integer.parseInt(scanner.nextLine().trim());

                        if (tipoStatus != 1 && tipoStatus != 2) {
                            System.out.println("Opcao de status invalida.");
                            break;
                        }

                        Solicitacao.Status novoStatus = (tipoStatus == 1)
                                ? Solicitacao.Status.EM_ATENDIMENTO
                                : Solicitacao.Status.CONCLUIDA;

                        System.out.print("Observacao do atendimento: ");
                        String obs = scanner.nextLine();

                        gerenciador.atualizarStatus(idStatus, novoStatus, obs);
                        System.out.println("Status atualizado com sucesso.");
                        break;

                    case 3:
                        System.out.println("\n--- CHAMADOS REGISTRADOS ---");
                        if (gerenciador.listarTodas().isEmpty()) {
                            System.out.println("Nenhum chamado cadastrado.");
                        } else {
                            for (Solicitacao item : gerenciador.listarTodas()) {
                                System.out.println(item);
                            }
                        }
                        break;

                    case 4:
                        System.out.print("Informe o ID do chamado: ");
                        int idHist = Integer.parseInt(scanner.nextLine().trim());
                        Solicitacao encontrada = gerenciador.buscarPorId(idHist);
                        if (encontrada == null) {
                            System.out.println("Chamado nao encontrado.");
                        } else {
                            System.out.println("\n--- HISTORICO DO CHAMADO #" + idHist + " ---");
                            for (String evento : encontrada.getHistorico()) {
                                System.out.println("* " + evento);
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema.");
                        break;

                    default:
                        System.out.println("Opcao invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite apenas numeros validos.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Aviso de regra de negocio: " + e.getMessage());
            }
        }

        scanner.close();
    }
}