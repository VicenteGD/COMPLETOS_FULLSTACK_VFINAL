package cl.carrito.pagos_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PagoDTO {

    private Long idPedido;

    private String metodoPago;

    private String estadoPago;
}