
package br.com.quizforca.model;

import java.util.ArrayList;
import java.util.List;

public class Partida {

    private Jogador jogador;
    private List<Fase> fases;
    private int indiceFaseAtual;

    public Partida(Jogador jogador) {
        this.jogador = jogador;
        this.fases = new ArrayList<>();
        this.indiceFaseAtual = 0;
    }

    public void adicionarFase(Fase fase) {
        fases.add(fase);
    }

    public Jogador getJogador() {
        return jogador;
    }

    public Fase getFaseAtual() {
        if (indiceFaseAtual >= fases.size()) {
            return null;
        }

        return fases.get(indiceFaseAtual);
    }

    public boolean avancarFase() {
        if (indiceFaseAtual + 1 < fases.size()) {
            indiceFaseAtual++;
            return true;
        }

        return false;
    }

    public int getTotalFases() {
        return fases.size();
    }
}
