package cl.carrito.usuarios_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteDTO {

    private String rut;

    private String nombreCompleto;

    private Integer puntosAcumulados;
}