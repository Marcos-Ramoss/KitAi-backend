-- Migration V1: Criar tabelas iniciais do sistema KidAI História Infantil
-- Autor: Sistema KidAI
-- Data: 2024-01-01

-- Tabela de usuários
CREATE TABLE usuarios (
    id VARCHAR(191) PRIMARY KEY,
    email VARCHAR(191) UNIQUE NOT NULL,
    nome VARCHAR(255),
    papel ENUM('ADMINISTRADOR', 'RESPONSAVEL') DEFAULT 'RESPONSAVEL',
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP,
    atualizado_em DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_usuarios_email (email),
    INDEX idx_usuarios_papel (papel),
    INDEX idx_usuarios_criado_em (criado_em)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabela de crianças
CREATE TABLE criancas (
    id VARCHAR(191) PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    data_nascimento DATE NOT NULL,
    usuario_id VARCHAR(191) NOT NULL,
    criada_em DATETIME DEFAULT CURRENT_TIMESTAMP,
    atualizada_em DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    INDEX idx_criancas_usuario_id (usuario_id),
    INDEX idx_criancas_data_nascimento (data_nascimento),
    INDEX idx_criancas_criada_em (criada_em)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabela de histórias
CREATE TABLE historias (
    id VARCHAR(191) PRIMARY KEY,
    slug VARCHAR(191) UNIQUE NOT NULL,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    imagem_capa VARCHAR(500) NOT NULL,
    licao TEXT NOT NULL,
    faixa_etaria VARCHAR(50) NOT NULL,
    descricao TEXT NOT NULL,
    ativa BOOLEAN DEFAULT TRUE,
    criada_em DATETIME DEFAULT CURRENT_TIMESTAMP,
    atualizada_em DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_historias_slug (slug),
    INDEX idx_historias_ativa (ativa),
    INDEX idx_historias_faixa_etaria (faixa_etaria),
    INDEX idx_historias_criada_em (criada_em),
    INDEX idx_historias_autor (autor),
    FULLTEXT idx_historias_busca (titulo, descricao, autor)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabela de páginas das histórias
CREATE TABLE historia_paginas (
    historia_id VARCHAR(191) NOT NULL,
    pagina VARCHAR(1000) NOT NULL,
    
    FOREIGN KEY (historia_id) REFERENCES historias(id) ON DELETE CASCADE,
    INDEX idx_historia_paginas_historia_id (historia_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabela de tags das histórias
CREATE TABLE historia_tags (
    historia_id VARCHAR(191) NOT NULL,
    tag VARCHAR(100) NOT NULL,
    
    FOREIGN KEY (historia_id) REFERENCES historias(id) ON DELETE CASCADE,
    INDEX idx_historia_tags_historia_id (historia_id),
    INDEX idx_historia_tags_tag (tag)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
