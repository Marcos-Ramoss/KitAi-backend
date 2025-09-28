-- Script de inicialização do MySQL para KidAI História Infantil
-- Este script é executado automaticamente quando o container MySQL é criado pela primeira vez

-- Criar o banco de dados se não existir
CREATE DATABASE IF NOT EXISTS kidai_historia 
    CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

-- Usar o banco de dados
USE kidai_historia;

-- Criar usuário se não existir (já é criado pelo docker-compose, mas garantindo)
-- CREATE USER IF NOT EXISTS 'kidai_usuario'@'%' IDENTIFIED BY 'kidai_senha_2024';

-- Conceder privilégios
GRANT ALL PRIVILEGES ON kidai_historia.* TO 'kidai_usuario'@'%';
FLUSH PRIVILEGES;

-- Configurações de performance para desenvolvimento
SET GLOBAL innodb_buffer_pool_size = 128M;
SET GLOBAL max_connections = 100;
SET GLOBAL query_cache_size = 16M;
SET GLOBAL query_cache_type = 1;

-- Log de inicialização
SELECT 'Banco de dados KidAI História Infantil inicializado com sucesso!' AS status;
