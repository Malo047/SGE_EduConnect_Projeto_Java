package repository;
import model.*;
import java.util.ArrayList;
import java.util.List;
public class MemoriaRepository {
    public final List<Aluno> alunos = new ArrayList<>();
    public final List<Professor> professores = new ArrayList<>();
    public final List<Curso> cursos = new ArrayList<>();
    public final List<Turma> turmas = new ArrayList<>();
}