package br.senai.solicitacoes.app;
import java.util.ArrayList;
import java.util.List;
public abstract class Solicitacao {

    public enum Status {
        ABERTA, EM_ATENDIMENTO, PAUSADA, CONCLUIDA, CANCELADA
    }

    private final int id;
    private final String titulo;
    private final String solicitante;
    private Status status;
    private final List<String> historico;

public Solicitacao(int id, String titulo, String solicitante) {
        if (titulo == null || titulo.isBlank() || solicitante == null || solicitante.isBlank()) {
            throw new IllegalArgumentException("Titulo e solicitante sao obrigatorios.");
        }
        this.id = id;
        this.titulo = titulo.trim();
        this.solicitante = solicitante.trim();
        this.status = Status.ABERTA;
        this.historico = new ArrayList<>();
        this.historico.add("Solicitacao aberta por " + this.solicitante);
    }

    public abstract int getPrazoHoras();

    public void alterarStatus(Status novoStatus, String observacao) {
        if (this.status == Status.CONCLUIDA) {
            throw new IllegalStateException("Solicitacao concluida nao pode ser alterada.");
        }
        this.status = novoStatus;
        this.historico.add("Status alterado para " + novoStatus + " (" + observacao + ")");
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