package menu;
import java.util.Scanner;
import model.Conta;

public class MenuBancario {
     Scanner ler = new Scanner(System.in);

       public void menuBancario(Conta conta) {
    
         int menu;
         
    System.out.println("Olá, como posso te ajudar hoje?");

    do {
        System.out.print("------ MENU -------\n"+
				"1 - Saldo\n"+
				"2 - Depósitar\n"+
				"3 - Sacar\n"+
                "4 - Meus dados\n"+
				"0 - Sair\n"+
                "-------------------\n"+
				"Escolha uma opção: ");

                menu = ler.nextInt();

                   switch (menu) {
                    case 1:
                        conta.consultarSaldo();
                        break;

                    case 2:
                      System.out.print("Digite o valor: ");
                      double deposito = ler.nextDouble();

                      conta.Depositar(deposito);
                        break;

                    case 3:
                        System.out.print("Digite o valor: ");
                        double saque = ler.nextDouble();

                        conta.Sacar(saque);
                        break;

                    case 4: 
                        conta.mostrarDados();
                    
                    case 0:
                        System.out.println("Atendimento encerrado!");
                        break;
                
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }

    } while (menu!=0); 

     ler.close();
  }
}
