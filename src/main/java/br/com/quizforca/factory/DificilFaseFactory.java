package br.com.quizforca.factory;

import br.com.quizforca.model.Fase;
import br.com.quizforca.strategy.DificilStrategy;

public class DificilFaseFactory extends FaseFactory {

    @Override
    public Fase criarFase(int numero) {

        return new Fase(
                numero,
                "Avançado",
                new DificilStrategy()
        );
    }
}
