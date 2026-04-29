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

DELIMITER ;

CALL procedimiento();