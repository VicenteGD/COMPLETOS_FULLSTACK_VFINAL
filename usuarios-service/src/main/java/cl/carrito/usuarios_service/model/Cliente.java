package cl.carrito.usuarios_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clientes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(nullable = false, unique = true)
    private String rut;

    @Column(name = "nombre_completo")
    private String nombreCompleto;

    @Column(name = "puntos_acumulados")
    private Integer puntosAcumulados;
}