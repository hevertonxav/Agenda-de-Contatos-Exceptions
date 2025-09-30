package application;

import entities.Agenda;
import entities.Contato;
import exceptions.AgendaCheiaException;
import exceptions.ContatoNaoExisteException;
import view.Menu;

import java.util.InputMismatchException;
import java.util.Scanner;

import static view.Menu.acessarMenu;


public class Program {

    public static void main(String[] args) throws InterruptedException {

        Agenda agenda = new Agenda();

        Scanner sc = new Scanner(System.in);

        int escolhaOpcao = 0;


        while (escolhaOpcao != 5) {

            escolhaOpcao = Menu.acessarMenu(sc);
            System.out.println("----------------------------------------------------------------");
            sc.nextLine();

            switch (escolhaOpcao) {

                case 1:

                    try {
                        System.out.println("Digite o nome do contato que deseja encontrar: ");
                        String nomeBuscar = sc.nextLine();
                        System.out.println(agenda.buscarContatosPorNome(nomeBuscar));
                        System.out.println("----------------------------------------------------------------");
                    } catch (ContatoNaoExisteException e) {
                        System.out.println("Erro:  " + e.getMessage());
                        System.out.println("----------------------------------------------------------------");
                    }
                    break;

                case 2:
                    try {
                        agenda.verificarEspaco();

                        System.out.println("Digite as informações do contato que deseja adicionar: ");

                        System.out.print("Nome: ");
                        String nomeContato = sc.nextLine();

                        System.out.print("Telefone: ");
                        String telContato = sc.nextLine();

                        System.out.print("E - mail: ");
                        String emailContato = sc.nextLine();

                        agenda.adicionarContato(new Contato(nomeContato, telContato, emailContato));
                        System.out.println("----------------------------------------------------------------");

                    } catch (AgendaCheiaException e) {
                        System.out.println("Erro:  " + e.getMessage());
                        System.out.println("----------------------------------------------------------------");
                    }

                    break;

                case 3:
                    agenda.getContatos().forEach(System.out::println);
                    System.out.println("----------------------------------------------------------------");

                    break;

                case 4:

                    try {
                        System.out.println("Digite o id do contato que deseja remover: ");
                        agenda.getContatos().forEach(System.out::println);
                        int idContato = sc.nextInt();
                        agenda.removerContatoPorId(idContato);
                        System.out.println("----------------------------------------------------------------");
                    } catch (ContatoNaoExisteException e){
                        System.out.println("Erro:  " + e.getMessage());
                        System.out.println("----------------------------------------------------------------");
                    } catch (InputMismatchException e) {
                        System.out.println("Opção inválida, digite um número");
                        sc.nextLine();
                    }

                    break;

                case 5:
                    System.out.println("Saindo... ");


            }


        }

    }


}
