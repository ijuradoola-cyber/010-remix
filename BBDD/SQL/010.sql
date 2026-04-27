DROP DATABASE IF EXISTS a010;
CREATE DATABASE IF NOT EXISTS a010;

USE a010;

CREATE TABLE Usuarios (
    DNI VARCHAR(9) PRIMARY KEY,
    Nombre VARCHAR(50),
    Apellidos VARCHAR(150),
    Username VARCHAR(50),
    Contrasena VARCHAR(50),
    Telefono VARCHAR(20),
    Direccion VARCHAR(100),
    Correo VARCHAR(100),
    Rol VARCHAR(20)
);

CREATE TABLE Tema(
    Nombre VARCHAR(70) PRIMARY KEY,
    Tipo VARCHAR(15)
);

CREATE TABLE Consulta(
    Cod_Consulta VARCHAR(10) PRIMARY KEY,
    Idioma VARCHAR(50),
    Fecha VARCHAR(10),
    Hora VARCHAR(5),
    Tema VARCHAR(15),
    Departameto VARCHAR(70)
);