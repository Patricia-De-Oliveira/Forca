package br.com.quizforca.strategy;

public class DificilStrategy implements DificuldadeStrategy {

    @Override
    public int getMaximoErros() {
        return 3;
    }

    @Override
    public int getPontosPorAcerto() {
        return 300;
    }
}
