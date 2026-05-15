package cl.carrito.pedidos_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoDTO {

    private String folioBoleta;

    private Long idCliente;

    private Long idUsuario;

    private Double totalPago;
}