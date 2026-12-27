package model;
public class Usuario{

    private String cpf;
    private String senha;
    private String nome;
    private String login;

    //Construtor
  public Usuario(String cpf, String nome, String senha, String login) {
        this.senha = senha;
        this.login = login;
        this.cpf = cpf;
        this.nome = nome;
    }

    // Getters e Setters
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getSenha (){
        return senha;
    }

    public void setSenha(String senha){
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public boolean autenticar(String login, String senha){
        return this.login.equals(login) && 
               this.senha.equals(senha);
    }
}

   

