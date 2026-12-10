package br.com.quizforca.service;

import br.com.quizforca.model.*;
import br.com.quizforca.observer.*;
import br.com.quizforca.repository.*;
import br.com.quizforca.state.GameContext;
import br.com.quizforca.state.GuessResult;
import br.com.quizforca.view.ForcaView;

import java.sql.SQLException;
import java.util.Scanner;

public class JogoService {

    private final Scanner scanner;

    private final ForcaView forcaView = new ForcaView();

    private final JogadorRepository jogadorRepository =
            new JogadorRepository();

    private final PartidaRepository partidaRepository =
            new PartidaRepository();

    private final HistoricoFaseRepository historicoRepository =
            new HistoricoFaseRepository();

    public JogoService(Scanner scanner) {
        this.scanner = scanner;
    }

    public void iniciarJogo(String nome) {

        Jogador jogador = new Jogador(nome);
        Partida partida = new Partida(jogador);

        try {

            // Cadastrar ou localizar jogador

            int idJogador =
                    jogadorRepository.buscarOuCadastrar(nome);

            // Registrar inicio da partida

            int idPartida =
                    partidaRepository.iniciarPartida(idJogador);

            // Configurar os Observers

            JogoSubject subject = new JogoSubject();

            BancoDadosObserver bancoObserver =
                    new BancoDadosObserver(jogador, idPartida);

            subject.adicionarObserver(
                    new PontuacaoObserver(jogador)
            );

            subject.adicionarObserver(
                    new NotificacaoObserver()
            );

            subject.adicionarObserver(bancoObserver);

            // Carregar as fases

            BancoPerguntas banco = new BancoPerguntas();

            banco.carregarFases(partida);

            do {

                Fase fase = partida.getFaseAtual();

                bancoObserver.registrarFase(
                        fase.getNumero()
                );

                historicoRepository.iniciarFase(
                        idPartida,
                        fase.getNumero()
                );

                int acertosFase = 0;
                int errosFase = 0;
                int pontosFase = 0;

                System.out.println("\n========================");
                System.out.println("FASE " + fase.getNumero());
                System.out.println("Dificuldade: " + fase.getNome());
                System.out.println("========================");

                for (Pergunta pergunta : fase.getPerguntas()) {

                    GameContext jogo =
                            jogarPergunta(pergunta, fase);

                    errosFase += jogo.getMistakes();

                    bancoObserver.registrarErros(
                            jogo.getMistakes()
                    );

                    if (!jogo.hasWon()) {

                        // Registrar fase perdida

                        historicoRepository.finalizarFase(
                                idPartida,
                                fase.getNumero(),
                                acertosFase,
                                errosFase,
                                pontosFase,
                                false
                        );

                        subject.notificarObservers(
                                TipoEvento.JOGO_PERDIDO,
                                0
                        );

                        mostrarResultado(jogador);

                        return;
                    }

                    // Registrar pergunta acertada

                    acertosFase++;

                    pontosFase += fase.getPontosPorAcerto();

                    subject.notificarObservers(
                            TipoEvento.PERGUNTA_ACERTADA,
                            fase.getPontosPorAcerto()
                    );
                }

                // Registrar fase concluida

                historicoRepository.finalizarFase(
                        idPartida,
                        fase.getNumero(),
                        acertosFase,
                        errosFase,
                        pontosFase,
                        true
                );

                subject.notificarObservers(
                        TipoEvento.FASE_CONCLUIDA,
                        fase.getNumero()
                );

            } while (partida.avancarFase());

            // Registrar vitoria

            subject.notificarObservers(
                    TipoEvento.JOGO_VENCIDO,
                    0
            );

            mostrarResultado(jogador);

        } catch (SQLException e) {

            System.out.println(
                    "Erro de banco de dados: "
                            + e.getMessage()
            );
        }
    }

    private GameContext jogarPergunta(
            Pergunta pergunta,
            Fase fase
    ) {

        GameContext jogo = new GameContext(
                pergunta.getResposta(),
                fase.getMaximoErros()
        );

        System.out.println(
                "\nPergunta: " + pergunta.getEnunciado()
        );

        while (!jogo.hasWon() && !jogo.hasLost()) {

            forcaView.mostrarForca(
                    jogo.getMistakes(),
                    jogo.getMaxMistakes()
            );

            System.out.println(
                    "\nPalavra: " + jogo.getMaskedWord()
            );

            System.out.println(
                    "Tentativas restantes: "
                            + jogo.getRemainingMistakes()
            );

            System.out.println(
                    "Letras utilizadas: "
                            + jogo.getGuessedLetters()
            );

            System.out.print("Digite uma letra: ");

            String entrada = scanner.nextLine().trim();

            if (entrada.length() != 1) {

                System.out.println("Digite apenas uma letra!");

                continue;
            }

            GuessResult resultado =
                    jogo.guessLetter(entrada.charAt(0));

            switch (resultado) {

                case CORRECT ->
                        System.out.println("Acertou!");

                case INCORRECT ->
                        System.out.println("Errou!");

                case REPEATED ->
                        System.out.println("Letra repetida!");

                case INVALID ->
                        System.out.println("Letra invalida!");

                case WON ->
                        System.out.println("Resposta correta!");

                case LOST ->
                        System.out.println("Voce perdeu!");

                case GAME_FINISHED ->
                        System.out.println("Jogo encerrado!");
            }
        }

        forcaView.mostrarForca(
                jogo.getMistakes(),
                jogo.getMaxMistakes()
        );

        System.out.println(
                "Resposta: " + pergunta.getResposta()
        );

        return jogo;
    }

    private void mostrarResultado(Jogador jogador) {

        System.out.println("\n========================");

        System.out.println(
                "Jogador: " + jogador.getNome()
        );

        System.out.println(
                "Pontuacao final: "
                        + jogador.getPontuacao()
        );

        System.out.println("========================");
    }
}
