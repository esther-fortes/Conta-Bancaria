package menu;
import java.util.Scanner;
import model.Conta;
import model.Usuario;
public class MenuBancario {

       public static void main(String[] args) {
        
         Scanner ler = new Scanner(System.in);
         int menu;
         
    System.out.println("Olá, como posso te ajudar hoje?");

    do {
        System.out.print("------ MENU -------\n"+
				"1 - Saldo\n"+
				"2 - Depósitar\n"+
				"3 - Sacar\n"+
				"4 - Sair\n"+
                "-------------------\n"+
				"Escolha uma opção: ");

                menu = ler.nextInt();

                   switch (menu) {
                    case 1:
                        
                        break;
                    case 2:
                        
                        break;
                    case 3:
                       
                        break;
                    case 4:
                        System.out.println("Atendimento encerrado!");
                        break;
                
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }

    } while (menu!=4); 
  }
}
