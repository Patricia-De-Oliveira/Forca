package br.com.quizforca.strategy;

public class FacilStrategy implements DificuldadeStrategy {

    @Override
    public int getMaximoErros() {
        return 7;
    }

    @Override
    public int getPontosPorAcerto() {
        return 100;
    }
}
