package app;

import java.util.Scanner;
import menu.MenuInicial;

public class Main {

     public static void main(String[] args) {

      Scanner scanner = new Scanner(System.in);
      MenuInicial menu = new MenuInicial(scanner, null, null);

      menu.menuinicial();
      scanner.close();
  }
}
