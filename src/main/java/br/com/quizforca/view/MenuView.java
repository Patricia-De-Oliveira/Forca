package br.com.quizforca.view;

public class MenuView {

    public void mostrarMenu() {

        System.out.println("\n==============================");
        System.out.println("          QUIZFORCA");
        System.out.println("==============================");
        System.out.println("1 - Iniciar jogo");
        System.out.println("2 - Como jogar");
        System.out.println("0 - Sair");
        System.out.println("==============================");
        System.out.print("Escolha uma opcao: ");
    }

    public void mostrarRegras() {

        System.out.println("\n===== COMO JOGAR =====");

        System.out.println("O jogo possui 5 fases.");
        System.out.println("Cada fase possui 3 perguntas.");
        System.out.println("Digite uma letra por vez.");
        System.out.println("Letras repetidas nao descontam tentativas.");
        System.out.println("Cada resposta correta gera pontos.");
        System.out.println("A dificuldade aumenta durante o jogo.");
        System.out.println("Se perder uma rodada, a partida termina.");

        System.out.println("\nDIFICULDADES:");
        System.out.println("Facil: 7 erros e 100 pontos.");
        System.out.println("Medio: 5 erros e 200 pontos.");
        System.out.println("Dificil: 3 erros e 300 pontos.");

        System.out.println("\nPontuacao maxima: 2700 pontos.");
    }
}