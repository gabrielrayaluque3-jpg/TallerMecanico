INSERT INTO cliente
(id_cliente, dni, nombre, apellidos, telefono, email)
VALUES
(1, '12345678Z', 'Juan', 'Garcia Lopez', '600000001', 'juan@example.com'),
(2, '87654321X', 'Maria', 'Perez Ruiz', '600000002', 'maria@example.com'),
(3, '11111111H', 'Carlos', 'Martin Gomez', '600000003', 'carlos@example.com'),
(4, '22222222J', 'Laura', 'Sanchez Diaz', '600000004', 'laura@example.com'),
(5, '33333333P', 'Antonio', 'Romero Gil', '600000005', 'antonio@example.com'),
(6, '44444444A', 'Carmen', 'Torres Molina', '600000006', 'carmen@example.com'),
(7, '55555555K', 'Pedro', 'Jimenez Castro', '600000007', 'pedro@example.com'),
(8, '66666666Q', 'Lucia', 'Moreno Vargas', '600000008', 'lucia@example.com'),
(9, '77777777B', 'Javier', 'Navarro Ortiz', '600000009', NULL),
(10, '88888888Y', 'Ana', 'Fernandez Leon', '600000010', 'ana@example.com'),
(11, '99999999R', 'David', 'Muñoz Reyes', '600000011', NULL),
(12, '11223344B', 'Elena', 'Castillo Ramos', '600000012', 'elena@example.com'),
(13, '22334455S', 'Miguel', 'Delgado Cruz', '600000013', 'miguel@example.com'),
(14, '33445566P', 'Paula', 'Serrano Vega', '600000014', NULL),
(15, '44556677E', 'Pablo', 'Rubio Medina', '600000015', 'pablo@example.com');


-- ==========================================
-- MECANICOS
-- ==========================================

INSERT INTO mecanico
(id_mecanico, nombre, apellidos, especialidad)
VALUES
(1, 'Alberto', 'Ruiz Garcia', 'Motor'),
(2, 'Francisco', 'Lopez Martin', 'Electricidad'),
(3, 'Manuel', 'Perez Torres', 'Frenos'),
(4, 'Rafael', 'Sanchez Romero', 'Transmision'),
(5, 'Cristina', 'Gomez Diaz', 'Mantenimiento'),
(6, 'Alejandro', 'Castro Molina', 'Suspension'),
(7, 'Isabel', 'Vargas Leon', 'Electricidad'),
(8, 'Daniel', 'Ortiz Reyes', 'Motor');


-- ==========================================
-- RECAMBIOS
-- ==========================================

INSERT INTO recambio
(id_recambio, nombre, referencia, precio, stock)
VALUES
(1, 'Filtro de aceite', 'FIL-001', 12.50, 45),
(2, 'Filtro de aire', 'FIL-002', 18.90, 30),
(3, 'Filtro de combustible', 'FIL-003', 25.00, 15),
(4, 'Aceite de motor 5L', 'ACE-001', 42.50, 50),
(5, 'Pastillas de freno delanteras', 'FRE-001', 55.00, 20),
(6, 'Pastillas de freno traseras', 'FRE-002', 48.00, 12),
(7, 'Disco de freno', 'FRE-003', 65.00, 16),
(8, 'Bateria 60Ah', 'BAT-001', 95.00, 5),
(9, 'Bateria 75Ah', 'BAT-002', 125.00, 3),
(10, 'Bujia', 'MOT-001', 8.50, 60),
(11, 'Correa de distribucion', 'MOT-002', 85.00, 8),
(12, 'Bomba de agua', 'MOT-003', 110.00, 6),
(13, 'Amortiguador delantero', 'SUS-001', 135.00, 10),
(14, 'Amortiguador trasero', 'SUS-002', 115.00, 4),
(15, 'Kit de embrague', 'TRA-001', 250.00, 3),
(16, 'Alternador', 'ELE-001', 210.00, 2),
(17, 'Motor de arranque', 'ELE-002', 180.00, 0),
(18, 'Liquido refrigerante', 'LIQ-001', 15.00, 40),
(19, 'Liquido de frenos', 'LIQ-002', 12.00, 25),
(20, 'Neumatico 205/55 R16', 'NEU-001', 85.00, 24),
(21, 'Escobilla limpiaparabrisas', 'ACC-001', 14.50, 35),
(22, 'Bombilla H7', 'ELE-003', 9.00, 30),
(23, 'Radiador', 'MOT-004', 175.00, 0),
(24, 'Sensor de temperatura', 'ELE-004', 35.00, 7),
(25, 'Compresor aire acondicionado', 'CLI-001', 320.00, 2);


-- ==========================================
-- VEHICULOS
-- ==========================================

INSERT INTO vehiculo
(id_vehiculo, id_cliente, matricula, marca, modelo, kilometraje)
VALUES
(1, 1, '1234BCD', 'SEAT', 'Ibiza', 85000),
(2, 1, '5678FGH', 'Volkswagen', 'Golf', 145000),
(3, 2, '9012JKL', 'Renault', 'Clio', 65000),
(4, 2, '3456MNP', 'Peugeot', '308', 120000),
(5, 3, '7890RST', 'BMW', '320d', 210000),
(6, 4, '1122VWX', 'Audi', 'A3', 95000),
(7, 5, '3344YZZ', 'Ford', 'Focus', 180000),
(8, 5, '5566BBB', 'Nissan', 'Terrano', 280000),
(9, 6, '7788CCC', 'Toyota', 'Corolla', 45000),
(10, 7, '9900DDD', 'Opel', 'Corsa', 75000),
(11, 8, '1357FFF', 'Mercedes', 'Clase A', 110000),
(12, 9, '2468GGG', 'SEAT', 'Leon', 160000),
(13, 10, '3691HHH', 'Volkswagen', 'Polo', 55000),
(14, 11, '4826JJJ', 'Renault', 'Megane', 135000),
(15, 12, '5739KKK', 'Ford', 'Fiesta', 90000),
(16, 13, '6842LLL', 'Hyundai', 'i30', 70000),
(17, 1, '7953MMM', 'Toyota', 'Yaris', 25000),
(18, 3, '8164NNN', 'BMW', '118d', 130000),
(19, 6, '9275PPP', 'SEAT', 'Arona', 15000),
(20, 10, '1386RRR', 'Kia', 'Sportage', 35000);


-- ==========================================
-- REPARACIONES
-- ==========================================

INSERT INTO reparacion
(id_reparacion, id_vehiculo, id_mecanico, fecha_entrada,
 fecha_salida, descripcion, estado, coste_mano_obra)
VALUES
(1, 1, 5, '2026-01-10', '2026-01-10',
 'Cambio de aceite y filtros', 'FINALIZADA', 45.00),

(2, 2, 3, '2026-01-15', '2026-01-16',
 'Sustitucion de pastillas y discos de freno', 'FINALIZADA', 90.00),

(3, 3, 2, '2026-02-02', '2026-02-03',
 'Sustitucion de bateria', 'FINALIZADA', 35.00),

(4, 4, 1, '2026-02-10', '2026-02-13',
 'Cambio de distribucion y bomba de agua', 'FINALIZADA', 280.00),

(5, 5, 4, '2026-02-20', '2026-02-24',
 'Sustitucion del embrague', 'FINALIZADA', 350.00),

(6, 6, 6, '2026-03-01', '2026-03-03',
 'Cambio de amortiguadores delanteros', 'FINALIZADA', 150.00),

(7, 7, 5, '2026-03-08', '2026-03-08',
 'Revision general del vehiculo', 'FINALIZADA', 60.00),

(8, 8, 1, '2026-03-15', '2026-03-18',
 'Reparacion del sistema de refrigeracion', 'FINALIZADA', 180.00),

(9, 9, 5, '2026-04-02', '2026-04-02',
 'Mantenimiento periodico', 'FINALIZADA', 50.00),

(10, 10, 2, '2026-04-12', '2026-04-13',
 'Reparacion del sistema de iluminacion', 'FINALIZADA', 40.00),

(11, 1, 3, '2026-05-05', '2026-05-06',
 'Cambio de pastillas de freno', 'FINALIZADA', 65.00),

(12, 2, 1, '2026-05-10', '2026-05-12',
 'Sustitucion de bujias', 'FINALIZADA', 80.00),

(13, 11, 2, '2026-05-20', '2026-05-22',
 'Sustitucion del alternador', 'FINALIZADA', 120.00),

(14, 12, 4, '2026-06-01', '2026-06-05',
 'Reparacion de la transmision', 'FINALIZADA', 450.00),

(15, 13, 5, '2026-06-15', '2026-06-15',
 'Cambio de aceite y filtro', 'FINALIZADA', 45.00),

(16, 14, 6, '2026-07-01', '2026-07-03',
 'Sustitucion de amortiguadores traseros', 'FINALIZADA', 130.00),

(17, 15, 3, '2026-07-12', '2026-07-13',
 'Cambio de liquido de frenos', 'FINALIZADA', 55.00),

(18, 5, 1, '2026-08-03', '2026-08-06',
 'Reparacion del motor', 'FINALIZADA', 600.00),

(19, 8, 6, '2026-08-15', '2026-08-17',
 'Sustitucion de amortiguadores', 'FINALIZADA', 200.00),

(20, 3, 5, '2026-09-01', '2026-09-01',
 'Cambio de neumaticos', 'FINALIZADA', 60.00),

(21, 4, 7, '2026-09-15', '2026-09-16',
 'Diagnostico electronico', 'FINALIZADA', 75.00),

(22, 6, 7, '2026-10-02', '2026-10-03',
 'Sustitucion del sensor de temperatura', 'FINALIZADA', 55.00),

(23, 7, 3, '2026-10-10', '2026-10-11',
 'Reparacion del sistema de frenado', 'FINALIZADA', 110.00),

(24, 9, 5, '2026-11-02', '2026-11-02',
 'Revision de mantenimiento', 'FINALIZADA', 40.00),

(25, 16, 2, '2026-11-15', '2026-11-16',
 'Cambio de bateria', 'FINALIZADA', 35.00),

(26, 18, 1, '2026-11-20', NULL,
 'Averia en el motor', 'EN_REPARACION', 300.00),

(27, 1, 3, '2026-11-25', NULL,
 'Problemas en el sistema de frenado', 'EN_REPARACION', 85.00),

(28, 8, 4, '2026-12-01', NULL,
 'Problemas en la caja de cambios', 'PENDIENTE', 0.00),

(29, 12, 2, '2026-12-01', NULL,
 'Fallo en el sistema electrico', 'PENDIENTE', 0.00),

(30, 11, 7, '2026-12-02', NULL,
 'Problemas de arranque', 'EN_REPARACION', 90.00),

(31, 5, 6, '2026-12-02', NULL,
 'Ruido en la suspension', 'PENDIENTE', 0.00),

(32, 2, 5, '2026-12-03', NULL,
 'Revision y mantenimiento general', 'EN_REPARACION', 50.00),

(33, 14, 1, '2026-12-03', NULL,
 'Perdida de liquido refrigerante', 'PENDIENTE', 0.00),

(34, 17, 5, '2026-12-04', NULL,
 'Primera revision del vehiculo', 'PENDIENTE', 0.00),

(35, 10, 7, '2026-12-04', NULL,
 'Diagnostico de fallo electrico', 'PENDIENTE', 0.00);


-- ==========================================
-- DETALLES DE REPARACION
-- ==========================================

INSERT INTO detalle_reparacion
(id_reparacion, id_recambio, cantidad, precio_unitario)
VALUES
(1, 1, 1, 11.50),
(1, 2, 1, 17.50),
(1, 4, 1, 39.00),

(2, 5, 1, 52.00),
(2, 7, 2, 60.00),
(2, 19, 1, 12.00),

(3, 8, 1, 90.00),

(4, 11, 1, 80.00),
(4, 12, 1, 105.00),
(4, 18, 2, 14.00),

(5, 15, 1, 240.00),

(6, 13, 2, 130.00),

(7, 1, 1, 12.50),
(7, 2, 1, 18.90),
(7, 3, 1, 25.00),
(7, 4, 1, 42.50),

(8, 12, 1, 110.00),
(8, 18, 2, 15.00),

(9, 1, 1, 12.50),
(9, 4, 1, 42.50),

(10, 22, 2, 9.00),

(11, 5, 1, 55.00),
(11, 6, 1, 48.00),

(12, 10, 4, 8.50),

(13, 16, 1, 210.00),

(14, 15, 1, 250.00),

(15, 1, 1, 12.50),
(15, 4, 1, 42.50),

(16, 14, 2, 115.00),

(17, 19, 2, 12.00),

(18, 10, 4, 8.50),
(18, 11, 1, 85.00),
(18, 12, 1, 110.00),
(18, 4, 1, 42.50),
(18, 18, 2, 15.00),

(19, 13, 2, 135.00),
(19, 14, 2, 115.00),

(20, 20, 4, 85.00),

(22, 24, 1, 35.00),

(23, 5, 1, 55.00),
(23, 7, 2, 65.00),
(23, 19, 1, 12.00),

(24, 1, 1, 12.50),
(24, 2, 1, 18.90),
(24, 4, 1, 42.50),
(24, 21, 2, 14.50),

(25, 9, 1, 125.00),

(26, 10, 4, 8.50),
(26, 11, 1, 85.00),

(27, 5, 1, 55.00),
(27, 7, 2, 65.00),

(30, 8, 1, 95.00),

(32, 1, 1, 12.50),
(32, 2, 1, 18.90),
(32, 4, 1, 42.50);
