package br.com.quizforca.repository;

import br.com.quizforca.config.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JogadorRepository {

    public int buscarOuCadastrar(String nome)
            throws SQLException {

        String buscar = """
                SELECT id_jogador
                FROM jogador
                WHERE LOWER(nome) = LOWER(?)
                ORDER BY id_jogador
                LIMIT 1
                """;

        String cadastrar = """
                INSERT INTO jogador (nome)
                VALUES (?)
                RETURNING id_jogador
                """;

        try (Connection conexao = ConexaoBanco.conectar()) {

            try (PreparedStatement stmt =
                         conexao.prepareStatement(buscar)) {

                stmt.setString(1, nome);

                try (ResultSet resultado = stmt.executeQuery()) {

                    if (resultado.next()) {
                        return resultado.getInt("id_jogador");
                    }
                }
            }

            try (PreparedStatement stmt =
                         conexao.prepareStatement(cadastrar)) {

                stmt.setString(1, nome);

                try (ResultSet resultado = stmt.executeQuery()) {

                    if (resultado.next()) {
                        return resultado.getInt("id_jogador");
                    }
                }
            }
        }

        throw new SQLException("Nao foi possivel cadastrar o jogador.");
    }
}
