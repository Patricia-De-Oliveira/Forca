package br.com.quizforca.repository;

import br.com.quizforca.config.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PartidaRepository {

    public int iniciarPartida(int idJogador)
            throws SQLException {

        String sql = """
                INSERT INTO partida (
                    id_jogador,
                    id_fase_alcancada
                )
                VALUES (?, 1)
                RETURNING id_partida
                """;

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql)) {

            stmt.setInt(1, idJogador);

            try (ResultSet resultado = stmt.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getInt("id_partida");
                }
            }
        }

        throw new SQLException("Nao foi possivel iniciar a partida.");
    }

    public void finalizarPartida(
            int idPartida,
            int idFase,
            int pontuacao,
            int perguntasAcertadas,
            int totalErros,
            String status
    ) throws SQLException {

        String sql = """
                CALL sp_finalizar_partida(
                    ?, ?, ?, ?, ?, ?
                )
                """;

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql)) {

            stmt.setInt(1, idPartida);
            stmt.setInt(2, idFase);
            stmt.setInt(3, pontuacao);
            stmt.setInt(4, perguntasAcertadas);
            stmt.setInt(5, totalErros);
            stmt.setString(6, status);

            stmt.execute();
        }
    }
}
