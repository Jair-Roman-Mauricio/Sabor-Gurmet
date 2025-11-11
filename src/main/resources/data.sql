-- Script de datos iniciales para SaborGourmet
-- Contraseñas cifradas con BCrypt
-- Cada usuario tiene una contraseña diferente

-- Insertar usuarios de prueba (si no existen)
INSERT IGNORE INTO usuario (username, password, nombre_completo, rol, estado) VALUES 
('admin', '$2a$10$prpNVDDmMOtP1hY7UTS/PO73iD5sIswB6LGEtJkBOVtji8vmsHCDq', 'Administrador', 'ADMIN', 'activo'),
('mozo1', '$2a$10$zBlwafcUa6ScCyQEI83P9OLX4a1s3ZAgKpcjXyP/K9vfnf0ImaxL.', 'Juan Mozo', 'MOZO', 'activo'),
('cocinero1', '$2a$10$JzoPMGfEW5OFSnCk67vlUucgmBdB29C8t1SM4v85zOIHeOP0D/xbO', 'Carlos Cocinero', 'COCINERO', 'activo'),
('cajero1', '$2a$10$godDRsG1otexPQbcICSXdOIwdcO6OzB6v1zzlRWnpRmDT2WkAosLO', 'María Cajera', 'CAJERO', 'activo');

-- Insertar clientes de prueba (si no existen)
INSERT IGNORE INTO cliente (dni, nombres, apellidos, telefono, correo, estado) VALUES 
('12345678', 'Juan', 'Pérez', '987654321', 'juan@example.com', 'activo'),
('87654321', 'María', 'García', '987654322', 'maria@example.com', 'activo'),
('11111111', 'Carlos', 'López', '987654323', 'carlos@example.com', 'activo');

-- Insertar mesas de prueba (si no existen)
INSERT IGNORE INTO mesa (numero, capacidad, estado) VALUES 
(1, 4, 'disponible'),
(2, 4, 'disponible'),
(3, 6, 'disponible'),
(4, 2, 'disponible'),
(5, 8, 'disponible');
