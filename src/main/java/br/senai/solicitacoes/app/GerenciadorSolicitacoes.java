package br.senai.solicitacoes.app;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorSolicitacoes {

    private final List<Solicitacao> solicitacoes = new ArrayList<>();
    private int proximoId = 1;

    public Solicitacao registrarNovaTI(String titulo, String solicitante, String equipamento) {
        Solicitacao nova = new SolicitacaoTI(proximoId, titulo, solicitante, equipamento);
        proximoId++;
        solicitacoes.add(nova);
        return nova;
    }

    public void registrar(Solicitacao solicitacao) {
        solicitacoes.add(solicitacao);
    }

    public Solicitacao buscarPorId(int id) {
        for (Solicitacao item : solicitacoes) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public void atualizarStatus(int id, Solicitacao.Status novoStatus, String observacao) {
        Solicitacao item = buscarPorId(id);
        if (item == null) {
            throw new IllegalArgumentException("Solicitacao nao encontrada: #" + id);
        }
        item.alterarStatus(novoStatus, observacao);
    }

    public List<Solicitacao> listarTodas() {
        return solicitacoes;
    }
}