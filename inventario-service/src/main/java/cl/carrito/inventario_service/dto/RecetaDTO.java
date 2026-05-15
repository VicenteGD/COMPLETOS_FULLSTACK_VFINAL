package cl.carrito.inventario_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecetaDTO {

    private Long idProducto;

    private Long idIngrediente;

    private Double cantidadNecesaria;

    private Boolean esOpcional;
}