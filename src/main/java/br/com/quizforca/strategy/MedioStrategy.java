package br.com.quizforca.strategy;

public class MedioStrategy implements DificuldadeStrategy {

    @Override
    public int getMaximoErros() {
        return 5;
    }

    @Override
    public int getPontosPorAcerto() {
        return 200;
    }
}
