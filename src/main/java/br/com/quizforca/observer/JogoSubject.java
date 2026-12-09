
package br.com.quizforca.observer;

import java.util.ArrayList;
import java.util.List;

public class JogoSubject {

    private final List<JogoObserver> observadores =
            new ArrayList<>();

    public void adicionarObserver(JogoObserver observer) {
        observadores.add(observer);
    }

    public void removerObserver(JogoObserver observer) {
        observadores.remove(observer);
    }

    public void notificarObservers(TipoEvento evento, int valor) {

        for (JogoObserver observer : observadores) {
            observer.atualizar(evento, valor);
        }
    }
}
