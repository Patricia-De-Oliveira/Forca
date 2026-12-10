package br.com.quizforca.view;

import java.util.Scanner;

public class MenuView {

    private final Scanner scanner;

    public MenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String mostrarMenu() {

        System.out.println("\n=============================");
        System.out.println("          QUIZFORCA");
        System.out.println("=============================");

        System.out.println("1 - Iniciar partida");
        System.out.println("2 - Regras do jogo");
        System.out.println("3 - Ranking dos jogadores");
        System.out.println("4 - Historico de partidas");
        System.out.println("5 - Desempenho por fase");
        System.out.println("6 - Estatisticas gerais");
        System.out.println("0 - Sair");

        System.out.println("=============================");
        System.out.print("Escolha uma opcao: ");

        return scanner.nextLine().trim();
    }

    public String solicitarNome() {

        String nome;

        do {

            System.out.print("Digite seu nome: ");
            nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {
                System.out.println("Informe um nome valido!");
            }

        } while (nome.isEmpty());

        return nome;
    }

    public void mostrarRegras() {

        System.out.println("\n===== REGRAS DO JOGO =====");

        System.out.println("O jogo possui 5 fases.");
        System.out.println("Cada fase possui 3 perguntas.");
        System.out.println("Digite uma letra por vez.");
        System.out.println("Letras repetidas nao descontam tentativas.");
        System.out.println("Perder uma pergunta encerra a partida.");

        System.out.println("\nFases 1 e 2:");
        System.out.println("7 erros permitidos e 100 pontos por acerto.");

        System.out.println("\nFases 3 e 4:");
        System.out.println("5 erros permitidos e 200 pontos por acerto.");

        System.out.println("\nFase 5:");
        System.out.println("3 erros permitidos e 300 pontos por acerto.");

        System.out.println("\nPontuacao maxima: 2700 pontos.");

        System.out.println("=============================");
    }

    public void aguardarEnter() {

        System.out.print("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }
}
