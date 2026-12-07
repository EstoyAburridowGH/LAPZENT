CREATE DATABASE IF NOT EXISTS LAPZENT
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE LAPZENT;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS Diagnostico;
DROP TABLE IF EXISTS Servicio;
DROP TABLE IF EXISTS Equipo;
DROP TABLE IF EXISTS Cliente;
DROP TABLE IF EXISTS Usuario;
DROP TABLE IF EXISTS Rol;
DROP TABLE IF EXISTS EstadoAtencion;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE Rol (
    idRol  INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(30) NOT NULL UNIQUE
) ENGINE = InnoDB;

CREATE TABLE Usuario (
    idUsuario INT AUTO_INCREMENT PRIMARY KEY,
    usuario   VARCHAR(30)  NOT NULL UNIQUE,
    clave     VARCHAR(100) NOT NULL,
    nombres   VARCHAR(60)  NOT NULL,
    apellidos VARCHAR(60)  NOT NULL,
    idRol     INT          NOT NULL,
    estado    CHAR(1)      NOT NULL DEFAULT 'A',
    CONSTRAINT fk_usuario_rol FOREIGN KEY (idRol) REFERENCES Rol (idRol)
) ENGINE = InnoDB;

CREATE TABLE Cliente (
    idCliente INT AUTO_INCREMENT PRIMARY KEY,
    documento VARCHAR(15) NOT NULL UNIQUE,
    nombres   VARCHAR(60) NOT NULL,
    apellidos VARCHAR(60) NOT NULL,
    telefono  VARCHAR(15),
    correo    VARCHAR(80),
    estado    CHAR(1)     NOT NULL DEFAULT 'A'
) ENGINE = InnoDB;

CREATE TABLE Equipo (
    idEquipo  INT AUTO_INCREMENT PRIMARY KEY,
    idCliente INT NOT NULL,
    tipo      VARCHAR(30) NOT NULL,
    marca     VARCHAR(40) NOT NULL,
    modelo    VARCHAR(40),
    serie     VARCHAR(50) UNIQUE,
    estado    CHAR(1)     NOT NULL DEFAULT 'A',
    CONSTRAINT fk_equipo_cliente FOREIGN KEY (idCliente) REFERENCES Cliente (idCliente)
) ENGINE = InnoDB;

CREATE TABLE EstadoAtencion (
    idEstado INT AUTO_INCREMENT PRIMARY KEY,
    nombre   VARCHAR(30) NOT NULL UNIQUE
) ENGINE = InnoDB;

CREATE TABLE Servicio (
    idServicio     INT AUTO_INCREMENT PRIMARY KEY,
    idEquipo       INT          NOT NULL,
    idTecnico      INT          NOT NULL,
    idEstado       INT          NOT NULL,
    fallaReportada VARCHAR(300) NOT NULL,
    fechaIngreso   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fechaEntrega   DATETIME     NULL,
    CONSTRAINT fk_servicio_equipo  FOREIGN KEY (idEquipo)  REFERENCES Equipo (idEquipo),
    CONSTRAINT fk_servicio_tecnico FOREIGN KEY (idTecnico) REFERENCES Usuario (idUsuario),
    CONSTRAINT fk_servicio_estado  FOREIGN KEY (idEstado)  REFERENCES EstadoAtencion (idEstado),
    INDEX idx_servicio_fecha (fechaIngreso),
    INDEX idx_servicio_estado (idEstado),
    INDEX idx_servicio_tecnico (idTecnico)
) ENGINE = InnoDB;

CREATE TABLE Diagnostico (
    idDiagnostico   INT AUTO_INCREMENT PRIMARY KEY,
    idServicio      INT          NOT NULL,
    descripcion     VARCHAR(500) NOT NULL,
    accionRealizada VARCHAR(500) NULL,
    fecha           DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_diagnostico_servicio FOREIGN KEY (idServicio) REFERENCES Servicio (idServicio)
) ENGINE = InnoDB;
