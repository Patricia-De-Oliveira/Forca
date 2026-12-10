package br.com.quizforca.config;

import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {

    public static void main(String[] args) {

        try (Connection conexao = ConexaoBanco.conectar()) {

            System.out.println("Conexao realizada com sucesso!");

            System.out.println("Banco conectado: "
                    + conexao.getCatalog());

        } catch (SQLException e) {

            System.out.println("Erro ao conectar ao banco!");

            System.out.println(e.getMessage());
        }
    }
}
