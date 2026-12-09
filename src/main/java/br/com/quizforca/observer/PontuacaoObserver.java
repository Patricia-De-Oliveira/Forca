package br.com.quizforca.observer;

import br.com.quizforca.model.Jogador;

public class PontuacaoObserver implements JogoObserver {

    private final Jogador jogador;

    public PontuacaoObserver(Jogador jogador) {
        this.jogador = jogador;
    }

    @Override
    public void atualizar(TipoEvento evento, int valor) {

        if (evento == TipoEvento.PERGUNTA_ACERTADA) {

            jogador.adicionarPontos(valor);

            System.out.println("Pontos recebidos: +" + valor);

            System.out.println("Pontuacao atual: "
                    + jogador.getPontuacao());
        }
    }
}