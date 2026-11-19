
package br.com.quizforca;

import br.com.quizforca.factory.*;
import br.com.quizforca.model.Fase;

public class Main {

    public static void main(String[] args) {

        FaseFactory fabricaFacil = new FacilFaseFactory();
        FaseFactory fabricaMedia = new MedioFaseFactory();
        FaseFactory fabricaDificil = new DificilFaseFactory();

        Fase fase1 = fabricaFacil.criarFase(1);
        Fase fase2 = fabricaMedia.criarFase(2);
        Fase fase3 = fabricaDificil.criarFase(3);

        mostrarFase(fase1);
        mostrarFase(fase2);
        mostrarFase(fase3);
    }

    public static void mostrarFase(Fase fase) {

        System.out.println("Fase: " + fase.getNumero());
        System.out.println("Nome: " + fase.getNome());
        System.out.println("Erros: " + fase.getMaximoErros());
        System.out.println("Pontos: " + fase.getPontosPorAcerto());
        System.out.println("--------------------------");
    }
}
