CREATE TABLE IF NOT EXISTS alimento (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome          VARCHAR(100) NOT NULL,
    kcal_por_100g NUMERIC(6,2) NOT NULL CHECK (kcal_por_100g >= 0)
);

CREATE TABLE IF NOT EXISTS refeicao(
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id      BIGINT NOT NULL,
    data            DATE NOT NULL,
    nome            VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS item_refeicao(
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    refeicao_id     BIGINT NOT NULL REFERENCES refeicao(id),
    alimento_id     BIGINT NOT NULL REFERENCES alimento(id),
    gramas          NUMERIC (7,2) NOT NULL CHECK (gramas > 0)
);