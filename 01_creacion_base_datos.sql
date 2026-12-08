CREATE DATABASE IF NOT EXISTS taller_mecanico;

USE taller_mecanico;

-- TABLA CLIENTE
CREATE TABLE cliente (
    id_cliente INT AUTO_INCREMENT,
    dni VARCHAR(9) NOT NULL UNIQUE,
    nombre VARCHAR(50) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    telefono VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    
    PRIMARY KEY (id_cliente)
);

-- TABLA MECANICO
CREATE TABLE mecanico (
    id_mecanico INT AUTO_INCREMENT,
    nombre VARCHAR(50) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    especialidad VARCHAR(100) NOT NULL,
    
    PRIMARY KEY (id_mecanico)
);

-- TABLA RECAMBIO
CREATE TABLE recambio (
    id_recambio INT AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    referencia VARCHAR(30) NOT NULL UNIQUE,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    
    PRIMARY KEY (id_recambio),
    
    CHECK (precio >= 0),
    CHECK (stock >= 0)
);

-- TABLA VEHICULO
CREATE TABLE vehiculo (
    id_vehiculo INT AUTO_INCREMENT,
    id_cliente INT NOT NULL,
    matricula VARCHAR(10) NOT NULL UNIQUE,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    kilometraje INT NOT NULL,
    
    PRIMARY KEY (id_vehiculo),
    
    FOREIGN KEY (id_cliente)
        REFERENCES cliente(id_cliente),
    
    CHECK (kilometraje >= 0)
);

-- TABLA REPARACION
CREATE TABLE reparacion (
    id_reparacion INT AUTO_INCREMENT,
    id_vehiculo INT NOT NULL,
    id_mecanico INT NOT NULL,
    fecha_entrada DATE NOT NULL,
    fecha_salida DATE,
    descripcion TEXT NOT NULL,
    estado ENUM(
        'PENDIENTE',
        'EN_REPARACION',
        'FINALIZADA'
    ) NOT NULL DEFAULT 'PENDIENTE',
    coste_mano_obra DECIMAL(10,2) NOT NULL DEFAULT 0,
    
    PRIMARY KEY (id_reparacion),
    
    FOREIGN KEY (id_vehiculo)
        REFERENCES vehiculo(id_vehiculo),
        
    FOREIGN KEY (id_mecanico)
        REFERENCES mecanico(id_mecanico),
    
    CHECK (coste_mano_obra >= 0),
    CHECK (fecha_salida IS NULL OR fecha_salida >= fecha_entrada)
);

-- TABLA DETALLE_REPARACION
CREATE TABLE detalle_reparacion (
    id_reparacion INT NOT NULL,
    id_recambio INT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    
    PRIMARY KEY (id_reparacion, id_recambio),
    
    FOREIGN KEY (id_reparacion)
        REFERENCES reparacion(id_reparacion),
        
    FOREIGN KEY (id_recambio)
        REFERENCES recambio(id_recambio),
    
    CHECK (cantidad > 0),
    CHECK (precio_unitario >= 0)
);
