CREATE DATABASE IF NOT EXISTS tpi_prog2
  CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE tpi_prog2;

DROP TABLE IF EXISTS historia_clinica;
DROP TABLE IF EXISTS paciente;

CREATE TABLE paciente(
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  eliminado BOOLEAN NOT NULL DEFAULT 0,
  nombre VARCHAR(80) NOT NULL,
  apellido VARCHAR(80) NOT NULL,
  dni VARCHAR(15) NOT NULL UNIQUE,
  fecha_nacimiento DATE
);

CREATE TABLE historia_clinica(
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  eliminado BOOLEAN NOT NULL DEFAULT 0,
  nro_historia VARCHAR(20) UNIQUE,
  grupo_sanguineo ENUM('A+','A-','B+','B-','AB+','AB-','O+','O-'),
  antecedentes TEXT,
  medicacion_actual TEXT,
  observaciones TEXT,
  fecha_apertura DATE,
  paciente_id BIGINT NOT NULL UNIQUE,
  CONSTRAINT fk_hc_paciente FOREIGN KEY (paciente_id)
    REFERENCES paciente(id) ON DELETE CASCADE
);


