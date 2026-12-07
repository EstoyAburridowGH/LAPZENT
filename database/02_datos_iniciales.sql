USE LAPZENT;

INSERT INTO Rol (nombre) VALUES
    ('Administrador'),
    ('Recepcionista'),
    ('Tecnico');

INSERT INTO EstadoAtencion (nombre) VALUES
    ('Recibido'),
    ('En diagnostico'),
    ('En reparacion'),
    ('Listo para entrega'),
    ('Entregado');

INSERT INTO Usuario (usuario, clave, nombres, apellidos, idRol) VALUES
    ('admin',      'admin123',    'Administrador', 'Sistema',  1),
    ('recepcion',  'recepcion123','Lucia',         'Torres',   2),
    ('juan.tecnico','tecnico123', 'Juan',          'Ramirez',  3),
    ('maria.tecnico','tecnico123','Maria',         'Flores',   3);

INSERT INTO Cliente (documento, nombres, apellidos, telefono, correo) VALUES
    ('45678912', 'Carlos', 'Mendoza Rios',   '987654321', 'carlos.mendoza@correo.com'),
    ('41234567', 'Ana',    'Paredes Luna',   '912345678', 'ana.paredes@correo.com'),
    ('70123456', 'Luis',   'Quispe Huaman',  '998877665', 'luis.quispe@correo.com');

INSERT INTO Equipo (idCliente, tipo, marca, modelo, serie) VALUES
    (1, 'Laptop',   'Lenovo', 'ThinkPad E14', 'LNV-2026-001'),
    (1, 'Impresora','Epson',  'L3250',        'EPS-2026-014'),
    (2, 'Laptop',   'HP',     'Pavilion 15',  'HP-2026-207'),
    (3, 'Desktop',  'Dell',   'OptiPlex 3080','DLL-2026-330');

INSERT INTO Servicio (idEquipo, idTecnico, idEstado, fallaReportada, fechaIngreso, fechaEntrega) VALUES
    (1, 3, 1, 'No enciende despues de un corte de energia', NOW() - INTERVAL 5 DAY, NULL),
    (2, 4, 2, 'Imprime con lineas horizontales',            NOW() - INTERVAL 4 DAY, NULL),
    (3, 3, 3, 'Se apaga sola al trabajar con videos',       NOW() - INTERVAL 3 DAY, NULL),
    (4, 4, 4, 'Ruido fuerte en el ventilador',              NOW() - INTERVAL 2 DAY, NULL),
    (1, 3, 5, 'Teclado con teclas que no responden',        NOW() - INTERVAL 9 DAY, NOW() - INTERVAL 1 DAY);

INSERT INTO Diagnostico (idServicio, descripcion, accionRealizada, fecha) VALUES
    (1, 'Fuente de poder quemada; el equipo no recibe corriente.', NULL, NOW() - INTERVAL 5 DAY),
    (2, 'Cabezal de impresion sucio y desalineado.', 'Limpieza de cabezal pendiente', NOW() - INTERVAL 4 DAY),
    (3, 'Sobrecalentamiento por pasta termica seca.', 'Cambio de pasta termica en proceso', NOW() - INTERVAL 3 DAY),
    (4, 'Ventilador con rodamiento desgastado.', 'Equipo listo, pendiente de entrega', NOW() - INTERVAL 2 DAY),
    (5, 'Flex del teclado deteriorado.', 'Se reemplazo el teclado y se probo el equipo', NOW() - INTERVAL 9 DAY);
