-- ============================================================
--  SMARTBOOKING  -  Script de criacao do banco de dados MySQL
--  Execute este script no MySQL Workbench antes de rodar o projeto.
-- ============================================================

CREATE DATABASE IF NOT EXISTS smartbooking CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE smartbooking;

-- ------------------------------------------------------------
--  Tabela: usuarios
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS usuarios (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    nome         VARCHAR(100) NOT NULL,
    email        VARCHAR(100) NOT NULL UNIQUE,
    senha        VARCHAR(100) NOT NULL,
    tipo         VARCHAR(20)  NOT NULL,
    ativo        TINYINT(1)   NOT NULL DEFAULT 1,
    apartamento  VARCHAR(20),
    turno        VARCHAR(20),
    advertencias INT          NOT NULL DEFAULT 0
);

-- ------------------------------------------------------------
--  Tabela: espacos
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS espacos (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(100) NOT NULL,
    descricao  VARCHAR(500),
    capacidade INT          NOT NULL DEFAULT 0,
    regras     VARCHAR(500),
    ativo      TINYINT(1)   NOT NULL DEFAULT 1
);

-- ------------------------------------------------------------
--  Tabela: reservas
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS reservas (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    morador_id  INT         NOT NULL,
    espaco_id   INT         NOT NULL,
    data_reserva DATE       NOT NULL,
    turno       VARCHAR(20) NOT NULL,
    status      VARCHAR(20) NOT NULL DEFAULT 'CONFIRMADA',
    check_in    DATETIME,
    check_out   DATETIME,
    FOREIGN KEY (morador_id) REFERENCES usuarios(id),
    FOREIGN KEY (espaco_id)  REFERENCES espacos(id)
);

-- ------------------------------------------------------------
--  Tabela: vistorias
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS vistorias (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    reserva_id    INT         NOT NULL,
    concierge_id  INT         NOT NULL,
    data_hora     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    tipo          VARCHAR(20) NOT NULL,
    finalizada    TINYINT(1)  NOT NULL DEFAULT 0,
    FOREIGN KEY (reserva_id)   REFERENCES reservas(id),
    FOREIGN KEY (concierge_id) REFERENCES usuarios(id)
);

-- ------------------------------------------------------------
--  Tabela: itens_vistoria
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS itens_vistoria (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    vistoria_id INT          NOT NULL,
    descricao   VARCHAR(200) NOT NULL,
    ok          TINYINT(1)   NOT NULL DEFAULT 1,
    observacao  VARCHAR(500),
    FOREIGN KEY (vistoria_id) REFERENCES vistorias(id)
);

-- ------------------------------------------------------------
--  Tabela: entregas
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS entregas (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    apartamento  VARCHAR(20)  NOT NULL,
    destinatario VARCHAR(100) NOT NULL,
    descricao    VARCHAR(200),
    data_hora    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    retirado     TINYINT(1)   NOT NULL DEFAULT 0
);

-- ------------------------------------------------------------
--  Tabela: avisos
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS avisos (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    titulo           VARCHAR(200) NOT NULL,
    conteudo         TEXT         NOT NULL,
    data_publicacao  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ativo            TINYINT(1)   NOT NULL DEFAULT 1
);

-- ------------------------------------------------------------
--  Tabela: penalidades
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS penalidades (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    morador_id INT         NOT NULL,
    reserva_id INT,
    tipo       VARCHAR(20) NOT NULL,
    motivo     VARCHAR(500),
    valor      DOUBLE      NOT NULL DEFAULT 0.0,
    data       DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (morador_id) REFERENCES usuarios(id),
    FOREIGN KEY (reserva_id) REFERENCES reservas(id)
);

-- ============================================================
--  DADOS INICIAIS
-- ============================================================

-- Administrador
INSERT INTO usuarios (nome, email, senha, tipo) VALUES
('Admin Geral', 'admin@smartbooking.com', 'admin123', 'ADMINISTRADOR');

-- Concierges
INSERT INTO usuarios (nome, email, senha, tipo, turno) VALUES
('Concierge Padrao', 'concierge@smartbooking.com', 'conc123', 'CONCIERGE', 'Manha'),
('Carlos Silva',     'carlos@smartbooking.com',    'conc123', 'CONCIERGE', 'Noite');

-- Moradores
INSERT INTO usuarios (nome, email, senha, tipo, apartamento) VALUES
('Joao Santos',   'joao@email.com',  'mor123', 'MORADOR', '101A'),
('Maria Oliveira','maria@email.com', 'mor123', 'MORADOR', '202B'),
('Pedro Costa',   'pedro@email.com', 'mor123', 'MORADOR', '303C');

-- Espacos
INSERT INTO espacos (nome, descricao, capacidade, regras) VALUES
('Salao de Festas',    'Salao para eventos e confraternizacoes',  100, 'Reserva com 48h de antecedencia. Devolucao limpa.'),
('Pool Bar',           'Area da piscina com bar',                  50, 'Uso exclusivo aos moradores e convidados.'),
('Quadra Poliesportiva','Quadra para futebol, volei e basquete',   30, 'Calcado esportivo obrigatorio.'),
('Cinema',             'Sala de cinema com 30 lugares',            30, 'Sem alimentos externos.'),
('Boliche',            'Pista de boliche com 4 lanes',             20, 'Calcado de boliche obrigatorio.'),
('Wine Bar',           'Espaco gourmet para degustacoes',          20, 'Proibido menores de 18 anos.'),
('Sauna',              'Sauna a vapor e seca',                     10, 'Toalha obrigatoria. Uso por 30 min.'),
('Co-working',         'Espaco de trabalho compartilhado',         20, 'Silencio e respeito ao espaco.');

-- Reservas de exemplo (IDs de moradores: joao=4, maria=5, pedro=6 | espacos: salao=1..cinema=4)
INSERT INTO reservas (morador_id, espaco_id, data_reserva, turno, status) VALUES
(4, 1, '2026-01-26', 'NOITE', 'CONFIRMADA'),
(5, 6, '2026-01-27', 'TARDE', 'CONFIRMADA'),
(4, 4, '2026-01-28', 'MANHA', 'CONFIRMADA'),
(6, 3, '2026-01-28', 'TARDE', 'CONFIRMADA');

-- Vistoria de exemplo para a primeira reserva
INSERT INTO vistorias (reserva_id, concierge_id, tipo, finalizada) VALUES (1, 2, 'CHECKIN', 0);

INSERT INTO itens_vistoria (vistoria_id, descricao, ok) VALUES
(1, 'Mesa de jantar', 1),
(1, 'Cadeiras (6x)',  1),
(1, 'Ar condicionado',1),
(1, 'Cozinha',        1),
(1, 'Banheiros',      1);

-- Entregas de exemplo
INSERT INTO entregas (apartamento, destinatario, descricao, retirado) VALUES
('101A', 'Joao Santos',    'Caixa Amazon',      0),
('202B', 'Maria Oliveira', 'Envelope Correios',  1),
('303C', 'Pedro Costa',    'Sacola iFood',       0),
('101A', 'Joao Santos',    'Revista Assinatura', 0);

-- Avisos de exemplo
INSERT INTO avisos (titulo, conteudo) VALUES
('Manutencao da piscina',   'Manutencao preventiva na piscina nos dias 28 e 29/01. Pedimos desculpas pelo inconveniente.'),
('Salao fechado segunda',   'O Salao de Festas estara fechado na proxima segunda-feira para limpeza geral.'),
('Limite de convidados',    'Lembrete: o limite de convidados no Cinema e de 5 pessoas por reserva.'),
('Assembleia geral',        'Assembleia geral no dia 05/02/2026 as 19h00 no Salao de Festas. Presenca importante.'),
('Bem-vindos ao sistema',   'Bem-vindos ao Smartbooking! O sistema de reservas online esta em plena operacao.');
