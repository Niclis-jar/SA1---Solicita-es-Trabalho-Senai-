package br.senai.solicitacoes.app;

public class SolicitacaoTI extends Solicitacao {

    private String equipamento;

    public SolicitacaoTI(int id, String titulo, String solicitante, String equipamento) {
        super(id, titulo, solicitante);
        if (equipamento == null || equipamento.isBlank()) {
            throw new IllegalArgumentException("Informe o equipamento.");
        }
        this.equipamento = equipamento.trim();
    }

    @Override
    public int getPrazoHoras() {
        return 8;
    }

    @Override
    public String toString() {
        return super.toString() + " | Equipamento: " + equipamento;
    }
}