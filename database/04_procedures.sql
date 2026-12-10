-- ==========================================
-- QUIZFORCA - CRIACAO DA PROCEDURE
-- Banco de dados: PostgreSQL
-- Professor: Wuldson Franco
-- ==========================================


-- Procedure para finalizar uma partida

CREATE OR REPLACE PROCEDURE sp_finalizar_partida(
    p_id_partida INT,
    p_id_fase INT,
    p_pontuacao INT,
    p_perguntas_acertadas INT,
    p_total_erros INT,
    p_status VARCHAR
)
LANGUAGE plpgsql
AS $$
BEGIN

    -- Validar o resultado da partida

    IF p_status IS NULL OR
       p_status NOT IN ('VITORIA', 'DERROTA') THEN
        RAISE EXCEPTION 'Status invalido!';
END IF;


    -- Atualizar os dados da partida

UPDATE partida
SET
    id_fase_alcancada = p_id_fase,
    pontuacao = p_pontuacao,
    perguntas_acertadas = p_perguntas_acertadas,
    total_erros = p_total_erros,
    status = p_status,
    data_termino = CURRENT_TIMESTAMP
WHERE id_partida = p_id_partida
  AND status = 'EM_ANDAMENTO';


-- Verificar se a partida foi atualizada

IF NOT FOUND THEN
        RAISE EXCEPTION
            'Partida inexistente ou ja finalizada!';
END IF;

END;
$$;
