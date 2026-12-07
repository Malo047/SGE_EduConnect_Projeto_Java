package model;
public class Professor extends Usuario {
    private String especialidade, registro;
    public Professor(String nome, String especialidade, String registro, String login, String senha) {
        super(nome, login, senha);
        if (especialidade == null || especialidade.isBlank() || registro == null || registro.isBlank())
            throw new IllegalArgumentException("Especialidade e registro são obrigatórios.");
        this.especialidade = especialidade; this.registro = registro;
    }
    public String getRegistro() { return registro; }
    public String getEspecialidade() { return especialidade; }
    public String gerarRelatorio() {
        return "Professor: " + nome + " | Registro: " + registro + " | Especialidade: " + especialidade;
    }
    @Override public String toString() { return nome + " (" + registro + ")"; }
}