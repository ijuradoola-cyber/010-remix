USE a010;

CREATE TABLE historico_borrados_consultas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tabla_afectada VARCHAR(50),
    fecha_borrado DATETIME,
    cod_consulta VARCHAR(10),
    idioma VARCHAR(50),
    fecha DATETIME,
    dni_usuario VARCHAR(9),
    cod_tema VARCHAR(10)
);

CREATE TABLE historico_actualizados_consultas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tabla_afectada VARCHAR(50),
    fecha_actualizado DATETIME,
    cod_consulta VARCHAR(10),
    idioma VARCHAR(50),
    fecha DATETIME,
    dni_usuario VARCHAR(9),
    cod_tema VARCHAR(10)
);

DELIMITER $$

DROP TRIGGER IF EXISTS trigger_historico_borrados_consultas$$

CREATE TRIGGER trigger_historico_borrados_consultas
AFTER DELETE
ON consultas FOR EACH ROW
BEGIN
    INSERT INTO historico_borrados_consultas (tabla_afectada, fecha_borrado, cod_consulta,
     idioma, fecha, dni_usuario, cod_tema)
    VALUES ('consultas', NOW(), OLD.cod_consulta, OLD.idioma, OLD.fecha, OLD.dni_usuario, OLD.cod_tema);
END$$

DROP TRIGGER IF EXISTS trigger_historico_actualizados_consultas$$

CREATE TRIGGER trigger_historico_actualizados_consultas
AFTER UPDATE
ON consultas FOR EACH ROW
BEGIN
    INSERT INTO historico_actualizados_consultas (tabla_afectada, fecha_actualizado, cod_consulta,
     idioma, fecha, dni_usuario, cod_tema)
    VALUES ('consultas', NOW(), OLD.cod_consulta, OLD.idioma, OLD.fecha, OLD.dni_usuario, OLD.cod_tema);
END$$

DELIMITER ;