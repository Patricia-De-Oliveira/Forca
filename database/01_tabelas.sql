-- ==========================================
-- QUIZFORCA - CRIACAO DAS TABELAS
-- Banco de dados: PostgreSQL
-- Professor: Wuldson Franco
-- ==========================================

-- 1. Tabela jogador

CREATE TABLE jogador (
                         id_jogador SERIAL PRIMARY KEY,
                         nome VARCHAR(100) NOT NULL,
                         data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


-- 2. Tabela fase

CREATE TABLE fase (
                      id_fase INT PRIMARY KEY,
                      nome VARCHAR(50) NOT NULL,
                      dificuldade VARCHAR(20) NOT NULL,
                      maximo_erros INT NOT NULL CHECK (maximo_erros > 0),
                      pontos_por_acerto INT NOT NULL CHECK (pontos_por_acerto > 0)
);


-- 3. Tabela partida

CREATE TABLE partida (
                         id_partida SERIAL PRIMARY KEY,
                         id_jogador INT NOT NULL REFERENCES jogador(id_jogador),
                         id_fase_alcancada INT REFERENCES fase(id_fase),
                         pontuacao INT NOT NULL DEFAULT 0 CHECK (pontuacao >= 0),
                         perguntas_acertadas INT NOT NULL DEFAULT 0,
                         total_erros INT NOT NULL DEFAULT 0,
                         status VARCHAR(20) NOT NULL DEFAULT 'EM_ANDAMENTO',
                         data_inicio TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         data_termino TIMESTAMP,

                         CHECK (status IN (
                                           'EM_ANDAMENTO',
                                           'VITORIA',
                                           'DERROTA'
                             ))
);


-- 4. Tabela historico_fase

CREATE TABLE historico_fase (
                                id_historico SERIAL PRIMARY KEY,
                                id_partida INT NOT NULL REFERENCES partida(id_partida),
                                id_fase INT NOT NULL REFERENCES fase(id_fase),
                                perguntas_acertadas INT NOT NULL DEFAULT 0,
                                quantidade_erros INT NOT NULL DEFAULT 0,
                                pontuacao INT NOT NULL DEFAULT 0,
                                concluida BOOLEAN NOT NULL DEFAULT FALSE,
                                data_inicio TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                data_termino TIMESTAMP,

                                UNIQUE (id_partida, id_fase)
);


-- 5. Tabela log_partida

CREATE TABLE log_partida (
                             id_log SERIAL PRIMARY KEY,
                             id_partida INT NOT NULL REFERENCES partida(id_partida),
                             status_anterior VARCHAR(20),
                             status_novo VARCHAR(20) NOT NULL,
                             data_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);


-- ==========================================
-- CADASTRO DAS CINCO FASES
-- ==========================================

INSERT INTO fase (
    id_fase,
    nome,
    dificuldade,
    maximo_erros,
    pontos_por_acerto
)
VALUES
    (1, 'Iniciante', 'FACIL', 7, 100),
    (2, 'Iniciante', 'FACIL', 7, 100),
    (3, 'Intermediario', 'MEDIO', 5, 200),
    (4, 'Intermediario', 'MEDIO', 5, 200),
    (5, 'Avancado', 'DIFICIL', 3, 300);
