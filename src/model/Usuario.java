package model;
public abstract class Usuario implements Autenticacao {
    protected String nome, login, senha;
    public Usuario(String nome, String login, String senha) {
        if (nome == null || nome.isBlank() || login == null || login.isBlank()
                || senha == null || senha.isBlank())
            throw new IllegalArgumentException("Nome, login e senha são obrigatórios.");
        this.nome = nome; this.login = login; this.senha = senha;
    }
    public String getNome() { return nome; }
    @Override public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }
}