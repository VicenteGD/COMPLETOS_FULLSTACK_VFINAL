package cl.carrito.inventario_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IngredienteDTO {

    private String nombreInsumo;

    private Double stockActual;

    private Double stockMinimo;

    private String unidadMedida;

    private Integer costoUnitario;
}