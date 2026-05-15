CREATE TABLE pedidos (
                         id_pedido BIGINT AUTO_INCREMENT PRIMARY KEY,
                         folio_boleta VARCHAR(100),
                         id_cliente BIGINT,
                         id_usuario BIGINT,
                         total_pago DOUBLE
);

CREATE TABLE detalle_pedidos (
                                 id_detalle BIGINT AUTO_INCREMENT PRIMARY KEY,
                                 id_pedido BIGINT,
                                 id_producto BIGINT,
                                 cantidad INT,
                                 subtotal DOUBLE
);