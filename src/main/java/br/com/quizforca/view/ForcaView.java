
package br.com.quizforca.view;

public class ForcaView {

    private static final String[] DESENHOS = {

            """
              +---+
              |   |
                  |
                  |
                  |
                  |
            =========
            """,

            """
              +---+
              |   |
              O   |
                  |
                  |
                  |
            =========
            """,

            """
              +---+
              |   |
              O   |
              |   |
                  |
                  |
            =========
            """,

            """
              +---+
              |   |
              O   |
             /|   |
                  |
                  |
            =========
            """,

            """
              +---+
              |   |
              O   |
             /|\\  |
                  |
                  |
            =========
            """,

            """
              +---+
              |   |
              O   |
             /|\\  |
             /    |
                  |
            =========
            """,

            """
              +---+
              |   |
              O   |
             /|\\  |
             / \\  |
                  |
            =========
            """,

            """
              +---+
              |   |
              X   |
             /|\\  |
             / \\  |
                  |
            =========
            """
    };

    public void mostrarForca(int erros, int maximoErros) {

        int indice = erros * (DESENHOS.length - 1)
                / maximoErros;

        indice = Math.min(indice, DESENHOS.length - 1);

        System.out.println(DESENHOS[indice]);
    }
}
