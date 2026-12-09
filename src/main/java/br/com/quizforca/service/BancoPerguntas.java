package br.com.quizforca.service;

import br.com.quizforca.factory.*;
import br.com.quizforca.model.Fase;
import br.com.quizforca.model.Pergunta;
import br.com.quizforca.model.Partida;

public class BancoPerguntas {

    public void carregarFases(Partida partida) {

        FaseFactory facil = new FacilFaseFactory();
        FaseFactory medio = new MedioFaseFactory();
        FaseFactory dificil = new DificilFaseFactory();

        // Fase 1
        Fase fase1 = facil.criarFase(1);

        fase1.adicionarPergunta(new Pergunta(
                "Qual linguagem utiliza a JVM?", "JAVA"));

        fase1.adicionarPergunta(new Pergunta(
                "Qual animal late?", "CACHORRO"));

        fase1.adicionarPergunta(new Pergunta(
                "Qual planeta habitamos?", "TERRA"));

        // Fase 2
        Fase fase2 = facil.criarFase(2);

        fase2.adicionarPergunta(new Pergunta(
                "Qual linguagem estiliza paginas web?", "CSS"));

        fase2.adicionarPergunta(new Pergunta(
                "Qual animal possui uma tromba?", "ELEFANTE"));

        fase2.adicionarPergunta(new Pergunta(
                "Qual estrela ilumina a Terra?", "SOL"));

        // Fase 3
        Fase fase3 = medio.criarFase(3);

        fase3.adicionarPergunta(new Pergunta(
                "Qual linguagem consulta bancos relacionais?", "SQL"));

        fase3.adicionarPergunta(new Pergunta(
                "Qual ferramenta controla versoes de codigo?", "GIT"));

        fase3.adicionarPergunta(new Pergunta(
                "Qual linguagem possui uma cobra como simbolo?", "PYTHON"));

        // Fase 4
        Fase fase4 = medio.criarFase(4);

        fase4.adicionarPergunta(new Pergunta(
                "Qual plataforma utiliza containers?", "DOCKER"));

        fase4.adicionarPergunta(new Pergunta(
                "Qual sistema possui o pinguim Tux?", "LINUX"));

        fase4.adicionarPergunta(new Pergunta(
                "Qual ferramenta gerencia dependencias Java?", "MAVEN"));

        // Fase 5
        Fase fase5 = dificil.criarFase(5);

        fase5.adicionarPergunta(new Pergunta(
                "Qual principio da POO permite diferentes comportamentos?",
                "POLIMORFISMO"));

        fase5.adicionarPergunta(new Pergunta(
                "Qual principio da POO protege os atributos de uma classe?",
                "ENCAPSULAMENTO"));

        fase5.adicionarPergunta(new Pergunta(
                "Qual plataforma orquestra containers?",
                "KUBERNETES"));

        partida.adicionarFase(fase1);
        partida.adicionarFase(fase2);
        partida.adicionarFase(fase3);
        partida.adicionarFase(fase4);
        partida.adicionarFase(fase5);
    }
}
