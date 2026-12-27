package menu;
import java.util.Scanner;
import model.Usuario;
import model.Conta;

public class MenuInicial {
   private Scanner scanner;
    private Usuario usuario;
    private Conta conta;

    public MenuInicial(Scanner scanner, Usuario usuario, Conta conta) {
        this.scanner = scanner;
        this.usuario = usuario;
        this.conta = conta;
    }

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
        
        if (usuario == null) {
            System.out.println("Nenhum usuário cadastrado!");
            System.out.println("Faça seu cadastro primeiro.");
            return;
        }
    
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        if (usuario.autenticar(email, senha)) {

            System.out.println("\nBem-vinda(o), " + usuario.getNome());
           MenuBancario menu = new MenuBancario(scanner);
            menu.menuBancario(conta);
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
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        
       usuario = new Usuario( nome, cpf, email, senha );
       conta = new Conta(0f,usuario);
           System.out.println("Cadastro realizado.");

            MenuBancario menu = new MenuBancario(scanner);
            menu.menuBancario(conta);
    }
}
