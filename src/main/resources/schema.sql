CREATE TABLE IF NOT EXISTS categoria (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nome         VARCHAR(45),
    descricao    VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS usuario (
    id_usuario      INT AUTO_INCREMENT PRIMARY KEY,
    nome            VARCHAR(100),
    email           VARCHAR(100),
    senha           VARCHAR(255),
    telefone        CHAR(11),
    criado_em       TIMESTAMP,
    atualizado_em   TIMESTAMP,
    status_usuario  TINYINT,
    funcao          TINYINT,
    dt_nasc         DATE,
    cidade          VARCHAR(100),
    regiao          VARCHAR(100),
    selos           INT
);

CREATE TABLE IF NOT EXISTS codigo (
    id_codigos  INT AUTO_INCREMENT PRIMARY KEY,
    codigo      CHAR(6) NOT NULL UNIQUE,
    status_scan TINYINT,
    valor       DECIMAL(5,2)
);

CREATE TABLE IF NOT EXISTS produto (
    id_produto   INT AUTO_INCREMENT PRIMARY KEY,
    nome         VARCHAR(100),
    descricao    VARCHAR(255),
    preco        DECIMAL(5,2),
    imagem_url   VARCHAR(255),
    disponivel   TINYINT,
    fk_categoria INT,
    CONSTRAINT fk_produto_categoria
        FOREIGN KEY (fk_categoria) REFERENCES categoria (id_categoria)
);

CREATE TABLE IF NOT EXISTS feedback (
    id_feedback INT AUTO_INCREMENT PRIMARY KEY,
    nota        INT,
    comentario  VARCHAR(255),
    data_hora   TIMESTAMP,
    fk_usuario  INT,
    CONSTRAINT fk_feedback_usuario
        FOREIGN KEY (fk_usuario) REFERENCES usuario (id_usuario)
);

CREATE TABLE IF NOT EXISTS resgate_item (
    id_resgate          INT AUTO_INCREMENT PRIMARY KEY,
    data_resgate        TIMESTAMP,
    usuario_id_usuario  INT,
    CONSTRAINT fk_resgate_item_usuario
        FOREIGN KEY (usuario_id_usuario) REFERENCES usuario (id_usuario)
);

CREATE TABLE IF NOT EXISTS resgate_selo (
    id_resgate          INT AUTO_INCREMENT,
    codigos_id_codigos  INT,
    usuario_id_usuario  INT,
    data_hora           TIMESTAMP,

    PRIMARY KEY (id_resgate, codigos_id_codigos, usuario_id_usuario),

    CONSTRAINT fk_resgate_selo_codigo
        FOREIGN KEY (codigos_id_codigos) REFERENCES codigo (id_codigos),

    CONSTRAINT fk_resgate_selo_usuario
        FOREIGN KEY (usuario_id_usuario) REFERENCES usuario (id_usuario)
);


-- =============================================================================
-- VIEWS DO DASHBOARD (compatíveis com o schema H2 da API)
-- =============================================================================

CREATE OR REPLACE VIEW vw_dash_compras AS
SELECT
    rs.id_resgate AS idResgate,
    rs.usuario_id_usuario AS idUsuario,
    u.nome AS nomeCliente,
    rs.codigos_id_codigos AS idCodigo,
    c.valor AS valor,
    rs.data_hora AS data_hora,
    CAST(rs.data_hora AS DATE) AS data_compra,
    DAY_OF_WEEK(rs.data_hora) AS dia_semana,
    EXTRACT(HOUR FROM rs.data_hora) AS hora
FROM resgate_selo rs
INNER JOIN codigo c ON c.id_codigos = rs.codigos_id_codigos
INNER JOIN usuario u ON u.id_usuario = rs.usuario_id_usuario
WHERE u.funcao = 0;

CREATE OR REPLACE VIEW vw_dash_feedbacks AS
SELECT
    f.id_feedback AS idFeedback,
    f.nota AS nota,
    f.comentario AS comentario,
    f.data_hora AS data_hora,
    f.fk_usuario AS idUsuario,
    u.nome AS nomeCliente
FROM feedback f
INNER JOIN usuario u ON u.id_usuario = f.fk_usuario
WHERE u.funcao = 0;

CREATE OR REPLACE VIEW vw_dash_ticket_diario AS
SELECT data_compra, COUNT(*) AS quantidade_compras,
       ROUND(AVG(valor), 2) AS ticket_medio, ROUND(SUM(valor), 2) AS valor_total
FROM vw_dash_compras
GROUP BY data_compra;

CREATE OR REPLACE VIEW vw_dash_novos_clientes AS
SELECT id_usuario AS idUsuario, nome, criado_em, dt_nasc, cidade, regiao
FROM usuario
WHERE funcao = 0;

CREATE OR REPLACE VIEW vw_dash_cartoes_concluidos AS
SELECT ri.id_resgate AS idConclusao, ri.usuario_id_usuario AS idUsuario,
       u.nome AS nomeCliente, ri.data_resgate AS data_conclusao
FROM resgate_item ri
INNER JOIN usuario u ON u.id_usuario = ri.usuario_id_usuario
WHERE u.funcao = 0;

CREATE OR REPLACE VIEW vw_dash_frequencia_clientes AS
SELECT idUsuario, nomeCliente, COUNT(*) AS quantidade_visitas,
       MIN(data_hora) AS primeira_visita, MAX(data_hora) AS ultima_visita
FROM vw_dash_compras
GROUP BY idUsuario, nomeCliente;

CREATE OR REPLACE VIEW vw_dash_origem_clientes AS
SELECT COALESCE(NULLIF(regiao, ''), NULLIF(cidade, ''), 'Não informado') AS localidade,
       COUNT(*) AS quantidade_clientes
FROM usuario
WHERE funcao = 0
GROUP BY COALESCE(NULLIF(regiao, ''), NULLIF(cidade, ''), 'Não informado');

CREATE OR REPLACE VIEW vw_dash_horarios_visitas AS
SELECT dia_semana,
       CASE dia_semana
           WHEN 1 THEN 'Domingo'
           WHEN 2 THEN 'Segunda-feira'
           WHEN 3 THEN 'Terça-feira'
           WHEN 4 THEN 'Quarta-feira'
           WHEN 5 THEN 'Quinta-feira'
           WHEN 6 THEN 'Sexta-feira'
           WHEN 7 THEN 'Sábado'
       END AS nome_dia,
       hora, COUNT(*) AS quantidade_visitas
FROM vw_dash_compras
GROUP BY dia_semana, hora;

CREATE OR REPLACE VIEW vw_dash_perfil_clientes AS
SELECT u.id_usuario AS idUsuario, u.nome, u.telefone,
       CASE WHEN u.dt_nasc IS NULL THEN NULL
            ELSE EXTRACT(YEAR FROM CURRENT_DATE) - EXTRACT(YEAR FROM u.dt_nasc)
                 - CASE
                     WHEN EXTRACT(MONTH FROM CURRENT_DATE) < EXTRACT(MONTH FROM u.dt_nasc)
                       OR (EXTRACT(MONTH FROM CURRENT_DATE) = EXTRACT(MONTH FROM u.dt_nasc)
                           AND EXTRACT(DAY FROM CURRENT_DATE) < EXTRACT(DAY FROM u.dt_nasc))
                     THEN 1 ELSE 0
                   END
       END AS idade,
       u.cidade,
       COALESCE(NULLIF(u.regiao, ''), NULLIF(u.cidade, ''), 'Não informado') AS regiao,
       COALESCE(c.quantidade_compras, 0) AS quantidade_visitas,
       COALESCE(c.valor_total, 0) AS valor_total_gasto,
       COALESCE(c.ticket_medio, 0) AS ticket_medio,
       c.ultima_compra
FROM usuario u
LEFT JOIN (
    SELECT idUsuario, COUNT(*) AS quantidade_compras, SUM(valor) AS valor_total,
           AVG(valor) AS ticket_medio, MAX(data_hora) AS ultima_compra
    FROM vw_dash_compras
    GROUP BY idUsuario
) c ON c.idUsuario = u.id_usuario
WHERE u.funcao = 0;
