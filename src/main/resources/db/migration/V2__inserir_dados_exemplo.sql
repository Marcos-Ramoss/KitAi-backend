-- Migration V2: Inserir dados de exemplo para desenvolvimento e testes
-- Autor: Sistema KidAI
-- Data: 2024-01-01

-- Inserir usuário administrador padrão
INSERT INTO usuarios (id, email, nome, papel, criado_em, atualizado_em) VALUES
('admin-001', 'admin@kidai.com', 'Administrador KidAI', 'ADMINISTRADOR', NOW(), NOW());

-- Inserir usuário responsável de exemplo
INSERT INTO usuarios (id, email, nome, papel, criado_em, atualizado_em) VALUES
('user-001', 'joao@exemplo.com', 'João Silva', 'RESPONSAVEL', NOW(), NOW());

-- Inserir crianças de exemplo
INSERT INTO criancas (id, nome, data_nascimento, usuario_id, criada_em, atualizada_em) VALUES
('child-001', 'Maria Silva', '2018-05-15', 'user-001', NOW(), NOW()),
('child-002', 'Pedro Silva', '2016-08-22', 'user-001', NOW(), NOW());

-- Inserir histórias de exemplo
INSERT INTO historias (id, slug, titulo, autor, imagem_capa, licao, faixa_etaria, descricao, ativa, criada_em, atualizada_em) VALUES
('hist-001', 'a-pequena-sereia', 'A Pequena Sereia', 'Hans Christian Andersen', 'https://exemplo.com/sereia.jpg', 
 'A importância da coragem e determinação para alcançar nossos sonhos', '6-8 anos', 
 'Uma jovem sereia sonha em viver no mundo humano e faz grandes sacrifícios para realizar seu sonho.', 
 TRUE, NOW(), NOW()),

('hist-002', 'os-tres-porquinhos', 'Os Três Porquinhos', 'Contos Populares', 'https://exemplo.com/porquinhos.jpg',
 'A importância do trabalho duro e do planejamento', '3-5 anos',
 'Três porquinhos constroem suas casas com materiais diferentes e enfrentam o lobo mau.',
 TRUE, NOW(), NOW()),

('hist-003', 'chapeuzinho-vermelho', 'Chapeuzinho Vermelho', 'Irmãos Grimm', 'https://exemplo.com/chapeuzinho.jpg',
 'A importância de obedecer aos pais e não falar com estranhos', '3-5 anos',
 'Uma menina vai visitar sua avó e encontra o lobo mau pelo caminho.',
 TRUE, NOW(), NOW()),

('hist-004', 'a-cigarra-e-a-formiga', 'A Cigarra e a Formiga', 'Esopo', 'https://exemplo.com/cigarra.jpg',
 'A importância do trabalho e da responsabilidade', '6-8 anos',
 'Uma cigarra que só quer cantar aprende uma lição sobre trabalho com uma formiga trabalhadora.',
 TRUE, NOW(), NOW());

-- Inserir páginas das histórias
INSERT INTO historia_paginas (historia_id, pagina) VALUES
-- A Pequena Sereia
('hist-001', 'Era uma vez uma pequena sereia que vivia no fundo do mar...'),
('hist-001', 'Ela sonhava em conhecer o mundo dos humanos...'),
('hist-001', 'Um dia, ela salvou um príncipe de um naufrágio...'),
('hist-001', 'Para realizar seu sonho, ela fez um acordo com a bruxa do mar...'),
('hist-001', 'Com coragem e determinação, ela conquistou seu lugar no mundo humano.'),

-- Os Três Porquinhos
('hist-002', 'Era uma vez três porquinhos que saíram pelo mundo...'),
('hist-002', 'O primeiro porquinho construiu sua casa de palha...'),
('hist-002', 'O segundo porquinho construiu sua casa de madeira...'),
('hist-002', 'O terceiro porquinho trabalhou duro e construiu sua casa de tijolos...'),
('hist-002', 'Quando o lobo chegou, apenas a casa de tijolos resistiu.'),

-- Chapeuzinho Vermelho
('hist-003', 'Era uma vez uma menina que sempre usava um chapeuzinho vermelho...'),
('hist-003', 'Sua mãe pediu para ela levar doces para a vovó...'),
('hist-003', 'No caminho, ela encontrou um lobo que parecia gentil...'),
('hist-003', 'O lobo chegou primeiro na casa da vovó...'),
('hist-003', 'Um caçador salvou Chapeuzinho e sua vovó do lobo mau.'),

-- A Cigarra e a Formiga
('hist-004', 'No verão, a cigarra cantava alegremente...'),
('hist-004', 'Enquanto isso, a formiga trabalhava coletando comida...'),
('hist-004', 'A cigarra zombava da formiga por trabalhar tanto...'),
('hist-004', 'Quando chegou o inverno, a cigarra não tinha comida...'),
('hist-004', 'A formiga ensinou à cigarra a importância do trabalho.');

-- Inserir tags das histórias
INSERT INTO historia_tags (historia_id, tag) VALUES
-- A Pequena Sereia
('hist-001', 'aventura'),
('hist-001', 'coragem'),
('hist-001', 'sonhos'),
('hist-001', 'mar'),
('hist-001', 'fantasia'),

-- Os Três Porquinhos
('hist-002', 'trabalho'),
('hist-002', 'responsabilidade'),
('hist-002', 'planejamento'),
('hist-002', 'animais'),
('hist-002', 'segurança'),

-- Chapeuzinho Vermelho
('hist-003', 'obediência'),
('hist-003', 'cuidado'),
('hist-003', 'família'),
('hist-003', 'floresta'),
('hist-003', 'clássico'),

-- A Cigarra e a Formiga
('hist-004', 'trabalho'),
('hist-004', 'responsabilidade'),
('hist-004', 'estações'),
('hist-004', 'animais'),
('hist-004', 'lição de vida');
