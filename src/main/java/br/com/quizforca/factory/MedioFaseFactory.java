package br.com.quizforca.factory;

import br.com.quizforca.model.Fase;
import br.com.quizforca.strategy.MedioStrategy;

public class MedioFaseFactory extends FaseFactory {

    @Override
    public Fase criarFase(int numero) {

        return new Fase(
                numero,
                "Intermediário",
                new MedioStrategy()
        );
    }
}
