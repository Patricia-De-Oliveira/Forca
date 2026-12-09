
package br.com.quizforca;

import br.com.quizforca.service.JogoService;
import br.com.quizforca.view.MenuView;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        MenuView menu = new MenuView();
        JogoService jogo = new JogoService(scanner);

        boolean executando = true;

        while (executando) {

            menu.mostrarMenu();

            String opcao = scanner.nextLine().trim();

            switch (opcao) {

                case "1" -> {

                    System.out.print("Digite seu nome: ");
                    String nome = scanner.nextLine().trim();

                    if (nome.isBlank()) {
                        System.out.println("Nome invalido!");
                        continue;
                    }

                    jogo.iniciarJogo(nome);
                }

                case "2" -> {

                    menu.mostrarRegras();

                    System.out.println(
                            "\nPressione ENTER para voltar ao menu."
                    );

                    scanner.nextLine();
                }

                case "0" -> {

                    System.out.println("Obrigado por jogar!");
                    executando = false;
                }

                default ->
                        System.out.println("Opcao invalida!");
            }
        }

        scanner.close();
    }
}
