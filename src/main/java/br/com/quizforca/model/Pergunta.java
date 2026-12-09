package br.com.quizforca.model;

import java.util.Locale;

public class Pergunta {

    private String enunciado;
    private String resposta;

    public Pergunta(String enunciado, String resposta) {
        this.enunciado = enunciado;
        this.resposta = resposta.toUpperCase(Locale.ROOT);
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String getResposta() {
        return resposta;
    }

    public boolean verificarLetra(char letra) {
        return resposta.indexOf(
                Character.toUpperCase(letra)
        ) >= 0;
    }
}
