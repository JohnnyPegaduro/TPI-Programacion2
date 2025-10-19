USE tpi_prog2;

INSERT INTO paciente(eliminado, nombre, apellido, dni, fecha_nacimiento)
VALUES (0,'María','Lopez','40111222','1990-04-10'),
       (0,'Carlos','Suarez','37222444','1985-12-01');

INSERT INTO historia_clinica(eliminado, nro_historia, grupo_sanguineo, antecedentes, medicacion_actual, observaciones, fecha_apertura, paciente_id)
VALUES (0,'HC-0001','O+','Asma infantil','Salbutamol','Controles regulares','2022-03-10',1),
       (0,'HC-0002','A-','Sin antecedentes','-','-','2021-09-01',2);


