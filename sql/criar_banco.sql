-- Script para Microsoft SQL Server (T-SQL)
-- Cria o banco de dados AcademiaDB e a tabela Aluno

IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = N'AcademiaDB')
BEGIN
    CREATE DATABASE AcademiaDB;
END
GO

USE AcademiaDB;
GO

IF OBJECT_ID(N'dbo.Aluno', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Aluno (
        id       INT IDENTITY(1,1) PRIMARY KEY,
        nome     NVARCHAR(150) NOT NULL,
        idade    INT NOT NULL,
        peso DECIMAL(5,2) NOT NULL,
        altura DECIMAL(4,2) NOT NULL,
        objetivo NVARCHAR(255) NOT NULL
    );
END
GO
