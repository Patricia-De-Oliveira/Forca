package br.com.quizforca.observer;

import br.com.quizforca.model.Jogador;
import br.com.quizforca.repository.PartidaRepository;

import java.sql.SQLException;

public class BancoDadosObserver implements JogoObserver {

    private final PartidaRepository repository =
            new PartidaRepository();

    private final Jogador jogador;
    private final int idPartida;

    private int faseAtual = 1;
    private int perguntasAcertadas = 0;
    private int totalErros = 0;

    public BancoDadosObserver(
            Jogador jogador,
            int idPartida
    ) {
        this.jogador = jogador;
        this.idPartida = idPartida;
    }

    public void registrarFase(int fase) {
        this.faseAtual = fase;
    }

    public void registrarErros(int erros) {
        this.totalErros += erros;
    }

    @Override
    public void atualizar(TipoEvento evento, int valor) {

        switch (evento) {

            case PERGUNTA_ACERTADA ->
                    perguntasAcertadas++;

            case JOGO_VENCIDO ->
                    finalizar("VITORIA");

            case JOGO_PERDIDO ->
                    finalizar("DERROTA");

            case FASE_CONCLUIDA -> {
                // A fase sera registrada pelo JogoService.
            }
        }
    }

    private void finalizar(String status) {

        try {

            repository.finalizarPartida(
                    idPartida,
                    faseAtual,
                    jogador.getPontuacao(),
                    perguntasAcertadas,
                    totalErros,
                    status
            );

            System.out.println(
                    "Partida salva no banco de dados!"
            );

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao salvar partida: "
                            + e.getMessage()
            );
        }
    }
}
