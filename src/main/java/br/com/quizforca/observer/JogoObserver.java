package br.com.quizforca.observer;

public interface JogoObserver {

    void atualizar(TipoEvento evento, int valor);
}