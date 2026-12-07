package model;
public class Curso {
    protected String nome, codigo;
    protected int cargaHoraria;
    public Curso(String nome, String codigo, int cargaHoraria) {
        if (nome == null || nome.isBlank() || codigo == null || codigo.isBlank() || cargaHoraria <= 0)
            throw new IllegalArgumentException("Dados do curso inválidos.");
        this.nome = nome; this.codigo = codigo; this.cargaHoraria = cargaHoraria;
    }
    public String getNome() { return nome; }
    public String getCodigo() { return codigo; }
    public String detalharCurso() {
        return "Curso: " + nome + " | Código: " + codigo + " | Carga horária: " + cargaHoraria + "h";
    }
    public String gerarRelatorio() { return detalharCurso(); }
    @Override public String toString() { return nome + " (" + codigo + ")"; }
}