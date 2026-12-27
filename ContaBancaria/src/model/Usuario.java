package model;
public class Usuario{

    private String cpf;
    private String senha;
    private String nome;
    private String email;

    //Construtor
 public Usuario(String nome, String cpf, String email, String senha) {
    this.nome = nome;
    this.cpf = cpf;
    this.email = email;
    this.senha = senha;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean autenticar(String email, String senha){

        return this.email.equals(email) && 
               this.senha.equals(senha);
    }
}

   

