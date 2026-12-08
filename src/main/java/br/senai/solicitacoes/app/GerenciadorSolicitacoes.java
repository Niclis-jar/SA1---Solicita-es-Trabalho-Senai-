package br.senai.solicitacoes.app;

import br.senai.solicitacoes.model.Status;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorSolicitacoes {

    private List<Solicitacao> solicitacoes = new ArrayList<>();
    private int proximoId = 1;

    public Solicitacao registrarNovaTI(String titulo, String solicitante, String equipamento) {
        Solicitacao nova = new SolicitacaoTI(proximoId++, titulo, solicitante, equipamento);
        solicitacoes.add(nova);
        return nova;
    }

    public Solicitacao buscarPorId(int id) {
        for (Solicitacao s : solicitacoes) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void atualizarStatus(int id, Status novoStatus, String observacao) {
        Solicitacao s = buscarPorId(id);
        if (s == null) {
            throw new IllegalArgumentException("Chamado #" + id + " nao encontrado.");
        }
        s.alterarStatus(novoStatus, observacao);
    }

    public List<Solicitacao> listarTodas() {
        return solicitacoes;
    }
}