-- Script para actualizar contraseñas en la base de datos
-- Contraseñas diferentes para cada usuario

USE restaurante_db;

-- Actualizar contraseña de admin (password123)
UPDATE usuario SET password = '$2a$10$prpNVDDmMOtP1hY7UTS/PO73iD5sIswB6LGEtJkBOVtji8vmsHCDq' WHERE username = 'admin';

-- Actualizar contraseña de mozo1 (mozo123)
UPDATE usuario SET password = '$2a$10$zBlwafcUa6ScCyQEI83P9OLX4a1s3ZAgKpcjXyP/K9vfnf0ImaxL.' WHERE username = 'mozo1';

-- Actualizar contraseña de cocinero1 (cocinero123)
UPDATE usuario SET password = '$2a$10$JzoPMGfEW5OFSnCk67vlUucgmBdB29C8t1SM4v85zOIHeOP0D/xbO' WHERE username = 'cocinero1';

-- Actualizar contraseña de cajero1 (cajero123)
UPDATE usuario SET password = '$2a$10$godDRsG1otexPQbcICSXdOIwdcO6OzB6v1zzlRWnpRmDT2WkAosLO' WHERE username = 'cajero1';

-- Verificar que se actualizó
SELECT username, password FROM usuario;
