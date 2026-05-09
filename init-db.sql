-- Create the database
CREATE DATABASE IF NOT EXISTS veterinaria_db;
USE veterinaria_db;

-- Create duenos (owners) table
CREATE TABLE IF NOT EXISTS duenos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    documento_identidad VARCHAR(50),
    telefono VARCHAR(20),
    email VARCHAR(100),
    direccion TEXT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create mascotas (pets) table
CREATE TABLE IF NOT EXISTS mascotas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    especie VARCHAR(100),
    raza VARCHAR(100),
    edad INT,
    fecha_nacimiento DATE,
    sexo ENUM('MACHO', 'HEMBRA'),
    color VARCHAR(100),
    peso DOUBLE,
    dueno_id BIGINT NOT NULL,
    fecha_registro DATE,
    FOREIGN KEY (dueno_id) REFERENCES duenos(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create citas (appointments) table
CREATE TABLE IF NOT EXISTS citas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha_hora DATETIME NOT NULL,
    motivo VARCHAR(255),
    estado ENUM('PROGRAMADA', 'EN_PROCESO', 'COMPLETADA', 'CANCELADA') DEFAULT 'PROGRAMADA',
    notas TEXT,
    mascota_id BIGINT NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (mascota_id) REFERENCES mascotas(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create indexes for better query performance
CREATE INDEX idx_mascotas_dueno ON mascotas(dueno_id);
CREATE INDEX idx_citas_mascota ON citas(mascota_id);
CREATE INDEX idx_citas_estado ON citas(estado);
CREATE INDEX idx_citas_fecha_hora ON citas(fecha_hora);

-- Insert sample data
INSERT INTO duenos (nombre, documento_identidad, telefono, email, direccion) VALUES
('Juan García', '1001234567', '3001234567', 'juan@email.com', 'Calle 123 #45-67'),
('María Rodríguez', '1009876543', '3009876543', 'maria@email.com', 'Carrera 45 #78-90'),
('Carlos López', '1005678901', '3005678901', 'carlos@email.com', 'Avenida 12 #34-56');

INSERT INTO mascotas (nombre, especie, raza, edad, fecha_nacimiento, sexo, color, peso, dueno_id) VALUES
('Firulais', 'Perro', 'Labrador', 3, '2022-05-15', 'MACHO', 'Amarillo', 28.5, 1),
('Miau', 'Gato', 'Persa', 2, '2023-08-20', 'HEMBRA', 'Blanco', 4.2, 1),
('Rex', 'Perro', 'Pastor Alemán', 5, '2021-02-10', 'MACHO', 'Negro', 32.0, 2),
('Luna', 'Gato', 'Siames', 1, '2024-03-01', 'HEMBRA', 'Gris', 3.8, 3);

INSERT INTO citas (fecha_hora, motivo, estado, notas, mascota_id) VALUES
('2026-05-10 10:00:00', 'Revisión general', 'PROGRAMADA', 'Primera revisión del año', 1),
('2026-05-11 14:30:00', 'Vacunación', 'PROGRAMADA', 'Aplicar vacuna antirrábica', 2),
('2026-05-12 09:00:00', 'Limpieza dental', 'COMPLETADA', 'Se realizó limpieza dental sin complicaciones', 3);
