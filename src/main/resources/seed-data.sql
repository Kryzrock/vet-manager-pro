-- Datos de Prueba para Veterinario / Adoptante / Mascotas

-- 1. Empleados Encargados (Mínimo 3)
INSERT INTO EmpleadosEncargado (dni, nombre, username, password) VALUES (10000001, 'Dr. Carlos Mendoza', 'carlos.mendoza', 'vet123');
INSERT INTO EmpleadosEncargado (dni, nombre, username, password) VALUES (10000002, 'Dra. Laura Silva', 'laura.silva', 'vet456');
INSERT INTO EmpleadosEncargado (dni, nombre, username, password) VALUES (10000003, 'Sofi Ramirez', 'sofi.ramirez', 'vet789');

-- 2. Adoptantes (Mínimo 5)
INSERT INTO adoptante (dni, name, age, direccion) VALUES (20000001, 'Mariano Rossi', 34, 'Av. Santa Fe 1234, CABA');
INSERT INTO adoptante (dni, name, age, direccion) VALUES (20000002, 'Gabriela Lopez', 28, 'Calle San Martin 456, Cordoba');
INSERT INTO adoptante (dni, name, age, direccion) VALUES (20000003, 'Martin Fernandez', 45, 'Belgrano 789, Rosario');
INSERT INTO adoptante (dni, name, age, direccion) VALUES (20000004, 'Lucia Gomez', 22, 'Mitre 101, Mendoza');
INSERT INTO adoptante (dni, name, age, direccion) VALUES (20000005, 'Diego Torres', 50, 'Rivadavia 2020, Tucuman');

-- 3. Mascotas (Mínimo 10, variadas)
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (1, 'Firulais', 'Labrador', '2021-05-10', 25.5, 'Perro');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (2, 'Mimi', 'Siamés', '2022-08-15', 3.8, 'Gato');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (3, 'Pepe', 'Loro', '2023-01-20', 0.45, 'Ave');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (4, 'Rocky', 'Bulldog', '2020-11-05', 18.2, 'Perro');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (5, 'Luna', 'Persa', '2021-03-30', 4.2, 'Gato');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (6, 'Kiko', 'Canario', '2024-02-14', 0.05, 'Ave');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (7, 'Toby', 'Caniche', '2019-07-22', 6.4, 'Perro');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (8, 'Garfield', 'Mestizo', '2018-09-01', 8.5, 'Gato');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (9, 'Paco', 'Cacatúa', '2022-12-25', 0.35, 'Ave');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (10, 'Rex', 'Ovejero', '2020-04-12', 32.1, 'Perro');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (11, 'Bella', 'Maine Coon', '2023-06-18', 7.2, 'Gato');
INSERT INTO Mascota (id, name, raza, fechaNacimiento, peso, tipoMascota) VALUES (12, 'Pipo', 'Otro', '2024-01-10', 0.25, 'Ave');

-- 4. Adopciones (Mínimo 8, en los últimos 6 meses)
INSERT INTO adopcion (id, adoptante_id, mascota_id, empleado_id, fecha) VALUES (1, 20000001, 1, 10000001, '2026-01-15');
INSERT INTO adopcion (id, adoptante_id, mascota_id, empleado_id, fecha) VALUES (2, 20000002, 2, 10000002, '2026-02-10');
INSERT INTO adopcion (id, adoptante_id, mascota_id, empleado_id, fecha) VALUES (3, 20000003, 3, 10000001, '2026-03-05');
INSERT INTO adopcion (id, adoptante_id, mascota_id, empleado_id, fecha) VALUES (4, 20000004, 4, 10000003, '2026-03-22');
INSERT INTO adopcion (id, adoptante_id, mascota_id, empleado_id, fecha) VALUES (5, 20000005, 5, 10000002, '2026-04-11');
INSERT INTO adopcion (id, adoptante_id, mascota_id, empleado_id, fecha) VALUES (6, 20000001, 7, 10000003, '2026-05-01');
INSERT INTO adopcion (id, adoptante_id, mascota_id, empleado_id, fecha) VALUES (7, 20000002, 8, 10000001, '2026-05-18');
INSERT INTO adopcion (id, adoptante_id, mascota_id, empleado_id, fecha) VALUES (8, 20000003, 10, 10000002, '2026-06-05');
