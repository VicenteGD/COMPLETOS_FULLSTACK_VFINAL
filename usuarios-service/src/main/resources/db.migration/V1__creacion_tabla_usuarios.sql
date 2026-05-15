CREATE TABLE clientes (
                          id_cliente BIGINT AUTO_INCREMENT PRIMARY KEY,
                          rut VARCHAR(20) UNIQUE NOT NULL,
                          nombre_completo VARCHAR(255),
                          puntos_acumulados INT
);

CREATE TABLE usuarios (
                          id_usuario BIGINT AUTO_INCREMENT PRIMARY KEY,
                          username VARCHAR(100) UNIQUE NOT NULL,
                          password_hash VARCHAR(255),
                          rol VARCHAR(100)
);