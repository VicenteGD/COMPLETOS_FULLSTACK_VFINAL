package cl.carrito.usuarios_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioDTO {

    private String username;

    private String passwordHash;

    private String rol;
}