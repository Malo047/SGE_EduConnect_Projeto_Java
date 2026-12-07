package model;
public class CursoEAD extends Curso {
    private String plataforma;
    public CursoEAD(String nome, String codigo, int cargaHoraria, String plataforma) {
        super(nome, codigo, cargaHoraria);
        if (plataforma == null || plataforma.isBlank()) throw new IllegalArgumentException("Informe a plataforma.");
        this.plataforma = plataforma;
    }
    @Override public String detalharCurso() { return super.detalharCurso() + " | Modalidade: EAD | Plataforma: " + plataforma; }
}