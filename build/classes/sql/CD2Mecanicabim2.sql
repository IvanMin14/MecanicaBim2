USE mecanica_in4cm;

-- =========================
-- CLIENTES
-- =========================
INSERT INTO clientes VALUES
(1,'Carlos Perez','Zona 1'),
(2,'Enzo Ramirez','Zona 2'),
(3,'Luis Gomez','Zona 3'),
(4,'Mario Lopez','Zona 4'),
(5,'Andrea Diaz','Zona 5'),
(6,'Jose Castillo','Zona 6'),
(7,'Ana Morales','Zona 7'),
(8,'Kevin Reyes','Zona 8'),
(9,'Sofia Martinez','Zona 9'),
(10,'Pedro Sanchez','Zona 10');

-- =========================
-- VEHICULOS
-- =========================
INSERT INTO vehiculos VALUES
('P001ABC','Toyota','Corolla','Blanco'),
('P002ABC','Honda','Civic','Negro'),
('P003ABC','Chevrolet','Impala 1967','Negro'),
('P004ABC','Ford','Mustang','Rojo'),
('P005ABC','Mazda','CX5','Gris'),
('P006ABC','Nissan','Sentra','Azul'),
('P007ABC','Hyundai','Elantra','Plateado'),
('P008ABC','Kia','Sportage','Blanco'),
('P009ABC','BMW','X5','Negro'),
('P010ABC','Mercedes','C200','Azul');

-- =========================
-- MECANICOS
-- =========================
INSERT INTO mecanicos VALUES
(1,'Senior','Juan Lopez'),
(2,'Junior','Mario Perez'),
(3,'Experto','Luis Morales'),
(4,'Intermedio','Carlos Reyes'),
(5,'Senior','Pedro Castillo'),
(6,'Junior','Andres Flores'),
(7,'Experto','Miguel Ruiz'),
(8,'Intermedio','Fernando Diaz'),
(9,'Senior','Jose Martinez'),
(10,'Junior','Oscar Leon');

-- =========================
-- ORDENES
-- =========================
INSERT INTO ordenes VALUES
(1,250.00,'Cambio de aceite'),
(2,500.00,'Cambio de frenos'),
(3,800.00,'Pintura general'),
(4,1200.00,'Reparacion motor'),
(5,300.00,'Cambio de bateria'),
(6,450.00,'Alineacion'),
(7,700.00,'Balanceo'),
(8,1500.00,'Transmision'),
(9,600.00,'Cambio de llantas'),
(10,350.00,'Revision electrica');

-- =========================
-- ORDEN SERVICIO
-- =========================
INSERT INTO orden_servicio (fecha_ingreso, presupuesto) VALUES
('2026-01-01',500.00),
('2026-01-02',650.00),
('2026-01-03',700.00),
('2026-01-04',1200.00),
('2026-01-05',300.00);

-- =========================
-- VEHICULO_CLIENTE
-- =========================
INSERT INTO vehiculo_cliente (cedula, placa)
SELECT c.cedula, v.placa
FROM clientes c
JOIN vehiculos v
WHERE c.cedula BETWEEN 1 AND 10
  AND v.placa IN (
    'P001ABC','P002ABC','P003ABC','P004ABC','P005ABC',
    'P006ABC','P007ABC','P008ABC','P009ABC','P010ABC'
  )
LIMIT 10;

-- =========================
-- VEHICULO_MECANICO
-- =========================
INSERT INTO vehiculo_mecanico (placa, num_empleado) VALUES
('P001ABC',1),
('P002ABC',2),
('P003ABC',3),
('P004ABC',4),
('P005ABC',5),
('P006ABC',6),
('P007ABC',7),
('P008ABC',8),
('P009ABC',9),
('P010ABC',10);

-- =========================
-- PROCEDIMIENTO
-- =========================
DELIMITER //

CREATE PROCEDURE sp_insertar_orden_servicio(
    IN p_fecha DATE,
    IN p_presupuesto DECIMAL(10,2)
)
BEGIN
    INSERT INTO orden_servicio(fecha_ingreso, presupuesto)
    VALUES (p_fecha, p_presupuesto);
END //

DELIMITER ;

-- =========================
-- CALLS
-- =========================
CALL sp_insertar_orden_servicio('2026-02-01',500.00);
CALL sp_insertar_orden_servicio('2026-02-02',650.00);
CALL sp_insertar_orden_servicio('2026-02-03',700.00);

-- =========================
-- VISTAS
-- =========================

CREATE VIEW vista_clientes AS SELECT * FROM clientes;
CREATE VIEW vista_vehiculos AS SELECT * FROM vehiculos;
CREATE VIEW vista_mecanicos AS SELECT * FROM mecanicos;
CREATE VIEW vista_ordenes AS SELECT * FROM ordenes;

-- CLIENTE VEHICULO
CREATE VIEW vista_cliente_vehiculo AS
SELECT
    c.nombre_cliente,
    v.marca,
    v.modelo,
    v.placa
FROM vehiculo_cliente vc
INNER JOIN clientes c ON vc.cedula = c.cedula
INNER JOIN vehiculos v ON vc.placa = v.placa;

-- VEHICULO MECANICO
CREATE VIEW vista_vehiculo_mecanico AS
SELECT
    v.placa,
    v.marca,
    v.modelo,
    m.nombre_mecanico,
    m.nivel_tecnico
FROM vehiculo_mecanico vm
INNER JOIN vehiculos v ON vm.placa = v.placa
INNER JOIN mecanicos m ON vm.num_empleado = m.num_empleado;

-- GENERAL
CREATE VIEW vista_general_taller AS
SELECT
    c.nombre_cliente,
    v.marca,
    v.modelo,
    m.nombre_mecanico,
    m.nivel_tecnico
FROM vehiculo_cliente vc
INNER JOIN clientes c ON vc.cedula = c.cedula
INNER JOIN vehiculos v ON vc.placa = v.placa
INNER JOIN vehiculo_mecanico vm ON v.placa = vm.placa
INNER JOIN mecanicos m ON vm.num_empleado = m.num_empleado;