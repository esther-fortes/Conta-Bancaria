import java.util.Scanner;

public class Caixa{
    Scanner ler = new Scanner(System.in);
    double saldo = 0.0;
    int menu;

    public void menu(){

    System.out.println("Olá, como posso te ajudar hoje?");

    do {
        System.out.println("------ MENU -------\n"+
				"1 - Saldo\n"+
				"2 - Depósitar\n"+
				"3 - Sacar\n"+
				"4 - Sair\n"+
				"Escolha uma opção:");

                menu = ler.nextInt();

                   switch (menu) {
                    case 1:
                         System.out.printf("Saldo atual: R$%.2f%n",saldo);
                        break;
                    case 2:
                        Depositar();
                        break;
                    case 3:
                        Sacar();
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
    
    public void Depositar(){
        System.out.println("Digite o valor do depósito:");
        double depósito = ler.nextDouble();
         if (depósito <= 0) {
            System.out.println("Valor inválido.");
            return;
         } else {
            System.out.println("Depósito realizado com sucesso.");
            saldo+= depósito;
         }
    }

    public void Sacar(){
        System.out.println("Digite o valor do saque:");
        double saque= ler.nextDouble();

        if (saque <= 0) {
             System.out.println("Valor inválido.");
            return;
        } else if(saque > saldo) {
           System.out.println("Saldo indisponivel.");
           return;
        } else { System.out.println("Saque realizado com sucesso.");
            saldo-= saque;
        }
    }
}


