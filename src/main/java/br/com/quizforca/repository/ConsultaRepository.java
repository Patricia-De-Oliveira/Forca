package br.com.quizforca.repository;

import br.com.quizforca.config.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class ConsultaRepository {

    public void mostrarRanking() {

        String sql = """
                SELECT *
                FROM vw_ranking_jogadores
                ORDER BY posicao
                """;

        executarConsulta(sql);
    }

    public void mostrarHistorico() {

        String sql = """
                SELECT *
                FROM vw_historico_partidas
                ORDER BY data_inicio DESC
                """;

        executarConsulta(sql);
    }

    public void mostrarDesempenhoFases() {

        String sql = """
                WITH desempenho AS (
                    SELECT
                        h.id_fase,
                        COUNT(*) AS total_jogadas,
                        COUNT(*) FILTER (
                            WHERE h.concluida = TRUE
                        ) AS concluidas,
                        COUNT(*) FILTER (
                            WHERE h.concluida = FALSE
                            AND p.status = 'DERROTA'
                        ) AS derrotas
                    FROM historico_fase h
                    INNER JOIN partida p
                        ON h.id_partida = p.id_partida
                    WHERE p.status IN ('VITORIA', 'DERROTA')
                    GROUP BY h.id_fase
                )
                SELECT
                    id_fase,
                    total_jogadas,
                    concluidas,
                    derrotas,
                    ROUND(
                        derrotas * 100.0 / total_jogadas,
                        2
                    ) AS percentual_derrotas
                FROM desempenho
                ORDER BY id_fase
                """;

        executarConsulta(sql);
    }

    public void mostrarEstatisticas() {

        String sql = """
                SELECT
                    COUNT(*) AS total_partidas,
                    COUNT(*) FILTER (
                        WHERE status = 'VITORIA'
                    ) AS vitorias,
                    COUNT(*) FILTER (
                        WHERE status = 'DERROTA'
                    ) AS derrotas,
                    COALESCE(MAX(pontuacao), 0)
                        AS recorde,
                    COALESCE(ROUND(AVG(pontuacao), 2), 0)
                        AS media_pontuacao,
                    COALESCE(SUM(total_erros), 0)
                        AS total_erros
                FROM partida
                WHERE status IN ('VITORIA', 'DERROTA')
                """;

        executarConsulta(sql);
    }

    private void executarConsulta(String sql) {

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            ResultSetMetaData metadados =
                    resultado.getMetaData();

            int colunas = metadados.getColumnCount();

            boolean encontrou = false;

            while (resultado.next()) {

                encontrou = true;

                System.out.println(
                        "\n-----------------------------"
                );

                for (int i = 1; i <= colunas; i++) {

                    System.out.println(
                            metadados.getColumnLabel(i)
                                    + ": "
                                    + resultado.getObject(i)
                    );
                }
            }

            if (!encontrou) {

                System.out.println(
                        "Nenhum registro encontrado."
                );
            }

            System.out.println(
                    "-----------------------------"
            );

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao consultar banco: "
                            + e.getMessage()
            );
        }
    }
}
