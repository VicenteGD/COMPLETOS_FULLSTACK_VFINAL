CREATE TABLE pagos (
                       id_pago BIGINT AUTO_INCREMENT PRIMARY KEY,
                       id_pedido BIGINT,
                       metodo_pago VARCHAR(100),
                       estado_pago VARCHAR(100)
);