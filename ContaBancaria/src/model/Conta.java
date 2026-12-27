package model;

public class Conta {

    private float saldo;
    private Usuario usuario;

    public Conta(float saldo, Usuario usuario) {
        this.saldo = 0;
        this.usuario = usuario;
    }

    public float getSaldo() {
        return saldo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

     public void Depositar(double deposito){
         if (deposito <= 0) {
            System.out.println("Valor inválido.");
            return;
         } else {
            System.out.println("Depósito realizado com sucesso.");
            saldo+= deposito;
         }
    }

    public void Sacar(double saque){
       
        if (saque <= 0) {
             System.out.println("Valor inválido.");
            return;
        } else if(saque > saldo) {
           System.out.println("Saldo indisponivel para saque.");
           return;
        } else { System.out.println("Saque realizado com sucesso.");
            saldo-= saque;
        }
    }

    public void transferir(double transferir, String chave){
           
        if (chave.isBlank()) {
            System.out.println("Chave inválida.");
            return;
        }
                     
        if (transferir <= 0) {
            System.out.println("Valor inválido.");
            return;
        }
        else if (transferir > saldo) {
            System.out.println("Saldo indisponivel para transferencia.");
            return;
        } else {
            System.out.println("Enviado com sucesso!");
            saldo-=transferir;
        }
    }

    public void consultarSaldo(){
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
    }

      public void mostrarDados(){
        System.out.println("\nNome: "+usuario.getNome() +
                           "\nCPF: "+usuario.getCpf()+
                           "\nEmail: "+usuario.getEmail()
        );
    }
}
