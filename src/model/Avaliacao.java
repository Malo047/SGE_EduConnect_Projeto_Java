package model;
public class Avaliacao {
    private double nota;
    private String descricao;
    public Avaliacao(String descricao, double nota) {
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("Descrição obrigatória.");
        this.descricao = descricao; atribuirNota(nota);
    }
    public void atribuirNota(double valor) {
        if (valor < 0 || valor > 10) throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
        this.nota = valor;
    }
    public double getNota() { return nota; }
    public String getDescricao() { return descricao; }
    @Override public String toString() { return descricao + ": " + nota; }
}