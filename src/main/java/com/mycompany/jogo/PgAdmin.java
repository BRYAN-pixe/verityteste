/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jogo;

/**
 *
 * @author SAMSUNG
 */
public class PgAdmin {
    
    /*
CREATE TABLE IF NOT EXISTS forgeiro (
    id          SERIAL PRIMARY KEY,
    nome        VARCHAR(100)     NOT NULL,
    larp        DOUBLE PRECISION NOT NULL DEFAULT 1,
    classe      VARCHAR(30)      NOT NULL,
    nivel       INTEGER          NOT NULL DEFAULT 1,
    forca       DOUBLE PRECISION NOT NULL DEFAULT 0,
    velocidade  DOUBLE PRECISION NOT NULL DEFAULT 0,
    capacidade  DOUBLE PRECISION NOT NULL DEFAULT 0,
    energia     DOUBLE PRECISION NOT NULL DEFAULT 0,
    genero      VARCHAR(30),
    dia         INTEGER          NOT NULL DEFAULT 1
);

-- Minerios (o proprio jogo cadastra os 17 minerios quando a tabela esta vazia)
CREATE TABLE IF NOT EXISTS rocha (
    nome_roc    VARCHAR(50)      NOT NULL UNIQUE,
    tamanho     DOUBLE PRECISION NOT NULL DEFAULT 1,
    dureza      DOUBLE PRECISION NOT NULL DEFAULT 0,
    quantidade  DOUBLE PRECISION NOT NULL DEFAULT 1,
    valor       DOUBLE PRECISION NOT NULL DEFAULT 0,
    material    INTEGER          PRIMARY KEY
);

-- Equipamentos (picareta, machado, pa)
CREATE TABLE IF NOT EXISTS equipamento (
    id_equi      SERIAL PRIMARY KEY,
    nome_equi    VARCHAR(100)     NOT NULL,
    nivel_equi   INTEGER          NOT NULL DEFAULT 0,
    tipo         VARCHAR(30)      NOT NULL,
    durabilidade DOUBLE PRECISION NOT NULL DEFAULT 0,
    encantamento INTEGER          NOT NULL DEFAULT 0,
    dono         INTEGER          NOT NULL REFERENCES forgeiro(id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS idx_equipamento_dono ON equipamento(dono);

-- Inventario: uma linha por personagem; uma coluna para cada minerio
-- (o nome da coluna e o nome do minerio sem acento e em minusculas),
-- mais madeira e dinheiro.
CREATE TABLE IF NOT EXISTS inventario (
    id         INTEGER PRIMARY KEY REFERENCES forgeiro(id) ON DELETE CASCADE,
    dinheiro   INTEGER NOT NULL DEFAULT 0,
    madeira    INTEGER NOT NULL DEFAULT 0,
    pedra      INTEGER NOT NULL DEFAULT 0,
    ferro      INTEGER NOT NULL DEFAULT 0,
    prata      INTEGER NOT NULL DEFAULT 0,
    ouro       INTEGER NOT NULL DEFAULT 0,
    platina    INTEGER NOT NULL DEFAULT 0,
    rubi       INTEGER NOT NULL DEFAULT 0,
    geloide    INTEGER NOT NULL DEFAULT 0,   -- Geloide (Gelóide)
    esmeralda  INTEGER NOT NULL DEFAULT 0,
    vulcanite  INTEGER NOT NULL DEFAULT 0,
    organilite INTEGER NOT NULL DEFAULT 0,
    foxurus    INTEGER NOT NULL DEFAULT 0,   -- Foxurus (Fóxurus)
    raionita   INTEGER NOT NULL DEFAULT 0,
    diamante   INTEGER NOT NULL DEFAULT 0,
    aurius     INTEGER NOT NULL DEFAULT 0,
    lavita     INTEGER NOT NULL DEFAULT 0,
    magnetar   INTEGER NOT NULL DEFAULT 0,
    divinus    INTEGER NOT NULL DEFAULT 0
);

-- Ambientes (usada por AmbienteDAO)
CREATE TABLE IF NOT EXISTS ambiente (
    id_amb     INTEGER      PRIMARY KEY,
    nome_amb   VARCHAR(100) NOT NULL,
    descricao  TEXT,
    minerios   TEXT,
    nivel_min  INTEGER      NOT NULL DEFAULT 1
);




*/
}
