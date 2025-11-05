CREATE DATABASE EscolaDB;

USE EscolaDB;

CREATE TABLE Cadastro (
    cpf VARCHAR(14) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    idade INT NOT NULL,
    ra VARCHAR(20) NOT NULL
);

select * from cadastro