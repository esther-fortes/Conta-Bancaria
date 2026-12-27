package menu;
import java.util.Scanner;
import model.Usuario;

public class MenuInicial {
    Scanner scanner = new Scanner(System.in);
    private Usuario usuario;

    public void menuinicial (){
        int opcao;

        do {
               System.out.println("\n=== BANCO JAVA ===");
                        System.out.println("1 - Login");
                        System.out.println("2 - Cadastro");
                        System.out.println("0 - Sair");
                        System.out.print("Opção: ");
            
                        opcao = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcao) {
                            case 1:
                                login();
                                break;

                            case 2:
                               cadastro();
                               break;

                               case 0:
                               System.out.println("Programa encerrado.");
                               break;
                        
                            default:
                                System.out.println("Opção inválida");
                                break;
                        }
        } while (opcao != 0);
    }

    public void login(){
        System.out.print("Login: ");
        String login = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        if (usuario.autenticar(login, senha)) {

            System.out.println("Bem-vinda(o), " + usuario.getNome());
            
        } else {
              System.out.println("Login ou senha incorretos!");
              menuinicial();
        }
    }

    public void cadastro(){
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        
        System.out.print("Login: ");
        String login = scanner.nextLine();
        
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        
       usuario = new Usuario( nome, cpf, login, senha );
           
    }
}
