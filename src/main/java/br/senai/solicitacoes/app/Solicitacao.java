package br.senai.solicitacoes.app;

import br.senai.solicitacoes.model.Status;
import java.util.ArrayList;
import java.util.List;

public abstract class Solicitacao {

    private int id;
    private String titulo;
    private String solicitante;
    private Status status;
    private List<String> historico;

    public Solicitacao(int id, String titulo, String solicitante) {
        if (titulo == null || titulo.isBlank() || solicitante == null || solicitante.isBlank()) {
            throw new IllegalArgumentException("Titulo e solicitante sao obrigatorios.");
        }
        this.id = id;
        this.titulo = titulo.trim();
        this.solicitante = solicitante.trim();
        this.status = Status.ABERTA;
        this.historico = new ArrayList<>();
        this.historico.add("Aberto por " + this.solicitante);
    }

    public abstract int getPrazoHoras();

    public void alterarStatus(Status novoStatus, String observacao) {
        if (status == Status.CONCLUIDA || status == Status.CANCELADA) {
            throw new IllegalStateException("Chamado finalizado nao pode ser alterado.");
        }
        status = novoStatus;

        String registro = "Status alterado para " + novoStatus;
        if (observacao != null && !observacao.isBlank()) {
            registro += " - " + observacao.trim();
        }
        historico.add(registro);
    }

    public int getId() {
        return id;
    }

    public Status getStatus() {
        return status;
    }

    public List<String> getHistorico() {
        return historico;
    }

    @Override
    public String toString() {
        return "#" + id + " | " + titulo + " | Solicitante: " + solicitante
                + " | Status: " + status + " | Prazo: " + getPrazoHoras() + "h";
    }
}