package view;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    public static int acessarMenu(Scanner sc) {

        int opcao = 0;
        boolean opcaoValida = false;

        while (!opcaoValida) {

            try {
                System.out.println("Escolha uma opção");
                System.out.println("1 - para consultar um contato da agenda");
                System.out.println("2 - para adicionar um contato da agenda");
                System.out.println("3 - para listar os contatos da agenda");
                System.out.println("4 - para remover um contato da agenda");
                System.out.println("5 - para sair da agenda");

                opcao = sc.nextInt();

                if (opcao < 1 || opcao > 5) {
                    throw new Exception("Opção inválida");
                }

                opcaoValida = true;

            } catch (InputMismatchException e) {
                System.out.println("Opção inválida! Digite 1, 2, 3, 4 ou 5.");
               opcaoValida = false;
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Opção inválida! Digite 1, 2, 3, 4 ou 5.");
                opcaoValida = false;
            }


        }
        return opcao;
    }

}
