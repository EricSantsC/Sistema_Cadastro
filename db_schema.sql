-- Esquema do Banco de Dados para a 2ª Avaliação
-- Requisitos: Login, 3 Cadastros (CRUD), 1 Relacionamento (Usuário <-> Perfil)

-- Criação do Banco de Dados
CREATE DATABASE IF NOT EXISTS avaliacao_db;
USE avaliacao_db;

-- 1. Cadastro de Perfis (Entidade Principal)
-- Requisito: Cadastro 1 (CRUD)
CREATE TABLE IF NOT EXISTS perfil (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL UNIQUE,
    descricao VARCHAR(255)
);

-- Inserção de Perfis Padrão
INSERT INTO perfil (nome, descricao) VALUES 
('Administrador', 'Acesso total ao sistema'),
('Usuário Comum', 'Acesso limitado ao sistema');

-- 2. Cadastro de Usuários (Entidade com Relacionamento)
-- Requisito: Cadastro 2 (CRUD) e Relacionamento com Perfil
CREATE TABLE IF NOT EXISTS usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    perfil_id INT,
    FOREIGN KEY (perfil_id) REFERENCES perfil(id)
);

-- Inserção de Usuário Padrão para Login
-- Senha: 123 (Em um sistema real, a senha deve ser hasheada)
INSERT INTO usuario (nome, login, senha, perfil_id) VALUES 
('Admin', 'admin', '123', 1);

-- 3. Cadastro de Produtos
-- Requisito: Cadastro 3 (CRUD)
CREATE TABLE IF NOT EXISTS produto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    preco DECIMAL(10, 2) NOT NULL,
    estoque INT NOT NULL DEFAULT 0
);
