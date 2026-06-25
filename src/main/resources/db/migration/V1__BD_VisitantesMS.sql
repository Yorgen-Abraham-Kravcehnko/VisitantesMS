CREATE TABLE visitante (
    id_visitante INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    primer_apellido VARCHAR(100) NOT NULL,
    segundo_apellido VARCHAR(100) DEFAULT NULL,
    rut VARCHAR(12) NOT NULL,
    dv VARCHAR(1) NOT NULL,
    edad INT DEFAULT NULL,
    sexo VARCHAR(20) DEFAULT NULL,
    correo VARCHAR(150) NOT NULL,
    PRIMARY KEY (id_visitante),
    UNIQUE KEY uq_visitante_rut (rut)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO visitante VALUES (1,'Juan','Pérez','González','12345678','9',30,'MASCULINO','juan.perez@gmail.com');