-- ==========================================
-- QUIZFORCA - SUBQUERIES E CTEs
-- Banco de dados: PostgreSQL
-- Professor: Wuldson Franco
-- ==========================================


-- ==========================================
-- SUBQUERIES
-- ==========================================


-- 1. Jogadores com pontuacao acima da media

SELECT *
FROM vw_historico_partidas
WHERE resultado IN ('VITORIA', 'DERROTA')
  AND pontuacao > (
    SELECT AVG(pontuacao)
    FROM partida
    WHERE status IN ('VITORIA', 'DERROTA')
)
ORDER BY pontuacao DESC;


-- 2. Jogadores que possuem o recorde do jogo

SELECT *
FROM vw_historico_partidas
WHERE resultado IN ('VITORIA', 'DERROTA')
  AND pontuacao = (
    SELECT MAX(pontuacao)
    FROM partida
    WHERE status IN ('VITORIA', 'DERROTA')
);


-- 3. Jogadores que nunca venceram

SELECT
    j.id_jogador,
    j.nome
FROM jogador j
WHERE EXISTS (
    SELECT 1
    FROM partida p
    WHERE p.id_jogador = j.id_jogador
      AND p.status = 'DERROTA'
)
  AND NOT EXISTS (
    SELECT 1
    FROM partida p
    WHERE p.id_jogador = j.id_jogador
      AND p.status = 'VITORIA'
);


-- ==========================================
-- CTEs
-- ==========================================


-- 4. Desempenho individual dos jogadores

WITH desempenho AS (
    SELECT
        id_jogador,
        COUNT(*) AS total_partidas,
        MAX(pontuacao) AS recorde,
        ROUND(AVG(pontuacao), 2) AS media,
        COUNT(*) FILTER (
            WHERE status = 'VITORIA'
        ) AS vitorias
    FROM partida
    WHERE status IN ('VITORIA', 'DERROTA')
    GROUP BY id_jogador
)
SELECT
    j.nome,
    d.total_partidas,
    d.recorde,
    d.media,
    d.vitorias,
    ROUND(
            d.vitorias * 100.0 / d.total_partidas,
            2
    ) AS percentual_vitorias
FROM desempenho d
         INNER JOIN jogador j
                    ON d.id_jogador = j.id_jogador
ORDER BY d.recorde DESC;


-- 5. Percentual de derrotas por fase

WITH desempenho_fases AS (
    SELECT
        h.id_fase,
        COUNT(*) AS total_jogadas,
        COUNT(*) FILTER (
            WHERE h.concluida = FALSE
            AND p.status = 'DERROTA'
            AND p.id_fase_alcancada = h.id_fase
        ) AS derrotas
    FROM historico_fase h
             INNER JOIN partida p
                        ON h.id_partida = p.id_partida
    WHERE p.status IN ('VITORIA', 'DERROTA')
    GROUP BY h.id_fase
)
SELECT
    f.id_fase AS fase,
    f.dificuldade,
    d.total_jogadas,
    d.derrotas,
    ROUND(
            d.derrotas * 100.0 / d.total_jogadas,
            2
    ) AS percentual_derrotas
FROM desempenho_fases d
         INNER JOIN fase f
                    ON d.id_fase = f.id_fase
ORDER BY percentual_derrotas DESC;


-- 6. Evolucao diaria das partidas

WITH desempenho_diario AS (
    SELECT
        CAST(data_termino AS DATE) AS dia,
        COUNT(*) AS total_partidas,
        MAX(pontuacao) AS recorde,
        ROUND(AVG(pontuacao), 2) AS media,
        COUNT(*) FILTER (
            WHERE status = 'VITORIA'
        ) AS vitorias
    FROM partida
    WHERE status IN ('VITORIA', 'DERROTA')
    GROUP BY CAST(data_termino AS DATE)
)
SELECT *
FROM desempenho_diario
ORDER BY dia DESC;
