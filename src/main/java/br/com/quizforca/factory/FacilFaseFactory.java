package br.com.quizforca.factory;

import br.com.quizforca.model.Fase;
import br.com.quizforca.strategy.FacilStrategy;

public class FacilFaseFactory extends FaseFactory {

    @Override
    public Fase criarFase(int numero) {

        return new Fase(
                numero,
                "Iniciante",
                new FacilStrategy()
        );
    }
}
