package br.com.quizforca;

import br.com.quizforca.service.JogoService;
import br.com.quizforca.repository.ConsultaRepository;
import br.com.quizforca.view.MenuView;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            MenuView menu = new MenuView(scanner);

            JogoService jogo = new JogoService(scanner);

            ConsultaRepository consulta =
                    new ConsultaRepository();

            boolean executando = true;

            while (executando) {

                String opcao = menu.mostrarMenu();

                switch (opcao) {

                    case "1" -> {

                        String nome = menu.solicitarNome();

                        jogo.iniciarJogo(nome);

                        menu.aguardarEnter();
                    }

                    case "2" -> {

                        menu.mostrarRegras();

                        menu.aguardarEnter();
                    }

                    case "3" -> {

                        System.out.println("\n===== RANKING =====");

                        consulta.mostrarRanking();

                        menu.aguardarEnter();
                    }

                    case "4" -> {

                        System.out.println("\n===== HISTORICO =====");

                        consulta.mostrarHistorico();

                        menu.aguardarEnter();
                    }

                    case "5" -> {

                        System.out.println("\n===== DESEMPENHO POR FASE =====");

                        consulta.mostrarDesempenhoFases();

                        menu.aguardarEnter();
                    }

                    case "6" -> {

                        System.out.println("\n===== ESTATISTICAS GERAIS =====");

                        consulta.mostrarEstatisticas();

                        menu.aguardarEnter();
                    }

                    case "0" -> {

                        executando = false;

                        System.out.println("Obrigado por jogar!");
                    }

                    default -> {

                        System.out.println("Opcao invalida!");
                    }
                }
            }
        }
    }
}
