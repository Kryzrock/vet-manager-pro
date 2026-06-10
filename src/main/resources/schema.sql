CREATE TABLE IF NOT EXISTS EmpleadosEncargado (
    dni INT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    creado_por VARCHAR(50) DEFAULT 'SISTEMA',
    modificado_por VARCHAR(50) DEFAULT 'SISTEMA'
);

CREATE TABLE IF NOT EXISTS adoptante (
    dni INT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    age INT,
    direccion VARCHAR(255),
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    creado_por VARCHAR(50) DEFAULT 'SISTEMA',
    modificado_por VARCHAR(50) DEFAULT 'SISTEMA'
);

CREATE TABLE IF NOT EXISTS Mascota (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    raza VARCHAR(50),
    fechaNacimiento DATE,
    peso DOUBLE NOT NULL,
    tipoMascota VARCHAR(50) NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    creado_por VARCHAR(50) DEFAULT 'SISTEMA',
    modificado_por VARCHAR(50) DEFAULT 'SISTEMA'
);

CREATE TABLE IF NOT EXISTS adopcion (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    adoptante_id INT NOT NULL,
    mascota_id INT NOT NULL,
    empleado_id INT NOT NULL,
    fecha DATE DEFAULT CURRENT_DATE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    creado_por VARCHAR(50) DEFAULT 'SISTEMA',
    modificado_por VARCHAR(50) DEFAULT 'SISTEMA',
    FOREIGN KEY (adoptante_id) REFERENCES adoptante(dni),
    FOREIGN KEY (mascota_id) REFERENCES Mascota(id),
    FOREIGN KEY (empleado_id) REFERENCES EmpleadosEncargado(dni)
);
