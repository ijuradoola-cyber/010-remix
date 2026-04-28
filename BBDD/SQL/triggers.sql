USE a010;

CREATE TABLE historico_borrados_temas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tabla_afectada VARCHAR(50),
    fecha DATETIME,
    nombre VARCHAR(70),
    tipo VARCHAR(15)
);

CREATE TABLE historico_actualizados_temas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tabla_afectada VARCHAR(50),
    fecha DATETIME,
    nombre VARCHAR(70),
    tipo VARCHAR(15)
);

DELIMITER $$

DROP TRIGGER IF EXISTS trigger_historico_borrados_temas$$

CREATE TRIGGER trigger_historico_borrados_temas
AFTER DELETE
ON temas FOR EACH ROW
BEGIN
    INSERT INTO historico_borrados_temas (tabla_afectada, fecha, nombre, tipo)
    VALUES ('temas', NOW(), OLD.nombre, OLD.tipo);
END$$

DROP TRIGGER IF EXISTS trigger_historico_actualizados_temas$$

CREATE TRIGGER trigger_historico_actualizados_temas
AFTER UPDATE
ON temas FOR EACH ROW
BEGIN
    INSERT INTO historico_actualizados_temas (tabla_afectada, fecha, nombre, tipo)
    VALUES ('temas', NOW(), OLD.nombre, OLD.tipo);
END$$

DELIMITER ;