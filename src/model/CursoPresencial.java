package model;
public class CursoPresencial extends Curso {
    private String sala;
    public CursoPresencial(String nome, String codigo, int cargaHoraria, String sala) {
        super(nome, codigo, cargaHoraria);
        if (sala == null || sala.isBlank()) throw new IllegalArgumentException("Informe a sala.");
        this.sala = sala;
    }
    @Override public String detalharCurso() { return super.detalharCurso() + " | Modalidade: Presencial | Sala: " + sala; }
}