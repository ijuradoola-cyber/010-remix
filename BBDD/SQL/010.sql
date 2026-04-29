DROP DATABASE IF EXISTS a010;
CREATE DATABASE IF NOT EXISTS a010;

USE a010;

CREATE TABLE usuarios (
    dni VARCHAR(9) PRIMARY KEY,
    nombre VARCHAR(50),
    apellidos VARCHAR(150),
    username VARCHAR(50),
    contrasena VARCHAR(50),
    telefono VARCHAR(20),
    direccion VARCHAR(100),
    correo VARCHAR(100),
    rol VARCHAR(20)
);

CREATE TABLE temas(
    cod_tema VARCHAR(10) PRIMARY KEY,
    nombre VARCHAR(70),
    tipo VARCHAR(15)
);

CREATE TABLE consultas(
    cod_consulta VARCHAR(10) PRIMARY KEY,
    idioma VARCHAR(50),
    fecha DATETIME,
    dni_usuario VARCHAR(9),
    cod_tema VARCHAR(10),
    CONSTRAINT fk_usuario FOREIGN KEY (dni_usuario) REFERENCES usuarios(dni),
    CONSTRAINT fk_tema FOREIGN KEY (cod_tema) REFERENCES temas(cod_tema)
);