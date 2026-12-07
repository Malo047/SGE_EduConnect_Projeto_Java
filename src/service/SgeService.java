package service;
import model.*;
import repository.MemoriaRepository;
public class SgeService {
    private final MemoriaRepository repo;
    public SgeService(MemoriaRepository repo) { this.repo = repo; }
    public void cadastrarCurso(Curso c) {
        if (repo.cursos.stream().anyMatch(x -> x.getCodigo().equals(c.getCodigo())))
            throw new IllegalArgumentException("Código de curso já cadastrado.");
        repo.cursos.add(c);
    }
    public void cadastrarAluno(Aluno a) {
        if (repo.alunos.stream().anyMatch(x -> x.getMatricula().equals(a.getMatricula())))
            throw new IllegalArgumentException("Matrícula já cadastrada.");
        repo.alunos.add(a);
    }
    public void cadastrarProfessor(Professor p) {
        if (repo.professores.stream().anyMatch(x -> x.getRegistro().equals(p.getRegistro())))
            throw new IllegalArgumentException("Registro já cadastrado.");
        repo.professores.add(p);
    }
    public void criarTurma(Turma t) {
        if (repo.turmas.stream().anyMatch(x -> x.getCodigo().equals(t.getCodigo())))
            throw new IllegalArgumentException("Código de turma já cadastrado.");
        repo.turmas.add(t);
    }
    public Aluno buscarAluno(String matricula) {
        return repo.alunos.stream().filter(a -> a.getMatricula().equals(matricula)).findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado."));
    }
    public Professor buscarProfessor(String registro) {
        return repo.professores.stream().filter(p -> p.getRegistro().equals(registro)).findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Professor não encontrado."));
    }
    public Curso buscarCurso(String codigo) {
        return repo.cursos.stream().filter(c -> c.getCodigo().equals(codigo)).findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado."));
    }
    public Turma buscarTurma(String codigo) {
        return repo.turmas.stream().filter(t -> t.getCodigo().equals(codigo)).findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Turma não encontrada."));
    }
    public void matricular(String turma, String matricula) { buscarTurma(turma).adicionarAluno(buscarAluno(matricula)); }
    public void registrarAvaliacao(String turma, String matricula, String descricao, double nota) {
        Turma t = buscarTurma(turma);
        boolean matriculado = t.getListaAlunos().stream().anyMatch(a -> a.getMatricula().equals(matricula));
        if (!matriculado) throw new IllegalArgumentException("Aluno não está matriculado na turma.");
        buscarAluno(matricula).adicionarAvaliacao(new Avaliacao(descricao, nota));
    }
    public void relatorios() {
        System.out.println("\n--- ALUNOS ---");
        repo.alunos.forEach(a -> System.out.println(a.gerarRelatorio()));
        System.out.println("\n--- PROFESSORES ---");
        repo.professores.forEach(p -> System.out.println(p.gerarRelatorio()));
        System.out.println("\n--- CURSOS ---");
        repo.cursos.forEach(c -> System.out.println(c.gerarRelatorio()));
        System.out.println("\n--- TURMAS ---");
        repo.turmas.forEach(t -> System.out.println(t.resumo()));
    }
    public MemoriaRepository getRepository() { return repo; }
}