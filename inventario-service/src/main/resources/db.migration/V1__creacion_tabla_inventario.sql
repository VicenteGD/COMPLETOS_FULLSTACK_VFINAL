CREATE TABLE ingredientes (
                              id_ingrediente BIGINT AUTO_INCREMENT PRIMARY KEY,
                              nombre_insumo VARCHAR(255),
                              stock_actual DOUBLE,
                              stock_minimo DOUBLE,
                              unidad_medida VARCHAR(100),
                              costo_unitario INT
);

CREATE TABLE recetas (
                         id_receta BIGINT AUTO_INCREMENT PRIMARY KEY,
                         id_producto BIGINT,
                         id_ingrediente BIGINT,
                         cantidad_necesaria DOUBLE,
                         es_opcional BOOLEAN
);