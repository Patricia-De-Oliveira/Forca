package br.com.quizforca.model;

import java.util.ArrayList;
import java.util.List;
import br.com.quizforca.strategy.DificuldadeStrategy;
public class Fase {

    private int numero;
    private String nome;
    private DificuldadeStrategy dificuldade;
    private List<Pergunta> perguntas;

    public Fase(int numero, String nome,
                DificuldadeStrategy dificuldade) {

        this.numero = numero;
        this.nome = nome;
        this.dificuldade = dificuldade;
        this.perguntas = new ArrayList<>();
    }

    public void adicionarPergunta(Pergunta pergunta) {
        perguntas.add(pergunta);
    }

    public int getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public int getMaximoErros() {
        return dificuldade.getMaximoErros();
    }
    public int getPontosPorAcerto() {
        return dificuldade.getPontosPorAcerto();
    }
    public List<Pergunta> getPerguntas() {
        return List.copyOf(perguntas);
    }
}
