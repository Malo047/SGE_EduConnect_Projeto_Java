package model;
import java.util.ArrayList;
import java.util.List;
public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private final List<Aluno> listaAlunos = new ArrayList<>();
    public Turma(String codigo, Professor professor, Curso curso) {
        if (codigo == null || codigo.isBlank() || professor == null || curso == null)
            throw new IllegalArgumentException("Código, professor e curso são obrigatórios.");
        this.codigo = codigo; this.professor = professor; this.curso = curso;
    }
    public String getCodigo() { return codigo; }
    public Curso getCurso() { return curso; }
    public List<Aluno> getListaAlunos() { return List.copyOf(listaAlunos); }
    public void adicionarAluno(Aluno aluno) {
        if (aluno == null) throw new IllegalArgumentException("Aluno inválido.");
        if (!aluno.getCurso().getCodigo().equals(curso.getCodigo()))
            throw new IllegalArgumentException("O aluno não pertence ao curso desta turma.");
        if (listaAlunos.stream().anyMatch(a -> a.getMatricula().equals(aluno.getMatricula())))
            throw new IllegalArgumentException("Aluno já matriculado nesta turma.");
        listaAlunos.add(aluno);
    }
    public void removerAluno(String matricula) {
        boolean removido = listaAlunos.removeIf(a -> a.getMatricula().equals(matricula));
        if (!removido) throw new IllegalArgumentException("Matrícula não encontrada na turma.");
    }
    public String resumo() {
        return "Turma: " + codigo + " | Professor: " + professor.getNome()
            + " | Curso: " + curso.getNome() + " | Alunos: " + listaAlunos.size();
    }
    @Override public String toString() { return codigo + " - " + curso.getNome(); }
}