package cl.carrito.pedidos_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetallePedidoDTO {

    private Long idPedido;

    private Long idProducto;

    private Integer cantidad;

    private Double subtotal;
}