USE tpi_prog2;
INSERT INTO empleado(eliminado, nombre, apellido, dni, email, fecha_ingreso, area)
VALUES (0,'Ana','Pérez','40111222','ana@example.com','2022-03-10','Sistemas'),
       (0,'Luis','Gómez','37222444','luis@example.com','2021-09-01','RRHH');
INSERT INTO legajo(eliminado, nro_legajo, categoria, estado, fecha_alta, observaciones, empleado_id)
VALUES (0,'LEG-0001','SR','ACTIVO','2022-03-10','Ingreso por concurso',1),
       (0,'LEG-0002','JR','INACTIVO','2021-09-01','Licencia sin goce',2);
