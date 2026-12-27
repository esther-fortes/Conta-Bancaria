package menu;
import java.util.Scanner;
import model.Conta;

public class MenuBancario {
   private Scanner scanner;

   
       public MenuBancario(Scanner scanner) {
    this.scanner = scanner;
}

       public void menuBancario(Conta conta) {
    
         int menu;
         
    System.out.println("Olá, como posso te ajudar hoje?");

    do {
        System.out.print("------ MENU -------\n"+
				"1 - Saldo\n"+
				"2 - Depósitar\n"+
				"3 - Sacar\n"+
                "4 - Transferir\n"+
                "5 - Meus dados \n"+
				"0 - Sair\n"+
                "-------------------\n"+
				"Escolha uma opção: ");

                menu = scanner.nextInt();

                   switch (menu) {
                    case 1:
                        conta.consultarSaldo();
                        break;

                    case 2:
                      System.out.print("Digite o valor: ");
                      double deposito = scanner.nextDouble();

                      conta.Depositar(deposito);
                        break;

                    case 3:
                        System.out.print("Digite o valor: ");
                        double saque = scanner.nextDouble();

                        conta.Sacar(saque);
                        break;

                    case 4: 
                       scanner.nextLine();
                       System.out.println("Digite a chave de transferencia: ");
                       String chave = scanner.nextLine();
                    
                       System.out.println("Digite o valor: ");
                       double valor = scanner.nextDouble();
                     
                       conta.transferir(valor,chave);
                       break;

                    case 5: 
                    conta.mostrarDados();
                        break;
                    case 0:
                        System.out.println("Atendimento encerrado!");
                        break;
                
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }

    } while (menu!=0); 
  }
}
