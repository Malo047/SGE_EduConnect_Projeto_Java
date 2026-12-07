package model;
import java.util.ArrayList;
import java.util.List;
public class Aluno extends Usuario {
    private String matricula;
    private Curso curso;
    private final List<Avaliacao> avaliacoes = new ArrayList<>();
    public Aluno(String nome, String matricula, Curso curso, String login, String senha) {
        super(nome, login, senha);
        if (matricula == null || matricula.isBlank() || curso == null)
            throw new IllegalArgumentException("Matrícula e curso são obrigatórios.");
        this.matricula = matricula; this.curso = curso;
    }
    public String getMatricula() { return matricula; }
    public Curso getCurso() { return curso; }
    public List<Avaliacao> getAvaliacoes() { return List.copyOf(avaliacoes); }
    public void adicionarAvaliacao(Avaliacao a) { if (a != null) avaliacoes.add(a); }
    public String gerarRelatorio() {
        return "Aluno: " + nome + " | Matrícula: " + matricula + " | Curso: " + curso.getNome()
            + " | Avaliações: " + avaliacoes.size();
    }
    @Override public String toString() { return nome + " (" + matricula + ")"; }
}