/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aluno
 */
public class ban {
    /*
    
-- TABELA DE PERSONAGENS
CREATE TABLE forgeiro (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    larp DOUBLE PRECISION DEFAULT 0,
    classe VARCHAR(50),
    nivel INTEGER DEFAULT 1,
    forca DOUBLE PRECISION DEFAULT 0,
    velocidade DOUBLE PRECISION DEFAULT 0,
    capacidade DOUBLE PRECISION DEFAULT 0,
    energia DOUBLE PRECISION DEFAULT 100,
    genero VARCHAR(30)
);

-- TABELA DE AMBIENTES
CREATE TABLE ambiente (
    id_amb INTEGER PRIMARY KEY,
    nome_amb VARCHAR(100) NOT NULL,
    descricao TEXT,
    minerios TEXT,
    nivel_min INTEGER DEFAULT 1
);

-- TABELA DE ROCHAS E MINÉRIOS
CREATE TABLE rocha (
    material INTEGER PRIMARY KEY,
    nome_roc VARCHAR(100) NOT NULL,
    tamanho DOUBLE PRECISION,
    dureza DOUBLE PRECISION,
    quantidade DOUBLE PRECISION DEFAULT 0,
    valor DOUBLE PRECISION DEFAULT 0
);

-- TABELA DE EQUIPAMENTOS
CREATE TABLE equipamento (
    id_equi SERIAL PRIMARY KEY,
    nome_equi VARCHAR(100) NOT NULL,
    nivel_equi INTEGER DEFAULT 1,
    tipo VARCHAR(50),
    durabilidade DOUBLE PRECISION DEFAULT 100,
    encantamento INTEGER DEFAULT 0,
    dono INTEGER REFERENCES forgeiro(id) ON DELETE CASCADE
);

-- TABELA DE INVENTÁRIO
CREATE TABLE inventario (
    id INTEGER PRIMARY KEY REFERENCES forgeiro(id) ON DELETE CASCADE,
    pedra INTEGER DEFAULT 0,
    ferro INTEGER DEFAULT 0,
    prata INTEGER DEFAULT 0,
    ouro INTEGER DEFAULT 0,
    platina INTEGER DEFAULT 0,
    rubi INTEGER DEFAULT 0,
    geloide INTEGER DEFAULT 0,
    esmeralda INTEGER DEFAULT 0,
    vulcanite INTEGER DEFAULT 0,
    organilite INTEGER DEFAULT 0,
    foxurus INTEGER DEFAULT 0,
    raionita INTEGER DEFAULT 0,
    diamante INTEGER DEFAULT 0,
    aurius INTEGER DEFAULT 0,
    lavita INTEGER DEFAULT 0,
    magnetar INTEGER DEFAULT 0,
    divinus INTEGER DEFAULT 0,
    madeira INTEGER DEFAULT 0,
    dinheiro DOUBLE PRECISION DEFAULT 0
);

-- CADASTRO DOS MINÉRIOS
INSERT INTO rocha
(material, nome_roc, tamanho, dureza, quantidade, valor)
VALUES
(1, 'Pedra', 1, 0, 4, 2),
(2, 'Ferro', 1, 1, 4, 4),
(3, 'Prata', 1, 1, 4, 6),
(4, 'Ouro', 1, 2, 3, 8),
(5, 'Platina', 1, 2, 3, 10),
(6, 'Rubi', 1, 3, 3, 12),
(7, 'Geloide', 1, 3, 3, 14),
(8, 'Esmeralda', 1, 4, 2, 16),
(9, 'Vulcanite', 1, 4, 2, 20),
(10, 'Organilite', 1, 4, 2, 22),
(11, 'Foxurus', 1, 5, 2, 24),
(12, 'Raionita', 1, 6, 2, 30),
(13, 'Diamante', 1, 7, 2, 40),
(14, 'Aurius', 1, 8, 2, 50),
(15, 'Lavita', 1, 8, 2, 60),
(16, 'Magnetar', 1, 9, 2, 200),
(17, 'Divinus', 1, 10, 1, 500);
    */
    
    
    
    
    
    
}
