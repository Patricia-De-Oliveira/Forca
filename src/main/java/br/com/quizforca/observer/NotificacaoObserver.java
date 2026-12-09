
package br.com.quizforca.observer;

public class NotificacaoObserver implements JogoObserver {

    @Override
    public void atualizar(TipoEvento evento, int valor) {

        switch (evento) {

            case PERGUNTA_ACERTADA ->
                    System.out.println("Desafio concluido!");

            case FASE_CONCLUIDA ->
                    System.out.println("Fase " + valor
                            + " concluida com sucesso!");

            case JOGO_VENCIDO ->
                    System.out.println("Parabens! Voce zerou o jogo!");

            case JOGO_PERDIDO ->
                    System.out.println("Fim de jogo!");
        }
    }
}
