-- Iván Ramirez - 2026058 - IN4CM

CREATE DATABASE IF NOT EXISTS mecanica_in4cm;
USE mecanica_in4cm;

-- TABLA CLIENTES
CREATE TABLE clientes (
    cedula BIGINT PRIMARY KEY,
    nombre_cliente VARCHAR(100) NOT NULL,
    direccion TEXT
);

INSERT INTO clientes (cedula, nombre_cliente)
VALUES (2, 'Enzo');

-- TABLA VEHICULOS
CREATE TABLE vehiculos (
    placa VARCHAR(20) PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    color VARCHAR(30) NOT NULL
);

INSERT INTO vehiculos (placa, marca, modelo, color)
VALUES ('P123ABC', 'Chevrolet', 'Impala 1967', 'Negro');

-- TABLA MECANICOS
CREATE TABLE mecanicos (
    num_empleado INT PRIMARY KEY,
    nombre_mecanico VARCHAR(100) NOT NULL,
    nivel_tecnico VARCHAR(100)
);

-- TABLA ORDENES
CREATE TABLE ordenes (
    codigo BIGINT PRIMARY KEY,
    nombre_orden VARCHAR(150) NOT NULL,
    precio_unitario DECIMAL(12,2) NOT NULL
);

-- TABLA ORDEN_SERVICIO
CREATE TABLE orden_servicio (
    id_orden_servicio INT AUTO_INCREMENT PRIMARY KEY,
    fecha_ingreso DATE NOT NULL,
    presupuesto DECIMAL(10,2) NOT NULL
);

-- RELACION CLIENTE - VEHICULO
CREATE TABLE vehiculo_cliente (
    id_vehiculo_cliente INT AUTO_INCREMENT PRIMARY KEY,
    cedula BIGINT NOT NULL,
    placa VARCHAR(20) NOT NULL,

    CONSTRAINT fk_vc_cliente
        FOREIGN KEY (cedula)
        REFERENCES clientes(cedula),

    CONSTRAINT fk_vc_vehiculo
        FOREIGN KEY (placa)
        REFERENCES vehiculos(placa)
);

-- RELACION VEHICULO - MECANICO
CREATE TABLE vehiculo_mecanico (
    id_trabajo INT AUTO_INCREMENT PRIMARY KEY,
    placa VARCHAR(20) NOT NULL,
    num_empleado INT NOT NULL,

    CONSTRAINT fk_vm_vehiculo
        FOREIGN KEY (placa)
        REFERENCES vehiculos(placa),

    CONSTRAINT fk_vm_mecanico
        FOREIGN KEY (num_empleado)
        REFERENCES mecanicos(num_empleado)
);

   