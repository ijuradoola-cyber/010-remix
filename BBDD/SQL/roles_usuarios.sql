DROP ROLE IF EXISTS 'rol_insert_select', 'rol_todo';
CREATE ROLE 'rol_insert_select', 'rol_todo';

GRANT ALL ON a010.* TO 'rol_todo';
GRANT INSERT, SELECT ON a010.consultas TO 'rol_insert_select';

DROP USER IF EXISTS admin;
CREATE USER admin@'%' IDENTIFIED BY 'password1'; /* % Para que se conecte desde cualquier lugar */
DROP USER IF EXISTS trabajador;
CREATE USER trabajador@'%' IDENTIFIED BY 'password2';

GRANT 'rol_todo' TO admin@'%';
GRANT 'rol_insert_select' TO trabajador@'%';