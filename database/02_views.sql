-- ==========================================
-- QUIZFORCA - CRIACAO DAS VIEWS
-- Banco de dados: PostgreSQL
-- Professor: Wuldson Franco
-- ==========================================

-- 1. View de historico de partidas

CREATE VIEW vw_historico_partidas AS
SELECT
    p.id_partida,
    j.nome AS jogador,
    p.id_fase_alcancada AS fase_alcancada,
    p.pontuacao,
    p.perguntas_acertadas,
    p.total_erros,
    p.status AS resultado,
    p.data_inicio,
    p.data_termino
FROM partida p
         INNER JOIN jogador j
                    ON p.id_jogador = j.id_jogador;


-- 2. View de ranking dos jogadores

CREATE VIEW vw_ranking_jogadores AS
SELECT
    DENSE_RANK() OVER (
        ORDER BY MAX(p.pontuacao) DESC
    ) AS posicao,
    j.id_jogador,
    j.nome AS jogador,
    MAX(p.pontuacao) AS melhor_pontuacao,
    COUNT(p.id_partida) AS total_partidas,
    COUNT(*) FILTER (
        WHERE p.status = 'VITORIA'
    ) AS total_vitorias
FROM jogador j
         INNER JOIN partida p
                    ON j.id_jogador = p.id_jogador
WHERE p.status IN ('VITORIA', 'DERROTA')
GROUP BY j.id_jogador, j.nome;


-- 3. View de historico por fase

CREATE VIEW vw_historico_fases AS
SELECT
    p.id_partida,
    j.id_jogador,
    j.nome AS jogador,
    f.id_fase AS fase,
    f.dificuldade,
    h.perguntas_acertadas,
    h.quantidade_erros,
    h.pontuacao,
    h.concluida,
    h.data_inicio,
    h.data_termino
FROM historico_fase h
         INNER JOIN partida p
                    ON h.id_partida = p.id_partida
         INNER JOIN jogador j
                    ON p.id_jogador = j.id_jogador
         INNER JOIN fase f
                    ON h.id_fase = f.id_fase;


-- 4. View de analise de dificuldade

CREATE VIEW vw_analise_dificuldade AS
SELECT
    f.id_fase AS fase,
    f.dificuldade,
    COUNT(p.id_partida) AS total_derrotas
FROM fase f
         LEFT JOIN partida p
                   ON f.id_fase = p.id_fase_alcancada
                       AND p.status = 'DERROTA'
GROUP BY f.id_fase, f.dificuldade;


-- 5. View de estatisticas gerais

CREATE VIEW vw_estatisticas_gerais AS
SELECT
    COUNT(DISTINCT id_jogador) AS total_jogadores,
    COUNT(*) AS total_partidas,
    COUNT(*) FILTER (
        WHERE status = 'VITORIA'
    ) AS total_vitorias,
    COUNT(*) FILTER (
        WHERE status = 'DERROTA'
    ) AS total_derrotas,
    COALESCE(MAX(pontuacao), 0) AS recorde,
    COALESCE(ROUND(AVG(pontuacao), 2), 0)
                               AS media_pontuacao,
    COALESCE(SUM(perguntas_acertadas), 0)
                               AS total_acertos,
    COALESCE(SUM(total_erros), 0)
                               AS total_erros
FROM partida
WHERE status IN ('VITORIA', 'DERROTA');
