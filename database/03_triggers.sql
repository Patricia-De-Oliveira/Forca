-- ==========================================
-- QUIZFORCA - CRIACAO DA TRIGGER
-- Banco de dados: PostgreSQL
-- Professor: Wuldson Franco
-- ==========================================


-- 1. Funcao para registrar os eventos da partida

CREATE OR REPLACE FUNCTION fn_log_partida()
RETURNS TRIGGER AS $$
BEGIN

    IF TG_OP = 'INSERT' THEN

        INSERT INTO log_partida (
            id_partida,
            status_anterior,
            status_novo
        )
        VALUES (
            NEW.id_partida,
            NULL,
            NEW.status
        );

    ELSIF TG_OP = 'UPDATE' THEN

        IF OLD.status IS DISTINCT FROM NEW.status THEN

            INSERT INTO log_partida (
                id_partida,
                status_anterior,
                status_novo
            )
            VALUES (
                NEW.id_partida,
                OLD.status,
                NEW.status
            );

END IF;

END IF;

RETURN NEW;

END;
$$ LANGUAGE plpgsql;


-- 2. Trigger para monitorar as partidas

CREATE TRIGGER trg_log_partida
    AFTER INSERT OR UPDATE ON partida
                        FOR EACH ROW
                        EXECUTE FUNCTION fn_log_partida();
