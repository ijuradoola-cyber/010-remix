USE a010;

DELIMITER $$
DROP PROCEDURE IF EXISTS procedimiento$$
CREATE PROCEDURE procedimiento()
BEGIN
SELECT * FROM consultas;

INSERT INTO consultas (cod_consulta, idioma, fecha, dni_usuario, cod_tema)
VALUES ('A000000000', 'Espanol', '2026-04-24 11:33:54', '34567890C', 'A000000039');

SELECT * FROM consultas;

UPDATE consultas SET idioma = "Euskera" WHERE cod_consulta = "A000000000";

SELECT * FROM consultas;

DELETE FROM consultas WHERE cod_consulta = "A000000000";

SELECT * FROM consultas;
END$$

DROP PROCEDURE IF EXISTS procedimiento2$$
CREATE PROCEDURE procedimiento2()
BEGIN
SELECT * FROM usuarios;

INSERT INTO usuarios (dni, nombre, apellidos, username, contrasena, telefono, direccion, correo, rol)
VALUES 
('87654321S', 'Iker', 'Casillas Ramos', 'Iker', 'pass1234', '600111223', 'Calle Mayor 3', 'iker@mail.com', '1');

SELECT * FROM usuarios;

UPDATE usuarios SET nombre = "Anderson" WHERE dni = "87654321S";

SELECT * FROM usuarios;

DELETE FROM usuarios WHERE dni = "87654321S";

SELECT * FROM usuarios;
END$$

DELIMITER ;

CALL procedimiento();
CALL procedimiento2();