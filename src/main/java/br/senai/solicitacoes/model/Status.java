package br.senai.solicitacoes.model;

public enum Status {
    ABERTA("Aberta"),
    EM_ATENDIMENTO("Em atendimento"),
    PAUSADA("Pausada"),
    CONCLUIDA("Concluida"),
    CANCELADA("Cancelada");

    private String descricao;

    Status(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}