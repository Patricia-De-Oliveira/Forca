package br.com.quizforca.repository;

import br.com.quizforca.config.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HistoricoFaseRepository {

    public void iniciarFase(
            int idPartida,
            int idFase
    ) throws SQLException {

        String sql = """
                INSERT INTO historico_fase (
                    id_partida,
                    id_fase
                )
                VALUES (?, ?)
                """;

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql)) {

            stmt.setInt(1, idPartida);
            stmt.setInt(2, idFase);

            stmt.executeUpdate();
        }
    }

    public void finalizarFase(
            int idPartida,
            int idFase,
            int perguntasAcertadas,
            int quantidadeErros,
            int pontuacao,
            boolean concluida
    ) throws SQLException {

        String sql = """
                UPDATE historico_fase
                SET
                    perguntas_acertadas = ?,
                    quantidade_erros = ?,
                    pontuacao = ?,
                    concluida = ?,
                    data_termino = CURRENT_TIMESTAMP
                WHERE id_partida = ?
                AND id_fase = ?
                """;

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql)) {

            stmt.setInt(1, perguntasAcertadas);
            stmt.setInt(2, quantidadeErros);
            stmt.setInt(3, pontuacao);
            stmt.setBoolean(4, concluida);
            stmt.setInt(5, idPartida);
            stmt.setInt(6, idFase);

            stmt.executeUpdate();
        }
    }
}
