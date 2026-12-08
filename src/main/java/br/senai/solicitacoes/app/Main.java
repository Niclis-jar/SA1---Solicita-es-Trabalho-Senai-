package br.senai.solicitacoes.app;

import br.senai.solicitacoes.model.Status;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        GerenciadorSolicitacoes gerenciador = new GerenciadorSolicitacoes();
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        do {
            System.out.println("\n--- Sistema de Solicitacoes ---");
            System.out.println("1 - Abrir chamado");
            System.out.println("2 - Atualizar status");
            System.out.println("3 - Listar chamados");
            System.out.println("4 - Ver historico");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            try {
                opcao = Integer.parseInt(sc.nextLine().trim());

                switch (opcao) {
                    case 1:
                        System.out.print("Titulo: ");
                        String titulo = sc.nextLine();
                        System.out.print("Solicitante: ");
                        String solicitante = sc.nextLine();
                        System.out.print("Equipamento: ");
                        String equipamento = sc.nextLine();

                        Solicitacao criada = gerenciador.registrarNovaTI(titulo, solicitante, equipamento);
                        System.out.println("Chamado aberto: " + criada);
                        break;

                    case 2:
                        System.out.print("ID do chamado: ");
                        int id = Integer.parseInt(sc.nextLine().trim());

                        Status[] opcoesStatus = Status.values();
                        System.out.println("Novo status:");
                        for (int i = 0; i < opcoesStatus.length; i++) {
                            System.out.println((i + 1) + " - " + opcoesStatus[i]);
                        }
                        System.out.print("Escolha: ");
                        int escolha = Integer.parseInt(sc.nextLine().trim());

                        if (escolha < 1 || escolha > opcoesStatus.length) {
                            System.out.println("Status invalido.");
                            break;
                        }

                        Status novoStatus = opcoesStatus[escolha - 1];
                        System.out.print("Observacao: ");
                        String obs = sc.nextLine();

                        gerenciador.atualizarStatus(id, novoStatus, obs);
                        System.out.println("Status atualizado.");
                        break;

                    case 3:
                        List<Solicitacao> lista = gerenciador.listarTodas();
                        if (lista.isEmpty()) {
                            System.out.println("Nenhum chamado cadastrado.");
                        } else {
                            System.out.println("\nChamados:");
                            for (Solicitacao s : lista) {
                                System.out.println(s);
                            }
                        }
                        break;

                    case 4:
                        System.out.print("ID do chamado: ");
                        int idBusca = Integer.parseInt(sc.nextLine().trim());
                        Solicitacao chamado = gerenciador.buscarPorId(idBusca);

                        if (chamado == null) {
                            System.out.println("Chamado nao encontrado.");
                        } else {
                            System.out.println("\nHistorico do chamado #" + idBusca + ":");
                            for (String evento : chamado.getHistorico()) {
                                System.out.println("- " + evento);
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opcao invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
            } catch (RuntimeException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);

        sc.close();
    }

}