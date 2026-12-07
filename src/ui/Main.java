package ui;
import java.util.Scanner;
import model.*;
import repository.MemoriaRepository;
import service.SgeService;
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final SgeService service = new SgeService(new MemoriaRepository());
    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n=== EDUCONNECT | SISTEMA DE GESTÃO EDUCACIONAL ===");
            System.out.println("1-Cadastrar curso  2-Cadastrar professor  3-Cadastrar aluno");
            System.out.println("4-Criar turma  5-Matricular aluno  6-Remover aluno da turma");
            System.out.println("7-Registrar avaliação  8-Relatórios  9-Listar turmas  0-Sair");
            op = lerInt("Opção: ");
            try {
                switch (op) {
                    case 1 -> cadastrarCurso();
                    case 2 -> cadastrarProfessor();
                    case 3 -> cadastrarAluno();
                    case 4 -> criarTurma();
                    case 5 -> service.matricular(ler("Código da turma: "), ler("Matrícula: "));
                    case 6 -> service.buscarTurma(ler("Código da turma: ")).removerAluno(ler("Matrícula: "));
                    case 7 -> avaliar();
                    case 8 -> service.relatorios();
                    case 9 -> service.getRepository().turmas.forEach(t -> System.out.println(t.resumo()));
                    case 0 -> System.out.println("Sistema encerrado.");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) { System.out.println("Não foi possível concluir: " + e.getMessage()); }
        } while (op != 0);
    }
    private static void cadastrarCurso() {
        String nome=ler("Nome: "), codigo=ler("Código: ");
        int carga=lerInt("Carga horária: ");
        int tipo=lerInt("1-Presencial 2-EAD: ");
        Curso c = tipo==1 ? new CursoPresencial(nome,codigo,carga,ler("Sala: "))
            : tipo==2 ? new CursoEAD(nome,codigo,carga,ler("Plataforma: "))
            : null;
        if (c==null) throw new IllegalArgumentException("Modalidade inválida.");
        service.cadastrarCurso(c); System.out.println("Curso cadastrado.");
    }
    private static void cadastrarProfessor() {
        Professor p=new Professor(ler("Nome: "),ler("Especialidade: "),ler("Registro: "),
            ler("Login: "),ler("Senha: "));
        service.cadastrarProfessor(p); System.out.println("Professor cadastrado.");
    }
    private static void cadastrarAluno() {
        String nome=ler("Nome: "), mat=ler("Matrícula: "), cod=ler("Código do curso: ");
        Curso curso=service.buscarCurso(cod);
        Aluno a=new Aluno(nome,mat,curso,ler("Login: "),ler("Senha: "));
        service.cadastrarAluno(a); System.out.println("Aluno cadastrado.");
    }
    private static void criarTurma() {
        Turma t=new Turma(ler("Código da turma: "),
            service.buscarProfessor(ler("Registro do professor: ")),
            service.buscarCurso(ler("Código do curso: ")));
        service.criarTurma(t); System.out.println("Turma criada.");
    }
    private static void avaliar() {
        String turma=ler("Código da turma: "), mat=ler("Matrícula: "), desc=ler("Descrição: ");
        double nota=Double.parseDouble(ler("Nota (0 a 10): ").replace(',','.'));
        service.registrarAvaliacao(turma,mat,desc,nota); System.out.println("Avaliação registrada.");
    }
    private static String ler(String msg) { System.out.print(msg); return sc.nextLine().trim(); }
    private static int lerInt(String msg) { return Integer.parseInt(ler(msg)); }
}