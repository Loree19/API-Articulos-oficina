CREATE DATABASE IF NOT EXISTS articulos_oficina;
USE articulos_oficina;

CREATE TABLE IF NOT EXISTS articulos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    cantidad INT,
    precio DOUBLE
);

-- Artículos iniciales
INSERT INTO articulos(nombre, cantidad, precio) VALUES
('Lapicero', 20, 1500),
('Cuaderno', 15, 5000),
('Resaltador', 10, 2500),
('Carpeta', 8, 3000),
('Borrador', 12, 1000),
('Marcador', 9, 4000);

-- Nuevos artículos agregados
INSERT INTO articulos(nombre, cantidad, precio) VALUES
('Tijeras', 5, 7000),
('Pegante', 6, 3500);

-- Eliminación de artículos
DELETE FROM articulos WHERE nombre='Borrador';
DELETE FROM articulos WHERE nombre='Marcador';

-- Validación
SELECT * FROM articulos;